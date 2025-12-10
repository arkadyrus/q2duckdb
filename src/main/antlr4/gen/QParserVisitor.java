// Generated from D:/dev/qtrans/src/main/antlr4/QParser.g4 by ANTLR 4.13.1
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link QParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface QParserVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link QParser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(QParser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link QParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatement(QParser.StatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link QParser#adverbExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAdverbExpression(QParser.AdverbExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link QParser#infixOp}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInfixOp(QParser.InfixOpContext ctx);
	/**
	 * Visit a parse tree produced by {@link QParser#adverb}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAdverb(QParser.AdverbContext ctx);
	/**
	 * Visit a parse tree produced by {@link QParser#assignment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignment(QParser.AssignmentContext ctx);
	/**
	 * Visit a parse tree produced by {@link QParser#tableDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTableDefinition(QParser.TableDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link QParser#tableConstructor}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTableConstructor(QParser.TableConstructorContext ctx);
	/**
	 * Visit a parse tree produced by {@link QParser#columnDefinitions}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitColumnDefinitions(QParser.ColumnDefinitionsContext ctx);
	/**
	 * Visit a parse tree produced by {@link QParser#columnDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitColumnDefinition(QParser.ColumnDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link QParser#valueList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValueList(QParser.ValueListContext ctx);
	/**
	 * Visit a parse tree produced by {@link QParser#value}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValue(QParser.ValueContext ctx);
	/**
	 * Visit a parse tree produced by {@link QParser#asofJoinExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAsofJoinExpr(QParser.AsofJoinExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link QParser#symbolList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSymbolList(QParser.SymbolListContext ctx);
	/**
	 * Visit a parse tree produced by {@link QParser#query}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitQuery(QParser.QueryContext ctx);
	/**
	 * Visit a parse tree produced by {@link QParser#selectList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSelectList(QParser.SelectListContext ctx);
	/**
	 * Visit a parse tree produced by {@link QParser#updateStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUpdateStmt(QParser.UpdateStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link QParser#deleteStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeleteStmt(QParser.DeleteStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link QParser#aggregations}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAggregations(QParser.AggregationsContext ctx);
	/**
	 * Visit a parse tree produced by {@link QParser#aggregation}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAggregation(QParser.AggregationContext ctx);
	/**
	 * Visit a parse tree produced by {@link QParser#groupColumns}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGroupColumns(QParser.GroupColumnsContext ctx);
	/**
	 * Visit a parse tree produced by {@link QParser#groupColumn}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGroupColumn(QParser.GroupColumnContext ctx);
	/**
	 * Visit a parse tree produced by {@link QParser#tableExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTableExpr(QParser.TableExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link QParser#joinOp}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitJoinOp(QParser.JoinOpContext ctx);
	/**
	 * Visit a parse tree produced by {@link QParser#tableName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTableName(QParser.TableNameContext ctx);
	/**
	 * Visit a parse tree produced by {@link QParser#whereClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWhereClause(QParser.WhereClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link QParser#condition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCondition(QParser.ConditionContext ctx);
	/**
	 * Visit a parse tree produced by {@link QParser#conditionalExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConditionalExpr(QParser.ConditionalExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code withinExpr}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWithinExpr(QParser.WithinExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code powerExpr}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPowerExpr(QParser.PowerExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code addSubExpr}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAddSubExpr(QParser.AddSubExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code qFunctionCall}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitQFunctionCall(QParser.QFunctionCallContext ctx);
	/**
	 * Visit a parse tree produced by the {@code conditionalExpression}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConditionalExpression(QParser.ConditionalExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code inExpr}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInExpr(QParser.InExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code atomExpr}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAtomExpr(QParser.AtomExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code orExpr}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOrExpr(QParser.OrExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code mulDivModExpr}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMulDivModExpr(QParser.MulDivModExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code xorExpr}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitXorExpr(QParser.XorExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code dotAccessExpr}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDotAccessExpr(QParser.DotAccessExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code negateExpr}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNegateExpr(QParser.NegateExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code notExpr}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNotExpr(QParser.NotExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code functionCallExpr}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionCallExpr(QParser.FunctionCallExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code likeExpr}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLikeExpr(QParser.LikeExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code equalityExpr}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEqualityExpr(QParser.EqualityExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code compareExpr}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCompareExpr(QParser.CompareExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code andExpr}
	 * labeled alternative in {@link QParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAndExpr(QParser.AndExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link QParser#atom}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAtom(QParser.AtomContext ctx);
	/**
	 * Visit a parse tree produced by {@link QParser#lambda}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLambda(QParser.LambdaContext ctx);
	/**
	 * Visit a parse tree produced by {@link QParser#lambdaBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLambdaBody(QParser.LambdaBodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link QParser#simpleList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSimpleList(QParser.SimpleListContext ctx);
	/**
	 * Visit a parse tree produced by {@link QParser#argumentList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArgumentList(QParser.ArgumentListContext ctx);
}