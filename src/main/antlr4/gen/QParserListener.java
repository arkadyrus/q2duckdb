// Generated from D:/dev/qtrans/src/main/antlr4/QParser.g4 by ANTLR 4.13.1
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link QParser}.
 */
public interface QParserListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link QParser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(QParser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link QParser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(QParser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link QParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatement(QParser.StatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link QParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatement(QParser.StatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link QParser#adverbExpression}.
	 * @param ctx the parse tree
	 */
	void enterAdverbExpression(QParser.AdverbExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link QParser#adverbExpression}.
	 * @param ctx the parse tree
	 */
	void exitAdverbExpression(QParser.AdverbExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link QParser#infixOp}.
	 * @param ctx the parse tree
	 */
	void enterInfixOp(QParser.InfixOpContext ctx);
	/**
	 * Exit a parse tree produced by {@link QParser#infixOp}.
	 * @param ctx the parse tree
	 */
	void exitInfixOp(QParser.InfixOpContext ctx);
	/**
	 * Enter a parse tree produced by {@link QParser#adverb}.
	 * @param ctx the parse tree
	 */
	void enterAdverb(QParser.AdverbContext ctx);
	/**
	 * Exit a parse tree produced by {@link QParser#adverb}.
	 * @param ctx the parse tree
	 */
	void exitAdverb(QParser.AdverbContext ctx);
	/**
	 * Enter a parse tree produced by {@link QParser#assignment}.
	 * @param ctx the parse tree
	 */
	void enterAssignment(QParser.AssignmentContext ctx);
	/**
	 * Exit a parse tree produced by {@link QParser#assignment}.
	 * @param ctx the parse tree
	 */
	void exitAssignment(QParser.AssignmentContext ctx);
	/**
	 * Enter a parse tree produced by {@link QParser#tableDefinition}.
	 * @param ctx the parse tree
	 */
	void enterTableDefinition(QParser.TableDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link QParser#tableDefinition}.
	 * @param ctx the parse tree
	 */
	void exitTableDefinition(QParser.TableDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link QParser#tableConstructor}.
	 * @param ctx the parse tree
	 */
	void enterTableConstructor(QParser.TableConstructorContext ctx);
	/**
	 * Exit a parse tree produced by {@link QParser#tableConstructor}.
	 * @param ctx the parse tree
	 */
	void exitTableConstructor(QParser.TableConstructorContext ctx);
	/**
	 * Enter a parse tree produced by {@link QParser#columnDefinitions}.
	 * @param ctx the parse tree
	 */
	void enterColumnDefinitions(QParser.ColumnDefinitionsContext ctx);
	/**
	 * Exit a parse tree produced by {@link QParser#columnDefinitions}.
	 * @param ctx the parse tree
	 */
	void exitColumnDefinitions(QParser.ColumnDefinitionsContext ctx);
	/**
	 * Enter a parse tree produced by {@link QParser#columnDefinition}.
	 * @param ctx the parse tree
	 */
	void enterColumnDefinition(QParser.ColumnDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link QParser#columnDefinition}.
	 * @param ctx the parse tree
	 */
	void exitColumnDefinition(QParser.ColumnDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link QParser#valueList}.
	 * @param ctx the parse tree
	 */
	void enterValueList(QParser.ValueListContext ctx);
	/**
	 * Exit a parse tree produced by {@link QParser#valueList}.
	 * @param ctx the parse tree
	 */
	void exitValueList(QParser.ValueListContext ctx);
	/**
	 * Enter a parse tree produced by {@link QParser#value}.
	 * @param ctx the parse tree
	 */
	void enterValue(QParser.ValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link QParser#value}.
	 * @param ctx the parse tree
	 */
	void exitValue(QParser.ValueContext ctx);
	/**
	 * Enter a parse tree produced by {@link QParser#asofJoinExpr}.
	 * @param ctx the parse tree
	 */
	void enterAsofJoinExpr(QParser.AsofJoinExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link QParser#asofJoinExpr}.
	 * @param ctx the parse tree
	 */
	void exitAsofJoinExpr(QParser.AsofJoinExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link QParser#symbolList}.
	 * @param ctx the parse tree
	 */
	void enterSymbolList(QParser.SymbolListContext ctx);
	/**
	 * Exit a parse tree produced by {@link QParser#symbolList}.
	 * @param ctx the parse tree
	 */
	void exitSymbolList(QParser.SymbolListContext ctx);
	/**
	 * Enter a parse tree produced by {@link QParser#query}.
	 * @param ctx the parse tree
	 */
	void enterQuery(QParser.QueryContext ctx);
	/**
	 * Exit a parse tree produced by {@link QParser#query}.
	 * @param ctx the parse tree
	 */
	void exitQuery(QParser.QueryContext ctx);
	/**
	 * Enter a parse tree produced by {@link QParser#selectList}.
	 * @param ctx the parse tree
	 */
	void enterSelectList(QParser.SelectListContext ctx);
	/**
	 * Exit a parse tree produced by {@link QParser#selectList}.
	 * @param ctx the parse tree
	 */
	void exitSelectList(QParser.SelectListContext ctx);
	/**
	 * Enter a parse tree produced by {@link QParser#updateStmt}.
	 * @param ctx the parse tree
	 */
	void enterUpdateStmt(QParser.UpdateStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link QParser#updateStmt}.
	 * @param ctx the parse tree
	 */
	void exitUpdateStmt(QParser.UpdateStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link QParser#deleteStmt}.
	 * @param ctx the parse tree
	 */
	void enterDeleteStmt(QParser.DeleteStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link QParser#deleteStmt}.
	 * @param ctx the parse tree
	 */
	void exitDeleteStmt(QParser.DeleteStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link QParser#aggregations}.
	 * @param ctx the parse tree
	 */
	void enterAggregations(QParser.AggregationsContext ctx);
	/**
	 * Exit a parse tree produced by {@link QParser#aggregations}.
	 * @param ctx the parse tree
	 */
	void exitAggregations(QParser.AggregationsContext ctx);
	/**
	 * Enter a parse tree produced by {@link QParser#aggregation}.
	 * @param ctx the parse tree
	 */
	void enterAggregation(QParser.AggregationContext ctx);
	/**
	 * Exit a parse tree produced by {@link QParser#aggregation}.
	 * @param ctx the parse tree
	 */
	void exitAggregation(QParser.AggregationContext ctx);
	/**
	 * Enter a parse tree produced by {@link QParser#groupColumns}.
	 * @param ctx the parse tree
	 */
	void enterGroupColumns(QParser.GroupColumnsContext ctx);
	/**
	 * Exit a parse tree produced by {@link QParser#groupColumns}.
	 * @param ctx the parse tree
	 */
	void exitGroupColumns(QParser.GroupColumnsContext ctx);
	/**
	 * Enter a parse tree produced by {@link QParser#groupColumn}.
	 * @param ctx the parse tree
	 */
	void enterGroupColumn(QParser.GroupColumnContext ctx);
	/**
	 * Exit a parse tree produced by {@link QParser#groupColumn}.
	 * @param ctx the parse tree
	 */
	void exitGroupColumn(QParser.GroupColumnContext ctx);
	/**
	 * Enter a parse tree produced by {@link QParser#tableExpr}.
	 * @param ctx the parse tree
	 */
	void enterTableExpr(QParser.TableExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link QParser#tableExpr}.
	 * @param ctx the parse tree
	 */
	void exitTableExpr(QParser.TableExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link QParser#joinOp}.
	 * @param ctx the parse tree
	 */
	void enterJoinOp(QParser.JoinOpContext ctx);
	/**
	 * Exit a parse tree produced by {@link QParser#joinOp}.
	 * @param ctx the parse tree
	 */
	void exitJoinOp(QParser.JoinOpContext ctx);
	/**
	 * Enter a parse tree produced by {@link QParser#tableName}.
	 * @param ctx the parse tree
	 */
	void enterTableName(QParser.TableNameContext ctx);
	/**
	 * Exit a parse tree produced by {@link QParser#tableName}.
	 * @param ctx the parse tree
	 */
	void exitTableName(QParser.TableNameContext ctx);
	/**
	 * Enter a parse tree produced by {@link QParser#whereClause}.
	 * @param ctx the parse tree
	 */
	void enterWhereClause(QParser.WhereClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link QParser#whereClause}.
	 * @param ctx the parse tree
	 */
	void exitWhereClause(QParser.WhereClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link QParser#condition}.
	 * @param ctx the parse tree
	 */
	void enterCondition(QParser.ConditionContext ctx);
	/**
	 * Exit a parse tree produced by {@link QParser#condition}.
	 * @param ctx the parse tree
	 */
	void exitCondition(QParser.ConditionContext ctx);
	/**
	 * Enter a parse tree produced by {@link QParser#conditionalExpr}.
	 * @param ctx the parse tree
	 */
	void enterConditionalExpr(QParser.ConditionalExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link QParser#conditionalExpr}.
	 * @param ctx the parse tree
	 */
	void exitConditionalExpr(QParser.ConditionalExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code withinExpr}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterWithinExpr(QParser.WithinExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code withinExpr}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitWithinExpr(QParser.WithinExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code powerExpr}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterPowerExpr(QParser.PowerExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code powerExpr}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitPowerExpr(QParser.PowerExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code addSubExpr}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterAddSubExpr(QParser.AddSubExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code addSubExpr}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitAddSubExpr(QParser.AddSubExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code qFunctionCall}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterQFunctionCall(QParser.QFunctionCallContext ctx);
	/**
	 * Exit a parse tree produced by the {@code qFunctionCall}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitQFunctionCall(QParser.QFunctionCallContext ctx);
	/**
	 * Enter a parse tree produced by the {@code conditionalExpression}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterConditionalExpression(QParser.ConditionalExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code conditionalExpression}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitConditionalExpression(QParser.ConditionalExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code inExpr}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterInExpr(QParser.InExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code inExpr}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitInExpr(QParser.InExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code atomExpr}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterAtomExpr(QParser.AtomExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code atomExpr}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitAtomExpr(QParser.AtomExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code orExpr}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterOrExpr(QParser.OrExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code orExpr}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitOrExpr(QParser.OrExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code mulDivModExpr}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterMulDivModExpr(QParser.MulDivModExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code mulDivModExpr}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitMulDivModExpr(QParser.MulDivModExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code xorExpr}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterXorExpr(QParser.XorExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code xorExpr}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitXorExpr(QParser.XorExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code dotAccessExpr}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterDotAccessExpr(QParser.DotAccessExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code dotAccessExpr}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitDotAccessExpr(QParser.DotAccessExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code negateExpr}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterNegateExpr(QParser.NegateExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code negateExpr}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitNegateExpr(QParser.NegateExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code notExpr}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterNotExpr(QParser.NotExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code notExpr}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitNotExpr(QParser.NotExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code functionCallExpr}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterFunctionCallExpr(QParser.FunctionCallExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code functionCallExpr}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitFunctionCallExpr(QParser.FunctionCallExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code likeExpr}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterLikeExpr(QParser.LikeExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code likeExpr}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitLikeExpr(QParser.LikeExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code equalityExpr}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterEqualityExpr(QParser.EqualityExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code equalityExpr}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitEqualityExpr(QParser.EqualityExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code compareExpr}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterCompareExpr(QParser.CompareExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code compareExpr}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitCompareExpr(QParser.CompareExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code andExpr}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterAndExpr(QParser.AndExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code andExpr}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitAndExpr(QParser.AndExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link QParser#atom}.
	 * @param ctx the parse tree
	 */
	void enterAtom(QParser.AtomContext ctx);
	/**
	 * Exit a parse tree produced by {@link QParser#atom}.
	 * @param ctx the parse tree
	 */
	void exitAtom(QParser.AtomContext ctx);
	/**
	 * Enter a parse tree produced by {@link QParser#lambda}.
	 * @param ctx the parse tree
	 */
	void enterLambda(QParser.LambdaContext ctx);
	/**
	 * Exit a parse tree produced by {@link QParser#lambda}.
	 * @param ctx the parse tree
	 */
	void exitLambda(QParser.LambdaContext ctx);
	/**
	 * Enter a parse tree produced by {@link QParser#lambdaBody}.
	 * @param ctx the parse tree
	 */
	void enterLambdaBody(QParser.LambdaBodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link QParser#lambdaBody}.
	 * @param ctx the parse tree
	 */
	void exitLambdaBody(QParser.LambdaBodyContext ctx);
	/**
	 * Enter a parse tree produced by {@link QParser#simpleList}.
	 * @param ctx the parse tree
	 */
	void enterSimpleList(QParser.SimpleListContext ctx);
	/**
	 * Exit a parse tree produced by {@link QParser#simpleList}.
	 * @param ctx the parse tree
	 */
	void exitSimpleList(QParser.SimpleListContext ctx);
	/**
	 * Enter a parse tree produced by {@link QParser#argumentList}.
	 * @param ctx the parse tree
	 */
	void enterArgumentList(QParser.ArgumentListContext ctx);
	/**
	 * Exit a parse tree produced by {@link QParser#argumentList}.
	 * @param ctx the parse tree
	 */
	void exitArgumentList(QParser.ArgumentListContext ctx);
}