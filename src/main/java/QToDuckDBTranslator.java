import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;
import java.util.*;
import java.util.stream.Collectors;

public class QToDuckDBTranslator extends QParserBaseVisitor<String> {

    private final Map<String, String> functionMapping = new HashMap<>();
    private final Map<String, String> windowFunctionMapping = new HashMap<>();
    private final Set<String> temporalFunctions = new HashSet<>();
    private final Map<String, String> typeMapping = new HashMap<>();

    // Configuration flags
    private boolean generateComments = true;
    private boolean useTableAlias = true;
    private int indentLevel = 0;

    public QToDuckDBTranslator() {
        initMappings();
    }

    public void setGenerateComments(boolean generate) {
        this.generateComments = generate;
    }

    private void initMappings() {
        // Aggregation functions
        functionMapping.put("avg", "AVG");
        functionMapping.put("sum", "SUM");
        functionMapping.put("count", "COUNT");
        functionMapping.put("max", "MAX");
        functionMapping.put("min", "MIN");
        functionMapping.put("first", "FIRST");
        functionMapping.put("last", "LAST");
        functionMapping.put("med", "MEDIAN");
        functionMapping.put("dev", "STDDEV");
        functionMapping.put("var", "VARIANCE");
        functionMapping.put("prd", "PRODUCT");
        functionMapping.put("wavg", "AVG");

        // Math functions
        functionMapping.put("abs", "ABS");
        functionMapping.put("sqrt", "SQRT");
        functionMapping.put("exp", "EXP");
        functionMapping.put("log", "LN");
        functionMapping.put("log10", "LOG10");
        functionMapping.put("floor", "FLOOR");
        functionMapping.put("ceiling", "CEIL");
        functionMapping.put("ceil", "CEIL");
        functionMapping.put("round", "ROUND");
        functionMapping.put("signum", "SIGN");
        functionMapping.put("reciprocal", "1.0/");
        functionMapping.put("sin", "SIN");
        functionMapping.put("cos", "COS");
        functionMapping.put("tan", "TAN");
        functionMapping.put("asin", "ASIN");
        functionMapping.put("acos", "ACOS");
        functionMapping.put("atan", "ATAN");

        // String functions
        functionMapping.put("upper", "UPPER");
        functionMapping.put("lower", "LOWER");
        functionMapping.put("reverse", "REVERSE");
        functionMapping.put("trim", "TRIM");
        functionMapping.put("ltrim", "LTRIM");
        functionMapping.put("rtrim", "RTRIM");
        functionMapping.put("ss", "POSITION");
        functionMapping.put("like", "LIKE");
        functionMapping.put("raze", "STRING_AGG");
        functionMapping.put("ssr", "REPLACE");

        // Null handling
        functionMapping.put("null", "NULL");
        functionMapping.put("fills", "COALESCE");
        functionMapping.put("coalesce", "COALESCE");

        // Date/Time functions
        functionMapping.put("year", "YEAR");
        functionMapping.put("month", "MONTH");
        functionMapping.put("week", "WEEK");
        functionMapping.put("day", "DAY");
        functionMapping.put("hour", "HOUR");
        functionMapping.put("minute", "MINUTE");
        functionMapping.put("second", "SECOND");
        functionMapping.put("date", "DATE");
        functionMapping.put("time", "TIME");

        temporalFunctions.addAll(Arrays.asList(
                "year", "month", "week", "day", "hour", "minute", "second"
        ));

        // Window/Moving functions
        windowFunctionMapping.put("mavg", "AVG");
        windowFunctionMapping.put("msum", "SUM");
        windowFunctionMapping.put("mcount", "COUNT");
        windowFunctionMapping.put("mmax", "MAX");
        windowFunctionMapping.put("mmin", "MIN");
        windowFunctionMapping.put("mdev", "STDDEV");
        windowFunctionMapping.put("mvar", "VARIANCE");
        windowFunctionMapping.put("sums", "SUM");
        windowFunctionMapping.put("prds", "PRODUCT");
        windowFunctionMapping.put("maxs", "MAX");
        windowFunctionMapping.put("mins", "MIN");

        // List functions
        functionMapping.put("distinct", "DISTINCT");
        functionMapping.put("asc", "ASC");
        functionMapping.put("desc", "DESC");
        functionMapping.put("rank", "RANK");
        functionMapping.put("iasc", "ROW_NUMBER");
        functionMapping.put("idesc", "ROW_NUMBER");
        functionMapping.put("group", "GROUP_CONCAT");
        functionMapping.put("ungroup", "UNNEST");

        // Statistical functions
        functionMapping.put("cor", "CORR");
        functionMapping.put("cov", "COVAR_POP");
        functionMapping.put("scov", "COVAR_SAMP");

        // Conditional & Boolean
        functionMapping.put("all", "BOOL_AND");
        functionMapping.put("any", "BOOL_OR");

        // Special Q functions
        functionMapping.put("differ", "LAG");
        functionMapping.put("prev", "LAG");
        functionMapping.put("next", "LEAD");
        functionMapping.put("deltas", "LAG");
        functionMapping.put("ratios", "LAG");
        functionMapping.put("rand", "RANDOM");
        functionMapping.put("randn", "RANDOM");

        // Type mapping
        typeMapping.put("int", "INTEGER");
        typeMapping.put("long", "BIGINT");
        typeMapping.put("float", "DOUBLE");
        typeMapping.put("real", "DOUBLE");
        typeMapping.put("short", "SMALLINT");
        typeMapping.put("byte", "TINYINT");
        typeMapping.put("boolean", "BOOLEAN");
        typeMapping.put("string", "VARCHAR");
    }

