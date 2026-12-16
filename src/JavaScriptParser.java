// Generated from src/JavaScriptParser.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class JavaScriptParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		LINE_COMMENT=1, BLOCK_COMMENT=2, WS=3, AWAIT=4, BREAK=5, CASE=6, CATCH=7, 
		CLASS=8, CONST=9, CONTINUE=10, DEBUGGER=11, DEFAULT=12, DELETE=13, DO=14, 
		ELSE=15, EXPORT=16, EXTENDS=17, FINALLY=18, FOR=19, FUNCTION=20, IF=21, 
		IMPORT=22, IN=23, OF=24, INSTANCEOF=25, NEW=26, RETURN=27, SUPER=28, SWITCH=29, 
		THIS=30, THROW=31, TRY=32, TYPEOF=33, VAR=34, VOID=35, WHILE=36, WITH=37, 
		YIELD=38, LET=39, STATIC=40, IMPLEMENTS=41, INTERFACE=42, PACKAGE=43, 
		PRIVATE=44, PROTECTED=45, PUBLIC=46, ASYNC=47, NULL_LITERAL=48, UNDEFINED=49, 
		TRUE=50, FALSE=51, HEX_NUMBER=52, OCTAL_NUMBER=53, BINARY_NUMBER=54, FLOAT=55, 
		INTEGER=56, STRING=57, TEMPLATE_START=58, IDENTIFIER=59, ARROW=60, STRICT_EQ=61, 
		STRICT_NEQ=62, EQ=63, NEQ=64, GTE=65, LTE=66, URSHIFT=67, RSHIFT=68, LSHIFT=69, 
		GT=70, LT=71, NULLISH=72, AND=73, OR=74, NOT=75, INCREMENT=76, DECREMENT=77, 
		EXP=78, PLUS_ASSIGN=79, MINUS_ASSIGN=80, MULT_ASSIGN=81, DIV_ASSIGN=82, 
		MOD_ASSIGN=83, ASSIGN=84, PLUS=85, MINUS=86, MULT=87, DIV=88, MOD=89, 
		BIT_AND=90, BIT_OR=91, BIT_XOR=92, BIT_NOT=93, QUESTION=94, ELLIPSIS=95, 
		SEMI=96, COMMA=97, DOT=98, COLON=99, LPAREN=100, RPAREN=101, LBRACE=102, 
		RBRACE=103, LBRACK=104, RBRACK=105, UNCLOSED_STRING=106, UNCLOSED_BLOCK_COMMENT=107, 
		UNEXPECTED_CHAR=108, TEMPLATE_END=109, TEMPLATE_INTERP=110, TEMPLATE_CHARS=111;
	public static final int
		RULE_program = 0, RULE_statement = 1, RULE_block = 2, RULE_varDecl = 3, 
		RULE_returnStmt = 4, RULE_exprStmt = 5, RULE_expression = 6, RULE_ifStmt = 7, 
		RULE_loopStmt = 8, RULE_forInit = 9, RULE_varKind = 10, RULE_switchStmt = 11, 
		RULE_switchCase = 12, RULE_defaultClause = 13, RULE_tryStmt = 14, RULE_catchClause = 15, 
		RULE_finallyClause = 16, RULE_accessExpr = 17, RULE_accessSuffix = 18, 
		RULE_memberSuffix = 19, RULE_constructorExpr = 20, RULE_arguments = 21, 
		RULE_argList = 22, RULE_argument = 23, RULE_primaryExpr = 24, RULE_arrayLiteral = 25, 
		RULE_arrayElement = 26, RULE_objectLiteral = 27, RULE_objectProperty = 28, 
		RULE_propertyName = 29, RULE_identifierName = 30, RULE_templateLiteral = 31, 
		RULE_functionDecl = 32, RULE_functionExpr = 33, RULE_paramList = 34;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "statement", "block", "varDecl", "returnStmt", "exprStmt", 
			"expression", "ifStmt", "loopStmt", "forInit", "varKind", "switchStmt", 
			"switchCase", "defaultClause", "tryStmt", "catchClause", "finallyClause", 
			"accessExpr", "accessSuffix", "memberSuffix", "constructorExpr", "arguments", 
			"argList", "argument", "primaryExpr", "arrayLiteral", "arrayElement", 
			"objectLiteral", "objectProperty", "propertyName", "identifierName", 
			"templateLiteral", "functionDecl", "functionExpr", "paramList"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, null, null, null, "'await'", "'break'", "'case'", "'catch'", "'class'", 
			"'const'", "'continue'", "'debugger'", "'default'", "'delete'", "'do'", 
			"'else'", "'export'", "'extends'", "'finally'", "'for'", "'function'", 
			"'if'", "'import'", "'in'", "'of'", "'instanceof'", "'new'", "'return'", 
			"'super'", "'switch'", "'this'", "'throw'", "'try'", "'typeof'", "'var'", 
			"'void'", "'while'", "'with'", "'yield'", "'let'", "'static'", "'implements'", 
			"'interface'", "'package'", "'private'", "'protected'", "'public'", "'async'", 
			"'null'", "'undefined'", "'true'", "'false'", null, null, null, null, 
			null, null, null, null, "'=>'", "'==='", "'!=='", "'=='", "'!='", "'>='", 
			"'<='", "'>>>'", "'>>'", "'<<'", "'>'", "'<'", "'??'", "'&&'", "'||'", 
			"'!'", "'++'", "'--'", "'**'", "'+='", "'-='", "'*='", "'/='", "'%='", 
			"'='", "'+'", "'-'", "'*'", "'/'", "'%'", "'&'", "'|'", "'^'", "'~'", 
			"'?'", "'...'", "';'", "','", "'.'", "':'", "'('", "')'", "'{'", "'}'", 
			"'['", "']'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "LINE_COMMENT", "BLOCK_COMMENT", "WS", "AWAIT", "BREAK", "CASE", 
			"CATCH", "CLASS", "CONST", "CONTINUE", "DEBUGGER", "DEFAULT", "DELETE", 
			"DO", "ELSE", "EXPORT", "EXTENDS", "FINALLY", "FOR", "FUNCTION", "IF", 
			"IMPORT", "IN", "OF", "INSTANCEOF", "NEW", "RETURN", "SUPER", "SWITCH", 
			"THIS", "THROW", "TRY", "TYPEOF", "VAR", "VOID", "WHILE", "WITH", "YIELD", 
			"LET", "STATIC", "IMPLEMENTS", "INTERFACE", "PACKAGE", "PRIVATE", "PROTECTED", 
			"PUBLIC", "ASYNC", "NULL_LITERAL", "UNDEFINED", "TRUE", "FALSE", "HEX_NUMBER", 
			"OCTAL_NUMBER", "BINARY_NUMBER", "FLOAT", "INTEGER", "STRING", "TEMPLATE_START", 
			"IDENTIFIER", "ARROW", "STRICT_EQ", "STRICT_NEQ", "EQ", "NEQ", "GTE", 
			"LTE", "URSHIFT", "RSHIFT", "LSHIFT", "GT", "LT", "NULLISH", "AND", "OR", 
			"NOT", "INCREMENT", "DECREMENT", "EXP", "PLUS_ASSIGN", "MINUS_ASSIGN", 
			"MULT_ASSIGN", "DIV_ASSIGN", "MOD_ASSIGN", "ASSIGN", "PLUS", "MINUS", 
			"MULT", "DIV", "MOD", "BIT_AND", "BIT_OR", "BIT_XOR", "BIT_NOT", "QUESTION", 
			"ELLIPSIS", "SEMI", "COMMA", "DOT", "COLON", "LPAREN", "RPAREN", "LBRACE", 
			"RBRACE", "LBRACK", "RBRACK", "UNCLOSED_STRING", "UNCLOSED_BLOCK_COMMENT", 
			"UNEXPECTED_CHAR", "TEMPLATE_END", "TEMPLATE_INTERP", "TEMPLATE_CHARS"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "JavaScriptParser.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public JavaScriptParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramContext extends ParserRuleContext {
		public TerminalNode EOF() { return getToken(JavaScriptParser.EOF, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public ProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_program; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterProgram(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitProgram(this);
		}
	}

	public final ProgramContext program() throws RecognitionException {
		ProgramContext _localctx = new ProgramContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_program);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(73);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 1152640714345570832L) != 0) || ((((_la - 75)) & ~0x3f) == 0 && ((1L << (_la - 75)) & 707005447L) != 0)) {
				{
				{
				setState(70);
				statement();
				}
				}
				setState(75);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(76);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StatementContext extends ParserRuleContext {
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public VarDeclContext varDecl() {
			return getRuleContext(VarDeclContext.class,0);
		}
		public ReturnStmtContext returnStmt() {
			return getRuleContext(ReturnStmtContext.class,0);
		}
		public IfStmtContext ifStmt() {
			return getRuleContext(IfStmtContext.class,0);
		}
		public LoopStmtContext loopStmt() {
			return getRuleContext(LoopStmtContext.class,0);
		}
		public SwitchStmtContext switchStmt() {
			return getRuleContext(SwitchStmtContext.class,0);
		}
		public TryStmtContext tryStmt() {
			return getRuleContext(TryStmtContext.class,0);
		}
		public FunctionDeclContext functionDecl() {
			return getRuleContext(FunctionDeclContext.class,0);
		}
		public ExprStmtContext exprStmt() {
			return getRuleContext(ExprStmtContext.class,0);
		}
		public TerminalNode SEMI() { return getToken(JavaScriptParser.SEMI, 0); }
		public StatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitStatement(this);
		}
	}

	public final StatementContext statement() throws RecognitionException {
		StatementContext _localctx = new StatementContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_statement);
		try {
			setState(88);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,1,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(78);
				block();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(79);
				varDecl();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(80);
				returnStmt();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(81);
				ifStmt();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(82);
				loopStmt();
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(83);
				switchStmt();
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(84);
				tryStmt();
				}
				break;
			case 8:
				enterOuterAlt(_localctx, 8);
				{
				setState(85);
				functionDecl();
				}
				break;
			case 9:
				enterOuterAlt(_localctx, 9);
				{
				setState(86);
				exprStmt();
				}
				break;
			case 10:
				enterOuterAlt(_localctx, 10);
				{
				setState(87);
				match(SEMI);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BlockContext extends ParserRuleContext {
		public TerminalNode LBRACE() { return getToken(JavaScriptParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(JavaScriptParser.RBRACE, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public BlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_block; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterBlock(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitBlock(this);
		}
	}

	public final BlockContext block() throws RecognitionException {
		BlockContext _localctx = new BlockContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_block);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(90);
			match(LBRACE);
			setState(94);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 1152640714345570832L) != 0) || ((((_la - 75)) & ~0x3f) == 0 && ((1L << (_la - 75)) & 707005447L) != 0)) {
				{
				{
				setState(91);
				statement();
				}
				}
				setState(96);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(97);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class VarDeclContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(JavaScriptParser.IDENTIFIER, 0); }
		public TerminalNode SEMI() { return getToken(JavaScriptParser.SEMI, 0); }
		public TerminalNode LET() { return getToken(JavaScriptParser.LET, 0); }
		public TerminalNode CONST() { return getToken(JavaScriptParser.CONST, 0); }
		public TerminalNode VAR() { return getToken(JavaScriptParser.VAR, 0); }
		public TerminalNode ASSIGN() { return getToken(JavaScriptParser.ASSIGN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public VarDeclContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_varDecl; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterVarDecl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitVarDecl(this);
		}
	}

	public final VarDeclContext varDecl() throws RecognitionException {
		VarDeclContext _localctx = new VarDeclContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_varDecl);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(99);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 566935683584L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(100);
			match(IDENTIFIER);
			setState(103);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ASSIGN) {
				{
				setState(101);
				match(ASSIGN);
				setState(102);
				expression(0);
				}
			}

			setState(105);
			match(SEMI);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ReturnStmtContext extends ParserRuleContext {
		public TerminalNode RETURN() { return getToken(JavaScriptParser.RETURN, 0); }
		public TerminalNode SEMI() { return getToken(JavaScriptParser.SEMI, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ReturnStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_returnStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterReturnStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitReturnStmt(this);
		}
	}

	public final ReturnStmtContext returnStmt() throws RecognitionException {
		ReturnStmtContext _localctx = new ReturnStmtContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_returnStmt);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(107);
			match(RETURN);
			setState(109);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 1152640073721716752L) != 0) || ((((_la - 75)) & ~0x3f) == 0 && ((1L << (_la - 75)) & 704908295L) != 0)) {
				{
				setState(108);
				expression(0);
				}
			}

			setState(111);
			match(SEMI);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExprStmtContext extends ParserRuleContext {
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode SEMI() { return getToken(JavaScriptParser.SEMI, 0); }
		public ExprStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_exprStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterExprStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitExprStmt(this);
		}
	}

	public final ExprStmtContext exprStmt() throws RecognitionException {
		ExprStmtContext _localctx = new ExprStmtContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_exprStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(113);
			expression(0);
			setState(114);
			match(SEMI);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionContext extends ParserRuleContext {
		public ExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expression; }
	 
		public ExpressionContext() { }
		public void copyFrom(ExpressionContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BitAndExprContext extends ExpressionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode BIT_AND() { return getToken(JavaScriptParser.BIT_AND, 0); }
		public BitAndExprContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterBitAndExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitBitAndExpr(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class RelationalExprContext extends ExpressionContext {
		public Token op;
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode LT() { return getToken(JavaScriptParser.LT, 0); }
		public TerminalNode GT() { return getToken(JavaScriptParser.GT, 0); }
		public TerminalNode LTE() { return getToken(JavaScriptParser.LTE, 0); }
		public TerminalNode GTE() { return getToken(JavaScriptParser.GTE, 0); }
		public TerminalNode IN() { return getToken(JavaScriptParser.IN, 0); }
		public TerminalNode INSTANCEOF() { return getToken(JavaScriptParser.INSTANCEOF, 0); }
		public RelationalExprContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterRelationalExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitRelationalExpr(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AccessExpressionContext extends ExpressionContext {
		public AccessExprContext accessExpr() {
			return getRuleContext(AccessExprContext.class,0);
		}
		public AccessExpressionContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterAccessExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitAccessExpression(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BitOrExprContext extends ExpressionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode BIT_OR() { return getToken(JavaScriptParser.BIT_OR, 0); }
		public BitOrExprContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterBitOrExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitBitOrExpr(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class UnaryExprContext extends ExpressionContext {
		public Token op;
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode INCREMENT() { return getToken(JavaScriptParser.INCREMENT, 0); }
		public TerminalNode DECREMENT() { return getToken(JavaScriptParser.DECREMENT, 0); }
		public TerminalNode NOT() { return getToken(JavaScriptParser.NOT, 0); }
		public TerminalNode BIT_NOT() { return getToken(JavaScriptParser.BIT_NOT, 0); }
		public TerminalNode PLUS() { return getToken(JavaScriptParser.PLUS, 0); }
		public TerminalNode MINUS() { return getToken(JavaScriptParser.MINUS, 0); }
		public TerminalNode TYPEOF() { return getToken(JavaScriptParser.TYPEOF, 0); }
		public TerminalNode VOID() { return getToken(JavaScriptParser.VOID, 0); }
		public TerminalNode DELETE() { return getToken(JavaScriptParser.DELETE, 0); }
		public TerminalNode AWAIT() { return getToken(JavaScriptParser.AWAIT, 0); }
		public UnaryExprContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterUnaryExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitUnaryExpr(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LogicalAndExprContext extends ExpressionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode AND() { return getToken(JavaScriptParser.AND, 0); }
		public LogicalAndExprContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterLogicalAndExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitLogicalAndExpr(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NullishExprContext extends ExpressionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode NULLISH() { return getToken(JavaScriptParser.NULLISH, 0); }
		public NullishExprContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterNullishExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitNullishExpr(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AssignExprContext extends ExpressionContext {
		public Token op;
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode ASSIGN() { return getToken(JavaScriptParser.ASSIGN, 0); }
		public TerminalNode PLUS_ASSIGN() { return getToken(JavaScriptParser.PLUS_ASSIGN, 0); }
		public TerminalNode MINUS_ASSIGN() { return getToken(JavaScriptParser.MINUS_ASSIGN, 0); }
		public TerminalNode MULT_ASSIGN() { return getToken(JavaScriptParser.MULT_ASSIGN, 0); }
		public TerminalNode DIV_ASSIGN() { return getToken(JavaScriptParser.DIV_ASSIGN, 0); }
		public TerminalNode MOD_ASSIGN() { return getToken(JavaScriptParser.MOD_ASSIGN, 0); }
		public AssignExprContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterAssignExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitAssignExpr(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PostfixExprContext extends ExpressionContext {
		public Token op;
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode INCREMENT() { return getToken(JavaScriptParser.INCREMENT, 0); }
		public TerminalNode DECREMENT() { return getToken(JavaScriptParser.DECREMENT, 0); }
		public PostfixExprContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterPostfixExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitPostfixExpr(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PowerExprContext extends ExpressionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode EXP() { return getToken(JavaScriptParser.EXP, 0); }
		public PowerExprContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterPowerExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitPowerExpr(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LogicalOrExprContext extends ExpressionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode OR() { return getToken(JavaScriptParser.OR, 0); }
		public LogicalOrExprContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterLogicalOrExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitLogicalOrExpr(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class MulDivExprContext extends ExpressionContext {
		public Token op;
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode MULT() { return getToken(JavaScriptParser.MULT, 0); }
		public TerminalNode DIV() { return getToken(JavaScriptParser.DIV, 0); }
		public TerminalNode MOD() { return getToken(JavaScriptParser.MOD, 0); }
		public MulDivExprContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterMulDivExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitMulDivExpr(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class EqualityExprContext extends ExpressionContext {
		public Token op;
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode EQ() { return getToken(JavaScriptParser.EQ, 0); }
		public TerminalNode NEQ() { return getToken(JavaScriptParser.NEQ, 0); }
		public TerminalNode STRICT_EQ() { return getToken(JavaScriptParser.STRICT_EQ, 0); }
		public TerminalNode STRICT_NEQ() { return getToken(JavaScriptParser.STRICT_NEQ, 0); }
		public EqualityExprContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterEqualityExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitEqualityExpr(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AddSubExprContext extends ExpressionContext {
		public Token op;
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode PLUS() { return getToken(JavaScriptParser.PLUS, 0); }
		public TerminalNode MINUS() { return getToken(JavaScriptParser.MINUS, 0); }
		public AddSubExprContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterAddSubExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitAddSubExpr(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ShiftExprContext extends ExpressionContext {
		public Token op;
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode LSHIFT() { return getToken(JavaScriptParser.LSHIFT, 0); }
		public TerminalNode RSHIFT() { return getToken(JavaScriptParser.RSHIFT, 0); }
		public TerminalNode URSHIFT() { return getToken(JavaScriptParser.URSHIFT, 0); }
		public ShiftExprContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterShiftExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitShiftExpr(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BitXorExprContext extends ExpressionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode BIT_XOR() { return getToken(JavaScriptParser.BIT_XOR, 0); }
		public BitXorExprContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterBitXorExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitBitXorExpr(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TernaryExprContext extends ExpressionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode QUESTION() { return getToken(JavaScriptParser.QUESTION, 0); }
		public TerminalNode COLON() { return getToken(JavaScriptParser.COLON, 0); }
		public TernaryExprContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterTernaryExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitTernaryExpr(this);
		}
	}

	public final ExpressionContext expression() throws RecognitionException {
		return expression(0);
	}

	private ExpressionContext expression(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		ExpressionContext _localctx = new ExpressionContext(_ctx, _parentState);
		ExpressionContext _prevctx = _localctx;
		int _startState = 12;
		enterRecursionRule(_localctx, 12, RULE_expression, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(120);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case FUNCTION:
			case NEW:
			case THIS:
			case NULL_LITERAL:
			case UNDEFINED:
			case TRUE:
			case FALSE:
			case HEX_NUMBER:
			case OCTAL_NUMBER:
			case BINARY_NUMBER:
			case FLOAT:
			case INTEGER:
			case STRING:
			case TEMPLATE_START:
			case IDENTIFIER:
			case LPAREN:
			case LBRACE:
			case LBRACK:
				{
				_localctx = new AccessExpressionContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;

				setState(117);
				accessExpr();
				}
				break;
			case AWAIT:
			case DELETE:
			case TYPEOF:
			case VOID:
			case NOT:
			case INCREMENT:
			case DECREMENT:
			case PLUS:
			case MINUS:
			case BIT_NOT:
				{
				_localctx = new UnaryExprContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(118);
				((UnaryExprContext)_localctx).op = _input.LT(1);
				_la = _input.LA(1);
				if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 42949681168L) != 0) || ((((_la - 75)) & ~0x3f) == 0 && ((1L << (_la - 75)) & 265223L) != 0)) ) {
					((UnaryExprContext)_localctx).op = (Token)_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(119);
				expression(15);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			_ctx.stop = _input.LT(-1);
			setState(171);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,7,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(169);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,6,_ctx) ) {
					case 1:
						{
						_localctx = new PowerExprContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(122);
						if (!(precpred(_ctx, 14))) throw new FailedPredicateException(this, "precpred(_ctx, 14)");
						setState(123);
						match(EXP);
						setState(124);
						expression(14);
						}
						break;
					case 2:
						{
						_localctx = new MulDivExprContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(125);
						if (!(precpred(_ctx, 13))) throw new FailedPredicateException(this, "precpred(_ctx, 13)");
						setState(126);
						((MulDivExprContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !(((((_la - 87)) & ~0x3f) == 0 && ((1L << (_la - 87)) & 7L) != 0)) ) {
							((MulDivExprContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(127);
						expression(14);
						}
						break;
					case 3:
						{
						_localctx = new AddSubExprContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(128);
						if (!(precpred(_ctx, 12))) throw new FailedPredicateException(this, "precpred(_ctx, 12)");
						setState(129);
						((AddSubExprContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !(_la==PLUS || _la==MINUS) ) {
							((AddSubExprContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(130);
						expression(13);
						}
						break;
					case 4:
						{
						_localctx = new ShiftExprContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(131);
						if (!(precpred(_ctx, 11))) throw new FailedPredicateException(this, "precpred(_ctx, 11)");
						setState(132);
						((ShiftExprContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !(((((_la - 67)) & ~0x3f) == 0 && ((1L << (_la - 67)) & 7L) != 0)) ) {
							((ShiftExprContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(133);
						expression(12);
						}
						break;
					case 5:
						{
						_localctx = new RelationalExprContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(134);
						if (!(precpred(_ctx, 10))) throw new FailedPredicateException(this, "precpred(_ctx, 10)");
						setState(135);
						((RelationalExprContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !(((((_la - 23)) & ~0x3f) == 0 && ((1L << (_la - 23)) & 435406604599301L) != 0)) ) {
							((RelationalExprContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(136);
						expression(11);
						}
						break;
					case 6:
						{
						_localctx = new EqualityExprContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(137);
						if (!(precpred(_ctx, 9))) throw new FailedPredicateException(this, "precpred(_ctx, 9)");
						setState(138);
						((EqualityExprContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !(((((_la - 61)) & ~0x3f) == 0 && ((1L << (_la - 61)) & 15L) != 0)) ) {
							((EqualityExprContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(139);
						expression(10);
						}
						break;
					case 7:
						{
						_localctx = new BitAndExprContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(140);
						if (!(precpred(_ctx, 8))) throw new FailedPredicateException(this, "precpred(_ctx, 8)");
						setState(141);
						match(BIT_AND);
						setState(142);
						expression(9);
						}
						break;
					case 8:
						{
						_localctx = new BitXorExprContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(143);
						if (!(precpred(_ctx, 7))) throw new FailedPredicateException(this, "precpred(_ctx, 7)");
						setState(144);
						match(BIT_XOR);
						setState(145);
						expression(8);
						}
						break;
					case 9:
						{
						_localctx = new BitOrExprContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(146);
						if (!(precpred(_ctx, 6))) throw new FailedPredicateException(this, "precpred(_ctx, 6)");
						setState(147);
						match(BIT_OR);
						setState(148);
						expression(7);
						}
						break;
					case 10:
						{
						_localctx = new LogicalAndExprContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(149);
						if (!(precpred(_ctx, 5))) throw new FailedPredicateException(this, "precpred(_ctx, 5)");
						setState(150);
						match(AND);
						setState(151);
						expression(6);
						}
						break;
					case 11:
						{
						_localctx = new LogicalOrExprContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(152);
						if (!(precpred(_ctx, 4))) throw new FailedPredicateException(this, "precpred(_ctx, 4)");
						setState(153);
						match(OR);
						setState(154);
						expression(5);
						}
						break;
					case 12:
						{
						_localctx = new NullishExprContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(155);
						if (!(precpred(_ctx, 3))) throw new FailedPredicateException(this, "precpred(_ctx, 3)");
						setState(156);
						match(NULLISH);
						setState(157);
						expression(4);
						}
						break;
					case 13:
						{
						_localctx = new TernaryExprContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(158);
						if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
						setState(159);
						match(QUESTION);
						setState(160);
						expression(0);
						setState(161);
						match(COLON);
						setState(162);
						expression(2);
						}
						break;
					case 14:
						{
						_localctx = new AssignExprContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(164);
						if (!(precpred(_ctx, 1))) throw new FailedPredicateException(this, "precpred(_ctx, 1)");
						setState(165);
						((AssignExprContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !(((((_la - 79)) & ~0x3f) == 0 && ((1L << (_la - 79)) & 63L) != 0)) ) {
							((AssignExprContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(166);
						expression(1);
						}
						break;
					case 15:
						{
						_localctx = new PostfixExprContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(167);
						if (!(precpred(_ctx, 16))) throw new FailedPredicateException(this, "precpred(_ctx, 16)");
						setState(168);
						((PostfixExprContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !(_la==INCREMENT || _la==DECREMENT) ) {
							((PostfixExprContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						}
						break;
					}
					} 
				}
				setState(173);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,7,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IfStmtContext extends ParserRuleContext {
		public IfStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ifStmt; }
	 
		public IfStmtContext() { }
		public void copyFrom(IfStmtContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class IfElseStmtContext extends IfStmtContext {
		public TerminalNode IF() { return getToken(JavaScriptParser.IF, 0); }
		public TerminalNode LPAREN() { return getToken(JavaScriptParser.LPAREN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(JavaScriptParser.RPAREN, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public TerminalNode ELSE() { return getToken(JavaScriptParser.ELSE, 0); }
		public IfElseStmtContext(IfStmtContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterIfElseStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitIfElseStmt(this);
		}
	}

	public final IfStmtContext ifStmt() throws RecognitionException {
		IfStmtContext _localctx = new IfStmtContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_ifStmt);
		try {
			_localctx = new IfElseStmtContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(174);
			match(IF);
			setState(175);
			match(LPAREN);
			setState(176);
			expression(0);
			setState(177);
			match(RPAREN);
			setState(178);
			statement();
			setState(181);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,8,_ctx) ) {
			case 1:
				{
				setState(179);
				match(ELSE);
				setState(180);
				statement();
				}
				break;
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class LoopStmtContext extends ParserRuleContext {
		public LoopStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_loopStmt; }
	 
		public LoopStmtContext() { }
		public void copyFrom(LoopStmtContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ForInStmtContext extends LoopStmtContext {
		public TerminalNode FOR() { return getToken(JavaScriptParser.FOR, 0); }
		public TerminalNode LPAREN() { return getToken(JavaScriptParser.LPAREN, 0); }
		public TerminalNode IDENTIFIER() { return getToken(JavaScriptParser.IDENTIFIER, 0); }
		public TerminalNode IN() { return getToken(JavaScriptParser.IN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(JavaScriptParser.RPAREN, 0); }
		public StatementContext statement() {
			return getRuleContext(StatementContext.class,0);
		}
		public VarKindContext varKind() {
			return getRuleContext(VarKindContext.class,0);
		}
		public ForInStmtContext(LoopStmtContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterForInStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitForInStmt(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ClassicForStmtContext extends LoopStmtContext {
		public TerminalNode FOR() { return getToken(JavaScriptParser.FOR, 0); }
		public TerminalNode LPAREN() { return getToken(JavaScriptParser.LPAREN, 0); }
		public List<TerminalNode> SEMI() { return getTokens(JavaScriptParser.SEMI); }
		public TerminalNode SEMI(int i) {
			return getToken(JavaScriptParser.SEMI, i);
		}
		public TerminalNode RPAREN() { return getToken(JavaScriptParser.RPAREN, 0); }
		public StatementContext statement() {
			return getRuleContext(StatementContext.class,0);
		}
		public ForInitContext forInit() {
			return getRuleContext(ForInitContext.class,0);
		}
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public ClassicForStmtContext(LoopStmtContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterClassicForStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitClassicForStmt(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class WhileStmtContext extends LoopStmtContext {
		public TerminalNode WHILE() { return getToken(JavaScriptParser.WHILE, 0); }
		public TerminalNode LPAREN() { return getToken(JavaScriptParser.LPAREN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(JavaScriptParser.RPAREN, 0); }
		public StatementContext statement() {
			return getRuleContext(StatementContext.class,0);
		}
		public WhileStmtContext(LoopStmtContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterWhileStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitWhileStmt(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ForOfStmtContext extends LoopStmtContext {
		public TerminalNode FOR() { return getToken(JavaScriptParser.FOR, 0); }
		public TerminalNode LPAREN() { return getToken(JavaScriptParser.LPAREN, 0); }
		public TerminalNode IDENTIFIER() { return getToken(JavaScriptParser.IDENTIFIER, 0); }
		public TerminalNode OF() { return getToken(JavaScriptParser.OF, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(JavaScriptParser.RPAREN, 0); }
		public StatementContext statement() {
			return getRuleContext(StatementContext.class,0);
		}
		public VarKindContext varKind() {
			return getRuleContext(VarKindContext.class,0);
		}
		public ForOfStmtContext(LoopStmtContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterForOfStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitForOfStmt(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class DoWhileStmtContext extends LoopStmtContext {
		public TerminalNode DO() { return getToken(JavaScriptParser.DO, 0); }
		public StatementContext statement() {
			return getRuleContext(StatementContext.class,0);
		}
		public TerminalNode WHILE() { return getToken(JavaScriptParser.WHILE, 0); }
		public TerminalNode LPAREN() { return getToken(JavaScriptParser.LPAREN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(JavaScriptParser.RPAREN, 0); }
		public TerminalNode SEMI() { return getToken(JavaScriptParser.SEMI, 0); }
		public DoWhileStmtContext(LoopStmtContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterDoWhileStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitDoWhileStmt(this);
		}
	}

	public final LoopStmtContext loopStmt() throws RecognitionException {
		LoopStmtContext _localctx = new LoopStmtContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_loopStmt);
		int _la;
		try {
			setState(235);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,15,_ctx) ) {
			case 1:
				_localctx = new WhileStmtContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(183);
				match(WHILE);
				setState(184);
				match(LPAREN);
				setState(185);
				expression(0);
				setState(186);
				match(RPAREN);
				setState(187);
				statement();
				}
				break;
			case 2:
				_localctx = new DoWhileStmtContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(189);
				match(DO);
				setState(190);
				statement();
				setState(191);
				match(WHILE);
				setState(192);
				match(LPAREN);
				setState(193);
				expression(0);
				setState(194);
				match(RPAREN);
				setState(196);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,9,_ctx) ) {
				case 1:
					{
					setState(195);
					match(SEMI);
					}
					break;
				}
				}
				break;
			case 3:
				_localctx = new ClassicForStmtContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(198);
				match(FOR);
				setState(199);
				match(LPAREN);
				setState(201);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 1152640640657400336L) != 0) || ((((_la - 75)) & ~0x3f) == 0 && ((1L << (_la - 75)) & 704908295L) != 0)) {
					{
					setState(200);
					forInit();
					}
				}

				setState(203);
				match(SEMI);
				setState(205);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 1152640073721716752L) != 0) || ((((_la - 75)) & ~0x3f) == 0 && ((1L << (_la - 75)) & 704908295L) != 0)) {
					{
					setState(204);
					expression(0);
					}
				}

				setState(207);
				match(SEMI);
				setState(209);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 1152640073721716752L) != 0) || ((((_la - 75)) & ~0x3f) == 0 && ((1L << (_la - 75)) & 704908295L) != 0)) {
					{
					setState(208);
					expression(0);
					}
				}

				setState(211);
				match(RPAREN);
				setState(212);
				statement();
				}
				break;
			case 4:
				_localctx = new ForInStmtContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(213);
				match(FOR);
				setState(214);
				match(LPAREN);
				setState(216);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 566935683584L) != 0)) {
					{
					setState(215);
					varKind();
					}
				}

				setState(218);
				match(IDENTIFIER);
				setState(219);
				match(IN);
				setState(220);
				expression(0);
				setState(221);
				match(RPAREN);
				setState(222);
				statement();
				}
				break;
			case 5:
				_localctx = new ForOfStmtContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(224);
				match(FOR);
				setState(225);
				match(LPAREN);
				setState(227);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 566935683584L) != 0)) {
					{
					setState(226);
					varKind();
					}
				}

				setState(229);
				match(IDENTIFIER);
				setState(230);
				match(OF);
				setState(231);
				expression(0);
				setState(232);
				match(RPAREN);
				setState(233);
				statement();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ForInitContext extends ParserRuleContext {
		public ForInitContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_forInit; }
	 
		public ForInitContext() { }
		public void copyFrom(ForInitContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ForExprInitContext extends ForInitContext {
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ForExprInitContext(ForInitContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterForExprInit(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitForExprInit(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ForVarDeclInitContext extends ForInitContext {
		public VarKindContext varKind() {
			return getRuleContext(VarKindContext.class,0);
		}
		public List<TerminalNode> IDENTIFIER() { return getTokens(JavaScriptParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(JavaScriptParser.IDENTIFIER, i);
		}
		public List<TerminalNode> ASSIGN() { return getTokens(JavaScriptParser.ASSIGN); }
		public TerminalNode ASSIGN(int i) {
			return getToken(JavaScriptParser.ASSIGN, i);
		}
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(JavaScriptParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(JavaScriptParser.COMMA, i);
		}
		public ForVarDeclInitContext(ForInitContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterForVarDeclInit(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitForVarDeclInit(this);
		}
	}

	public final ForInitContext forInit() throws RecognitionException {
		ForInitContext _localctx = new ForInitContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_forInit);
		int _la;
		try {
			setState(255);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case CONST:
			case VAR:
			case LET:
				_localctx = new ForVarDeclInitContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(237);
				varKind();
				setState(238);
				match(IDENTIFIER);
				setState(241);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==ASSIGN) {
					{
					setState(239);
					match(ASSIGN);
					setState(240);
					expression(0);
					}
				}

				setState(251);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==COMMA) {
					{
					{
					setState(243);
					match(COMMA);
					setState(244);
					match(IDENTIFIER);
					setState(247);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if (_la==ASSIGN) {
						{
						setState(245);
						match(ASSIGN);
						setState(246);
						expression(0);
						}
					}

					}
					}
					setState(253);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
				break;
			case AWAIT:
			case DELETE:
			case FUNCTION:
			case NEW:
			case THIS:
			case TYPEOF:
			case VOID:
			case NULL_LITERAL:
			case UNDEFINED:
			case TRUE:
			case FALSE:
			case HEX_NUMBER:
			case OCTAL_NUMBER:
			case BINARY_NUMBER:
			case FLOAT:
			case INTEGER:
			case STRING:
			case TEMPLATE_START:
			case IDENTIFIER:
			case NOT:
			case INCREMENT:
			case DECREMENT:
			case PLUS:
			case MINUS:
			case BIT_NOT:
			case LPAREN:
			case LBRACE:
			case LBRACK:
				_localctx = new ForExprInitContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(254);
				expression(0);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class VarKindContext extends ParserRuleContext {
		public VarKindContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_varKind; }
	 
		public VarKindContext() { }
		public void copyFrom(VarKindContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ConstKeywordContext extends VarKindContext {
		public TerminalNode CONST() { return getToken(JavaScriptParser.CONST, 0); }
		public ConstKeywordContext(VarKindContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterConstKeyword(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitConstKeyword(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LetKeywordContext extends VarKindContext {
		public TerminalNode LET() { return getToken(JavaScriptParser.LET, 0); }
		public LetKeywordContext(VarKindContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterLetKeyword(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitLetKeyword(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class VarKeywordContext extends VarKindContext {
		public TerminalNode VAR() { return getToken(JavaScriptParser.VAR, 0); }
		public VarKeywordContext(VarKindContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterVarKeyword(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitVarKeyword(this);
		}
	}

	public final VarKindContext varKind() throws RecognitionException {
		VarKindContext _localctx = new VarKindContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_varKind);
		try {
			setState(260);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case VAR:
				_localctx = new VarKeywordContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(257);
				match(VAR);
				}
				break;
			case LET:
				_localctx = new LetKeywordContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(258);
				match(LET);
				}
				break;
			case CONST:
				_localctx = new ConstKeywordContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(259);
				match(CONST);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SwitchStmtContext extends ParserRuleContext {
		public SwitchStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_switchStmt; }
	 
		public SwitchStmtContext() { }
		public void copyFrom(SwitchStmtContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class SwitchBlockStmtContext extends SwitchStmtContext {
		public TerminalNode SWITCH() { return getToken(JavaScriptParser.SWITCH, 0); }
		public TerminalNode LPAREN() { return getToken(JavaScriptParser.LPAREN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(JavaScriptParser.RPAREN, 0); }
		public TerminalNode LBRACE() { return getToken(JavaScriptParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(JavaScriptParser.RBRACE, 0); }
		public List<SwitchCaseContext> switchCase() {
			return getRuleContexts(SwitchCaseContext.class);
		}
		public SwitchCaseContext switchCase(int i) {
			return getRuleContext(SwitchCaseContext.class,i);
		}
		public DefaultClauseContext defaultClause() {
			return getRuleContext(DefaultClauseContext.class,0);
		}
		public SwitchBlockStmtContext(SwitchStmtContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterSwitchBlockStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitSwitchBlockStmt(this);
		}
	}

	public final SwitchStmtContext switchStmt() throws RecognitionException {
		SwitchStmtContext _localctx = new SwitchStmtContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_switchStmt);
		int _la;
		try {
			_localctx = new SwitchBlockStmtContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(262);
			match(SWITCH);
			setState(263);
			match(LPAREN);
			setState(264);
			expression(0);
			setState(265);
			match(RPAREN);
			setState(266);
			match(LBRACE);
			setState(270);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==CASE) {
				{
				{
				setState(267);
				switchCase();
				}
				}
				setState(272);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(274);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==DEFAULT) {
				{
				setState(273);
				defaultClause();
				}
			}

			setState(276);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SwitchCaseContext extends ParserRuleContext {
		public SwitchCaseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_switchCase; }
	 
		public SwitchCaseContext() { }
		public void copyFrom(SwitchCaseContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class SwitchCaseClauseContext extends SwitchCaseContext {
		public TerminalNode CASE() { return getToken(JavaScriptParser.CASE, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode COLON() { return getToken(JavaScriptParser.COLON, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public SwitchCaseClauseContext(SwitchCaseContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterSwitchCaseClause(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitSwitchCaseClause(this);
		}
	}

	public final SwitchCaseContext switchCase() throws RecognitionException {
		SwitchCaseContext _localctx = new SwitchCaseContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_switchCase);
		int _la;
		try {
			_localctx = new SwitchCaseClauseContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(278);
			match(CASE);
			setState(279);
			expression(0);
			setState(280);
			match(COLON);
			setState(284);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 1152640714345570832L) != 0) || ((((_la - 75)) & ~0x3f) == 0 && ((1L << (_la - 75)) & 707005447L) != 0)) {
				{
				{
				setState(281);
				statement();
				}
				}
				setState(286);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DefaultClauseContext extends ParserRuleContext {
		public DefaultClauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_defaultClause; }
	 
		public DefaultClauseContext() { }
		public void copyFrom(DefaultClauseContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class DefaultCaseClauseContext extends DefaultClauseContext {
		public TerminalNode DEFAULT() { return getToken(JavaScriptParser.DEFAULT, 0); }
		public TerminalNode COLON() { return getToken(JavaScriptParser.COLON, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public DefaultCaseClauseContext(DefaultClauseContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterDefaultCaseClause(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitDefaultCaseClause(this);
		}
	}

	public final DefaultClauseContext defaultClause() throws RecognitionException {
		DefaultClauseContext _localctx = new DefaultClauseContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_defaultClause);
		int _la;
		try {
			_localctx = new DefaultCaseClauseContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(287);
			match(DEFAULT);
			setState(288);
			match(COLON);
			setState(292);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 1152640714345570832L) != 0) || ((((_la - 75)) & ~0x3f) == 0 && ((1L << (_la - 75)) & 707005447L) != 0)) {
				{
				{
				setState(289);
				statement();
				}
				}
				setState(294);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TryStmtContext extends ParserRuleContext {
		public TryStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_tryStmt; }
	 
		public TryStmtContext() { }
		public void copyFrom(TryStmtContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TryCatchStmtContext extends TryStmtContext {
		public TerminalNode TRY() { return getToken(JavaScriptParser.TRY, 0); }
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public CatchClauseContext catchClause() {
			return getRuleContext(CatchClauseContext.class,0);
		}
		public FinallyClauseContext finallyClause() {
			return getRuleContext(FinallyClauseContext.class,0);
		}
		public TryCatchStmtContext(TryStmtContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterTryCatchStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitTryCatchStmt(this);
		}
	}

	public final TryStmtContext tryStmt() throws RecognitionException {
		TryStmtContext _localctx = new TryStmtContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_tryStmt);
		int _la;
		try {
			_localctx = new TryCatchStmtContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(295);
			match(TRY);
			setState(296);
			block();
			setState(298);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==CATCH) {
				{
				setState(297);
				catchClause();
				}
			}

			setState(301);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==FINALLY) {
				{
				setState(300);
				finallyClause();
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CatchClauseContext extends ParserRuleContext {
		public CatchClauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_catchClause; }
	 
		public CatchClauseContext() { }
		public void copyFrom(CatchClauseContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class CatchClauseBlockContext extends CatchClauseContext {
		public TerminalNode CATCH() { return getToken(JavaScriptParser.CATCH, 0); }
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public TerminalNode LPAREN() { return getToken(JavaScriptParser.LPAREN, 0); }
		public TerminalNode IDENTIFIER() { return getToken(JavaScriptParser.IDENTIFIER, 0); }
		public TerminalNode RPAREN() { return getToken(JavaScriptParser.RPAREN, 0); }
		public CatchClauseBlockContext(CatchClauseContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterCatchClauseBlock(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitCatchClauseBlock(this);
		}
	}

	public final CatchClauseContext catchClause() throws RecognitionException {
		CatchClauseContext _localctx = new CatchClauseContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_catchClause);
		int _la;
		try {
			_localctx = new CatchClauseBlockContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(303);
			match(CATCH);
			setState(307);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==LPAREN) {
				{
				setState(304);
				match(LPAREN);
				setState(305);
				match(IDENTIFIER);
				setState(306);
				match(RPAREN);
				}
			}

			setState(309);
			block();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FinallyClauseContext extends ParserRuleContext {
		public FinallyClauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_finallyClause; }
	 
		public FinallyClauseContext() { }
		public void copyFrom(FinallyClauseContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class FinallyClauseBlockContext extends FinallyClauseContext {
		public TerminalNode FINALLY() { return getToken(JavaScriptParser.FINALLY, 0); }
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public FinallyClauseBlockContext(FinallyClauseContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterFinallyClauseBlock(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitFinallyClauseBlock(this);
		}
	}

	public final FinallyClauseContext finallyClause() throws RecognitionException {
		FinallyClauseContext _localctx = new FinallyClauseContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_finallyClause);
		try {
			_localctx = new FinallyClauseBlockContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(311);
			match(FINALLY);
			setState(312);
			block();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AccessExprContext extends ParserRuleContext {
		public ConstructorExprContext constructorExpr() {
			return getRuleContext(ConstructorExprContext.class,0);
		}
		public PrimaryExprContext primaryExpr() {
			return getRuleContext(PrimaryExprContext.class,0);
		}
		public List<AccessSuffixContext> accessSuffix() {
			return getRuleContexts(AccessSuffixContext.class);
		}
		public AccessSuffixContext accessSuffix(int i) {
			return getRuleContext(AccessSuffixContext.class,i);
		}
		public AccessExprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_accessExpr; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterAccessExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitAccessExpr(this);
		}
	}

	public final AccessExprContext accessExpr() throws RecognitionException {
		AccessExprContext _localctx = new AccessExprContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_accessExpr);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(316);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NEW:
				{
				setState(314);
				constructorExpr();
				}
				break;
			case FUNCTION:
			case THIS:
			case NULL_LITERAL:
			case UNDEFINED:
			case TRUE:
			case FALSE:
			case HEX_NUMBER:
			case OCTAL_NUMBER:
			case BINARY_NUMBER:
			case FLOAT:
			case INTEGER:
			case STRING:
			case TEMPLATE_START:
			case IDENTIFIER:
			case LPAREN:
			case LBRACE:
			case LBRACK:
				{
				setState(315);
				primaryExpr();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(321);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,29,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(318);
					accessSuffix();
					}
					} 
				}
				setState(323);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,29,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AccessSuffixContext extends ParserRuleContext {
		public AccessSuffixContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_accessSuffix; }
	 
		public AccessSuffixContext() { }
		public void copyFrom(AccessSuffixContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class CallAccessContext extends AccessSuffixContext {
		public ArgumentsContext arguments() {
			return getRuleContext(ArgumentsContext.class,0);
		}
		public CallAccessContext(AccessSuffixContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterCallAccess(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitCallAccess(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PropertyAccessContext extends AccessSuffixContext {
		public MemberSuffixContext memberSuffix() {
			return getRuleContext(MemberSuffixContext.class,0);
		}
		public PropertyAccessContext(AccessSuffixContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterPropertyAccess(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitPropertyAccess(this);
		}
	}

	public final AccessSuffixContext accessSuffix() throws RecognitionException {
		AccessSuffixContext _localctx = new AccessSuffixContext(_ctx, getState());
		enterRule(_localctx, 36, RULE_accessSuffix);
		try {
			setState(326);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case DOT:
			case LBRACK:
				_localctx = new PropertyAccessContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(324);
				memberSuffix();
				}
				break;
			case LPAREN:
				_localctx = new CallAccessContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(325);
				arguments();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class MemberSuffixContext extends ParserRuleContext {
		public MemberSuffixContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_memberSuffix; }
	 
		public MemberSuffixContext() { }
		public void copyFrom(MemberSuffixContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class DotAccessContext extends MemberSuffixContext {
		public TerminalNode DOT() { return getToken(JavaScriptParser.DOT, 0); }
		public IdentifierNameContext identifierName() {
			return getRuleContext(IdentifierNameContext.class,0);
		}
		public DotAccessContext(MemberSuffixContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterDotAccess(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitDotAccess(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class IndexAccessContext extends MemberSuffixContext {
		public TerminalNode LBRACK() { return getToken(JavaScriptParser.LBRACK, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode RBRACK() { return getToken(JavaScriptParser.RBRACK, 0); }
		public IndexAccessContext(MemberSuffixContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterIndexAccess(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitIndexAccess(this);
		}
	}

	public final MemberSuffixContext memberSuffix() throws RecognitionException {
		MemberSuffixContext _localctx = new MemberSuffixContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_memberSuffix);
		try {
			setState(334);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case DOT:
				_localctx = new DotAccessContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(328);
				match(DOT);
				setState(329);
				identifierName();
				}
				break;
			case LBRACK:
				_localctx = new IndexAccessContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(330);
				match(LBRACK);
				setState(331);
				expression(0);
				setState(332);
				match(RBRACK);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ConstructorExprContext extends ParserRuleContext {
		public TerminalNode NEW() { return getToken(JavaScriptParser.NEW, 0); }
		public ConstructorExprContext constructorExpr() {
			return getRuleContext(ConstructorExprContext.class,0);
		}
		public PrimaryExprContext primaryExpr() {
			return getRuleContext(PrimaryExprContext.class,0);
		}
		public List<MemberSuffixContext> memberSuffix() {
			return getRuleContexts(MemberSuffixContext.class);
		}
		public MemberSuffixContext memberSuffix(int i) {
			return getRuleContext(MemberSuffixContext.class,i);
		}
		public ArgumentsContext arguments() {
			return getRuleContext(ArgumentsContext.class,0);
		}
		public ConstructorExprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_constructorExpr; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterConstructorExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitConstructorExpr(this);
		}
	}

	public final ConstructorExprContext constructorExpr() throws RecognitionException {
		ConstructorExprContext _localctx = new ConstructorExprContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_constructorExpr);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(336);
			match(NEW);
			setState(339);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NEW:
				{
				setState(337);
				constructorExpr();
				}
				break;
			case FUNCTION:
			case THIS:
			case NULL_LITERAL:
			case UNDEFINED:
			case TRUE:
			case FALSE:
			case HEX_NUMBER:
			case OCTAL_NUMBER:
			case BINARY_NUMBER:
			case FLOAT:
			case INTEGER:
			case STRING:
			case TEMPLATE_START:
			case IDENTIFIER:
			case LPAREN:
			case LBRACE:
			case LBRACK:
				{
				setState(338);
				primaryExpr();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(344);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,33,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(341);
					memberSuffix();
					}
					} 
				}
				setState(346);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,33,_ctx);
			}
			setState(348);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,34,_ctx) ) {
			case 1:
				{
				setState(347);
				arguments();
				}
				break;
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArgumentsContext extends ParserRuleContext {
		public TerminalNode LPAREN() { return getToken(JavaScriptParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(JavaScriptParser.RPAREN, 0); }
		public ArgListContext argList() {
			return getRuleContext(ArgListContext.class,0);
		}
		public ArgumentsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arguments; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterArguments(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitArguments(this);
		}
	}

	public final ArgumentsContext arguments() throws RecognitionException {
		ArgumentsContext _localctx = new ArgumentsContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_arguments);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(350);
			match(LPAREN);
			setState(352);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 1152640073721716752L) != 0) || ((((_la - 75)) & ~0x3f) == 0 && ((1L << (_la - 75)) & 705956871L) != 0)) {
				{
				setState(351);
				argList();
				}
			}

			setState(354);
			match(RPAREN);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArgListContext extends ParserRuleContext {
		public List<ArgumentContext> argument() {
			return getRuleContexts(ArgumentContext.class);
		}
		public ArgumentContext argument(int i) {
			return getRuleContext(ArgumentContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(JavaScriptParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(JavaScriptParser.COMMA, i);
		}
		public ArgListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_argList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterArgList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitArgList(this);
		}
	}

	public final ArgListContext argList() throws RecognitionException {
		ArgListContext _localctx = new ArgListContext(_ctx, getState());
		enterRule(_localctx, 44, RULE_argList);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(356);
			argument();
			setState(361);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,36,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(357);
					match(COMMA);
					setState(358);
					argument();
					}
					} 
				}
				setState(363);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,36,_ctx);
			}
			setState(365);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMA) {
				{
				setState(364);
				match(COMMA);
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArgumentContext extends ParserRuleContext {
		public ArgumentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_argument; }
	 
		public ArgumentContext() { }
		public void copyFrom(ArgumentContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ValueArgumentContext extends ArgumentContext {
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ValueArgumentContext(ArgumentContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterValueArgument(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitValueArgument(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class SpreadArgumentContext extends ArgumentContext {
		public TerminalNode ELLIPSIS() { return getToken(JavaScriptParser.ELLIPSIS, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public SpreadArgumentContext(ArgumentContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterSpreadArgument(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitSpreadArgument(this);
		}
	}

	public final ArgumentContext argument() throws RecognitionException {
		ArgumentContext _localctx = new ArgumentContext(_ctx, getState());
		enterRule(_localctx, 46, RULE_argument);
		try {
			setState(370);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ELLIPSIS:
				_localctx = new SpreadArgumentContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(367);
				match(ELLIPSIS);
				setState(368);
				expression(0);
				}
				break;
			case AWAIT:
			case DELETE:
			case FUNCTION:
			case NEW:
			case THIS:
			case TYPEOF:
			case VOID:
			case NULL_LITERAL:
			case UNDEFINED:
			case TRUE:
			case FALSE:
			case HEX_NUMBER:
			case OCTAL_NUMBER:
			case BINARY_NUMBER:
			case FLOAT:
			case INTEGER:
			case STRING:
			case TEMPLATE_START:
			case IDENTIFIER:
			case NOT:
			case INCREMENT:
			case DECREMENT:
			case PLUS:
			case MINUS:
			case BIT_NOT:
			case LPAREN:
			case LBRACE:
			case LBRACK:
				_localctx = new ValueArgumentContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(369);
				expression(0);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PrimaryExprContext extends ParserRuleContext {
		public PrimaryExprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_primaryExpr; }
	 
		public PrimaryExprContext() { }
		public void copyFrom(PrimaryExprContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class StringExprContext extends PrimaryExprContext {
		public TerminalNode STRING() { return getToken(JavaScriptParser.STRING, 0); }
		public StringExprContext(PrimaryExprContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterStringExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitStringExpr(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ArrayExprContext extends PrimaryExprContext {
		public ArrayLiteralContext arrayLiteral() {
			return getRuleContext(ArrayLiteralContext.class,0);
		}
		public ArrayExprContext(PrimaryExprContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterArrayExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitArrayExpr(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class IdExprContext extends PrimaryExprContext {
		public TerminalNode IDENTIFIER() { return getToken(JavaScriptParser.IDENTIFIER, 0); }
		public IdExprContext(PrimaryExprContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterIdExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitIdExpr(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ObjectExprContext extends PrimaryExprContext {
		public ObjectLiteralContext objectLiteral() {
			return getRuleContext(ObjectLiteralContext.class,0);
		}
		public ObjectExprContext(PrimaryExprContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterObjectExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitObjectExpr(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NumberExprContext extends PrimaryExprContext {
		public TerminalNode INTEGER() { return getToken(JavaScriptParser.INTEGER, 0); }
		public TerminalNode FLOAT() { return getToken(JavaScriptParser.FLOAT, 0); }
		public TerminalNode HEX_NUMBER() { return getToken(JavaScriptParser.HEX_NUMBER, 0); }
		public TerminalNode OCTAL_NUMBER() { return getToken(JavaScriptParser.OCTAL_NUMBER, 0); }
		public TerminalNode BINARY_NUMBER() { return getToken(JavaScriptParser.BINARY_NUMBER, 0); }
		public NumberExprContext(PrimaryExprContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterNumberExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitNumberExpr(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TemplateExprContext extends PrimaryExprContext {
		public TemplateLiteralContext templateLiteral() {
			return getRuleContext(TemplateLiteralContext.class,0);
		}
		public TemplateExprContext(PrimaryExprContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterTemplateExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitTemplateExpr(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LiteralExprContext extends PrimaryExprContext {
		public TerminalNode TRUE() { return getToken(JavaScriptParser.TRUE, 0); }
		public TerminalNode FALSE() { return getToken(JavaScriptParser.FALSE, 0); }
		public TerminalNode NULL_LITERAL() { return getToken(JavaScriptParser.NULL_LITERAL, 0); }
		public TerminalNode UNDEFINED() { return getToken(JavaScriptParser.UNDEFINED, 0); }
		public LiteralExprContext(PrimaryExprContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterLiteralExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitLiteralExpr(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ParenExprContext extends PrimaryExprContext {
		public TerminalNode LPAREN() { return getToken(JavaScriptParser.LPAREN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(JavaScriptParser.RPAREN, 0); }
		public ParenExprContext(PrimaryExprContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterParenExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitParenExpr(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ThisExprContext extends PrimaryExprContext {
		public TerminalNode THIS() { return getToken(JavaScriptParser.THIS, 0); }
		public ThisExprContext(PrimaryExprContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterThisExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitThisExpr(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class FuncExprWrapperContext extends PrimaryExprContext {
		public FunctionExprContext functionExpr() {
			return getRuleContext(FunctionExprContext.class,0);
		}
		public FuncExprWrapperContext(PrimaryExprContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterFuncExprWrapper(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitFuncExprWrapper(this);
		}
	}

	public final PrimaryExprContext primaryExpr() throws RecognitionException {
		PrimaryExprContext _localctx = new PrimaryExprContext(_ctx, getState());
		enterRule(_localctx, 48, RULE_primaryExpr);
		int _la;
		try {
			setState(385);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,39,_ctx) ) {
			case 1:
				_localctx = new ParenExprContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(372);
				match(LPAREN);
				setState(373);
				expression(0);
				setState(374);
				match(RPAREN);
				}
				break;
			case 2:
				_localctx = new FuncExprWrapperContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(376);
				functionExpr();
				}
				break;
			case 3:
				_localctx = new ArrayExprContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(377);
				arrayLiteral();
				}
				break;
			case 4:
				_localctx = new ObjectExprContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(378);
				objectLiteral();
				}
				break;
			case 5:
				_localctx = new TemplateExprContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(379);
				templateLiteral();
				}
				break;
			case 6:
				_localctx = new ThisExprContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(380);
				match(THIS);
				}
				break;
			case 7:
				_localctx = new IdExprContext(_localctx);
				enterOuterAlt(_localctx, 7);
				{
				setState(381);
				match(IDENTIFIER);
				}
				break;
			case 8:
				_localctx = new NumberExprContext(_localctx);
				enterOuterAlt(_localctx, 8);
				{
				setState(382);
				_la = _input.LA(1);
				if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 139611588448485376L) != 0)) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
				break;
			case 9:
				_localctx = new StringExprContext(_localctx);
				enterOuterAlt(_localctx, 9);
				{
				setState(383);
				match(STRING);
				}
				break;
			case 10:
				_localctx = new LiteralExprContext(_localctx);
				enterOuterAlt(_localctx, 10);
				{
				setState(384);
				_la = _input.LA(1);
				if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 4222124650659840L) != 0)) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArrayLiteralContext extends ParserRuleContext {
		public TerminalNode LBRACK() { return getToken(JavaScriptParser.LBRACK, 0); }
		public TerminalNode RBRACK() { return getToken(JavaScriptParser.RBRACK, 0); }
		public List<TerminalNode> COMMA() { return getTokens(JavaScriptParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(JavaScriptParser.COMMA, i);
		}
		public List<ArrayElementContext> arrayElement() {
			return getRuleContexts(ArrayElementContext.class);
		}
		public ArrayElementContext arrayElement(int i) {
			return getRuleContext(ArrayElementContext.class,i);
		}
		public ArrayLiteralContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arrayLiteral; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterArrayLiteral(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitArrayLiteral(this);
		}
	}

	public final ArrayLiteralContext arrayLiteral() throws RecognitionException {
		ArrayLiteralContext _localctx = new ArrayLiteralContext(_ctx, getState());
		enterRule(_localctx, 50, RULE_arrayLiteral);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(387);
			match(LBRACK);
			setState(394);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,41,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(389);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 1152640073721716752L) != 0) || ((((_la - 75)) & ~0x3f) == 0 && ((1L << (_la - 75)) & 705956871L) != 0)) {
						{
						setState(388);
						arrayElement();
						}
					}

					setState(391);
					match(COMMA);
					}
					} 
				}
				setState(396);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,41,_ctx);
			}
			setState(398);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 1152640073721716752L) != 0) || ((((_la - 75)) & ~0x3f) == 0 && ((1L << (_la - 75)) & 705956871L) != 0)) {
				{
				setState(397);
				arrayElement();
				}
			}

			setState(400);
			match(RBRACK);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArrayElementContext extends ParserRuleContext {
		public ArrayElementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arrayElement; }
	 
		public ArrayElementContext() { }
		public void copyFrom(ArrayElementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ValueElementContext extends ArrayElementContext {
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ValueElementContext(ArrayElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterValueElement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitValueElement(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class SpreadElementContext extends ArrayElementContext {
		public TerminalNode ELLIPSIS() { return getToken(JavaScriptParser.ELLIPSIS, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public SpreadElementContext(ArrayElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterSpreadElement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitSpreadElement(this);
		}
	}

	public final ArrayElementContext arrayElement() throws RecognitionException {
		ArrayElementContext _localctx = new ArrayElementContext(_ctx, getState());
		enterRule(_localctx, 52, RULE_arrayElement);
		try {
			setState(405);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ELLIPSIS:
				_localctx = new SpreadElementContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(402);
				match(ELLIPSIS);
				setState(403);
				expression(0);
				}
				break;
			case AWAIT:
			case DELETE:
			case FUNCTION:
			case NEW:
			case THIS:
			case TYPEOF:
			case VOID:
			case NULL_LITERAL:
			case UNDEFINED:
			case TRUE:
			case FALSE:
			case HEX_NUMBER:
			case OCTAL_NUMBER:
			case BINARY_NUMBER:
			case FLOAT:
			case INTEGER:
			case STRING:
			case TEMPLATE_START:
			case IDENTIFIER:
			case NOT:
			case INCREMENT:
			case DECREMENT:
			case PLUS:
			case MINUS:
			case BIT_NOT:
			case LPAREN:
			case LBRACE:
			case LBRACK:
				_localctx = new ValueElementContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(404);
				expression(0);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ObjectLiteralContext extends ParserRuleContext {
		public TerminalNode LBRACE() { return getToken(JavaScriptParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(JavaScriptParser.RBRACE, 0); }
		public List<ObjectPropertyContext> objectProperty() {
			return getRuleContexts(ObjectPropertyContext.class);
		}
		public ObjectPropertyContext objectProperty(int i) {
			return getRuleContext(ObjectPropertyContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(JavaScriptParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(JavaScriptParser.COMMA, i);
		}
		public ObjectLiteralContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_objectLiteral; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterObjectLiteral(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitObjectLiteral(this);
		}
	}

	public final ObjectLiteralContext objectLiteral() throws RecognitionException {
		ObjectLiteralContext _localctx = new ObjectLiteralContext(_ctx, getState());
		enterRule(_localctx, 54, RULE_objectLiteral);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(407);
			match(LBRACE);
			setState(419);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 864691128455135216L) != 0) || _la==ELLIPSIS || _la==LBRACK) {
				{
				setState(408);
				objectProperty();
				setState(413);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,44,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(409);
						match(COMMA);
						setState(410);
						objectProperty();
						}
						} 
					}
					setState(415);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,44,_ctx);
				}
				setState(417);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==COMMA) {
					{
					setState(416);
					match(COMMA);
					}
				}

				}
			}

			setState(421);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ObjectPropertyContext extends ParserRuleContext {
		public ObjectPropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_objectProperty; }
	 
		public ObjectPropertyContext() { }
		public void copyFrom(ObjectPropertyContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class SpreadPropertyContext extends ObjectPropertyContext {
		public TerminalNode ELLIPSIS() { return getToken(JavaScriptParser.ELLIPSIS, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public SpreadPropertyContext(ObjectPropertyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterSpreadProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitSpreadProperty(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ShorthandPropertyContext extends ObjectPropertyContext {
		public TerminalNode IDENTIFIER() { return getToken(JavaScriptParser.IDENTIFIER, 0); }
		public ShorthandPropertyContext(ObjectPropertyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterShorthandProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitShorthandProperty(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class MethodPropertyContext extends ObjectPropertyContext {
		public PropertyNameContext propertyName() {
			return getRuleContext(PropertyNameContext.class,0);
		}
		public TerminalNode LPAREN() { return getToken(JavaScriptParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(JavaScriptParser.RPAREN, 0); }
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public ParamListContext paramList() {
			return getRuleContext(ParamListContext.class,0);
		}
		public MethodPropertyContext(ObjectPropertyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterMethodProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitMethodProperty(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class KeyValuePropertyContext extends ObjectPropertyContext {
		public PropertyNameContext propertyName() {
			return getRuleContext(PropertyNameContext.class,0);
		}
		public TerminalNode COLON() { return getToken(JavaScriptParser.COLON, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public KeyValuePropertyContext(ObjectPropertyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterKeyValueProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitKeyValueProperty(this);
		}
	}

	public final ObjectPropertyContext objectProperty() throws RecognitionException {
		ObjectPropertyContext _localctx = new ObjectPropertyContext(_ctx, getState());
		enterRule(_localctx, 56, RULE_objectProperty);
		int _la;
		try {
			setState(438);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,48,_ctx) ) {
			case 1:
				_localctx = new SpreadPropertyContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(423);
				match(ELLIPSIS);
				setState(424);
				expression(0);
				}
				break;
			case 2:
				_localctx = new MethodPropertyContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(425);
				propertyName();
				setState(426);
				match(LPAREN);
				setState(428);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==IDENTIFIER) {
					{
					setState(427);
					paramList();
					}
				}

				setState(430);
				match(RPAREN);
				setState(431);
				block();
				}
				break;
			case 3:
				_localctx = new KeyValuePropertyContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(433);
				propertyName();
				setState(434);
				match(COLON);
				setState(435);
				expression(0);
				}
				break;
			case 4:
				_localctx = new ShorthandPropertyContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(437);
				match(IDENTIFIER);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PropertyNameContext extends ParserRuleContext {
		public PropertyNameContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_propertyName; }
	 
		public PropertyNameContext() { }
		public void copyFrom(PropertyNameContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ComputedKeyContext extends PropertyNameContext {
		public TerminalNode LBRACK() { return getToken(JavaScriptParser.LBRACK, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode RBRACK() { return getToken(JavaScriptParser.RBRACK, 0); }
		public ComputedKeyContext(PropertyNameContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterComputedKey(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitComputedKey(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NamedKeyContext extends PropertyNameContext {
		public IdentifierNameContext identifierName() {
			return getRuleContext(IdentifierNameContext.class,0);
		}
		public NamedKeyContext(PropertyNameContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterNamedKey(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitNamedKey(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class StringKeyContext extends PropertyNameContext {
		public TerminalNode STRING() { return getToken(JavaScriptParser.STRING, 0); }
		public StringKeyContext(PropertyNameContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterStringKey(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitStringKey(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NumericKeyContext extends PropertyNameContext {
		public TerminalNode INTEGER() { return getToken(JavaScriptParser.INTEGER, 0); }
		public TerminalNode FLOAT() { return getToken(JavaScriptParser.FLOAT, 0); }
		public TerminalNode HEX_NUMBER() { return getToken(JavaScriptParser.HEX_NUMBER, 0); }
		public TerminalNode OCTAL_NUMBER() { return getToken(JavaScriptParser.OCTAL_NUMBER, 0); }
		public TerminalNode BINARY_NUMBER() { return getToken(JavaScriptParser.BINARY_NUMBER, 0); }
		public NumericKeyContext(PropertyNameContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterNumericKey(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitNumericKey(this);
		}
	}

	public final PropertyNameContext propertyName() throws RecognitionException {
		PropertyNameContext _localctx = new PropertyNameContext(_ctx, getState());
		enterRule(_localctx, 58, RULE_propertyName);
		int _la;
		try {
			setState(447);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case LBRACK:
				_localctx = new ComputedKeyContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(440);
				match(LBRACK);
				setState(441);
				expression(0);
				setState(442);
				match(RBRACK);
				}
				break;
			case AWAIT:
			case BREAK:
			case CASE:
			case CATCH:
			case CLASS:
			case CONST:
			case CONTINUE:
			case DEBUGGER:
			case DEFAULT:
			case DELETE:
			case DO:
			case ELSE:
			case EXPORT:
			case EXTENDS:
			case FINALLY:
			case FOR:
			case FUNCTION:
			case IF:
			case IMPORT:
			case IN:
			case OF:
			case INSTANCEOF:
			case NEW:
			case RETURN:
			case SUPER:
			case SWITCH:
			case THIS:
			case THROW:
			case TRY:
			case TYPEOF:
			case VAR:
			case VOID:
			case WHILE:
			case WITH:
			case YIELD:
			case LET:
			case STATIC:
			case IMPLEMENTS:
			case INTERFACE:
			case PACKAGE:
			case PRIVATE:
			case PROTECTED:
			case PUBLIC:
			case ASYNC:
			case NULL_LITERAL:
			case UNDEFINED:
			case TRUE:
			case FALSE:
			case IDENTIFIER:
				_localctx = new NamedKeyContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(444);
				identifierName();
				}
				break;
			case STRING:
				_localctx = new StringKeyContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(445);
				match(STRING);
				}
				break;
			case HEX_NUMBER:
			case OCTAL_NUMBER:
			case BINARY_NUMBER:
			case FLOAT:
			case INTEGER:
				_localctx = new NumericKeyContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(446);
				_la = _input.LA(1);
				if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 139611588448485376L) != 0)) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IdentifierNameContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(JavaScriptParser.IDENTIFIER, 0); }
		public TerminalNode AWAIT() { return getToken(JavaScriptParser.AWAIT, 0); }
		public TerminalNode BREAK() { return getToken(JavaScriptParser.BREAK, 0); }
		public TerminalNode CASE() { return getToken(JavaScriptParser.CASE, 0); }
		public TerminalNode CATCH() { return getToken(JavaScriptParser.CATCH, 0); }
		public TerminalNode CLASS() { return getToken(JavaScriptParser.CLASS, 0); }
		public TerminalNode CONST() { return getToken(JavaScriptParser.CONST, 0); }
		public TerminalNode CONTINUE() { return getToken(JavaScriptParser.CONTINUE, 0); }
		public TerminalNode DEBUGGER() { return getToken(JavaScriptParser.DEBUGGER, 0); }
		public TerminalNode DEFAULT() { return getToken(JavaScriptParser.DEFAULT, 0); }
		public TerminalNode DELETE() { return getToken(JavaScriptParser.DELETE, 0); }
		public TerminalNode DO() { return getToken(JavaScriptParser.DO, 0); }
		public TerminalNode ELSE() { return getToken(JavaScriptParser.ELSE, 0); }
		public TerminalNode EXPORT() { return getToken(JavaScriptParser.EXPORT, 0); }
		public TerminalNode EXTENDS() { return getToken(JavaScriptParser.EXTENDS, 0); }
		public TerminalNode FINALLY() { return getToken(JavaScriptParser.FINALLY, 0); }
		public TerminalNode FOR() { return getToken(JavaScriptParser.FOR, 0); }
		public TerminalNode FUNCTION() { return getToken(JavaScriptParser.FUNCTION, 0); }
		public TerminalNode IF() { return getToken(JavaScriptParser.IF, 0); }
		public TerminalNode IMPORT() { return getToken(JavaScriptParser.IMPORT, 0); }
		public TerminalNode IN() { return getToken(JavaScriptParser.IN, 0); }
		public TerminalNode OF() { return getToken(JavaScriptParser.OF, 0); }
		public TerminalNode INSTANCEOF() { return getToken(JavaScriptParser.INSTANCEOF, 0); }
		public TerminalNode NEW() { return getToken(JavaScriptParser.NEW, 0); }
		public TerminalNode RETURN() { return getToken(JavaScriptParser.RETURN, 0); }
		public TerminalNode SUPER() { return getToken(JavaScriptParser.SUPER, 0); }
		public TerminalNode SWITCH() { return getToken(JavaScriptParser.SWITCH, 0); }
		public TerminalNode THIS() { return getToken(JavaScriptParser.THIS, 0); }
		public TerminalNode THROW() { return getToken(JavaScriptParser.THROW, 0); }
		public TerminalNode TRY() { return getToken(JavaScriptParser.TRY, 0); }
		public TerminalNode TYPEOF() { return getToken(JavaScriptParser.TYPEOF, 0); }
		public TerminalNode VAR() { return getToken(JavaScriptParser.VAR, 0); }
		public TerminalNode VOID() { return getToken(JavaScriptParser.VOID, 0); }
		public TerminalNode WHILE() { return getToken(JavaScriptParser.WHILE, 0); }
		public TerminalNode WITH() { return getToken(JavaScriptParser.WITH, 0); }
		public TerminalNode YIELD() { return getToken(JavaScriptParser.YIELD, 0); }
		public TerminalNode LET() { return getToken(JavaScriptParser.LET, 0); }
		public TerminalNode STATIC() { return getToken(JavaScriptParser.STATIC, 0); }
		public TerminalNode IMPLEMENTS() { return getToken(JavaScriptParser.IMPLEMENTS, 0); }
		public TerminalNode INTERFACE() { return getToken(JavaScriptParser.INTERFACE, 0); }
		public TerminalNode PACKAGE() { return getToken(JavaScriptParser.PACKAGE, 0); }
		public TerminalNode PRIVATE() { return getToken(JavaScriptParser.PRIVATE, 0); }
		public TerminalNode PROTECTED() { return getToken(JavaScriptParser.PROTECTED, 0); }
		public TerminalNode PUBLIC() { return getToken(JavaScriptParser.PUBLIC, 0); }
		public TerminalNode ASYNC() { return getToken(JavaScriptParser.ASYNC, 0); }
		public TerminalNode NULL_LITERAL() { return getToken(JavaScriptParser.NULL_LITERAL, 0); }
		public TerminalNode UNDEFINED() { return getToken(JavaScriptParser.UNDEFINED, 0); }
		public TerminalNode TRUE() { return getToken(JavaScriptParser.TRUE, 0); }
		public TerminalNode FALSE() { return getToken(JavaScriptParser.FALSE, 0); }
		public IdentifierNameContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_identifierName; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterIdentifierName(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitIdentifierName(this);
		}
	}

	public final IdentifierNameContext identifierName() throws RecognitionException {
		IdentifierNameContext _localctx = new IdentifierNameContext(_ctx, getState());
		enterRule(_localctx, 60, RULE_identifierName);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(449);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 580964351930793968L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TemplateLiteralContext extends ParserRuleContext {
		public TerminalNode TEMPLATE_START() { return getToken(JavaScriptParser.TEMPLATE_START, 0); }
		public TerminalNode TEMPLATE_END() { return getToken(JavaScriptParser.TEMPLATE_END, 0); }
		public List<TerminalNode> TEMPLATE_CHARS() { return getTokens(JavaScriptParser.TEMPLATE_CHARS); }
		public TerminalNode TEMPLATE_CHARS(int i) {
			return getToken(JavaScriptParser.TEMPLATE_CHARS, i);
		}
		public List<TerminalNode> TEMPLATE_INTERP() { return getTokens(JavaScriptParser.TEMPLATE_INTERP); }
		public TerminalNode TEMPLATE_INTERP(int i) {
			return getToken(JavaScriptParser.TEMPLATE_INTERP, i);
		}
		public TemplateLiteralContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_templateLiteral; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterTemplateLiteral(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitTemplateLiteral(this);
		}
	}

	public final TemplateLiteralContext templateLiteral() throws RecognitionException {
		TemplateLiteralContext _localctx = new TemplateLiteralContext(_ctx, getState());
		enterRule(_localctx, 62, RULE_templateLiteral);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(451);
			match(TEMPLATE_START);
			setState(455);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==TEMPLATE_INTERP || _la==TEMPLATE_CHARS) {
				{
				{
				setState(452);
				_la = _input.LA(1);
				if ( !(_la==TEMPLATE_INTERP || _la==TEMPLATE_CHARS) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
				}
				setState(457);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(458);
			match(TEMPLATE_END);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FunctionDeclContext extends ParserRuleContext {
		public TerminalNode FUNCTION() { return getToken(JavaScriptParser.FUNCTION, 0); }
		public TerminalNode IDENTIFIER() { return getToken(JavaScriptParser.IDENTIFIER, 0); }
		public TerminalNode LPAREN() { return getToken(JavaScriptParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(JavaScriptParser.RPAREN, 0); }
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public ParamListContext paramList() {
			return getRuleContext(ParamListContext.class,0);
		}
		public FunctionDeclContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_functionDecl; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterFunctionDecl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitFunctionDecl(this);
		}
	}

	public final FunctionDeclContext functionDecl() throws RecognitionException {
		FunctionDeclContext _localctx = new FunctionDeclContext(_ctx, getState());
		enterRule(_localctx, 64, RULE_functionDecl);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(460);
			match(FUNCTION);
			setState(461);
			match(IDENTIFIER);
			setState(462);
			match(LPAREN);
			setState(464);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==IDENTIFIER) {
				{
				setState(463);
				paramList();
				}
			}

			setState(466);
			match(RPAREN);
			setState(467);
			block();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FunctionExprContext extends ParserRuleContext {
		public FunctionExprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_functionExpr; }
	 
		public FunctionExprContext() { }
		public void copyFrom(FunctionExprContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ArrowFuncSimpleContext extends FunctionExprContext {
		public TerminalNode IDENTIFIER() { return getToken(JavaScriptParser.IDENTIFIER, 0); }
		public TerminalNode ARROW() { return getToken(JavaScriptParser.ARROW, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ArrowFuncSimpleContext(FunctionExprContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterArrowFuncSimple(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitArrowFuncSimple(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NormalFuncExprContext extends FunctionExprContext {
		public TerminalNode FUNCTION() { return getToken(JavaScriptParser.FUNCTION, 0); }
		public TerminalNode LPAREN() { return getToken(JavaScriptParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(JavaScriptParser.RPAREN, 0); }
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public TerminalNode IDENTIFIER() { return getToken(JavaScriptParser.IDENTIFIER, 0); }
		public ParamListContext paramList() {
			return getRuleContext(ParamListContext.class,0);
		}
		public NormalFuncExprContext(FunctionExprContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterNormalFuncExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitNormalFuncExpr(this);
		}
	}

	public final FunctionExprContext functionExpr() throws RecognitionException {
		FunctionExprContext _localctx = new FunctionExprContext(_ctx, getState());
		enterRule(_localctx, 66, RULE_functionExpr);
		int _la;
		try {
			setState(482);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case FUNCTION:
				_localctx = new NormalFuncExprContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(469);
				match(FUNCTION);
				setState(471);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==IDENTIFIER) {
					{
					setState(470);
					match(IDENTIFIER);
					}
				}

				setState(473);
				match(LPAREN);
				setState(475);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==IDENTIFIER) {
					{
					setState(474);
					paramList();
					}
				}

				setState(477);
				match(RPAREN);
				setState(478);
				block();
				}
				break;
			case IDENTIFIER:
				_localctx = new ArrowFuncSimpleContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(479);
				match(IDENTIFIER);
				setState(480);
				match(ARROW);
				setState(481);
				expression(0);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ParamListContext extends ParserRuleContext {
		public List<TerminalNode> IDENTIFIER() { return getTokens(JavaScriptParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(JavaScriptParser.IDENTIFIER, i);
		}
		public List<TerminalNode> COMMA() { return getTokens(JavaScriptParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(JavaScriptParser.COMMA, i);
		}
		public ParamListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_paramList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterParamList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitParamList(this);
		}
	}

	public final ParamListContext paramList() throws RecognitionException {
		ParamListContext _localctx = new ParamListContext(_ctx, getState());
		enterRule(_localctx, 68, RULE_paramList);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(484);
			match(IDENTIFIER);
			setState(489);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(485);
				match(COMMA);
				setState(486);
				match(IDENTIFIER);
				}
				}
				setState(491);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public boolean sempred(RuleContext _localctx, int ruleIndex, int predIndex) {
		switch (ruleIndex) {
		case 6:
			return expression_sempred((ExpressionContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean expression_sempred(ExpressionContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return precpred(_ctx, 14);
		case 1:
			return precpred(_ctx, 13);
		case 2:
			return precpred(_ctx, 12);
		case 3:
			return precpred(_ctx, 11);
		case 4:
			return precpred(_ctx, 10);
		case 5:
			return precpred(_ctx, 9);
		case 6:
			return precpred(_ctx, 8);
		case 7:
			return precpred(_ctx, 7);
		case 8:
			return precpred(_ctx, 6);
		case 9:
			return precpred(_ctx, 5);
		case 10:
			return precpred(_ctx, 4);
		case 11:
			return precpred(_ctx, 3);
		case 12:
			return precpred(_ctx, 2);
		case 13:
			return precpred(_ctx, 1);
		case 14:
			return precpred(_ctx, 16);
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001o\u01ed\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007\u0012"+
		"\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0002\u0015\u0007\u0015"+
		"\u0002\u0016\u0007\u0016\u0002\u0017\u0007\u0017\u0002\u0018\u0007\u0018"+
		"\u0002\u0019\u0007\u0019\u0002\u001a\u0007\u001a\u0002\u001b\u0007\u001b"+
		"\u0002\u001c\u0007\u001c\u0002\u001d\u0007\u001d\u0002\u001e\u0007\u001e"+
		"\u0002\u001f\u0007\u001f\u0002 \u0007 \u0002!\u0007!\u0002\"\u0007\"\u0001"+
		"\u0000\u0005\u0000H\b\u0000\n\u0000\f\u0000K\t\u0000\u0001\u0000\u0001"+
		"\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0003\u0001Y\b"+
		"\u0001\u0001\u0002\u0001\u0002\u0005\u0002]\b\u0002\n\u0002\f\u0002`\t"+
		"\u0002\u0001\u0002\u0001\u0002\u0001\u0003\u0001\u0003\u0001\u0003\u0001"+
		"\u0003\u0003\u0003h\b\u0003\u0001\u0003\u0001\u0003\u0001\u0004\u0001"+
		"\u0004\u0003\u0004n\b\u0004\u0001\u0004\u0001\u0004\u0001\u0005\u0001"+
		"\u0005\u0001\u0005\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0003"+
		"\u0006y\b\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0005\u0006\u00aa\b\u0006\n\u0006\f\u0006\u00ad\t\u0006\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0003\u0007\u00b6\b\u0007\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001"+
		"\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0003\b\u00c5"+
		"\b\b\u0001\b\u0001\b\u0001\b\u0003\b\u00ca\b\b\u0001\b\u0001\b\u0003\b"+
		"\u00ce\b\b\u0001\b\u0001\b\u0003\b\u00d2\b\b\u0001\b\u0001\b\u0001\b\u0001"+
		"\b\u0001\b\u0003\b\u00d9\b\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001"+
		"\b\u0001\b\u0001\b\u0001\b\u0003\b\u00e4\b\b\u0001\b\u0001\b\u0001\b\u0001"+
		"\b\u0001\b\u0001\b\u0003\b\u00ec\b\b\u0001\t\u0001\t\u0001\t\u0001\t\u0003"+
		"\t\u00f2\b\t\u0001\t\u0001\t\u0001\t\u0001\t\u0003\t\u00f8\b\t\u0005\t"+
		"\u00fa\b\t\n\t\f\t\u00fd\t\t\u0001\t\u0003\t\u0100\b\t\u0001\n\u0001\n"+
		"\u0001\n\u0003\n\u0105\b\n\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b"+
		"\u0001\u000b\u0001\u000b\u0005\u000b\u010d\b\u000b\n\u000b\f\u000b\u0110"+
		"\t\u000b\u0001\u000b\u0003\u000b\u0113\b\u000b\u0001\u000b\u0001\u000b"+
		"\u0001\f\u0001\f\u0001\f\u0001\f\u0005\f\u011b\b\f\n\f\f\f\u011e\t\f\u0001"+
		"\r\u0001\r\u0001\r\u0005\r\u0123\b\r\n\r\f\r\u0126\t\r\u0001\u000e\u0001"+
		"\u000e\u0001\u000e\u0003\u000e\u012b\b\u000e\u0001\u000e\u0003\u000e\u012e"+
		"\b\u000e\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0003\u000f\u0134"+
		"\b\u000f\u0001\u000f\u0001\u000f\u0001\u0010\u0001\u0010\u0001\u0010\u0001"+
		"\u0011\u0001\u0011\u0003\u0011\u013d\b\u0011\u0001\u0011\u0005\u0011\u0140"+
		"\b\u0011\n\u0011\f\u0011\u0143\t\u0011\u0001\u0012\u0001\u0012\u0003\u0012"+
		"\u0147\b\u0012\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013"+
		"\u0001\u0013\u0003\u0013\u014f\b\u0013\u0001\u0014\u0001\u0014\u0001\u0014"+
		"\u0003\u0014\u0154\b\u0014\u0001\u0014\u0005\u0014\u0157\b\u0014\n\u0014"+
		"\f\u0014\u015a\t\u0014\u0001\u0014\u0003\u0014\u015d\b\u0014\u0001\u0015"+
		"\u0001\u0015\u0003\u0015\u0161\b\u0015\u0001\u0015\u0001\u0015\u0001\u0016"+
		"\u0001\u0016\u0001\u0016\u0005\u0016\u0168\b\u0016\n\u0016\f\u0016\u016b"+
		"\t\u0016\u0001\u0016\u0003\u0016\u016e\b\u0016\u0001\u0017\u0001\u0017"+
		"\u0001\u0017\u0003\u0017\u0173\b\u0017\u0001\u0018\u0001\u0018\u0001\u0018"+
		"\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018"+
		"\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0003\u0018\u0182\b\u0018"+
		"\u0001\u0019\u0001\u0019\u0003\u0019\u0186\b\u0019\u0001\u0019\u0005\u0019"+
		"\u0189\b\u0019\n\u0019\f\u0019\u018c\t\u0019\u0001\u0019\u0003\u0019\u018f"+
		"\b\u0019\u0001\u0019\u0001\u0019\u0001\u001a\u0001\u001a\u0001\u001a\u0003"+
		"\u001a\u0196\b\u001a\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0005"+
		"\u001b\u019c\b\u001b\n\u001b\f\u001b\u019f\t\u001b\u0001\u001b\u0003\u001b"+
		"\u01a2\b\u001b\u0003\u001b\u01a4\b\u001b\u0001\u001b\u0001\u001b\u0001"+
		"\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0003\u001c\u01ad"+
		"\b\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001"+
		"\u001c\u0001\u001c\u0001\u001c\u0003\u001c\u01b7\b\u001c\u0001\u001d\u0001"+
		"\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0003"+
		"\u001d\u01c0\b\u001d\u0001\u001e\u0001\u001e\u0001\u001f\u0001\u001f\u0005"+
		"\u001f\u01c6\b\u001f\n\u001f\f\u001f\u01c9\t\u001f\u0001\u001f\u0001\u001f"+
		"\u0001 \u0001 \u0001 \u0001 \u0003 \u01d1\b \u0001 \u0001 \u0001 \u0001"+
		"!\u0001!\u0003!\u01d8\b!\u0001!\u0001!\u0003!\u01dc\b!\u0001!\u0001!\u0001"+
		"!\u0001!\u0001!\u0003!\u01e3\b!\u0001\"\u0001\"\u0001\"\u0005\"\u01e8"+
		"\b\"\n\"\f\"\u01eb\t\"\u0001\"\u0000\u0001\f#\u0000\u0002\u0004\u0006"+
		"\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018\u001a\u001c\u001e \"$&(*,."+
		"02468:<>@BD\u0000\r\u0003\u0000\t\t\"\"\'\'\u0007\u0000\u0004\u0004\r"+
		"\r!!##KMUV]]\u0001\u0000WY\u0001\u0000UV\u0001\u0000CE\u0004\u0000\u0017"+
		"\u0017\u0019\u0019ABFG\u0001\u0000=@\u0001\u0000OT\u0001\u0000LM\u0001"+
		"\u000048\u0001\u000003\u0002\u0000\u00043;;\u0001\u0000no\u0226\u0000"+
		"I\u0001\u0000\u0000\u0000\u0002X\u0001\u0000\u0000\u0000\u0004Z\u0001"+
		"\u0000\u0000\u0000\u0006c\u0001\u0000\u0000\u0000\bk\u0001\u0000\u0000"+
		"\u0000\nq\u0001\u0000\u0000\u0000\fx\u0001\u0000\u0000\u0000\u000e\u00ae"+
		"\u0001\u0000\u0000\u0000\u0010\u00eb\u0001\u0000\u0000\u0000\u0012\u00ff"+
		"\u0001\u0000\u0000\u0000\u0014\u0104\u0001\u0000\u0000\u0000\u0016\u0106"+
		"\u0001\u0000\u0000\u0000\u0018\u0116\u0001\u0000\u0000\u0000\u001a\u011f"+
		"\u0001\u0000\u0000\u0000\u001c\u0127\u0001\u0000\u0000\u0000\u001e\u012f"+
		"\u0001\u0000\u0000\u0000 \u0137\u0001\u0000\u0000\u0000\"\u013c\u0001"+
		"\u0000\u0000\u0000$\u0146\u0001\u0000\u0000\u0000&\u014e\u0001\u0000\u0000"+
		"\u0000(\u0150\u0001\u0000\u0000\u0000*\u015e\u0001\u0000\u0000\u0000,"+
		"\u0164\u0001\u0000\u0000\u0000.\u0172\u0001\u0000\u0000\u00000\u0181\u0001"+
		"\u0000\u0000\u00002\u0183\u0001\u0000\u0000\u00004\u0195\u0001\u0000\u0000"+
		"\u00006\u0197\u0001\u0000\u0000\u00008\u01b6\u0001\u0000\u0000\u0000:"+
		"\u01bf\u0001\u0000\u0000\u0000<\u01c1\u0001\u0000\u0000\u0000>\u01c3\u0001"+
		"\u0000\u0000\u0000@\u01cc\u0001\u0000\u0000\u0000B\u01e2\u0001\u0000\u0000"+
		"\u0000D\u01e4\u0001\u0000\u0000\u0000FH\u0003\u0002\u0001\u0000GF\u0001"+
		"\u0000\u0000\u0000HK\u0001\u0000\u0000\u0000IG\u0001\u0000\u0000\u0000"+
		"IJ\u0001\u0000\u0000\u0000JL\u0001\u0000\u0000\u0000KI\u0001\u0000\u0000"+
		"\u0000LM\u0005\u0000\u0000\u0001M\u0001\u0001\u0000\u0000\u0000NY\u0003"+
		"\u0004\u0002\u0000OY\u0003\u0006\u0003\u0000PY\u0003\b\u0004\u0000QY\u0003"+
		"\u000e\u0007\u0000RY\u0003\u0010\b\u0000SY\u0003\u0016\u000b\u0000TY\u0003"+
		"\u001c\u000e\u0000UY\u0003@ \u0000VY\u0003\n\u0005\u0000WY\u0005`\u0000"+
		"\u0000XN\u0001\u0000\u0000\u0000XO\u0001\u0000\u0000\u0000XP\u0001\u0000"+
		"\u0000\u0000XQ\u0001\u0000\u0000\u0000XR\u0001\u0000\u0000\u0000XS\u0001"+
		"\u0000\u0000\u0000XT\u0001\u0000\u0000\u0000XU\u0001\u0000\u0000\u0000"+
		"XV\u0001\u0000\u0000\u0000XW\u0001\u0000\u0000\u0000Y\u0003\u0001\u0000"+
		"\u0000\u0000Z^\u0005f\u0000\u0000[]\u0003\u0002\u0001\u0000\\[\u0001\u0000"+
		"\u0000\u0000]`\u0001\u0000\u0000\u0000^\\\u0001\u0000\u0000\u0000^_\u0001"+
		"\u0000\u0000\u0000_a\u0001\u0000\u0000\u0000`^\u0001\u0000\u0000\u0000"+
		"ab\u0005g\u0000\u0000b\u0005\u0001\u0000\u0000\u0000cd\u0007\u0000\u0000"+
		"\u0000dg\u0005;\u0000\u0000ef\u0005T\u0000\u0000fh\u0003\f\u0006\u0000"+
		"ge\u0001\u0000\u0000\u0000gh\u0001\u0000\u0000\u0000hi\u0001\u0000\u0000"+
		"\u0000ij\u0005`\u0000\u0000j\u0007\u0001\u0000\u0000\u0000km\u0005\u001b"+
		"\u0000\u0000ln\u0003\f\u0006\u0000ml\u0001\u0000\u0000\u0000mn\u0001\u0000"+
		"\u0000\u0000no\u0001\u0000\u0000\u0000op\u0005`\u0000\u0000p\t\u0001\u0000"+
		"\u0000\u0000qr\u0003\f\u0006\u0000rs\u0005`\u0000\u0000s\u000b\u0001\u0000"+
		"\u0000\u0000tu\u0006\u0006\uffff\uffff\u0000uy\u0003\"\u0011\u0000vw\u0007"+
		"\u0001\u0000\u0000wy\u0003\f\u0006\u000fxt\u0001\u0000\u0000\u0000xv\u0001"+
		"\u0000\u0000\u0000y\u00ab\u0001\u0000\u0000\u0000z{\n\u000e\u0000\u0000"+
		"{|\u0005N\u0000\u0000|\u00aa\u0003\f\u0006\u000e}~\n\r\u0000\u0000~\u007f"+
		"\u0007\u0002\u0000\u0000\u007f\u00aa\u0003\f\u0006\u000e\u0080\u0081\n"+
		"\f\u0000\u0000\u0081\u0082\u0007\u0003\u0000\u0000\u0082\u00aa\u0003\f"+
		"\u0006\r\u0083\u0084\n\u000b\u0000\u0000\u0084\u0085\u0007\u0004\u0000"+
		"\u0000\u0085\u00aa\u0003\f\u0006\f\u0086\u0087\n\n\u0000\u0000\u0087\u0088"+
		"\u0007\u0005\u0000\u0000\u0088\u00aa\u0003\f\u0006\u000b\u0089\u008a\n"+
		"\t\u0000\u0000\u008a\u008b\u0007\u0006\u0000\u0000\u008b\u00aa\u0003\f"+
		"\u0006\n\u008c\u008d\n\b\u0000\u0000\u008d\u008e\u0005Z\u0000\u0000\u008e"+
		"\u00aa\u0003\f\u0006\t\u008f\u0090\n\u0007\u0000\u0000\u0090\u0091\u0005"+
		"\\\u0000\u0000\u0091\u00aa\u0003\f\u0006\b\u0092\u0093\n\u0006\u0000\u0000"+
		"\u0093\u0094\u0005[\u0000\u0000\u0094\u00aa\u0003\f\u0006\u0007\u0095"+
		"\u0096\n\u0005\u0000\u0000\u0096\u0097\u0005I\u0000\u0000\u0097\u00aa"+
		"\u0003\f\u0006\u0006\u0098\u0099\n\u0004\u0000\u0000\u0099\u009a\u0005"+
		"J\u0000\u0000\u009a\u00aa\u0003\f\u0006\u0005\u009b\u009c\n\u0003\u0000"+
		"\u0000\u009c\u009d\u0005H\u0000\u0000\u009d\u00aa\u0003\f\u0006\u0004"+
		"\u009e\u009f\n\u0002\u0000\u0000\u009f\u00a0\u0005^\u0000\u0000\u00a0"+
		"\u00a1\u0003\f\u0006\u0000\u00a1\u00a2\u0005c\u0000\u0000\u00a2\u00a3"+
		"\u0003\f\u0006\u0002\u00a3\u00aa\u0001\u0000\u0000\u0000\u00a4\u00a5\n"+
		"\u0001\u0000\u0000\u00a5\u00a6\u0007\u0007\u0000\u0000\u00a6\u00aa\u0003"+
		"\f\u0006\u0001\u00a7\u00a8\n\u0010\u0000\u0000\u00a8\u00aa\u0007\b\u0000"+
		"\u0000\u00a9z\u0001\u0000\u0000\u0000\u00a9}\u0001\u0000\u0000\u0000\u00a9"+
		"\u0080\u0001\u0000\u0000\u0000\u00a9\u0083\u0001\u0000\u0000\u0000\u00a9"+
		"\u0086\u0001\u0000\u0000\u0000\u00a9\u0089\u0001\u0000\u0000\u0000\u00a9"+
		"\u008c\u0001\u0000\u0000\u0000\u00a9\u008f\u0001\u0000\u0000\u0000\u00a9"+
		"\u0092\u0001\u0000\u0000\u0000\u00a9\u0095\u0001\u0000\u0000\u0000\u00a9"+
		"\u0098\u0001\u0000\u0000\u0000\u00a9\u009b\u0001\u0000\u0000\u0000\u00a9"+
		"\u009e\u0001\u0000\u0000\u0000\u00a9\u00a4\u0001\u0000\u0000\u0000\u00a9"+
		"\u00a7\u0001\u0000\u0000\u0000\u00aa\u00ad\u0001\u0000\u0000\u0000\u00ab"+
		"\u00a9\u0001\u0000\u0000\u0000\u00ab\u00ac\u0001\u0000\u0000\u0000\u00ac"+
		"\r\u0001\u0000\u0000\u0000\u00ad\u00ab\u0001\u0000\u0000\u0000\u00ae\u00af"+
		"\u0005\u0015\u0000\u0000\u00af\u00b0\u0005d\u0000\u0000\u00b0\u00b1\u0003"+
		"\f\u0006\u0000\u00b1\u00b2\u0005e\u0000\u0000\u00b2\u00b5\u0003\u0002"+
		"\u0001\u0000\u00b3\u00b4\u0005\u000f\u0000\u0000\u00b4\u00b6\u0003\u0002"+
		"\u0001\u0000\u00b5\u00b3\u0001\u0000\u0000\u0000\u00b5\u00b6\u0001\u0000"+
		"\u0000\u0000\u00b6\u000f\u0001\u0000\u0000\u0000\u00b7\u00b8\u0005$\u0000"+
		"\u0000\u00b8\u00b9\u0005d\u0000\u0000\u00b9\u00ba\u0003\f\u0006\u0000"+
		"\u00ba\u00bb\u0005e\u0000\u0000\u00bb\u00bc\u0003\u0002\u0001\u0000\u00bc"+
		"\u00ec\u0001\u0000\u0000\u0000\u00bd\u00be\u0005\u000e\u0000\u0000\u00be"+
		"\u00bf\u0003\u0002\u0001\u0000\u00bf\u00c0\u0005$\u0000\u0000\u00c0\u00c1"+
		"\u0005d\u0000\u0000\u00c1\u00c2\u0003\f\u0006\u0000\u00c2\u00c4\u0005"+
		"e\u0000\u0000\u00c3\u00c5\u0005`\u0000\u0000\u00c4\u00c3\u0001\u0000\u0000"+
		"\u0000\u00c4\u00c5\u0001\u0000\u0000\u0000\u00c5\u00ec\u0001\u0000\u0000"+
		"\u0000\u00c6\u00c7\u0005\u0013\u0000\u0000\u00c7\u00c9\u0005d\u0000\u0000"+
		"\u00c8\u00ca\u0003\u0012\t\u0000\u00c9\u00c8\u0001\u0000\u0000\u0000\u00c9"+
		"\u00ca\u0001\u0000\u0000\u0000\u00ca\u00cb\u0001\u0000\u0000\u0000\u00cb"+
		"\u00cd\u0005`\u0000\u0000\u00cc\u00ce\u0003\f\u0006\u0000\u00cd\u00cc"+
		"\u0001\u0000\u0000\u0000\u00cd\u00ce\u0001\u0000\u0000\u0000\u00ce\u00cf"+
		"\u0001\u0000\u0000\u0000\u00cf\u00d1\u0005`\u0000\u0000\u00d0\u00d2\u0003"+
		"\f\u0006\u0000\u00d1\u00d0\u0001\u0000\u0000\u0000\u00d1\u00d2\u0001\u0000"+
		"\u0000\u0000\u00d2\u00d3\u0001\u0000\u0000\u0000\u00d3\u00d4\u0005e\u0000"+
		"\u0000\u00d4\u00ec\u0003\u0002\u0001\u0000\u00d5\u00d6\u0005\u0013\u0000"+
		"\u0000\u00d6\u00d8\u0005d\u0000\u0000\u00d7\u00d9\u0003\u0014\n\u0000"+
		"\u00d8\u00d7\u0001\u0000\u0000\u0000\u00d8\u00d9\u0001\u0000\u0000\u0000"+
		"\u00d9\u00da\u0001\u0000\u0000\u0000\u00da\u00db\u0005;\u0000\u0000\u00db"+
		"\u00dc\u0005\u0017\u0000\u0000\u00dc\u00dd\u0003\f\u0006\u0000\u00dd\u00de"+
		"\u0005e\u0000\u0000\u00de\u00df\u0003\u0002\u0001\u0000\u00df\u00ec\u0001"+
		"\u0000\u0000\u0000\u00e0\u00e1\u0005\u0013\u0000\u0000\u00e1\u00e3\u0005"+
		"d\u0000\u0000\u00e2\u00e4\u0003\u0014\n\u0000\u00e3\u00e2\u0001\u0000"+
		"\u0000\u0000\u00e3\u00e4\u0001\u0000\u0000\u0000\u00e4\u00e5\u0001\u0000"+
		"\u0000\u0000\u00e5\u00e6\u0005;\u0000\u0000\u00e6\u00e7\u0005\u0018\u0000"+
		"\u0000\u00e7\u00e8\u0003\f\u0006\u0000\u00e8\u00e9\u0005e\u0000\u0000"+
		"\u00e9\u00ea\u0003\u0002\u0001\u0000\u00ea\u00ec\u0001\u0000\u0000\u0000"+
		"\u00eb\u00b7\u0001\u0000\u0000\u0000\u00eb\u00bd\u0001\u0000\u0000\u0000"+
		"\u00eb\u00c6\u0001\u0000\u0000\u0000\u00eb\u00d5\u0001\u0000\u0000\u0000"+
		"\u00eb\u00e0\u0001\u0000\u0000\u0000\u00ec\u0011\u0001\u0000\u0000\u0000"+
		"\u00ed\u00ee\u0003\u0014\n\u0000\u00ee\u00f1\u0005;\u0000\u0000\u00ef"+
		"\u00f0\u0005T\u0000\u0000\u00f0\u00f2\u0003\f\u0006\u0000\u00f1\u00ef"+
		"\u0001\u0000\u0000\u0000\u00f1\u00f2\u0001\u0000\u0000\u0000\u00f2\u00fb"+
		"\u0001\u0000\u0000\u0000\u00f3\u00f4\u0005a\u0000\u0000\u00f4\u00f7\u0005"+
		";\u0000\u0000\u00f5\u00f6\u0005T\u0000\u0000\u00f6\u00f8\u0003\f\u0006"+
		"\u0000\u00f7\u00f5\u0001\u0000\u0000\u0000\u00f7\u00f8\u0001\u0000\u0000"+
		"\u0000\u00f8\u00fa\u0001\u0000\u0000\u0000\u00f9\u00f3\u0001\u0000\u0000"+
		"\u0000\u00fa\u00fd\u0001\u0000\u0000\u0000\u00fb\u00f9\u0001\u0000\u0000"+
		"\u0000\u00fb\u00fc\u0001\u0000\u0000\u0000\u00fc\u0100\u0001\u0000\u0000"+
		"\u0000\u00fd\u00fb\u0001\u0000\u0000\u0000\u00fe\u0100\u0003\f\u0006\u0000"+
		"\u00ff\u00ed\u0001\u0000\u0000\u0000\u00ff\u00fe\u0001\u0000\u0000\u0000"+
		"\u0100\u0013\u0001\u0000\u0000\u0000\u0101\u0105\u0005\"\u0000\u0000\u0102"+
		"\u0105\u0005\'\u0000\u0000\u0103\u0105\u0005\t\u0000\u0000\u0104\u0101"+
		"\u0001\u0000\u0000\u0000\u0104\u0102\u0001\u0000\u0000\u0000\u0104\u0103"+
		"\u0001\u0000\u0000\u0000\u0105\u0015\u0001\u0000\u0000\u0000\u0106\u0107"+
		"\u0005\u001d\u0000\u0000\u0107\u0108\u0005d\u0000\u0000\u0108\u0109\u0003"+
		"\f\u0006\u0000\u0109\u010a\u0005e\u0000\u0000\u010a\u010e\u0005f\u0000"+
		"\u0000\u010b\u010d\u0003\u0018\f\u0000\u010c\u010b\u0001\u0000\u0000\u0000"+
		"\u010d\u0110\u0001\u0000\u0000\u0000\u010e\u010c\u0001\u0000\u0000\u0000"+
		"\u010e\u010f\u0001\u0000\u0000\u0000\u010f\u0112\u0001\u0000\u0000\u0000"+
		"\u0110\u010e\u0001\u0000\u0000\u0000\u0111\u0113\u0003\u001a\r\u0000\u0112"+
		"\u0111\u0001\u0000\u0000\u0000\u0112\u0113\u0001\u0000\u0000\u0000\u0113"+
		"\u0114\u0001\u0000\u0000\u0000\u0114\u0115\u0005g\u0000\u0000\u0115\u0017"+
		"\u0001\u0000\u0000\u0000\u0116\u0117\u0005\u0006\u0000\u0000\u0117\u0118"+
		"\u0003\f\u0006\u0000\u0118\u011c\u0005c\u0000\u0000\u0119\u011b\u0003"+
		"\u0002\u0001\u0000\u011a\u0119\u0001\u0000\u0000\u0000\u011b\u011e\u0001"+
		"\u0000\u0000\u0000\u011c\u011a\u0001\u0000\u0000\u0000\u011c\u011d\u0001"+
		"\u0000\u0000\u0000\u011d\u0019\u0001\u0000\u0000\u0000\u011e\u011c\u0001"+
		"\u0000\u0000\u0000\u011f\u0120\u0005\f\u0000\u0000\u0120\u0124\u0005c"+
		"\u0000\u0000\u0121\u0123\u0003\u0002\u0001\u0000\u0122\u0121\u0001\u0000"+
		"\u0000\u0000\u0123\u0126\u0001\u0000\u0000\u0000\u0124\u0122\u0001\u0000"+
		"\u0000\u0000\u0124\u0125\u0001\u0000\u0000\u0000\u0125\u001b\u0001\u0000"+
		"\u0000\u0000\u0126\u0124\u0001\u0000\u0000\u0000\u0127\u0128\u0005 \u0000"+
		"\u0000\u0128\u012a\u0003\u0004\u0002\u0000\u0129\u012b\u0003\u001e\u000f"+
		"\u0000\u012a\u0129\u0001\u0000\u0000\u0000\u012a\u012b\u0001\u0000\u0000"+
		"\u0000\u012b\u012d\u0001\u0000\u0000\u0000\u012c\u012e\u0003 \u0010\u0000"+
		"\u012d\u012c\u0001\u0000\u0000\u0000\u012d\u012e\u0001\u0000\u0000\u0000"+
		"\u012e\u001d\u0001\u0000\u0000\u0000\u012f\u0133\u0005\u0007\u0000\u0000"+
		"\u0130\u0131\u0005d\u0000\u0000\u0131\u0132\u0005;\u0000\u0000\u0132\u0134"+
		"\u0005e\u0000\u0000\u0133\u0130\u0001\u0000\u0000\u0000\u0133\u0134\u0001"+
		"\u0000\u0000\u0000\u0134\u0135\u0001\u0000\u0000\u0000\u0135\u0136\u0003"+
		"\u0004\u0002\u0000\u0136\u001f\u0001\u0000\u0000\u0000\u0137\u0138\u0005"+
		"\u0012\u0000\u0000\u0138\u0139\u0003\u0004\u0002\u0000\u0139!\u0001\u0000"+
		"\u0000\u0000\u013a\u013d\u0003(\u0014\u0000\u013b\u013d\u00030\u0018\u0000"+
		"\u013c\u013a\u0001\u0000\u0000\u0000\u013c\u013b\u0001\u0000\u0000\u0000"+
		"\u013d\u0141\u0001\u0000\u0000\u0000\u013e\u0140\u0003$\u0012\u0000\u013f"+
		"\u013e\u0001\u0000\u0000\u0000\u0140\u0143\u0001\u0000\u0000\u0000\u0141"+
		"\u013f\u0001\u0000\u0000\u0000\u0141\u0142\u0001\u0000\u0000\u0000\u0142"+
		"#\u0001\u0000\u0000\u0000\u0143\u0141\u0001\u0000\u0000\u0000\u0144\u0147"+
		"\u0003&\u0013\u0000\u0145\u0147\u0003*\u0015\u0000\u0146\u0144\u0001\u0000"+
		"\u0000\u0000\u0146\u0145\u0001\u0000\u0000\u0000\u0147%\u0001\u0000\u0000"+
		"\u0000\u0148\u0149\u0005b\u0000\u0000\u0149\u014f\u0003<\u001e\u0000\u014a"+
		"\u014b\u0005h\u0000\u0000\u014b\u014c\u0003\f\u0006\u0000\u014c\u014d"+
		"\u0005i\u0000\u0000\u014d\u014f\u0001\u0000\u0000\u0000\u014e\u0148\u0001"+
		"\u0000\u0000\u0000\u014e\u014a\u0001\u0000\u0000\u0000\u014f\'\u0001\u0000"+
		"\u0000\u0000\u0150\u0153\u0005\u001a\u0000\u0000\u0151\u0154\u0003(\u0014"+
		"\u0000\u0152\u0154\u00030\u0018\u0000\u0153\u0151\u0001\u0000\u0000\u0000"+
		"\u0153\u0152\u0001\u0000\u0000\u0000\u0154\u0158\u0001\u0000\u0000\u0000"+
		"\u0155\u0157\u0003&\u0013\u0000\u0156\u0155\u0001\u0000\u0000\u0000\u0157"+
		"\u015a\u0001\u0000\u0000\u0000\u0158\u0156\u0001\u0000\u0000\u0000\u0158"+
		"\u0159\u0001\u0000\u0000\u0000\u0159\u015c\u0001\u0000\u0000\u0000\u015a"+
		"\u0158\u0001\u0000\u0000\u0000\u015b\u015d\u0003*\u0015\u0000\u015c\u015b"+
		"\u0001\u0000\u0000\u0000\u015c\u015d\u0001\u0000\u0000\u0000\u015d)\u0001"+
		"\u0000\u0000\u0000\u015e\u0160\u0005d\u0000\u0000\u015f\u0161\u0003,\u0016"+
		"\u0000\u0160\u015f\u0001\u0000\u0000\u0000\u0160\u0161\u0001\u0000\u0000"+
		"\u0000\u0161\u0162\u0001\u0000\u0000\u0000\u0162\u0163\u0005e\u0000\u0000"+
		"\u0163+\u0001\u0000\u0000\u0000\u0164\u0169\u0003.\u0017\u0000\u0165\u0166"+
		"\u0005a\u0000\u0000\u0166\u0168\u0003.\u0017\u0000\u0167\u0165\u0001\u0000"+
		"\u0000\u0000\u0168\u016b\u0001\u0000\u0000\u0000\u0169\u0167\u0001\u0000"+
		"\u0000\u0000\u0169\u016a\u0001\u0000\u0000\u0000\u016a\u016d\u0001\u0000"+
		"\u0000\u0000\u016b\u0169\u0001\u0000\u0000\u0000\u016c\u016e\u0005a\u0000"+
		"\u0000\u016d\u016c\u0001\u0000\u0000\u0000\u016d\u016e\u0001\u0000\u0000"+
		"\u0000\u016e-\u0001\u0000\u0000\u0000\u016f\u0170\u0005_\u0000\u0000\u0170"+
		"\u0173\u0003\f\u0006\u0000\u0171\u0173\u0003\f\u0006\u0000\u0172\u016f"+
		"\u0001\u0000\u0000\u0000\u0172\u0171\u0001\u0000\u0000\u0000\u0173/\u0001"+
		"\u0000\u0000\u0000\u0174\u0175\u0005d\u0000\u0000\u0175\u0176\u0003\f"+
		"\u0006\u0000\u0176\u0177\u0005e\u0000\u0000\u0177\u0182\u0001\u0000\u0000"+
		"\u0000\u0178\u0182\u0003B!\u0000\u0179\u0182\u00032\u0019\u0000\u017a"+
		"\u0182\u00036\u001b\u0000\u017b\u0182\u0003>\u001f\u0000\u017c\u0182\u0005"+
		"\u001e\u0000\u0000\u017d\u0182\u0005;\u0000\u0000\u017e\u0182\u0007\t"+
		"\u0000\u0000\u017f\u0182\u00059\u0000\u0000\u0180\u0182\u0007\n\u0000"+
		"\u0000\u0181\u0174\u0001\u0000\u0000\u0000\u0181\u0178\u0001\u0000\u0000"+
		"\u0000\u0181\u0179\u0001\u0000\u0000\u0000\u0181\u017a\u0001\u0000\u0000"+
		"\u0000\u0181\u017b\u0001\u0000\u0000\u0000\u0181\u017c\u0001\u0000\u0000"+
		"\u0000\u0181\u017d\u0001\u0000\u0000\u0000\u0181\u017e\u0001\u0000\u0000"+
		"\u0000\u0181\u017f\u0001\u0000\u0000\u0000\u0181\u0180\u0001\u0000\u0000"+
		"\u0000\u01821\u0001\u0000\u0000\u0000\u0183\u018a\u0005h\u0000\u0000\u0184"+
		"\u0186\u00034\u001a\u0000\u0185\u0184\u0001\u0000\u0000\u0000\u0185\u0186"+
		"\u0001\u0000\u0000\u0000\u0186\u0187\u0001\u0000\u0000\u0000\u0187\u0189"+
		"\u0005a\u0000\u0000\u0188\u0185\u0001\u0000\u0000\u0000\u0189\u018c\u0001"+
		"\u0000\u0000\u0000\u018a\u0188\u0001\u0000\u0000\u0000\u018a\u018b\u0001"+
		"\u0000\u0000\u0000\u018b\u018e\u0001\u0000\u0000\u0000\u018c\u018a\u0001"+
		"\u0000\u0000\u0000\u018d\u018f\u00034\u001a\u0000\u018e\u018d\u0001\u0000"+
		"\u0000\u0000\u018e\u018f\u0001\u0000\u0000\u0000\u018f\u0190\u0001\u0000"+
		"\u0000\u0000\u0190\u0191\u0005i\u0000\u0000\u01913\u0001\u0000\u0000\u0000"+
		"\u0192\u0193\u0005_\u0000\u0000\u0193\u0196\u0003\f\u0006\u0000\u0194"+
		"\u0196\u0003\f\u0006\u0000\u0195\u0192\u0001\u0000\u0000\u0000\u0195\u0194"+
		"\u0001\u0000\u0000\u0000\u01965\u0001\u0000\u0000\u0000\u0197\u01a3\u0005"+
		"f\u0000\u0000\u0198\u019d\u00038\u001c\u0000\u0199\u019a\u0005a\u0000"+
		"\u0000\u019a\u019c\u00038\u001c\u0000\u019b\u0199\u0001\u0000\u0000\u0000"+
		"\u019c\u019f\u0001\u0000\u0000\u0000\u019d\u019b\u0001\u0000\u0000\u0000"+
		"\u019d\u019e\u0001\u0000\u0000\u0000\u019e\u01a1\u0001\u0000\u0000\u0000"+
		"\u019f\u019d\u0001\u0000\u0000\u0000\u01a0\u01a2\u0005a\u0000\u0000\u01a1"+
		"\u01a0\u0001\u0000\u0000\u0000\u01a1\u01a2\u0001\u0000\u0000\u0000\u01a2"+
		"\u01a4\u0001\u0000\u0000\u0000\u01a3\u0198\u0001\u0000\u0000\u0000\u01a3"+
		"\u01a4\u0001\u0000\u0000\u0000\u01a4\u01a5\u0001\u0000\u0000\u0000\u01a5"+
		"\u01a6\u0005g\u0000\u0000\u01a67\u0001\u0000\u0000\u0000\u01a7\u01a8\u0005"+
		"_\u0000\u0000\u01a8\u01b7\u0003\f\u0006\u0000\u01a9\u01aa\u0003:\u001d"+
		"\u0000\u01aa\u01ac\u0005d\u0000\u0000\u01ab\u01ad\u0003D\"\u0000\u01ac"+
		"\u01ab\u0001\u0000\u0000\u0000\u01ac\u01ad\u0001\u0000\u0000\u0000\u01ad"+
		"\u01ae\u0001\u0000\u0000\u0000\u01ae\u01af\u0005e\u0000\u0000\u01af\u01b0"+
		"\u0003\u0004\u0002\u0000\u01b0\u01b7\u0001\u0000\u0000\u0000\u01b1\u01b2"+
		"\u0003:\u001d\u0000\u01b2\u01b3\u0005c\u0000\u0000\u01b3\u01b4\u0003\f"+
		"\u0006\u0000\u01b4\u01b7\u0001\u0000\u0000\u0000\u01b5\u01b7\u0005;\u0000"+
		"\u0000\u01b6\u01a7\u0001\u0000\u0000\u0000\u01b6\u01a9\u0001\u0000\u0000"+
		"\u0000\u01b6\u01b1\u0001\u0000\u0000\u0000\u01b6\u01b5\u0001\u0000\u0000"+
		"\u0000\u01b79\u0001\u0000\u0000\u0000\u01b8\u01b9\u0005h\u0000\u0000\u01b9"+
		"\u01ba\u0003\f\u0006\u0000\u01ba\u01bb\u0005i\u0000\u0000\u01bb\u01c0"+
		"\u0001\u0000\u0000\u0000\u01bc\u01c0\u0003<\u001e\u0000\u01bd\u01c0\u0005"+
		"9\u0000\u0000\u01be\u01c0\u0007\t\u0000\u0000\u01bf\u01b8\u0001\u0000"+
		"\u0000\u0000\u01bf\u01bc\u0001\u0000\u0000\u0000\u01bf\u01bd\u0001\u0000"+
		"\u0000\u0000\u01bf\u01be\u0001\u0000\u0000\u0000\u01c0;\u0001\u0000\u0000"+
		"\u0000\u01c1\u01c2\u0007\u000b\u0000\u0000\u01c2=\u0001\u0000\u0000\u0000"+
		"\u01c3\u01c7\u0005:\u0000\u0000\u01c4\u01c6\u0007\f\u0000\u0000\u01c5"+
		"\u01c4\u0001\u0000\u0000\u0000\u01c6\u01c9\u0001\u0000\u0000\u0000\u01c7"+
		"\u01c5\u0001\u0000\u0000\u0000\u01c7\u01c8\u0001\u0000\u0000\u0000\u01c8"+
		"\u01ca\u0001\u0000\u0000\u0000\u01c9\u01c7\u0001\u0000\u0000\u0000\u01ca"+
		"\u01cb\u0005m\u0000\u0000\u01cb?\u0001\u0000\u0000\u0000\u01cc\u01cd\u0005"+
		"\u0014\u0000\u0000\u01cd\u01ce\u0005;\u0000\u0000\u01ce\u01d0\u0005d\u0000"+
		"\u0000\u01cf\u01d1\u0003D\"\u0000\u01d0\u01cf\u0001\u0000\u0000\u0000"+
		"\u01d0\u01d1\u0001\u0000\u0000\u0000\u01d1\u01d2\u0001\u0000\u0000\u0000"+
		"\u01d2\u01d3\u0005e\u0000\u0000\u01d3\u01d4\u0003\u0004\u0002\u0000\u01d4"+
		"A\u0001\u0000\u0000\u0000\u01d5\u01d7\u0005\u0014\u0000\u0000\u01d6\u01d8"+
		"\u0005;\u0000\u0000\u01d7\u01d6\u0001\u0000\u0000\u0000\u01d7\u01d8\u0001"+
		"\u0000\u0000\u0000\u01d8\u01d9\u0001\u0000\u0000\u0000\u01d9\u01db\u0005"+
		"d\u0000\u0000\u01da\u01dc\u0003D\"\u0000\u01db\u01da\u0001\u0000\u0000"+
		"\u0000\u01db\u01dc\u0001\u0000\u0000\u0000\u01dc\u01dd\u0001\u0000\u0000"+
		"\u0000\u01dd\u01de\u0005e\u0000\u0000\u01de\u01e3\u0003\u0004\u0002\u0000"+
		"\u01df\u01e0\u0005;\u0000\u0000\u01e0\u01e1\u0005<\u0000\u0000\u01e1\u01e3"+
		"\u0003\f\u0006\u0000\u01e2\u01d5\u0001\u0000\u0000\u0000\u01e2\u01df\u0001"+
		"\u0000\u0000\u0000\u01e3C\u0001\u0000\u0000\u0000\u01e4\u01e9\u0005;\u0000"+
		"\u0000\u01e5\u01e6\u0005a\u0000\u0000\u01e6\u01e8\u0005;\u0000\u0000\u01e7"+
		"\u01e5\u0001\u0000\u0000\u0000\u01e8\u01eb\u0001\u0000\u0000\u0000\u01e9"+
		"\u01e7\u0001\u0000\u0000\u0000\u01e9\u01ea\u0001\u0000\u0000\u0000\u01ea"+
		"E\u0001\u0000\u0000\u0000\u01eb\u01e9\u0001\u0000\u0000\u00008IX^gmx\u00a9"+
		"\u00ab\u00b5\u00c4\u00c9\u00cd\u00d1\u00d8\u00e3\u00eb\u00f1\u00f7\u00fb"+
		"\u00ff\u0104\u010e\u0112\u011c\u0124\u012a\u012d\u0133\u013c\u0141\u0146"+
		"\u014e\u0153\u0158\u015c\u0160\u0169\u016d\u0172\u0181\u0185\u018a\u018e"+
		"\u0195\u019d\u01a1\u01a3\u01ac\u01b6\u01bf\u01c7\u01d0\u01d7\u01db\u01e2"+
		"\u01e9";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}