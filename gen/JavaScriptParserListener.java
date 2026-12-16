// Generated from C:/Users/mkhat/Compiler-Project/src/JavaScriptParser.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link JavaScriptParser}.
 */
public interface JavaScriptParserListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link JavaScriptParser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(JavaScriptParser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link JavaScriptParser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(JavaScriptParser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link JavaScriptParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatement(JavaScriptParser.StatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link JavaScriptParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatement(JavaScriptParser.StatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link JavaScriptParser#block}.
	 * @param ctx the parse tree
	 */
	void enterBlock(JavaScriptParser.BlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link JavaScriptParser#block}.
	 * @param ctx the parse tree
	 */
	void exitBlock(JavaScriptParser.BlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link JavaScriptParser#varDecl}.
	 * @param ctx the parse tree
	 */
	void enterVarDecl(JavaScriptParser.VarDeclContext ctx);
	/**
	 * Exit a parse tree produced by {@link JavaScriptParser#varDecl}.
	 * @param ctx the parse tree
	 */
	void exitVarDecl(JavaScriptParser.VarDeclContext ctx);
	/**
	 * Enter a parse tree produced by {@link JavaScriptParser#returnStmt}.
	 * @param ctx the parse tree
	 */
	void enterReturnStmt(JavaScriptParser.ReturnStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link JavaScriptParser#returnStmt}.
	 * @param ctx the parse tree
	 */
	void exitReturnStmt(JavaScriptParser.ReturnStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link JavaScriptParser#exprStmt}.
	 * @param ctx the parse tree
	 */
	void enterExprStmt(JavaScriptParser.ExprStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link JavaScriptParser#exprStmt}.
	 * @param ctx the parse tree
	 */
	void exitExprStmt(JavaScriptParser.ExprStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PowerExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterPowerExpr(JavaScriptParser.PowerExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PowerExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitPowerExpr(JavaScriptParser.PowerExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code LogicalOrExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterLogicalOrExpr(JavaScriptParser.LogicalOrExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code LogicalOrExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitLogicalOrExpr(JavaScriptParser.LogicalOrExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code MulDivExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterMulDivExpr(JavaScriptParser.MulDivExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code MulDivExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitMulDivExpr(JavaScriptParser.MulDivExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code EqualityExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterEqualityExpr(JavaScriptParser.EqualityExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code EqualityExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitEqualityExpr(JavaScriptParser.EqualityExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code RelationalExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterRelationalExpr(JavaScriptParser.RelationalExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code RelationalExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitRelationalExpr(JavaScriptParser.RelationalExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code AccessExpression}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterAccessExpression(JavaScriptParser.AccessExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code AccessExpression}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitAccessExpression(JavaScriptParser.AccessExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code UnaryExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterUnaryExpr(JavaScriptParser.UnaryExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code UnaryExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitUnaryExpr(JavaScriptParser.UnaryExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code AddSubExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterAddSubExpr(JavaScriptParser.AddSubExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code AddSubExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitAddSubExpr(JavaScriptParser.AddSubExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code LogicalAndExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterLogicalAndExpr(JavaScriptParser.LogicalAndExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code LogicalAndExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitLogicalAndExpr(JavaScriptParser.LogicalAndExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code TernaryExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterTernaryExpr(JavaScriptParser.TernaryExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code TernaryExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitTernaryExpr(JavaScriptParser.TernaryExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code AssignExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterAssignExpr(JavaScriptParser.AssignExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code AssignExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitAssignExpr(JavaScriptParser.AssignExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code IfElseStmt}
	 * labeled alternative in {@link JavaScriptParser#ifStmt}.
	 * @param ctx the parse tree
	 */
	void enterIfElseStmt(JavaScriptParser.IfElseStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code IfElseStmt}
	 * labeled alternative in {@link JavaScriptParser#ifStmt}.
	 * @param ctx the parse tree
	 */
	void exitIfElseStmt(JavaScriptParser.IfElseStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code WhileStmt}
	 * labeled alternative in {@link JavaScriptParser#loopStmt}.
	 * @param ctx the parse tree
	 */
	void enterWhileStmt(JavaScriptParser.WhileStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code WhileStmt}
	 * labeled alternative in {@link JavaScriptParser#loopStmt}.
	 * @param ctx the parse tree
	 */
	void exitWhileStmt(JavaScriptParser.WhileStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code DoWhileStmt}
	 * labeled alternative in {@link JavaScriptParser#loopStmt}.
	 * @param ctx the parse tree
	 */
	void enterDoWhileStmt(JavaScriptParser.DoWhileStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code DoWhileStmt}
	 * labeled alternative in {@link JavaScriptParser#loopStmt}.
	 * @param ctx the parse tree
	 */
	void exitDoWhileStmt(JavaScriptParser.DoWhileStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ForStmt}
	 * labeled alternative in {@link JavaScriptParser#loopStmt}.
	 * @param ctx the parse tree
	 */
	void enterForStmt(JavaScriptParser.ForStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ForStmt}
	 * labeled alternative in {@link JavaScriptParser#loopStmt}.
	 * @param ctx the parse tree
	 */
	void exitForStmt(JavaScriptParser.ForStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ForInStmt}
	 * labeled alternative in {@link JavaScriptParser#loopStmt}.
	 * @param ctx the parse tree
	 */
	void enterForInStmt(JavaScriptParser.ForInStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ForInStmt}
	 * labeled alternative in {@link JavaScriptParser#loopStmt}.
	 * @param ctx the parse tree
	 */
	void exitForInStmt(JavaScriptParser.ForInStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ForOfStmt}
	 * labeled alternative in {@link JavaScriptParser#loopStmt}.
	 * @param ctx the parse tree
	 */
	void enterForOfStmt(JavaScriptParser.ForOfStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ForOfStmt}
	 * labeled alternative in {@link JavaScriptParser#loopStmt}.
	 * @param ctx the parse tree
	 */
	void exitForOfStmt(JavaScriptParser.ForOfStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ForVarInit}
	 * labeled alternative in {@link JavaScriptParser#forInit}.
	 * @param ctx the parse tree
	 */
	void enterForVarInit(JavaScriptParser.ForVarInitContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ForVarInit}
	 * labeled alternative in {@link JavaScriptParser#forInit}.
	 * @param ctx the parse tree
	 */
	void exitForVarInit(JavaScriptParser.ForVarInitContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ForExprInit}
	 * labeled alternative in {@link JavaScriptParser#forInit}.
	 * @param ctx the parse tree
	 */
	void enterForExprInit(JavaScriptParser.ForExprInitContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ForExprInit}
	 * labeled alternative in {@link JavaScriptParser#forInit}.
	 * @param ctx the parse tree
	 */
	void exitForExprInit(JavaScriptParser.ForExprInitContext ctx);
	/**
	 * Enter a parse tree produced by {@link JavaScriptParser#varKind}.
	 * @param ctx the parse tree
	 */
	void enterVarKind(JavaScriptParser.VarKindContext ctx);
	/**
	 * Exit a parse tree produced by {@link JavaScriptParser#varKind}.
	 * @param ctx the parse tree
	 */
	void exitVarKind(JavaScriptParser.VarKindContext ctx);
	/**
	 * Enter a parse tree produced by {@link JavaScriptParser#switchStmt}.
	 * @param ctx the parse tree
	 */
	void enterSwitchStmt(JavaScriptParser.SwitchStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link JavaScriptParser#switchStmt}.
	 * @param ctx the parse tree
	 */
	void exitSwitchStmt(JavaScriptParser.SwitchStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link JavaScriptParser#switchCase}.
	 * @param ctx the parse tree
	 */
	void enterSwitchCase(JavaScriptParser.SwitchCaseContext ctx);
	/**
	 * Exit a parse tree produced by {@link JavaScriptParser#switchCase}.
	 * @param ctx the parse tree
	 */
	void exitSwitchCase(JavaScriptParser.SwitchCaseContext ctx);
	/**
	 * Enter a parse tree produced by {@link JavaScriptParser#defaultClause}.
	 * @param ctx the parse tree
	 */
	void enterDefaultClause(JavaScriptParser.DefaultClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link JavaScriptParser#defaultClause}.
	 * @param ctx the parse tree
	 */
	void exitDefaultClause(JavaScriptParser.DefaultClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link JavaScriptParser#tryStmt}.
	 * @param ctx the parse tree
	 */
	void enterTryStmt(JavaScriptParser.TryStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link JavaScriptParser#tryStmt}.
	 * @param ctx the parse tree
	 */
	void exitTryStmt(JavaScriptParser.TryStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link JavaScriptParser#catchClause}.
	 * @param ctx the parse tree
	 */
	void enterCatchClause(JavaScriptParser.CatchClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link JavaScriptParser#catchClause}.
	 * @param ctx the parse tree
	 */
	void exitCatchClause(JavaScriptParser.CatchClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link JavaScriptParser#finallyClause}.
	 * @param ctx the parse tree
	 */
	void enterFinallyClause(JavaScriptParser.FinallyClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link JavaScriptParser#finallyClause}.
	 * @param ctx the parse tree
	 */
	void exitFinallyClause(JavaScriptParser.FinallyClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link JavaScriptParser#accessExpr}.
	 * @param ctx the parse tree
	 */
	void enterAccessExpr(JavaScriptParser.AccessExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link JavaScriptParser#accessExpr}.
	 * @param ctx the parse tree
	 */
	void exitAccessExpr(JavaScriptParser.AccessExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link JavaScriptParser#argList}.
	 * @param ctx the parse tree
	 */
	void enterArgList(JavaScriptParser.ArgListContext ctx);
	/**
	 * Exit a parse tree produced by {@link JavaScriptParser#argList}.
	 * @param ctx the parse tree
	 */
	void exitArgList(JavaScriptParser.ArgListContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ParenExpr}
	 * labeled alternative in {@link JavaScriptParser#primaryExpr}.
	 * @param ctx the parse tree
	 */
	void enterParenExpr(JavaScriptParser.ParenExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ParenExpr}
	 * labeled alternative in {@link JavaScriptParser#primaryExpr}.
	 * @param ctx the parse tree
	 */
	void exitParenExpr(JavaScriptParser.ParenExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code FuncExprWrapper}
	 * labeled alternative in {@link JavaScriptParser#primaryExpr}.
	 * @param ctx the parse tree
	 */
	void enterFuncExprWrapper(JavaScriptParser.FuncExprWrapperContext ctx);
	/**
	 * Exit a parse tree produced by the {@code FuncExprWrapper}
	 * labeled alternative in {@link JavaScriptParser#primaryExpr}.
	 * @param ctx the parse tree
	 */
	void exitFuncExprWrapper(JavaScriptParser.FuncExprWrapperContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ArrayExpr}
	 * labeled alternative in {@link JavaScriptParser#primaryExpr}.
	 * @param ctx the parse tree
	 */
	void enterArrayExpr(JavaScriptParser.ArrayExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ArrayExpr}
	 * labeled alternative in {@link JavaScriptParser#primaryExpr}.
	 * @param ctx the parse tree
	 */
	void exitArrayExpr(JavaScriptParser.ArrayExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ObjectExpr}
	 * labeled alternative in {@link JavaScriptParser#primaryExpr}.
	 * @param ctx the parse tree
	 */
	void enterObjectExpr(JavaScriptParser.ObjectExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ObjectExpr}
	 * labeled alternative in {@link JavaScriptParser#primaryExpr}.
	 * @param ctx the parse tree
	 */
	void exitObjectExpr(JavaScriptParser.ObjectExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code TemplateExpr}
	 * labeled alternative in {@link JavaScriptParser#primaryExpr}.
	 * @param ctx the parse tree
	 */
	void enterTemplateExpr(JavaScriptParser.TemplateExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code TemplateExpr}
	 * labeled alternative in {@link JavaScriptParser#primaryExpr}.
	 * @param ctx the parse tree
	 */
	void exitTemplateExpr(JavaScriptParser.TemplateExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code IdExpr}
	 * labeled alternative in {@link JavaScriptParser#primaryExpr}.
	 * @param ctx the parse tree
	 */
	void enterIdExpr(JavaScriptParser.IdExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code IdExpr}
	 * labeled alternative in {@link JavaScriptParser#primaryExpr}.
	 * @param ctx the parse tree
	 */
	void exitIdExpr(JavaScriptParser.IdExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NumberExpr}
	 * labeled alternative in {@link JavaScriptParser#primaryExpr}.
	 * @param ctx the parse tree
	 */
	void enterNumberExpr(JavaScriptParser.NumberExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NumberExpr}
	 * labeled alternative in {@link JavaScriptParser#primaryExpr}.
	 * @param ctx the parse tree
	 */
	void exitNumberExpr(JavaScriptParser.NumberExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code StringExpr}
	 * labeled alternative in {@link JavaScriptParser#primaryExpr}.
	 * @param ctx the parse tree
	 */
	void enterStringExpr(JavaScriptParser.StringExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code StringExpr}
	 * labeled alternative in {@link JavaScriptParser#primaryExpr}.
	 * @param ctx the parse tree
	 */
	void exitStringExpr(JavaScriptParser.StringExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code LiteralExpr}
	 * labeled alternative in {@link JavaScriptParser#primaryExpr}.
	 * @param ctx the parse tree
	 */
	void enterLiteralExpr(JavaScriptParser.LiteralExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code LiteralExpr}
	 * labeled alternative in {@link JavaScriptParser#primaryExpr}.
	 * @param ctx the parse tree
	 */
	void exitLiteralExpr(JavaScriptParser.LiteralExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link JavaScriptParser#arrayLiteral}.
	 * @param ctx the parse tree
	 */
	void enterArrayLiteral(JavaScriptParser.ArrayLiteralContext ctx);
	/**
	 * Exit a parse tree produced by {@link JavaScriptParser#arrayLiteral}.
	 * @param ctx the parse tree
	 */
	void exitArrayLiteral(JavaScriptParser.ArrayLiteralContext ctx);
	/**
	 * Enter a parse tree produced by {@link JavaScriptParser#objectLiteral}.
	 * @param ctx the parse tree
	 */
	void enterObjectLiteral(JavaScriptParser.ObjectLiteralContext ctx);
	/**
	 * Exit a parse tree produced by {@link JavaScriptParser#objectLiteral}.
	 * @param ctx the parse tree
	 */
	void exitObjectLiteral(JavaScriptParser.ObjectLiteralContext ctx);
	/**
	 * Enter a parse tree produced by {@link JavaScriptParser#templateLiteral}.
	 * @param ctx the parse tree
	 */
	void enterTemplateLiteral(JavaScriptParser.TemplateLiteralContext ctx);
	/**
	 * Exit a parse tree produced by {@link JavaScriptParser#templateLiteral}.
	 * @param ctx the parse tree
	 */
	void exitTemplateLiteral(JavaScriptParser.TemplateLiteralContext ctx);
	/**
	 * Enter a parse tree produced by {@link JavaScriptParser#functionDecl}.
	 * @param ctx the parse tree
	 */
	void enterFunctionDecl(JavaScriptParser.FunctionDeclContext ctx);
	/**
	 * Exit a parse tree produced by {@link JavaScriptParser#functionDecl}.
	 * @param ctx the parse tree
	 */
	void exitFunctionDecl(JavaScriptParser.FunctionDeclContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NormalFuncExpr}
	 * labeled alternative in {@link JavaScriptParser#functionExpr}.
	 * @param ctx the parse tree
	 */
	void enterNormalFuncExpr(JavaScriptParser.NormalFuncExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NormalFuncExpr}
	 * labeled alternative in {@link JavaScriptParser#functionExpr}.
	 * @param ctx the parse tree
	 */
	void exitNormalFuncExpr(JavaScriptParser.NormalFuncExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ArrowFuncSimple}
	 * labeled alternative in {@link JavaScriptParser#functionExpr}.
	 * @param ctx the parse tree
	 */
	void enterArrowFuncSimple(JavaScriptParser.ArrowFuncSimpleContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ArrowFuncSimple}
	 * labeled alternative in {@link JavaScriptParser#functionExpr}.
	 * @param ctx the parse tree
	 */
	void exitArrowFuncSimple(JavaScriptParser.ArrowFuncSimpleContext ctx);
	/**
	 * Enter a parse tree produced by {@link JavaScriptParser#paramList}.
	 * @param ctx the parse tree
	 */
	void enterParamList(JavaScriptParser.ParamListContext ctx);
	/**
	 * Exit a parse tree produced by {@link JavaScriptParser#paramList}.
	 * @param ctx the parse tree
	 */
	void exitParamList(JavaScriptParser.ParamListContext ctx);
}