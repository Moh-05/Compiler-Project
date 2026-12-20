parser grammar JavaScriptParser;

options {
    tokenVocab = JavaScriptLexer;
}

// ============================================================================
// PART 1: Core Skeleton, Program Entry & Basic Statements
// ============================================================================

program
    : statement* EOF
    ;

statement
    : block                 # BlockStmt
    | varDecl               # VarDeclStmt
    | returnStmt            # ReturnStmtRule
    | breakStmt             # BreakStmtRule
    | continueStmt          # ContinueStmtRule
    | throwStmt             # ThrowStmtRule
    | debuggerStmt          # DebuggerStmtRule
    | ifStmt                # IfStmtRule
    | loopStmt              # LoopStmtRule
    | switchStmt            # SwitchStmtRule
    | tryStmt               # TryStmtRule
    | functionDecl          # FunctionDeclRule
    | labeledStmt           # LabeledStmtRule
    | exprStmt              # ExprStmtRule
    | SEMI                  # EmptyStmt
    ;

block
    : LBRACE statement* RBRACE
    ;


varDecl
    : (LET | CONST | VAR) varDeclarator (COMMA varDeclarator)* SEMI
    ;

varDeclarator
    : IDENTIFIER (ASSIGN expression)?
    ;

returnStmt
    : RETURN expression? SEMI
    ;

breakStmt
    : BREAK IDENTIFIER? SEMI
    ;

continueStmt
    : CONTINUE IDENTIFIER? SEMI
    ;

throwStmt
    : THROW expression SEMI
    ;

debuggerStmt
    : DEBUGGER SEMI
    ;

labeledStmt
    : IDENTIFIER COLON statement
    ;

exprStmt
    : expression SEMI
    ;

// ============================================================================
// PART 2: Expressions, Precedence & Associativity (Levels 2 - 12)
// ============================================================================

expression

    : accessExpr                                                           # AccessExpression

    | expression op=(INCREMENT | DECREMENT)                                # PostfixExpr

    | <assoc=right> op=(INCREMENT | DECREMENT | NOT | BIT_NOT | PLUS | MINUS
                        | TYPEOF | VOID | DELETE | AWAIT) expression       # UnaryExpr

    | <assoc=right> expression EXP expression                              # PowerExpr

    | expression op=(MULT | DIV | MOD) expression                          # MulDivExpr

    | expression op=(PLUS | MINUS) expression                              # AddSubExpr

    | expression op=(LSHIFT | RSHIFT | URSHIFT) expression                 # ShiftExpr

    | expression op=(LT | GT | LTE | GTE | IN | INSTANCEOF) expression     # RelationalExpr

    | expression op=(EQ | NEQ | STRICT_EQ | STRICT_NEQ) expression         # EqualityExpr

    | expression BIT_AND expression                                        # BitAndExpr

    | expression BIT_XOR expression                                        # BitXorExpr

    | expression BIT_OR expression                                         # BitOrExpr

    | expression AND expression                                            # LogicalAndExpr

    | expression op=(OR | NULLISH) expression                              # LogicalOrNullishExpr

    | <assoc=right> expression QUESTION expression COLON expression        # TernaryExpr

    | <assoc=right> expression op=(ASSIGN | PLUS_ASSIGN | MINUS_ASSIGN
                                   | MULT_ASSIGN | DIV_ASSIGN | MOD_ASSIGN)
                    expression                                             # AssignExpr
    | yieldExpr                                                            # YieldExpression

    ;

// ============================================================================
// PART 3: Control Flow & Error Handling Statements
// ============================================================================

ifStmt
    : IF LPAREN expression RPAREN statement (ELSE statement)?              # IfElseStmt
    ;

loopStmt
    : WHILE LPAREN expression RPAREN statement                          # WhileStmt
    | DO statement WHILE LPAREN expression RPAREN SEMI?                 # DoWhileStmt
    | FOR LPAREN forInit? SEMI expression? SEMI expression? RPAREN statement  # ClassicForStmt
    | FOR LPAREN varKind? IDENTIFIER IN expression RPAREN statement     # ForInStmt
    | FOR LPAREN varKind? IDENTIFIER OF expression RPAREN statement     # ForOfStmt
    ;

forInit
    : varKind IDENTIFIER (ASSIGN expression)? (COMMA IDENTIFIER (ASSIGN expression)?)* # ForVarDeclInit
    | expression                                                        # ForExprInit
    ;

varKind
    : VAR                                                               # VarKeyword
    | LET                                                               # LetKeyword
    | CONST                                                             # ConstKeyword
    ;

switchStmt
    : SWITCH LPAREN expression RPAREN
      LBRACE (switchCase | defaultClause)* RBRACE                       # SwitchBlockStmt
    ;

switchCase
    : CASE expression COLON statement*                                  # SwitchCaseClause
    ;

