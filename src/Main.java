import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.ParseTree;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws Exception {
        // Use command-line file if provided, otherwise default to input.txt
        String inputFile = args.length > 0 ? args[0] : "input.txt";
        System.out.println("Analyzing: " + inputFile + "\n");

        // --------------------------------------------------------------------
        // Phase 1: Lexical Analysis (turn characters into Tokens)
        // --------------------------------------------------------------------
        CharStream stream = CharStreams.fromPath(Paths.get(inputFile));
        JavaScriptLexer lexer = new JavaScriptLexer(stream);
        CommonTokenStream tokenStream = new CommonTokenStream(lexer);
        tokenStream.fill();

        List<Token> tokens = tokenStream.getTokens();
        List<String> lexicalErrors = new ArrayList<>();

        System.out.println("--- Tokens Found ---");
        for (Token token : tokens) {
            if (token.getType() == Token.EOF) {
                continue;
            }

            String tokenName = lexer.getVocabulary().getSymbolicName(token.getType());
            int line = token.getLine();
            int col = token.getCharPositionInLine();
            String text = token.getText();

            if (isErrorToken(tokenName)) {
                String errorMsg = getErrorMessage(tokenName, text);
                lexicalErrors.add("Error at " + line + ":" + col + " Invalid or unexpected token: " + errorMsg + " ["
                        + escape(text) + "]");
                continue;
            }

            System.out.println("Text: [" + escape(text) + "] -> Type: " + tokenName + " (" + line + ":" + col + ")");
        }

        System.out.println("\n--- Lexical Errors: " + lexicalErrors.size() + " ---");
        if (lexicalErrors.isEmpty()) {
            System.out.println("(No lexical errors found)");
        } else {
            for (String err : lexicalErrors) {
                System.out.println(err);
            }
            return; // Stop before parsing if the lexer found invalid tokens
        }

        // --------------------------------------------------------------------
        // Phase 2: Syntax Analysis (turn Tokens into a Parse Tree)
        // --------------------------------------------------------------------
        tokenStream.seek(0); // Rewind token stream back to the start
        JavaScriptParser parser = new JavaScriptParser(tokenStream);

        // Replace ANTLR's default stderr messages with a clean error list
        List<String> syntaxErrors = new ArrayList<>();
        parser.removeErrorListeners();
        parser.addErrorListener(new BaseErrorListener() {
            @Override
            public void syntaxError(Recognizer<?, ?> recognizer, Object offendingSymbol,
                                    int line, int charPositionInLine, String msg, RecognitionException e) {
                syntaxErrors.add("Syntax Error at " + line + ":" + charPositionInLine + " -> " + msg);
            }
        });

        // Start parsing from the root rule: program
        ParseTree tree = parser.program();

        System.out.println("\n--- Syntax Errors: " + syntaxErrors.size() + " ---");
        if (syntaxErrors.isEmpty()) {
            System.out.println("(No syntax errors found)");
        } else {
            for (String err : syntaxErrors) {
                System.out.println(err);
            }
        }

        System.out.println("\n--- Parse Tree ---");
        System.out.println(tree.toStringTree(parser));
    }

    private static boolean isErrorToken(String tokenName) {
        return tokenName != null && (tokenName.equals("UNCLOSED_STRING")
                || tokenName.equals("UNCLOSED_BLOCK_COMMENT")
                || tokenName.equals("UNEXPECTED_CHAR"));
    }

    private static String getErrorMessage(String tokenName, String text) {
        if ("UNCLOSED_STRING".equals(tokenName))
            return "Unclosed string literal";
        if ("UNCLOSED_BLOCK_COMMENT".equals(tokenName))
            return "Unclosed multi-line comment";
        return "Unexpected character '" + text + "'";
    }

    private static String escape(String s) {
        return s.replace("\r", "\\r").replace("\n", "\\n");
    }
}