    @Override
    public String visitProgram(QParser.ProgramContext ctx) {
        StringBuilder result = new StringBuilder();
        for (QParser.StatementContext stmt : ctx.statement()) {
            String translated = visit(stmt);
            if (translated != null && !translated.isEmpty()) {
                result.append(translated);
                if (!translated.trim().endsWith(";")) {
                    result.append(";");
                }
                result.append("\n");
            }
        }
        return result.toString();
    }

    @Override
    public String visitAdverbExpression(QParser.AdverbExpressionContext ctx) {
        String adverb = ctx.adverb().getText();
        List<String> values = parseAdverbValueList(ctx.valueList());

        if (ctx.infixOp() != null) {
            // Infix operator: (+) scan 1 2 3
            String op = ctx.infixOp().op.getText();
            return translateInfixAdverb(op, adverb, values);
        } else if (ctx.IDENTIFIER() != null) {
            // Function: fills 1 0N 3
            String func = ctx.IDENTIFIER().getText();
            return translateFunctionAdverb(func, adverb, values);
        }

        return "-- Adverb expression not fully supported";
    }

    @Override
    public String visitFunctionWithValueList(QParser.FunctionWithValueListContext ctx) {
        String func = ctx.IDENTIFIER().getText();
        List<String> values = parseAdverbValueList(ctx.valueList());

        if (func.equals("fills")) {
            if (generateComments) {
                return "-- Forward fill nulls\n" + generateFillsQuery(values);
            }
            return generateFillsQuery(values);
        }

        return "-- Function " + func + " with value list not supported";
    }

    private String translateInfixAdverb(String op, String adverb, List<String> values) {
        String valuesStr = String.join(", ", values);

        // Map operator
        String sqlFunc = switch (op) {
            case "+" -> "SUM";
            case "*" -> "PRODUCT";
            case "&" -> "BOOL_AND";
            case "|" -> "BOOL_OR";
            default -> op;
        };

        if (adverb.equals("scan")) {
            // Cumulative: (+) scan 1 2 3 → cumulative sum
            if (generateComments) {
                return "-- Scan (cumulative " + sqlFunc.toLowerCase() + ")\n" +
                        "SELECT " + sqlFunc + "(value) OVER (ORDER BY idx) " +
                        "FROM (VALUES " + formatValuesWithIndex(values) + ") AS t(idx, value)";
            }
            return "SELECT " + sqlFunc + "(value) OVER (ORDER BY idx) " +
                    "FROM (VALUES " + formatValuesWithIndex(values) + ") AS t(idx, value)";
        } else if (adverb.equals("over")) {
            // Reduction: (*) over 1 2 3 4 5 → 120 (product)
            if (generateComments) {
                return "-- Over (reduction with " + op + ")\n" +
                        "SELECT " + sqlFunc + "(value) FROM (VALUES " +
                        formatValuesSimple(values) + ") AS t(value)";
            }
            return "SELECT " + sqlFunc + "(value) FROM (VALUES " +
                    formatValuesSimple(values) + ") AS t(value)";
        }

        return "-- Adverb " + adverb + " not supported for operator " + op;
    }

    private String translateFunctionAdverb(String func, String adverb, List<String> values) {
        if (func.equals("fills")) {
            // fills: forward fill nulls
            if (generateComments) {
                return "-- Forward fill nulls\n" + generateFillsQuery(values);
            }
            return generateFillsQuery(values);
        }

        return "-- Function " + func + " with adverb " + adverb + " not fully supported";
    }

