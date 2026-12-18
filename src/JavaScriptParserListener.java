// Generated from src/JavaScriptParser.g4 by ANTLR 4.13.2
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
	 * Enter a parse tree produced by the {@code BlockStmt}
	 * labeled alternative in {@link JavaScriptParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterBlockStmt(JavaScriptParser.BlockStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code BlockStmt}
	 * labeled alternative in {@link JavaScriptParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitBlockStmt(JavaScriptParser.BlockStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code VarDeclStmt}
	 * labeled alternative in {@link JavaScriptParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterVarDeclStmt(JavaScriptParser.VarDeclStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code VarDeclStmt}
	 * labeled alternative in {@link JavaScriptParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitVarDeclStmt(JavaScriptParser.VarDeclStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ReturnStmtRule}
	 * labeled alternative in {@link JavaScriptParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterReturnStmtRule(JavaScriptParser.ReturnStmtRuleContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ReturnStmtRule}
	 * labeled alternative in {@link JavaScriptParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitReturnStmtRule(JavaScriptParser.ReturnStmtRuleContext ctx);
	/**
	 * Enter a parse tree produced by the {@code BreakStmtRule}
	 * labeled alternative in {@link JavaScriptParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterBreakStmtRule(JavaScriptParser.BreakStmtRuleContext ctx);
	/**
	 * Exit a parse tree produced by the {@code BreakStmtRule}
	 * labeled alternative in {@link JavaScriptParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitBreakStmtRule(JavaScriptParser.BreakStmtRuleContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ContinueStmtRule}
	 * labeled alternative in {@link JavaScriptParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterContinueStmtRule(JavaScriptParser.ContinueStmtRuleContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ContinueStmtRule}
	 * labeled alternative in {@link JavaScriptParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitContinueStmtRule(JavaScriptParser.ContinueStmtRuleContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ThrowStmtRule}
	 * labeled alternative in {@link JavaScriptParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterThrowStmtRule(JavaScriptParser.ThrowStmtRuleContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ThrowStmtRule}
	 * labeled alternative in {@link JavaScriptParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitThrowStmtRule(JavaScriptParser.ThrowStmtRuleContext ctx);
	/**
	 * Enter a parse tree produced by the {@code DebuggerStmtRule}
	 * labeled alternative in {@link JavaScriptParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterDebuggerStmtRule(JavaScriptParser.DebuggerStmtRuleContext ctx);
	/**
	 * Exit a parse tree produced by the {@code DebuggerStmtRule}
	 * labeled alternative in {@link JavaScriptParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitDebuggerStmtRule(JavaScriptParser.DebuggerStmtRuleContext ctx);
	/**
	 * Enter a parse tree produced by the {@code IfStmtRule}
	 * labeled alternative in {@link JavaScriptParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterIfStmtRule(JavaScriptParser.IfStmtRuleContext ctx);
	/**
	 * Exit a parse tree produced by the {@code IfStmtRule}
	 * labeled alternative in {@link JavaScriptParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitIfStmtRule(JavaScriptParser.IfStmtRuleContext ctx);
	/**
	 * Enter a parse tree produced by the {@code LoopStmtRule}
	 * labeled alternative in {@link JavaScriptParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterLoopStmtRule(JavaScriptParser.LoopStmtRuleContext ctx);
	/**
	 * Exit a parse tree produced by the {@code LoopStmtRule}
	 * labeled alternative in {@link JavaScriptParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitLoopStmtRule(JavaScriptParser.LoopStmtRuleContext ctx);
	/**
	 * Enter a parse tree produced by the {@code SwitchStmtRule}
	 * labeled alternative in {@link JavaScriptParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterSwitchStmtRule(JavaScriptParser.SwitchStmtRuleContext ctx);
	/**
	 * Exit a parse tree produced by the {@code SwitchStmtRule}
	 * labeled alternative in {@link JavaScriptParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitSwitchStmtRule(JavaScriptParser.SwitchStmtRuleContext ctx);
	/**
	 * Enter a parse tree produced by the {@code TryStmtRule}
	 * labeled alternative in {@link JavaScriptParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterTryStmtRule(JavaScriptParser.TryStmtRuleContext ctx);
	/**
	 * Exit a parse tree produced by the {@code TryStmtRule}
	 * labeled alternative in {@link JavaScriptParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitTryStmtRule(JavaScriptParser.TryStmtRuleContext ctx);
	/**
	 * Enter a parse tree produced by the {@code FunctionDeclRule}
	 * labeled alternative in {@link JavaScriptParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterFunctionDeclRule(JavaScriptParser.FunctionDeclRuleContext ctx);
	/**
	 * Exit a parse tree produced by the {@code FunctionDeclRule}
	 * labeled alternative in {@link JavaScriptParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitFunctionDeclRule(JavaScriptParser.FunctionDeclRuleContext ctx);
	/**
	 * Enter a parse tree produced by the {@code LabeledStmtRule}
	 * labeled alternative in {@link JavaScriptParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterLabeledStmtRule(JavaScriptParser.LabeledStmtRuleContext ctx);
	/**
	 * Exit a parse tree produced by the {@code LabeledStmtRule}
	 * labeled alternative in {@link JavaScriptParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitLabeledStmtRule(JavaScriptParser.LabeledStmtRuleContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprStmtRule}
	 * labeled alternative in {@link JavaScriptParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterExprStmtRule(JavaScriptParser.ExprStmtRuleContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprStmtRule}
	 * labeled alternative in {@link JavaScriptParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitExprStmtRule(JavaScriptParser.ExprStmtRuleContext ctx);
	/**
	 * Enter a parse tree produced by the {@code EmptyStmt}
	 * labeled alternative in {@link JavaScriptParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterEmptyStmt(JavaScriptParser.EmptyStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code EmptyStmt}
	 * labeled alternative in {@link JavaScriptParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitEmptyStmt(JavaScriptParser.EmptyStmtContext ctx);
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
	 * Enter a parse tree produced by {@link JavaScriptParser#varDeclarator}.
	 * @param ctx the parse tree
	 */
	void enterVarDeclarator(JavaScriptParser.VarDeclaratorContext ctx);
	/**
	 * Exit a parse tree produced by {@link JavaScriptParser#varDeclarator}.
	 * @param ctx the parse tree
	 */
	void exitVarDeclarator(JavaScriptParser.VarDeclaratorContext ctx);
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
	 * Enter a parse tree produced by {@link JavaScriptParser#breakStmt}.
	 * @param ctx the parse tree
	 */
	void enterBreakStmt(JavaScriptParser.BreakStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link JavaScriptParser#breakStmt}.
	 * @param ctx the parse tree
	 */
	void exitBreakStmt(JavaScriptParser.BreakStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link JavaScriptParser#continueStmt}.
	 * @param ctx the parse tree
	 */
	void enterContinueStmt(JavaScriptParser.ContinueStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link JavaScriptParser#continueStmt}.
	 * @param ctx the parse tree
	 */
	void exitContinueStmt(JavaScriptParser.ContinueStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link JavaScriptParser#throwStmt}.
	 * @param ctx the parse tree
	 */
	void enterThrowStmt(JavaScriptParser.ThrowStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link JavaScriptParser#throwStmt}.
	 * @param ctx the parse tree
	 */
	void exitThrowStmt(JavaScriptParser.ThrowStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link JavaScriptParser#debuggerStmt}.
	 * @param ctx the parse tree
	 */
	void enterDebuggerStmt(JavaScriptParser.DebuggerStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link JavaScriptParser#debuggerStmt}.
	 * @param ctx the parse tree
	 */
	void exitDebuggerStmt(JavaScriptParser.DebuggerStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link JavaScriptParser#labeledStmt}.
	 * @param ctx the parse tree
	 */
	void enterLabeledStmt(JavaScriptParser.LabeledStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link JavaScriptParser#labeledStmt}.
	 * @param ctx the parse tree
	 */
	void exitLabeledStmt(JavaScriptParser.LabeledStmtContext ctx);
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
	 * Enter a parse tree produced by the {@code YieldExpression}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterYieldExpression(JavaScriptParser.YieldExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code YieldExpression}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitYieldExpression(JavaScriptParser.YieldExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code BitAndExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterBitAndExpr(JavaScriptParser.BitAndExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code BitAndExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitBitAndExpr(JavaScriptParser.BitAndExprContext ctx);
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
	 * Enter a parse tree produced by the {@code BitOrExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterBitOrExpr(JavaScriptParser.BitOrExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code BitOrExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitBitOrExpr(JavaScriptParser.BitOrExprContext ctx);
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
	 * Enter a parse tree produced by the {@code NullishExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterNullishExpr(JavaScriptParser.NullishExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NullishExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitNullishExpr(JavaScriptParser.NullishExprContext ctx);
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
	 * Enter a parse tree produced by the {@code PostfixExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterPostfixExpr(JavaScriptParser.PostfixExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PostfixExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitPostfixExpr(JavaScriptParser.PostfixExprContext ctx);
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
	 * Enter a parse tree produced by the {@code ShiftExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterShiftExpr(JavaScriptParser.ShiftExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ShiftExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitShiftExpr(JavaScriptParser.ShiftExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code BitXorExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterBitXorExpr(JavaScriptParser.BitXorExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code BitXorExpr}
	 * labeled alternative in {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitBitXorExpr(JavaScriptParser.BitXorExprContext ctx);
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
	 * Enter a parse tree produced by the {@code ClassicForStmt}
	 * labeled alternative in {@link JavaScriptParser#loopStmt}.
	 * @param ctx the parse tree
	 */
	void enterClassicForStmt(JavaScriptParser.ClassicForStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ClassicForStmt}
	 * labeled alternative in {@link JavaScriptParser#loopStmt}.
	 * @param ctx the parse tree
	 */
	void exitClassicForStmt(JavaScriptParser.ClassicForStmtContext ctx);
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
	 * Enter a parse tree produced by the {@code ForVarDeclInit}
	 * labeled alternative in {@link JavaScriptParser#forInit}.
	 * @param ctx the parse tree
	 */
	void enterForVarDeclInit(JavaScriptParser.ForVarDeclInitContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ForVarDeclInit}
	 * labeled alternative in {@link JavaScriptParser#forInit}.
	 * @param ctx the parse tree
	 */
	void exitForVarDeclInit(JavaScriptParser.ForVarDeclInitContext ctx);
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
	 * Enter a parse tree produced by the {@code VarKeyword}
	 * labeled alternative in {@link JavaScriptParser#varKind}.
	 * @param ctx the parse tree
	 */
	void enterVarKeyword(JavaScriptParser.VarKeywordContext ctx);
	/**
	 * Exit a parse tree produced by the {@code VarKeyword}
	 * labeled alternative in {@link JavaScriptParser#varKind}.
	 * @param ctx the parse tree
	 */
	void exitVarKeyword(JavaScriptParser.VarKeywordContext ctx);
	/**
	 * Enter a parse tree produced by the {@code LetKeyword}
	 * labeled alternative in {@link JavaScriptParser#varKind}.
	 * @param ctx the parse tree
	 */
	void enterLetKeyword(JavaScriptParser.LetKeywordContext ctx);
	/**
	 * Exit a parse tree produced by the {@code LetKeyword}
	 * labeled alternative in {@link JavaScriptParser#varKind}.
	 * @param ctx the parse tree
	 */
	void exitLetKeyword(JavaScriptParser.LetKeywordContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ConstKeyword}
	 * labeled alternative in {@link JavaScriptParser#varKind}.
	 * @param ctx the parse tree
	 */
	void enterConstKeyword(JavaScriptParser.ConstKeywordContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ConstKeyword}
	 * labeled alternative in {@link JavaScriptParser#varKind}.
	 * @param ctx the parse tree
	 */
	void exitConstKeyword(JavaScriptParser.ConstKeywordContext ctx);
	/**
	 * Enter a parse tree produced by the {@code SwitchBlockStmt}
	 * labeled alternative in {@link JavaScriptParser#switchStmt}.
	 * @param ctx the parse tree
	 */
	void enterSwitchBlockStmt(JavaScriptParser.SwitchBlockStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code SwitchBlockStmt}
	 * labeled alternative in {@link JavaScriptParser#switchStmt}.
	 * @param ctx the parse tree
	 */
	void exitSwitchBlockStmt(JavaScriptParser.SwitchBlockStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code SwitchCaseClause}
	 * labeled alternative in {@link JavaScriptParser#switchCase}.
	 * @param ctx the parse tree
	 */
	void enterSwitchCaseClause(JavaScriptParser.SwitchCaseClauseContext ctx);
	/**
	 * Exit a parse tree produced by the {@code SwitchCaseClause}
	 * labeled alternative in {@link JavaScriptParser#switchCase}.
	 * @param ctx the parse tree
	 */
	void exitSwitchCaseClause(JavaScriptParser.SwitchCaseClauseContext ctx);
	/**
	 * Enter a parse tree produced by the {@code DefaultCaseClause}
	 * labeled alternative in {@link JavaScriptParser#defaultClause}.
	 * @param ctx the parse tree
	 */
	void enterDefaultCaseClause(JavaScriptParser.DefaultCaseClauseContext ctx);
	/**
	 * Exit a parse tree produced by the {@code DefaultCaseClause}
	 * labeled alternative in {@link JavaScriptParser#defaultClause}.
	 * @param ctx the parse tree
	 */
	void exitDefaultCaseClause(JavaScriptParser.DefaultCaseClauseContext ctx);
	/**
	 * Enter a parse tree produced by the {@code TryCatchStmt}
	 * labeled alternative in {@link JavaScriptParser#tryStmt}.
	 * @param ctx the parse tree
	 */
	void enterTryCatchStmt(JavaScriptParser.TryCatchStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code TryCatchStmt}
	 * labeled alternative in {@link JavaScriptParser#tryStmt}.
	 * @param ctx the parse tree
	 */
	void exitTryCatchStmt(JavaScriptParser.TryCatchStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code CatchClauseBlock}
	 * labeled alternative in {@link JavaScriptParser#catchClause}.
	 * @param ctx the parse tree
	 */
	void enterCatchClauseBlock(JavaScriptParser.CatchClauseBlockContext ctx);
	/**
	 * Exit a parse tree produced by the {@code CatchClauseBlock}
	 * labeled alternative in {@link JavaScriptParser#catchClause}.
	 * @param ctx the parse tree
	 */
	void exitCatchClauseBlock(JavaScriptParser.CatchClauseBlockContext ctx);
	/**
	 * Enter a parse tree produced by the {@code FinallyClauseBlock}
	 * labeled alternative in {@link JavaScriptParser#finallyClause}.
	 * @param ctx the parse tree
	 */
	void enterFinallyClauseBlock(JavaScriptParser.FinallyClauseBlockContext ctx);
	/**
	 * Exit a parse tree produced by the {@code FinallyClauseBlock}
	 * labeled alternative in {@link JavaScriptParser#finallyClause}.
	 * @param ctx the parse tree
	 */
	void exitFinallyClauseBlock(JavaScriptParser.FinallyClauseBlockContext ctx);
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
	 * Enter a parse tree produced by the {@code PropertyAccess}
	 * labeled alternative in {@link JavaScriptParser#accessSuffix}.
	 * @param ctx the parse tree
	 */
	void enterPropertyAccess(JavaScriptParser.PropertyAccessContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PropertyAccess}
	 * labeled alternative in {@link JavaScriptParser#accessSuffix}.
	 * @param ctx the parse tree
	 */
	void exitPropertyAccess(JavaScriptParser.PropertyAccessContext ctx);
	/**
	 * Enter a parse tree produced by the {@code CallAccess}
	 * labeled alternative in {@link JavaScriptParser#accessSuffix}.
	 * @param ctx the parse tree
	 */
	void enterCallAccess(JavaScriptParser.CallAccessContext ctx);
	/**
	 * Exit a parse tree produced by the {@code CallAccess}
	 * labeled alternative in {@link JavaScriptParser#accessSuffix}.
	 * @param ctx the parse tree
	 */
	void exitCallAccess(JavaScriptParser.CallAccessContext ctx);
	/**
	 * Enter a parse tree produced by the {@code DotAccess}
	 * labeled alternative in {@link JavaScriptParser#memberSuffix}.
	 * @param ctx the parse tree
	 */
	void enterDotAccess(JavaScriptParser.DotAccessContext ctx);
	/**
	 * Exit a parse tree produced by the {@code DotAccess}
	 * labeled alternative in {@link JavaScriptParser#memberSuffix}.
	 * @param ctx the parse tree
	 */
	void exitDotAccess(JavaScriptParser.DotAccessContext ctx);
	/**
	 * Enter a parse tree produced by the {@code IndexAccess}
	 * labeled alternative in {@link JavaScriptParser#memberSuffix}.
	 * @param ctx the parse tree
	 */
	void enterIndexAccess(JavaScriptParser.IndexAccessContext ctx);
	/**
	 * Exit a parse tree produced by the {@code IndexAccess}
	 * labeled alternative in {@link JavaScriptParser#memberSuffix}.
	 * @param ctx the parse tree
	 */
	void exitIndexAccess(JavaScriptParser.IndexAccessContext ctx);
	/**
	 * Enter a parse tree produced by {@link JavaScriptParser#constructorExpr}.
	 * @param ctx the parse tree
	 */
	void enterConstructorExpr(JavaScriptParser.ConstructorExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link JavaScriptParser#constructorExpr}.
	 * @param ctx the parse tree
	 */
	void exitConstructorExpr(JavaScriptParser.ConstructorExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link JavaScriptParser#arguments}.
	 * @param ctx the parse tree
	 */
	void enterArguments(JavaScriptParser.ArgumentsContext ctx);
	/**
	 * Exit a parse tree produced by {@link JavaScriptParser#arguments}.
	 * @param ctx the parse tree
	 */
	void exitArguments(JavaScriptParser.ArgumentsContext ctx);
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
	 * Enter a parse tree produced by the {@code SpreadArgument}
	 * labeled alternative in {@link JavaScriptParser#argument}.
	 * @param ctx the parse tree
	 */
	void enterSpreadArgument(JavaScriptParser.SpreadArgumentContext ctx);
	/**
	 * Exit a parse tree produced by the {@code SpreadArgument}
	 * labeled alternative in {@link JavaScriptParser#argument}.
	 * @param ctx the parse tree
	 */
	void exitSpreadArgument(JavaScriptParser.SpreadArgumentContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ValueArgument}
	 * labeled alternative in {@link JavaScriptParser#argument}.
	 * @param ctx the parse tree
	 */
	void enterValueArgument(JavaScriptParser.ValueArgumentContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ValueArgument}
	 * labeled alternative in {@link JavaScriptParser#argument}.
	 * @param ctx the parse tree
	 */
	void exitValueArgument(JavaScriptParser.ValueArgumentContext ctx);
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
	 * Enter a parse tree produced by the {@code ThisExpr}
	 * labeled alternative in {@link JavaScriptParser#primaryExpr}.
	 * @param ctx the parse tree
	 */
	void enterThisExpr(JavaScriptParser.ThisExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ThisExpr}
	 * labeled alternative in {@link JavaScriptParser#primaryExpr}.
	 * @param ctx the parse tree
	 */
	void exitThisExpr(JavaScriptParser.ThisExprContext ctx);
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
	 * Enter a parse tree produced by the {@code SpreadElement}
	 * labeled alternative in {@link JavaScriptParser#arrayElement}.
	 * @param ctx the parse tree
	 */
	void enterSpreadElement(JavaScriptParser.SpreadElementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code SpreadElement}
	 * labeled alternative in {@link JavaScriptParser#arrayElement}.
	 * @param ctx the parse tree
	 */
	void exitSpreadElement(JavaScriptParser.SpreadElementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ValueElement}
	 * labeled alternative in {@link JavaScriptParser#arrayElement}.
	 * @param ctx the parse tree
	 */
	void enterValueElement(JavaScriptParser.ValueElementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ValueElement}
	 * labeled alternative in {@link JavaScriptParser#arrayElement}.
	 * @param ctx the parse tree
	 */
	void exitValueElement(JavaScriptParser.ValueElementContext ctx);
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
	 * Enter a parse tree produced by the {@code SpreadProperty}
	 * labeled alternative in {@link JavaScriptParser#objectProperty}.
	 * @param ctx the parse tree
	 */
	void enterSpreadProperty(JavaScriptParser.SpreadPropertyContext ctx);
	/**
	 * Exit a parse tree produced by the {@code SpreadProperty}
	 * labeled alternative in {@link JavaScriptParser#objectProperty}.
	 * @param ctx the parse tree
	 */
	void exitSpreadProperty(JavaScriptParser.SpreadPropertyContext ctx);
	/**
	 * Enter a parse tree produced by the {@code MethodProperty}
	 * labeled alternative in {@link JavaScriptParser#objectProperty}.
	 * @param ctx the parse tree
	 */
	void enterMethodProperty(JavaScriptParser.MethodPropertyContext ctx);
	/**
	 * Exit a parse tree produced by the {@code MethodProperty}
	 * labeled alternative in {@link JavaScriptParser#objectProperty}.
	 * @param ctx the parse tree
	 */
	void exitMethodProperty(JavaScriptParser.MethodPropertyContext ctx);
	/**
	 * Enter a parse tree produced by the {@code KeyValueProperty}
	 * labeled alternative in {@link JavaScriptParser#objectProperty}.
	 * @param ctx the parse tree
	 */
	void enterKeyValueProperty(JavaScriptParser.KeyValuePropertyContext ctx);
	/**
	 * Exit a parse tree produced by the {@code KeyValueProperty}
	 * labeled alternative in {@link JavaScriptParser#objectProperty}.
	 * @param ctx the parse tree
	 */
	void exitKeyValueProperty(JavaScriptParser.KeyValuePropertyContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ShorthandProperty}
	 * labeled alternative in {@link JavaScriptParser#objectProperty}.
	 * @param ctx the parse tree
	 */
	void enterShorthandProperty(JavaScriptParser.ShorthandPropertyContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ShorthandProperty}
	 * labeled alternative in {@link JavaScriptParser#objectProperty}.
	 * @param ctx the parse tree
	 */
	void exitShorthandProperty(JavaScriptParser.ShorthandPropertyContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ComputedKey}
	 * labeled alternative in {@link JavaScriptParser#propertyName}.
	 * @param ctx the parse tree
	 */
	void enterComputedKey(JavaScriptParser.ComputedKeyContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ComputedKey}
	 * labeled alternative in {@link JavaScriptParser#propertyName}.
	 * @param ctx the parse tree
	 */
	void exitComputedKey(JavaScriptParser.ComputedKeyContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NamedKey}
	 * labeled alternative in {@link JavaScriptParser#propertyName}.
	 * @param ctx the parse tree
	 */
	void enterNamedKey(JavaScriptParser.NamedKeyContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NamedKey}
	 * labeled alternative in {@link JavaScriptParser#propertyName}.
	 * @param ctx the parse tree
	 */
	void exitNamedKey(JavaScriptParser.NamedKeyContext ctx);
	/**
	 * Enter a parse tree produced by the {@code StringKey}
	 * labeled alternative in {@link JavaScriptParser#propertyName}.
	 * @param ctx the parse tree
	 */
	void enterStringKey(JavaScriptParser.StringKeyContext ctx);
	/**
	 * Exit a parse tree produced by the {@code StringKey}
	 * labeled alternative in {@link JavaScriptParser#propertyName}.
	 * @param ctx the parse tree
	 */
	void exitStringKey(JavaScriptParser.StringKeyContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NumericKey}
	 * labeled alternative in {@link JavaScriptParser#propertyName}.
	 * @param ctx the parse tree
	 */
	void enterNumericKey(JavaScriptParser.NumericKeyContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NumericKey}
	 * labeled alternative in {@link JavaScriptParser#propertyName}.
	 * @param ctx the parse tree
	 */
	void exitNumericKey(JavaScriptParser.NumericKeyContext ctx);
	/**
	 * Enter a parse tree produced by {@link JavaScriptParser#identifierName}.
	 * @param ctx the parse tree
	 */
	void enterIdentifierName(JavaScriptParser.IdentifierNameContext ctx);
	/**
	 * Exit a parse tree produced by {@link JavaScriptParser#identifierName}.
	 * @param ctx the parse tree
	 */
	void exitIdentifierName(JavaScriptParser.IdentifierNameContext ctx);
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
	 * Enter a parse tree produced by the {@code ArrowFuncParen}
	 * labeled alternative in {@link JavaScriptParser#functionExpr}.
	 * @param ctx the parse tree
	 */
	void enterArrowFuncParen(JavaScriptParser.ArrowFuncParenContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ArrowFuncParen}
	 * labeled alternative in {@link JavaScriptParser#functionExpr}.
	 * @param ctx the parse tree
	 */
	void exitArrowFuncParen(JavaScriptParser.ArrowFuncParenContext ctx);
	/**
	 * Enter a parse tree produced by {@link JavaScriptParser#arrowBody}.
	 * @param ctx the parse tree
	 */
	void enterArrowBody(JavaScriptParser.ArrowBodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link JavaScriptParser#arrowBody}.
	 * @param ctx the parse tree
	 */
	void exitArrowBody(JavaScriptParser.ArrowBodyContext ctx);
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
	/**
	 * Enter a parse tree produced by {@link JavaScriptParser#parameter}.
	 * @param ctx the parse tree
	 */
	void enterParameter(JavaScriptParser.ParameterContext ctx);
	/**
	 * Exit a parse tree produced by {@link JavaScriptParser#parameter}.
	 * @param ctx the parse tree
	 */
	void exitParameter(JavaScriptParser.ParameterContext ctx);
	/**
	 * Enter a parse tree produced by {@link JavaScriptParser#restParameter}.
	 * @param ctx the parse tree
	 */
	void enterRestParameter(JavaScriptParser.RestParameterContext ctx);
	/**
	 * Exit a parse tree produced by {@link JavaScriptParser#restParameter}.
	 * @param ctx the parse tree
	 */
	void exitRestParameter(JavaScriptParser.RestParameterContext ctx);
	/**
	 * Enter a parse tree produced by {@link JavaScriptParser#yieldExpr}.
	 * @param ctx the parse tree
	 */
	void enterYieldExpr(JavaScriptParser.YieldExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link JavaScriptParser#yieldExpr}.
	 * @param ctx the parse tree
	 */
	void exitYieldExpr(JavaScriptParser.YieldExprContext ctx);
}