defaultClause
    : DEFAULT COLON statement*                                          # DefaultCaseClause
    ;

tryStmt
    : TRY block (catchClause finallyClause? | finallyClause)                             # TryCatchStmt
    ;

catchClause
    : CATCH (LPAREN IDENTIFIER RPAREN)? block                           # CatchClauseBlock
    ;

finallyClause
    : FINALLY block                                                     # FinallyClauseBlock
    ;
// ============================================================================
// PART 4: Level 1 access, constructors, arrays, objects and literals
// ============================================================================

accessExpr
    : (constructorExpr | primaryExpr) accessSuffix*
    ;

accessSuffix
    : memberSuffix                                                         # PropertyAccess
    | arguments                                                            # CallAccess
    ;

memberSuffix
    : DOT identifierName                                                   # DotAccess
    | LBRACK expression RBRACK                                             # IndexAccess
    ;


constructorExpr
    : NEW (constructorExpr | primaryExpr) memberSuffix* arguments?
    ;

arguments
    : LPAREN argList? RPAREN
    ;

argList
    : argument (COMMA argument)* COMMA?
    ;

argument
    : ELLIPSIS expression                                                  # SpreadArgument
    | expression                                                           # ValueArgument
    ;

primaryExpr
    : LPAREN expression RPAREN                                             # ParenExpr
    | functionExpr                                                         # FuncExprWrapper
    | arrayLiteral                                                         # ArrayExpr
    | objectLiteral                                                        # ObjectExpr
    | templateLiteral                                                      # TemplateExpr
    | THIS                                                                 # ThisExpr
    | IDENTIFIER                                                           # IdExpr
    | (INTEGER | FLOAT | HEX_NUMBER | OCTAL_NUMBER | BINARY_NUMBER)         # NumberExpr
    | STRING                                                               # StringExpr
    | (TRUE | FALSE | NULL_LITERAL | UNDEFINED)                            # LiteralExpr
    ;


arrayLiteral
    : LBRACK (arrayElement? COMMA)* arrayElement? RBRACK
    ;

arrayElement
    : ELLIPSIS expression                                                  # SpreadElement
    | expression                                                           # ValueElement
    ;


objectLiteral
    : LBRACE (objectProperty (COMMA objectProperty)* COMMA?)? RBRACE
    ;

objectProperty
    : ELLIPSIS expression                                                  # SpreadProperty
    | ASYNC? propertyName LPAREN paramList? RPAREN block                   # MethodProperty
    | propertyName COLON expression                                        # KeyValueProperty
    | IDENTIFIER                                                           # ShorthandProperty
    ;

propertyName
    : LBRACK expression RBRACK                                             # ComputedKey
    | identifierName                                                       # NamedKey
    | STRING                                                               # StringKey
    | (INTEGER | FLOAT | HEX_NUMBER | OCTAL_NUMBER | BINARY_NUMBER)         # NumericKey
    ;

identifierName
    : IDENTIFIER | AWAIT | BREAK | CASE | CATCH | CLASS | CONST | CONTINUE
    | DEBUGGER | DEFAULT | DELETE | DO | ELSE | EXPORT | EXTENDS | FINALLY
    | FOR | FUNCTION | IF | IMPORT | IN | OF | INSTANCEOF | NEW | RETURN
    | SUPER | SWITCH | THIS | THROW | TRY | TYPEOF | VAR | VOID | WHILE
    | WITH | YIELD | LET | STATIC | IMPLEMENTS | INTERFACE | PACKAGE
    | PRIVATE | PROTECTED | PUBLIC | ASYNC | NULL_LITERAL | UNDEFINED
    | TRUE | FALSE
    ;

templateLiteral
    : TEMPLATE_START (TEMPLATE_CHARS | TEMPLATE_INTERP)* TEMPLATE_END
    ;

// ============================================================================
// PART 5: Function Forms (Normal, Anonymous, Arrow, Async, Generator, IIFE)
// ============================================================================

functionDecl
    : ASYNC? FUNCTION MULT? IDENTIFIER LPAREN paramList? RPAREN block
    ;

functionExpr
    : ASYNC? FUNCTION MULT? IDENTIFIER? LPAREN paramList? RPAREN block     # NormalFuncExpr
    | ASYNC? IDENTIFIER ARROW arrowBody                                    # ArrowFuncSimple
    | ASYNC? LPAREN paramList? RPAREN ARROW arrowBody                      # ArrowFuncParen
    ;

arrowBody
    : block
    | {_input.LA(1) != LBRACE}? expression
    ;

paramList
    : parameter (COMMA parameter)* (COMMA restParameter?)?
    | restParameter
    ;

parameter
    : IDENTIFIER (ASSIGN expression)?
    ;

restParameter
    : ELLIPSIS IDENTIFIER
    ;

yieldExpr
    : YIELD (MULT expression | expression)?
    ;
