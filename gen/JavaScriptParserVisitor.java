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
	 * Visit a parse tree produced by the {@code BlockStmt}
	 * labeled alternative in {@link JavaScriptParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlockStmt(JavaScriptParser.BlockStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code VarDeclStmt}
	 * labeled alternative in {@link JavaScriptParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVarDeclStmt(JavaScriptParser.VarDeclStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ReturnStmtRule}
	 * labeled alternative in {@link JavaScriptParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReturnStmtRule(JavaScriptParser.ReturnStmtRuleContext ctx);
	/**
	 * Visit a parse tree produced by the {@code BreakStmtRule}
	 * labeled alternative in {@link JavaScriptParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBreakStmtRule(JavaScriptParser.BreakStmtRuleContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ContinueStmtRule}
	 * labeled alternative in {@link JavaScriptParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitContinueStmtRule(JavaScriptParser.ContinueStmtRuleContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ThrowStmtRule}
	 * labeled alternative in {@link JavaScriptParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitThrowStmtRule(JavaScriptParser.ThrowStmtRuleContext ctx);
	/**
	 * Visit a parse tree produced by the {@code DebuggerStmtRule}
	 * labeled alternative in {@link JavaScriptParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDebuggerStmtRule(JavaScriptParser.DebuggerStmtRuleContext ctx);
	/**
	 * Visit a parse tree produced by the {@code IfStmtRule}
	 * labeled alternative in {@link JavaScriptParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIfStmtRule(JavaScriptParser.IfStmtRuleContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LoopStmtRule}
	 * labeled alternative in {@link JavaScriptParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLoopStmtRule(JavaScriptParser.LoopStmtRuleContext ctx);
	/**
	 * Visit a parse tree produced by the {@code SwitchStmtRule}
	 * labeled alternative in {@link JavaScriptParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSwitchStmtRule(JavaScriptParser.SwitchStmtRuleContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TryStmtRule}
	 * labeled alternative in {@link JavaScriptParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTryStmtRule(JavaScriptParser.TryStmtRuleContext ctx);
	/**
	 * Visit a parse tree produced by the {@code FunctionDeclRule}
	 * labeled alternative in {@link JavaScriptParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionDeclRule(JavaScriptParser.FunctionDeclRuleContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LabeledStmtRule}
	 * labeled alternative in {@link JavaScriptParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLabeledStmtRule(JavaScriptParser.LabeledStmtRuleContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprStmtRule}
	 * labeled alternative in {@link JavaScriptParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprStmtRule(JavaScriptParser.ExprStmtRuleContext ctx);
	/**
	 * Visit a parse tree produced by the {@code EmptyStmt}
	 * labeled alternative in {@link JavaScriptParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEmptyStmt(JavaScriptParser.EmptyStmtContext ctx);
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
	 * Visit a parse tree produced by {@link JavaScriptParser#varDeclarator}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVarDeclarator(JavaScriptParser.VarDeclaratorContext ctx);
	/**
	 * Visit a parse tree produced by {@link JavaScriptParser#returnStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReturnStmt(JavaScriptParser.ReturnStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link JavaScriptParser#breakStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBreakStmt(JavaScriptParser.BreakStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link JavaScriptParser#continueStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitContinueStmt(JavaScriptParser.ContinueStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link JavaScriptParser#throwStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitThrowStmt(JavaScriptParser.ThrowStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link JavaScriptParser#debuggerStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDebuggerStmt(JavaScriptParser.DebuggerStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link JavaScriptParser#labeledStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLabeledStmt(JavaScriptParser.LabeledStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link JavaScriptParser#exprStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprStmt(JavaScriptParser.ExprStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code YieldExpression}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitYieldExpression(JavaScriptParser.YieldExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code BitAndExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBitAndExpr(JavaScriptParser.BitAndExprContext ctx);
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
	 * Visit a parse tree produced by the {@code BitOrExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBitOrExpr(JavaScriptParser.BitOrExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code UnaryExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUnaryExpr(JavaScriptParser.UnaryExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LogicalAndExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLogicalAndExpr(JavaScriptParser.LogicalAndExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code AssignExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignExpr(JavaScriptParser.AssignExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PostfixExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPostfixExpr(JavaScriptParser.PostfixExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PowerExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPowerExpr(JavaScriptParser.PowerExprContext ctx);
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
	 * Visit a parse tree produced by the {@code LogicalOrNullishExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLogicalOrNullishExpr(JavaScriptParser.LogicalOrNullishExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code AddSubExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAddSubExpr(JavaScriptParser.AddSubExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ShiftExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitShiftExpr(JavaScriptParser.ShiftExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code BitXorExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBitXorExpr(JavaScriptParser.BitXorExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TernaryExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTernaryExpr(JavaScriptParser.TernaryExprContext ctx);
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
	 * Visit a parse tree produced by the {@code ClassicForStmt}
	 * labeled alternative in {@link JavaScriptParser#loopStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassicForStmt(JavaScriptParser.ClassicForStmtContext ctx);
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
	 * Visit a parse tree produced by the {@code ForVarDeclInit}
	 * labeled alternative in {@link JavaScriptParser#forInit}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForVarDeclInit(JavaScriptParser.ForVarDeclInitContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ForExprInit}
	 * labeled alternative in {@link JavaScriptParser#forInit}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForExprInit(JavaScriptParser.ForExprInitContext ctx);
	/**
	 * Visit a parse tree produced by the {@code VarKeyword}
	 * labeled alternative in {@link JavaScriptParser#varKind}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVarKeyword(JavaScriptParser.VarKeywordContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LetKeyword}
	 * labeled alternative in {@link JavaScriptParser#varKind}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLetKeyword(JavaScriptParser.LetKeywordContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ConstKeyword}
	 * labeled alternative in {@link JavaScriptParser#varKind}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConstKeyword(JavaScriptParser.ConstKeywordContext ctx);
	/**
	 * Visit a parse tree produced by the {@code SwitchBlockStmt}
	 * labeled alternative in {@link JavaScriptParser#switchStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSwitchBlockStmt(JavaScriptParser.SwitchBlockStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code SwitchCaseClause}
	 * labeled alternative in {@link JavaScriptParser#switchCase}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSwitchCaseClause(JavaScriptParser.SwitchCaseClauseContext ctx);
	/**
	 * Visit a parse tree produced by the {@code DefaultCaseClause}
	 * labeled alternative in {@link JavaScriptParser#defaultClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDefaultCaseClause(JavaScriptParser.DefaultCaseClauseContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TryCatchStmt}
	 * labeled alternative in {@link JavaScriptParser#tryStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTryCatchStmt(JavaScriptParser.TryCatchStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code CatchClauseBlock}
	 * labeled alternative in {@link JavaScriptParser#catchClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCatchClauseBlock(JavaScriptParser.CatchClauseBlockContext ctx);
	/**
	 * Visit a parse tree produced by the {@code FinallyClauseBlock}
	 * labeled alternative in {@link JavaScriptParser#finallyClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFinallyClauseBlock(JavaScriptParser.FinallyClauseBlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link JavaScriptParser#accessExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAccessExpr(JavaScriptParser.AccessExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PropertyAccess}
	 * labeled alternative in {@link JavaScriptParser#accessSuffix}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPropertyAccess(JavaScriptParser.PropertyAccessContext ctx);
	/**
	 * Visit a parse tree produced by the {@code CallAccess}
	 * labeled alternative in {@link JavaScriptParser#accessSuffix}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCallAccess(JavaScriptParser.CallAccessContext ctx);
	/**
	 * Visit a parse tree produced by the {@code DotAccess}
	 * labeled alternative in {@link JavaScriptParser#memberSuffix}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDotAccess(JavaScriptParser.DotAccessContext ctx);
	/**
	 * Visit a parse tree produced by the {@code IndexAccess}
	 * labeled alternative in {@link JavaScriptParser#memberSuffix}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIndexAccess(JavaScriptParser.IndexAccessContext ctx);
	/**
	 * Visit a parse tree produced by {@link JavaScriptParser#constructorExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConstructorExpr(JavaScriptParser.ConstructorExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link JavaScriptParser#arguments}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArguments(JavaScriptParser.ArgumentsContext ctx);
	/**
	 * Visit a parse tree produced by {@link JavaScriptParser#argList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArgList(JavaScriptParser.ArgListContext ctx);
	/**
	 * Visit a parse tree produced by the {@code SpreadArgument}
	 * labeled alternative in {@link JavaScriptParser#argument}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSpreadArgument(JavaScriptParser.SpreadArgumentContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ValueArgument}
	 * labeled alternative in {@link JavaScriptParser#argument}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValueArgument(JavaScriptParser.ValueArgumentContext ctx);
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
	 * Visit a parse tree produced by the {@code ThisExpr}
	 * labeled alternative in {@link JavaScriptParser#primaryExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitThisExpr(JavaScriptParser.ThisExprContext ctx);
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
	 * Visit a parse tree produced by the {@code SpreadElement}
	 * labeled alternative in {@link JavaScriptParser#arrayElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSpreadElement(JavaScriptParser.SpreadElementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ValueElement}
	 * labeled alternative in {@link JavaScriptParser#arrayElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValueElement(JavaScriptParser.ValueElementContext ctx);
	/**
	 * Visit a parse tree produced by {@link JavaScriptParser#objectLiteral}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectLiteral(JavaScriptParser.ObjectLiteralContext ctx);
	/**
	 * Visit a parse tree produced by the {@code SpreadProperty}
	 * labeled alternative in {@link JavaScriptParser#objectProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSpreadProperty(JavaScriptParser.SpreadPropertyContext ctx);
	/**
	 * Visit a parse tree produced by the {@code MethodProperty}
	 * labeled alternative in {@link JavaScriptParser#objectProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethodProperty(JavaScriptParser.MethodPropertyContext ctx);
	/**
	 * Visit a parse tree produced by the {@code KeyValueProperty}
	 * labeled alternative in {@link JavaScriptParser#objectProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitKeyValueProperty(JavaScriptParser.KeyValuePropertyContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ShorthandProperty}
	 * labeled alternative in {@link JavaScriptParser#objectProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitShorthandProperty(JavaScriptParser.ShorthandPropertyContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ComputedKey}
	 * labeled alternative in {@link JavaScriptParser#propertyName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComputedKey(JavaScriptParser.ComputedKeyContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NamedKey}
	 * labeled alternative in {@link JavaScriptParser#propertyName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNamedKey(JavaScriptParser.NamedKeyContext ctx);
	/**
	 * Visit a parse tree produced by the {@code StringKey}
	 * labeled alternative in {@link JavaScriptParser#propertyName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStringKey(JavaScriptParser.StringKeyContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NumericKey}
	 * labeled alternative in {@link JavaScriptParser#propertyName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNumericKey(JavaScriptParser.NumericKeyContext ctx);
	/**
	 * Visit a parse tree produced by {@link JavaScriptParser#identifierName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIdentifierName(JavaScriptParser.IdentifierNameContext ctx);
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
	 * Visit a parse tree produced by the {@code ArrowFuncParen}
	 * labeled alternative in {@link JavaScriptParser#functionExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrowFuncParen(JavaScriptParser.ArrowFuncParenContext ctx);
	/**
	 * Visit a parse tree produced by {@link JavaScriptParser#arrowBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrowBody(JavaScriptParser.ArrowBodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link JavaScriptParser#paramList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParamList(JavaScriptParser.ParamListContext ctx);
	/**
	 * Visit a parse tree produced by {@link JavaScriptParser#parameter}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParameter(JavaScriptParser.ParameterContext ctx);
	/**
	 * Visit a parse tree produced by {@link JavaScriptParser#restParameter}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRestParameter(JavaScriptParser.RestParameterContext ctx);
	/**
	 * Visit a parse tree produced by {@link JavaScriptParser#yieldExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitYieldExpr(JavaScriptParser.YieldExprContext ctx);
}