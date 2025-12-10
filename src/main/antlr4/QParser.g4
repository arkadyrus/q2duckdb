parser grammar QParser;

options { tokenVocab=QLexer; }

program: statement* EOF;

statement: 
    assignment SEMICOLON?
    | tableDefinition SEMICOLON?
    | query SEMICOLON?
    | updateStmt SEMICOLON?
    | deleteStmt SEMICOLON?
    | asofJoinExpr SEMICOLON?
    | adverbExpression SEMICOLON?
    | functionWithValueList SEMICOLON?
    | expression SEMICOLON?
    ;

// Function with value list: fills 1 0N 3 0N 0N 5
functionWithValueList: IDENTIFIER valueList;

// Adverb expressions: (+) scan 1 2 3 4 5
adverbExpression:
    infixOp adverb valueList           // (+) scan 1 2 3
    | IDENTIFIER adverb valueList       // fills 1 0N 3
    | IDENTIFIER LBRACKET argumentList RBRACKET adverb valueList  // func[args] scan list
    ;

infixOp: LPAREN op=(PLUS | MINUS | MULT | DIV | AMPERSAND | PIPE) RPAREN;

adverb: SCAN | OVER | EACH | PRIOR;

assignment: IDENTIFIER (COLON | COLON_COLON) expression;

// Table definition: t:([]col1:val1;col2:val2)
tableDefinition: IDENTIFIER COLON tableConstructor;

tableConstructor: LPAREN LBRACKET RBRACKET columnDefinitions RPAREN;

columnDefinitions: columnDefinition (SEMICOLON columnDefinition)*;

columnDefinition: IDENTIFIER COLON valueList;

valueList:
    value+                                    // space-separated: 100 200 150
    | LPAREN expression (SEMICOLON expression)* RPAREN  // parenthesized
    ;

value:
    NUMBER | FLOAT_LIT | LONG_LIT | INT_LIT | SHORT_LIT
    | DATE | DATETIME | TIME
    | STRING | SYMBOL | SYMBOL_LIST
    | IDENTIFIER
    | NULL_VALUE
    ;

// Asof join: aj[`sym`time;t;q]
asofJoinExpr: AJ LBRACKET symbolList SEMICOLON IDENTIFIER SEMICOLON IDENTIFIER RBRACKET;

symbolList: (SYMBOL | SYMBOL_LIST)+;

// Q/KDB+ query syntax
query:
    SELECT DISTINCT? selectList (BY groupColumns)? FROM tableExpr whereClause?
    | EXEC DISTINCT? selectList (BY groupColumns)? FROM tableExpr whereClause?
    ;

selectList:
    aggregations
    | /* empty */
    ;

updateStmt: UPDATE aggregations FROM tableExpr whereClause?;

deleteStmt: DELETE FROM tableName whereClause?;

aggregations: aggregation (COMMA aggregation)*;

aggregation:
    IDENTIFIER COLON IDENTIFIER IDENTIFIER  // high:max price
    | IDENTIFIER COLON expression            // newcol:expr
    | expression                             // any expression including func calls
    ;

groupColumns: groupColumn (COMMA groupColumn)*;

groupColumn: expression;

tableExpr:
    tableName
    | tableName joinOp tableName  // joins
    | tableConstructor            // inline table: ([]col:vals)
    | LPAREN query RPAREN         // subquery
    ;

joinOp: IJ | LJ | UJ | AJ | ASOF;

tableName: IDENTIFIER;

whereClause: WHERE condition (COMMA condition)*;

condition: expression;

// Conditional expression: $[cond;true_expr;false_expr]
conditionalExpr: DOLLAR LBRACKET expression SEMICOLON expression SEMICOLON expression RBRACKET;

expression
    : conditionalExpr                                                   #conditionalExpression
    | expression DOT IDENTIFIER                                         #dotAccessExpr
    | IDENTIFIER LBRACKET argumentList RBRACKET                        #functionCallExpr
    | IDENTIFIER IDENTIFIER                                             #qFunctionCall  
    | NOT expression                                                    #notExpr
    | MINUS expression                                                  #negateExpr
    | expression POWER expression                                       #powerExpr
    | expression op=(MULT | DIV | MOD | DIV_KW) expression            #mulDivModExpr
    | expression op=(PLUS | MINUS) expression                          #addSubExpr
    | expression op=(LT | LE | GT | GE) expression                     #compareExpr
    | expression op=(EQUALS | NOT_EQUALS | MATCH) expression           #equalityExpr
    | expression AND expression                                         #andExpr
    | expression OR expression                                          #orExpr
    | expression XOR expression                                         #xorExpr
    | expression IN simpleList                                          #inExpr
    | expression WITHIN simpleList                                      #withinExpr
    | expression LIKE expression                                        #likeExpr
    | atom                                                              #atomExpr
    ;

atom
    : IDENTIFIER
    | NUMBER | FLOAT_LIT | LONG_LIT | INT_LIT | SHORT_LIT
    | DATE | DATETIME | TIME
    | STRING
    | SYMBOL
    | NULL_VALUE
    | LPAREN expression RPAREN
    | lambda
    ;

lambda: LBRACE lambdaBody RBRACE;
lambdaBody: (statement)*;

simpleList: LPAREN expression (SEMICOLON expression)* RPAREN;

argumentList: 
    expression (SEMICOLON expression)*
    | /* empty */
    ;