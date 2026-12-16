// Generated from C:/Users/mkhat/Compiler-Project/src/JavaScriptParser.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link JavaScriptParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface JavaScriptParserVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link JavaScriptParser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(JavaScriptParser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link JavaScriptParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatement(JavaScriptParser.StatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link JavaScriptParser#block}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlock(JavaScriptParser.BlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link JavaScriptParser#varDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVarDecl(JavaScriptParser.VarDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link JavaScriptParser#returnStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReturnStmt(JavaScriptParser.ReturnStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link JavaScriptParser#exprStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprStmt(JavaScriptParser.ExprStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PowerExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPowerExpr(JavaScriptParser.PowerExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LogicalOrExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLogicalOrExpr(JavaScriptParser.LogicalOrExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code MulDivExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMulDivExpr(JavaScriptParser.MulDivExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code EqualityExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEqualityExpr(JavaScriptParser.EqualityExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code RelationalExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRelationalExpr(JavaScriptParser.RelationalExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code AccessExpression}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAccessExpression(JavaScriptParser.AccessExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code UnaryExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUnaryExpr(JavaScriptParser.UnaryExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code AddSubExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAddSubExpr(JavaScriptParser.AddSubExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LogicalAndExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLogicalAndExpr(JavaScriptParser.LogicalAndExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TernaryExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTernaryExpr(JavaScriptParser.TernaryExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code AssignExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignExpr(JavaScriptParser.AssignExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code IfElseStmt}
	 * labeled alternative in {@link JavaScriptParser#ifStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIfElseStmt(JavaScriptParser.IfElseStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code WhileStmt}
	 * labeled alternative in {@link JavaScriptParser#loopStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWhileStmt(JavaScriptParser.WhileStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code DoWhileStmt}
	 * labeled alternative in {@link JavaScriptParser#loopStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDoWhileStmt(JavaScriptParser.DoWhileStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ForStmt}
	 * labeled alternative in {@link JavaScriptParser#loopStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForStmt(JavaScriptParser.ForStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ForInStmt}
	 * labeled alternative in {@link JavaScriptParser#loopStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForInStmt(JavaScriptParser.ForInStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ForOfStmt}
	 * labeled alternative in {@link JavaScriptParser#loopStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForOfStmt(JavaScriptParser.ForOfStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ForVarInit}
	 * labeled alternative in {@link JavaScriptParser#forInit}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForVarInit(JavaScriptParser.ForVarInitContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ForExprInit}
	 * labeled alternative in {@link JavaScriptParser#forInit}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForExprInit(JavaScriptParser.ForExprInitContext ctx);
	/**
	 * Visit a parse tree produced by {@link JavaScriptParser#varKind}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVarKind(JavaScriptParser.VarKindContext ctx);
	/**
	 * Visit a parse tree produced by {@link JavaScriptParser#switchStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSwitchStmt(JavaScriptParser.SwitchStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link JavaScriptParser#switchCase}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSwitchCase(JavaScriptParser.SwitchCaseContext ctx);
	/**
	 * Visit a parse tree produced by {@link JavaScriptParser#defaultClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDefaultClause(JavaScriptParser.DefaultClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link JavaScriptParser#tryStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTryStmt(JavaScriptParser.TryStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link JavaScriptParser#catchClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCatchClause(JavaScriptParser.CatchClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link JavaScriptParser#finallyClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFinallyClause(JavaScriptParser.FinallyClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link JavaScriptParser#accessExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAccessExpr(JavaScriptParser.AccessExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link JavaScriptParser#argList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArgList(JavaScriptParser.ArgListContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ParenExpr}
	 * labeled alternative in {@link JavaScriptParser#primaryExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParenExpr(JavaScriptParser.ParenExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code FuncExprWrapper}
	 * labeled alternative in {@link JavaScriptParser#primaryExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFuncExprWrapper(JavaScriptParser.FuncExprWrapperContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ArrayExpr}
	 * labeled alternative in {@link JavaScriptParser#primaryExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrayExpr(JavaScriptParser.ArrayExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ObjectExpr}
	 * labeled alternative in {@link JavaScriptParser#primaryExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectExpr(JavaScriptParser.ObjectExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TemplateExpr}
	 * labeled alternative in {@link JavaScriptParser#primaryExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTemplateExpr(JavaScriptParser.TemplateExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code IdExpr}
	 * labeled alternative in {@link JavaScriptParser#primaryExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIdExpr(JavaScriptParser.IdExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NumberExpr}
	 * labeled alternative in {@link JavaScriptParser#primaryExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNumberExpr(JavaScriptParser.NumberExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code StringExpr}
	 * labeled alternative in {@link JavaScriptParser#primaryExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStringExpr(JavaScriptParser.StringExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LiteralExpr}
	 * labeled alternative in {@link JavaScriptParser#primaryExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLiteralExpr(JavaScriptParser.LiteralExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link JavaScriptParser#arrayLiteral}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrayLiteral(JavaScriptParser.ArrayLiteralContext ctx);
	/**
	 * Visit a parse tree produced by {@link JavaScriptParser#objectLiteral}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectLiteral(JavaScriptParser.ObjectLiteralContext ctx);
	/**
	 * Visit a parse tree produced by {@link JavaScriptParser#templateLiteral}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTemplateLiteral(JavaScriptParser.TemplateLiteralContext ctx);
	/**
	 * Visit a parse tree produced by {@link JavaScriptParser#functionDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionDecl(JavaScriptParser.FunctionDeclContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NormalFuncExpr}
	 * labeled alternative in {@link JavaScriptParser#functionExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNormalFuncExpr(JavaScriptParser.NormalFuncExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ArrowFuncSimple}
	 * labeled alternative in {@link JavaScriptParser#functionExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrowFuncSimple(JavaScriptParser.ArrowFuncSimpleContext ctx);
	/**
	 * Visit a parse tree produced by {@link JavaScriptParser#paramList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParamList(JavaScriptParser.ParamListContext ctx);
}