    private String generateFillsQuery(List<String> values) {
        // Convert to SELECT with COALESCE and window function
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT COALESCE(value, ");
        sql.append("LAST_VALUE(value IGNORE NULLS) OVER (ORDER BY idx)) AS filled_value\n");
        sql.append("FROM (VALUES ");
        sql.append(formatValuesWithIndex(values));
        sql.append(") AS t(idx, value)");
        return sql.toString();
    }

    private String formatValuesWithIndex(List<String> values) {
        List<String> formatted = new ArrayList<>();
        for (int i = 0; i < values.size(); i++) {
            formatted.add("(" + (i + 1) + ", " + values.get(i) + ")");
        }
        return String.join(", ", formatted);
    }

    private String formatValuesSimple(List<String> values) {
        return values.stream()
                .map(v -> "(" + v + ")")
                .collect(Collectors.joining(", "));
    }

    private List<String> parseAdverbValueList(QParser.ValueListContext valueList) {
        List<String> values = new ArrayList<>();
        if (valueList.value() != null) {
            for (QParser.ValueContext value : valueList.value()) {
                // Handle SYMBOL_LIST specially
                if (value.SYMBOL_LIST() != null) {
                    String symList = value.SYMBOL_LIST().getText().substring(1); // Remove leading `
                    String[] symbols = symList.split("`");
                    for (String sym : symbols) {
                        if (!sym.isEmpty()) {
                            values.add("'" + sym + "'");
                        }
                    }
                } else {
                    values.add(formatValue(value));
                }
            }
        }
        return values;
    }

    @Override
    public String visitTableDefinition(QParser.TableDefinitionContext ctx) {
        String tableName = ctx.IDENTIFIER().getText();
        List<ColumnInfo> columns = parseColumns(ctx.tableConstructor().columnDefinitions());

        StringBuilder sql = new StringBuilder();

        if (generateComments) {
            sql.append("-- Creating table: ").append(tableName).append("\n");
        }

        sql.append("CREATE TABLE ").append(tableName).append(" (\n");
        sql.append(columns.stream()
                .map(col -> "  " + col.name + " " + col.type)
                .collect(Collectors.joining(",\n")));
        sql.append("\n)");

        // Generate INSERT
        int numRows = columns.get(0).values.size();
        if (numRows > 0) {
            sql.append(";\n");
            if (generateComments) {
                sql.append("-- Inserting ").append(numRows).append(" rows\n");
            }
            sql.append("INSERT INTO ").append(tableName).append(" VALUES\n");

            List<String> rows = new ArrayList<>();
            for (int i = 0; i < numRows; i++) {
                List<String> rowValues = new ArrayList<>();
                for (ColumnInfo col : columns) {
                    rowValues.add(col.values.get(i));
                }
                rows.add("  (" + String.join(", ", rowValues) + ")");
            }
            sql.append(String.join(",\n", rows));
        }

        return sql.toString();
    }

    private List<ColumnInfo> parseColumns(QParser.ColumnDefinitionsContext ctx) {
        List<ColumnInfo> columns = new ArrayList<>();
        for (QParser.ColumnDefinitionContext colDef : ctx.columnDefinition()) {
            ColumnInfo col = new ColumnInfo();
            col.name = colDef.IDENTIFIER().getText();
            col.values = parseValueList(colDef.valueList());
            col.type = inferTypeFromValues(col.values);
            columns.add(col);
        }
        return columns;
    }

    private List<String> parseValueList(QParser.ValueListContext valueList) {
        List<String> values = new ArrayList<>();
        if (valueList.value() != null) {
            for (QParser.ValueContext value : valueList.value()) {
                // Handle SYMBOL_LIST: split `a`b`c into individual symbols
                if (value.SYMBOL_LIST() != null) {
                    String symList = value.SYMBOL_LIST().getText().substring(1); // Remove leading `
                    String[] symbols = symList.split("`");
                    for (String sym : symbols) {
                        if (!sym.isEmpty()) {
                            values.add("'" + sym + "'");
                        }
                    }
                } else {
                    values.add(formatValue(value));
                }
            }
        }
        return values;
    }

    private String formatValue(QParser.ValueContext value) {
        if (value.TIME() != null) return "TIME '" + value.TIME().getText() + "'";
        if (value.DATE() != null) return "DATE '" + value.DATE().getText() + "'";
        if (value.DATETIME() != null) {
            return "TIMESTAMP '" + value.DATETIME().getText().replace("D", " ") + "'";
        }
        if (value.STRING() != null) return value.STRING().getText();
        if (value.SYMBOL() != null) {
            String sym = value.SYMBOL().getText();
            return "'" + (sym.length() > 1 ? sym.substring(1) : "") + "'";
        }
        if (value.SYMBOL_LIST() != null) {
            // Return first symbol from list (shouldn't normally reach here in well-structured code)
            String symList = value.SYMBOL_LIST().getText().substring(1);
            String[] symbols = symList.split("`");
            return "'" + (symbols.length > 0 && !symbols[0].isEmpty() ? symbols[0] : "") + "'";
        }
        if (value.FLOAT_LIT() != null) return value.FLOAT_LIT().getText().replace("f", "");
        if (value.LONG_LIT() != null) return value.LONG_LIT().getText().replace("j", "");
        if (value.INT_LIT() != null) return value.INT_LIT().getText().replace("i", "");
        if (value.SHORT_LIT() != null) return value.SHORT_LIT().getText().replace("h", "");
        if (value.NUMBER() != null) return value.NUMBER().getText();
        if (value.NULL_VALUE() != null) return "NULL";
        if (value.IDENTIFIER() != null) return value.IDENTIFIER().getText();
        return "NULL";
    }

    private String inferTypeFromValues(List<String> values) {
        if (values.isEmpty()) return "VARCHAR";

        String first = values.get(0);
        if (first.startsWith("TIME")) return "TIME";
        if (first.startsWith("DATE '2")) return "DATE";
        if (first.startsWith("TIMESTAMP")) return "TIMESTAMP";
        if (first.startsWith("'")) return "VARCHAR";
        if (first.contains(".")) return "DOUBLE";

        return "BIGINT";
    }

    @Override
    public String visitAsofJoinExpr(QParser.AsofJoinExprContext ctx) {
        List<String> joinKeys = new ArrayList<>();

        // Parse symbol list - can contain SYMBOL or SYMBOL_LIST tokens
        for (ParseTree child : ctx.symbolList().children) {
            String text = child.getText();
            if (text.startsWith("`")) {
                // Remove leading backtick and split by backticks
                String cleaned = text.substring(1);
                if (cleaned.contains("`")) {
                    // SYMBOL_LIST: `a`b`c
                    String[] parts = cleaned.split("`");
                    for (String part : parts) {
                        if (!part.isEmpty()) {
                            joinKeys.add(part);
                        }
                    }
                } else {
                    // Single SYMBOL: `a
                    joinKeys.add(cleaned);
                }
            }
        }

        String leftTable = ctx.IDENTIFIER(0).getText();
        String rightTable = ctx.IDENTIFIER(1).getText();

        StringBuilder sql = new StringBuilder();
        if (generateComments) {
            sql.append("-- ASOF JOIN on keys: ").append(String.join(", ", joinKeys)).append("\n");
        }

        sql.append("SELECT ").append(leftTable).append(".*");
        sql.append(", ").append(rightTable).append(".*");
        sql.append(" FROM ").append(leftTable);
        sql.append(" ASOF LEFT JOIN ").append(rightTable);
        sql.append(" ON ");

        sql.append(joinKeys.stream()
                .map(key -> leftTable + "." + key + " >= " + rightTable + "." + key)
                .collect(Collectors.joining(" AND ")));

        return sql.toString();
    }

    @Override
    public String visitQuery(QParser.QueryContext ctx) {
        StringBuilder sql = new StringBuilder("SELECT ");

        if (ctx.DISTINCT() != null) {
            sql.append("DISTINCT ");
        }

        // Select list
        QParser.SelectListContext selectList = ctx.selectList();
        if (selectList != null && selectList.aggregations() != null) {
            sql.append(selectList.aggregations().aggregation().stream()
                    .map(this::visitAggregation)
                    .collect(Collectors.joining(", ")));
        } else {
            sql.append("*");
        }

        // FROM
        sql.append(" FROM ").append(visitTableExpr(ctx.tableExpr()));

        // WHERE
        if (ctx.whereClause() != null) {
            sql.append(" WHERE ");
            sql.append(ctx.whereClause().condition().stream()
                    .map(c -> visit(c.expression()))
                    .collect(Collectors.joining(" AND ")));
        }

        // GROUP BY
        if (ctx.groupColumns() != null) {
            sql.append(" GROUP BY ");
            sql.append(ctx.groupColumns().groupColumn().stream()
                    .map(c -> visit(c.expression()))
                    .collect(Collectors.joining(", ")));
        }

        return sql.toString();
    }

    @Override
    public String visitTableExpr(QParser.TableExprContext ctx) {
        if (ctx.joinOp() != null) {
            return ctx.tableName(0).getText() + " " +
                    translateJoin(ctx.joinOp().getText()) + " " +
                    ctx.tableName(1).getText();
        }
        if (ctx.tableConstructor() != null) {
            // Inline table constructor - create a subquery
            return visitTableConstructor(ctx.tableConstructor());
        }
        if (ctx.query() != null) {
            return "(" + visit(ctx.query()) + ")";
        }
        return ctx.tableName(0).getText();
    }

    @Override
    public String visitTableConstructor(QParser.TableConstructorContext ctx) {
        // For inline tables in FROM clause, create VALUES clause
        List<ColumnInfo> columns = parseColumns(ctx.columnDefinitions());

        StringBuilder sql = new StringBuilder("(VALUES ");

        int numRows = columns.get(0).values.size();
        List<String> rows = new ArrayList<>();
        for (int i = 0; i < numRows; i++) {
            List<String> rowValues = new ArrayList<>();
            for (ColumnInfo col : columns) {
                rowValues.add(col.values.get(i));
            }
            rows.add("(" + String.join(", ", rowValues) + ")");
        }
        sql.append(String.join(", ", rows));
        sql.append(") AS t(");
        sql.append(columns.stream().map(c -> c.name).collect(Collectors.joining(", ")));
        sql.append(")");

        return sql.toString();
    }

    private String translateJoin(String qJoin) {
        Map<String, String> joins = Map.of(
                "ij", "INNER JOIN",
                "lj", "LEFT JOIN",
                "uj", "FULL OUTER JOIN",
                "aj", "ASOF JOIN",
                "asof", "ASOF JOIN"
        );
        return joins.getOrDefault(qJoin, "JOIN");
    }

    @Override
    public String visitUpdateStmt(QParser.UpdateStmtContext ctx) {
        StringBuilder sql = new StringBuilder();

        // Handle table expression
        String tableExpr = visitTableExpr(ctx.tableExpr());

        // Check if this is a fills operation
        boolean hasFills = ctx.aggregations().aggregation().stream()
                .anyMatch(agg -> agg.getText().startsWith("fills"));

        if (tableExpr.startsWith("(") || hasFills) {
            // For inline tables or fills operations, convert to a SELECT

            // Get all columns from the table constructor
            if (ctx.tableExpr().tableConstructor() != null) {
                List<ColumnInfo> columns = parseColumns(ctx.tableExpr().tableConstructor().columnDefinitions());

                // Build map of columns that need fills transformation
                Map<String, String> fillsColumns = new HashMap<>();

                // Process aggregations to find fills operations
                for (QParser.AggregationContext agg : ctx.aggregations().aggregation()) {
                    String aggText = agg.getText();

                    // Check for fills function: fills c2 or fillsc2
                    if (aggText.startsWith("fills")) {
                        // Extract column name after "fills"
                        String columnName = aggText.substring(5); // Remove "fills"

                        // Store the transformation for this column
                        fillsColumns.put(columnName,
                                "COALESCE(" + columnName + ", LAST_VALUE(" + columnName +
                                        " IGNORE NULLS) OVER (ORDER BY __rownum)) AS " + columnName);
                    }
                }

                if (!fillsColumns.isEmpty()) {
                    // Need to add ROW_NUMBER for fills operations
                    sql.append("SELECT ");

                    // Generate SELECT items in the original column order
                    List<String> selectItems = new ArrayList<>();
                    for (ColumnInfo col : columns) {
                        if (fillsColumns.containsKey(col.name)) {
                            // Use fills transformation
                            selectItems.add(fillsColumns.get(col.name));
                        } else {
                            // Keep column as-is
                            selectItems.add(col.name);
                        }
                    }

                    sql.append(String.join(", ", selectItems));
                    sql.append(" FROM (SELECT ");

                    // Add all columns plus ROW_NUMBER
                    List<String> innerSelectItems = new ArrayList<>();
                    for (ColumnInfo col : columns) {
                        innerSelectItems.add(col.name);
                    }
                    innerSelectItems.add("ROW_NUMBER() OVER () AS __rownum");

                    sql.append(String.join(", ", innerSelectItems));
                    sql.append(" FROM ").append(tableExpr).append(")");
                } else {
                    // No fills, simple SELECT
                    sql.append("SELECT ");
                    List<String> selectItems = new ArrayList<>();
                    for (ColumnInfo col : columns) {
                        selectItems.add(col.name);
                    }
                    sql.append(String.join(", ", selectItems));
                    sql.append(" FROM ").append(tableExpr);
                }
            } else {
                sql.append("SELECT ");
                sql.append(ctx.aggregations().aggregation().stream()
                        .map(this::visitAggregation)
                        .collect(Collectors.joining(", ")));
                sql.append(" FROM ").append(tableExpr);
            }
        } else {
            // Regular UPDATE for existing tables
            sql.append("UPDATE ").append(tableExpr).append(" SET ");
            sql.append(ctx.aggregations().aggregation().stream()
                    .map(agg -> {
                        String aggText = agg.getText();
                        if (aggText.startsWith("fills")) {
                            String columnName = aggText.substring(5);
                            return columnName + " = COALESCE(" + columnName + ", LAST_VALUE(" + columnName +
                                    " IGNORE NULLS) OVER (ORDER BY ROWID))";
                        }
                        return visitAggregation(agg);
                    })
                    .collect(Collectors.joining(", ")));
        }

        if (ctx.whereClause() != null) {
            sql.append(" WHERE ");
            sql.append(ctx.whereClause().condition().stream()
                    .map(c -> visit(c.expression()))
                    .collect(Collectors.joining(" AND ")));
        }

        return sql.toString();
    }

    @Override
    public String visitDeleteStmt(QParser.DeleteStmtContext ctx) {
        StringBuilder sql = new StringBuilder("DELETE FROM ");
        sql.append(ctx.tableName().getText());

        if (ctx.whereClause() != null) {
            sql.append(" WHERE ");
            sql.append(ctx.whereClause().condition().stream()
                    .map(c -> visit(c.expression()))
                    .collect(Collectors.joining(" AND ")));
        }

        return sql.toString();
    }

    @Override
    public String visitAggregation(QParser.AggregationContext ctx) {
        List<TerminalNode> ids = ctx.IDENTIFIER();

        // high:max price (3 identifiers)
        if (ctx.COLON() != null && ids != null && ids.size() == 3) {
            String sqlFunc = functionMapping.getOrDefault(ids.get(1).getText(), ids.get(1).getText().toUpperCase());
            return sqlFunc + "(" + ids.get(2).getText() + ") AS " + ids.get(0).getText();
        }

        // newcol:expr
        if (ctx.COLON() != null && ctx.expression() != null && ids != null && ids.size() == 1) {
            return visit(ctx.expression()) + " AS " + ids.get(0).getText();
        }

        // Expression
        if (ctx.expression() != null) {
            return visit(ctx.expression());
        }

        return "";
    }

    @Override
    public String visitConditionalExpression(QParser.ConditionalExpressionContext ctx) {
        List<QParser.ExpressionContext> exprs = ctx.conditionalExpr().expression();
        return "CASE WHEN " + visit(exprs.get(0)) +
                " THEN " + visit(exprs.get(1)) +
                " ELSE " + visit(exprs.get(2)) + " END";
    }

    @Override
    public String visitQFunctionCall(QParser.QFunctionCallContext ctx) {
        String func = ctx.IDENTIFIER(0).getText();
        String arg = ctx.IDENTIFIER(1).getText();
        String sqlFunc = functionMapping.getOrDefault(func, func.toUpperCase());
        return sqlFunc + "(" + arg + ")";
    }

    @Override
    public String visitDotAccessExpr(QParser.DotAccessExprContext ctx) {
        String base = visit(ctx.expression());
        String field = ctx.IDENTIFIER().getText();

        if (temporalFunctions.contains(field)) {
            return "EXTRACT(" + field.toUpperCase() + " FROM " + base + ")";
        }

        return base + "." + field;
    }

    @Override
    public String visitFunctionCallExpr(QParser.FunctionCallExprContext ctx) {
        String func = ctx.IDENTIFIER().getText();
        List<String> args = new ArrayList<>();

        if (ctx.argumentList() != null && ctx.argumentList().expression() != null) {
            args = ctx.argumentList().expression().stream()
                    .map(this::visit)
                    .collect(Collectors.toList());
        }

        // Window functions
        if (windowFunctionMapping.containsKey(func)) {
            return buildWindowFunction(func, args);
        }

        // Special Q functions
        String specialFunc = handleSpecialFunction(func, args);
        if (specialFunc != null) return specialFunc;

        // Temporal extractions
        if (temporalFunctions.contains(func) && args.size() == 1) {
            return "EXTRACT(" + func.toUpperCase() + " FROM " + args.get(0) + ")";
        }

        // Type casting
        if (typeMapping.containsKey(func) && args.size() == 1) {
            return "CAST(" + args.get(0) + " AS " + typeMapping.get(func) + ")";
        }

        // String functions
        if (func.equals("ssr") && args.size() == 3) {
            return "REPLACE(" + args.get(0) + ", " + args.get(1) + ", " + args.get(2) + ")";
        }
        if (func.equals("ss") && args.size() == 2) {
            return "POSITION(" + args.get(1) + " IN " + args.get(0) + ")";
        }

        // Regular function
        String sqlFunc = functionMapping.getOrDefault(func, func.toUpperCase());
        return sqlFunc + "(" + String.join(", ", args) + ")";
    }

    private String buildWindowFunction(String func, List<String> args) {
        String sqlFunc = windowFunctionMapping.get(func);

        if (args.size() == 2) {
            String windowSize = args.get(0);
            String column = args.get(1);

            // Cumulative functions
            if (func.matches("sums|prds|maxs|mins")) {
                return sqlFunc + "(" + column + ") OVER (ORDER BY ROWID ROWS UNBOUNDED PRECEDING)";
            }

            // Moving window
            return sqlFunc + "(" + column + ") OVER (ROWS BETWEEN " + windowSize + " PRECEDING AND CURRENT ROW)";
        } else if (args.size() == 1) {
            // Single arg cumulative
            return sqlFunc + "(" + args.get(0) + ") OVER (ORDER BY ROWID ROWS UNBOUNDED PRECEDING)";
        }

        return sqlFunc + "(" + String.join(", ", args) + ")";
    }

    private String handleSpecialFunction(String func, List<String> args) {
        switch (func) {
            case "deltas":
                if (args.size() == 1) {
                    return args.get(0) + " - LAG(" + args.get(0) + ", 1, 0) OVER (ORDER BY ROWID)";
                }
                break;
            case "ratios":
                if (args.size() == 1) {
                    return args.get(0) + " / LAG(" + args.get(0) + ", 1, 1) OVER (ORDER BY ROWID)";
                }
                break;
            case "differ":
            case "differs":
                if (args.size() == 1) {
                    return args.get(0) + " <> LAG(" + args.get(0) + ", 1) OVER (ORDER BY ROWID)";
                }
                break;
            case "prev":
                if (args.size() == 2) {
                    return "LAG(" + args.get(1) + ", " + args.get(0) + ") OVER (ORDER BY ROWID)";
                } else if (args.size() == 1) {
                    return "LAG(" + args.get(0) + ", 1) OVER (ORDER BY ROWID)";
                }
                break;
            case "next":
                if (args.size() == 2) {
                    return "LEAD(" + args.get(1) + ", " + args.get(0) + ") OVER (ORDER BY ROWID)";
                } else if (args.size() == 1) {
                    return "LEAD(" + args.get(0) + ", 1) OVER (ORDER BY ROWID)";
                }
                break;
            case "fills":
                if (args.size() == 1) {
                    return "COALESCE(" + args.get(0) + ", LAST_VALUE(" + args.get(0) +
                            " IGNORE NULLS) OVER (ORDER BY ROWID))";
                }
                break;
            case "reciprocal":
                if (args.size() == 1) {
                    return "1.0 / " + args.get(0);
                }
                break;
            case "cor":
                if (args.size() == 2) {
                    return "CORR(" + args.get(0) + ", " + args.get(1) + ")";
                }
                break;
            case "cov":
                if (args.size() == 2) {
                    return "COVAR_POP(" + args.get(0) + ", " + args.get(1) + ")";
                }
                break;
        }
        return null;
    }

    @Override public String visitNotExpr(QParser.NotExprContext ctx) {
        return "NOT (" + visit(ctx.expression()) + ")";
    }

    @Override public String visitNegateExpr(QParser.NegateExprContext ctx) {
        return "-(" + visit(ctx.expression()) + ")";
    }

    @Override public String visitPowerExpr(QParser.PowerExprContext ctx) {
        return "POWER(" + visit(ctx.expression(0)) + ", " + visit(ctx.expression(1)) + ")";
    }

    @Override
    public String visitMulDivModExpr(QParser.MulDivModExprContext ctx) {
        String left = visit(ctx.expression(0));
        String right = visit(ctx.expression(1));
        String op = ctx.op.getText();

        if (op.equals("%")) return left + " / " + right;
        if (op.equals("mod")) return "MOD(" + left + ", " + right + ")";
        if (op.equals("div")) return "FLOOR(" + left + " / " + right + ")";

        return left + " " + op + " " + right;
    }

    @Override public String visitAddSubExpr(QParser.AddSubExprContext ctx) {
        return visit(ctx.expression(0)) + " " + ctx.op.getText() + " " + visit(ctx.expression(1));
    }

    @Override public String visitCompareExpr(QParser.CompareExprContext ctx) {
        return visit(ctx.expression(0)) + " " + ctx.op.getText() + " " + visit(ctx.expression(1));
    }

    @Override public String visitEqualityExpr(QParser.EqualityExprContext ctx) {
        String op = ctx.op.getText().equals("~") ? "LIKE" : ctx.op.getText();
        return visit(ctx.expression(0)) + " " + op + " " + visit(ctx.expression(1));
    }

    @Override public String visitAndExpr(QParser.AndExprContext ctx) {
        return "(" + visit(ctx.expression(0)) + " AND " + visit(ctx.expression(1)) + ")";
    }

    @Override public String visitOrExpr(QParser.OrExprContext ctx) {
        return "(" + visit(ctx.expression(0)) + " OR " + visit(ctx.expression(1)) + ")";
    }

    @Override public String visitXorExpr(QParser.XorExprContext ctx) {
        String left = visit(ctx.expression(0));
        String right = visit(ctx.expression(1));
        return "((" + left + " OR " + right + ") AND NOT (" + left + " AND " + right + "))";
    }

    @Override public String visitInExpr(QParser.InExprContext ctx) {
        return visit(ctx.expression()) + " IN " + visit(ctx.simpleList());
    }

    @Override
    public String visitWithinExpr(QParser.WithinExprContext ctx) {
        List<String> values = ctx.simpleList().expression().stream()
                .map(this::visit)
                .collect(Collectors.toList());

        if (values.size() == 2) {
            return visit(ctx.expression()) + " BETWEEN " + values.get(0) + " AND " + values.get(1);
        }
        return visit(ctx.expression()) + " IN " + visit(ctx.simpleList());
    }

    @Override public String visitLikeExpr(QParser.LikeExprContext ctx) {
        return visit(ctx.expression(0)) + " LIKE " + visit(ctx.expression(1));
    }

    @Override public String visitAtomExpr(QParser.AtomExprContext ctx) {
        return visit(ctx.atom());
    }

    @Override
    public String visitAtom(QParser.AtomContext ctx) {
        if (ctx.IDENTIFIER() != null) return ctx.IDENTIFIER().getText();
        if (ctx.NUMBER() != null) return ctx.NUMBER().getText();
        if (ctx.FLOAT_LIT() != null) return ctx.FLOAT_LIT().getText().replace("f", "");
        if (ctx.LONG_LIT() != null) return ctx.LONG_LIT().getText().replace("j", "");
        if (ctx.INT_LIT() != null) return ctx.INT_LIT().getText().replace("i", "");
        if (ctx.SHORT_LIT() != null) return ctx.SHORT_LIT().getText().replace("h", "");
        if (ctx.DATE() != null) return "DATE '" + ctx.DATE().getText() + "'";
        if (ctx.DATETIME() != null) {
            return "TIMESTAMP '" + ctx.DATETIME().getText().replace("D", " ") + "'";
        }
        if (ctx.TIME() != null) return "TIME '" + ctx.TIME().getText() + "'";
        if (ctx.STRING() != null) return ctx.STRING().getText();
        if (ctx.SYMBOL() != null) {
            String sym = ctx.SYMBOL().getText();
            return "'" + (sym.length() > 1 ? sym.substring(1) : "") + "'";
        }
        if (ctx.NULL_VALUE() != null) return "NULL";
        if (ctx.expression() != null) return "(" + visit(ctx.expression()) + ")";
        if (ctx.lambda() != null) return "/* lambda not supported */";
        return "";
    }

    @Override
    public String visitSimpleList(QParser.SimpleListContext ctx) {
        return "(" + ctx.expression().stream()
                .map(this::visit)
                .collect(Collectors.joining(", ")) + ")";
    }

    @Override
    public String visitAssignment(QParser.AssignmentContext ctx) {
        if (generateComments) {
            return "-- Variable: " + ctx.IDENTIFIER().getText() + " = " + visit(ctx.expression());
        }
        return "";
    }

    // Helper class
    private static class ColumnInfo {
        String name;
        String type;
        List<String> values = new ArrayList<>();
    }

    public static void main(String[] args) throws Exception {
        String[] testQueries = {
                // ===== Adverbs & Iterators =====
                "(+) scan 1 2 3 4 5",
                "(*) over 1 2 3 4 5",
                "fills 1 0N 3 0N 0N 5",
                "fills `x``y```z",

                // ===== Table Creation =====
                "t:([]time:10:01:01 10:01:03 10:01:04;sym:`msft`ibm`ge;qty:100 200 150)",
                "q:([]time:10:01:00 10:01:00 10:01:00 10:01:02;sym:`ibm`msft`msft`ibm;px:100 99 101 98)",

                // ===== Asof Join =====
                "aj[`sym`time;t;q]",

                // ===== Basic Queries =====
                "select avg price, sum volume by symbol from trades where price > 100",
                "select from trades where date > 2024.01.01, sym = `AAPL",
                "select high:max price, low:min price by date from trades",
                "select distinct symbol from trades",

                // ===== Date/Time =====
                "select date.year, date.month, avg price by date from trades",
                "select year[date], month[date] from trades",

                // ===== Math =====
                "select abs returns, sqrt variance from stats",
                "select floor price, ceiling price from trades",

                // ===== Conditionals =====
                "select $[price>100;\"high\";\"low\"] from trades",

                // ===== Window Functions =====
                "select mavg[5;price] from trades",
                "select sums[volume] from trades",
                "select deltas[price], ratios[price] from trades",

                // ===== With Nulls =====
                "update fills c2 from ([]c1:`a`b`c`d`e`f;c2:1 0N 3 0N 0N 5)",

                // ===== Statistical =====
                "select cor[price;volume], dev price from trades"
        };

        QToDuckDBTranslator translator = new QToDuckDBTranslator();

        System.out.println("   Q/KDB+ to DuckDB SQL Translator v3.1 (FIXED)           ");
        System.out.println("   Symbol Lists, Inline Tables & ASOF JOIN Support!       ");
        System.out.println();

        int successCount = 0;
        int totalCount = 0;

        for (String qQuery : testQueries) {
            totalCount++;
            System.out.println("_________________________________");
            System.out.println("Q/KDB+: " + qQuery);

            try {
                QLexer lexer = new QLexer(CharStreams.fromString(qQuery));
                CommonTokenStream tokens = new CommonTokenStream(lexer);
                QParser parser = new QParser(tokens);

                parser.removeErrorListeners();
                final boolean[] hasError = {false};
                parser.addErrorListener(new BaseErrorListener() {
                    @Override
                    public void syntaxError(Recognizer<?, ?> recognizer, Object offendingSymbol,
                                            int line, int charPositionInLine, String msg,
                                            RecognitionException e) {
                        System.err.println("  ⚠ ERROR: " + msg);
                        hasError[0] = true;
                    }
                });

                ParseTree tree = parser.program();
                String sql = translator.visit(tree);

                if (!hasError[0] && sql != null && !sql.trim().isEmpty()) {
                    System.out.println("DuckDB:");
                    System.out.println(sql.trim());
                    successCount++;
                    System.out.println("Translated successfully");
                } else {
                    System.out.println("Translation failed");
                }
            } catch (Exception e) {
                System.err.println("  ✗ EXCEPTION: " + e.getMessage());
            }
            System.out.println();
        }


        System.out.println("Translation Summary: " + successCount + "/" + totalCount + " queries successful");
        System.out.println("Success Rate: " + String.format("%.1f%%", (successCount * 100.0 / totalCount)));
        System.out.println("\nKey Features:");
        System.out.println("  • Adverbs: scan (cumulative), over (reduce)");
        System.out.println("  • Null values: 0N, 0Ni, 0Nf, 0Nj, etc.");
        System.out.println("  • Forward fill: fills function");
        System.out.println("  • Symbol lists: `a`b`c support");
        System.out.println("  • Inline table constructors");
        System.out.println("  • 70+ Q/KDB+ functions");
        System.out.println("  • Window & time-series functions");
        System.out.println("  • ASOF JOIN with multiple keys");
    }
}