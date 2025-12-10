lexer grammar QLexer;

// Keywords (must come BEFORE IDENTIFIER)
SELECT: 'select';
EXEC: 'exec';
UPDATE: 'update';
DELETE: 'delete';
INSERT: 'insert';
UPSERT: 'upsert';
FROM: 'from';
WHERE: 'where';
BY: 'by';
DISTINCT: 'distinct';
NOT: 'not';
IN: 'in';
WITHIN: 'within';
LIKE: 'like';
AND: '&';
OR: '|';
XOR: 'xor';
MOD: 'mod';
DIV_KW: 'div';

// Adverbs (iterators) - символьные адвербы имеют приоритет
SCAN_SLASH: '/';
SCAN_BACKSLASH: '\\';
EACH_QUOTE: '\'';
EACH_LEFT: '\\:';
EACH_RIGHT: '/:';
EACH_PRIOR: '\':';
SCAN: 'scan';
OVER: 'over';
EACH: 'each';
PRIOR: 'prior';

// Join keywords
IJ: 'ij';
LJ: 'lj';
UJ: 'uj';
AJ: 'aj';
AJ0: 'aj0';
ASOF: 'asof';
PJ: 'pj';
WJ: 'wj';
WJ1: 'wj1';

// Table operations
FBY: 'fby';
XASC: 'xasc';
XDESC: 'xdesc';
XKEY: 'xkey';
XGROUP: 'xgroup';

// Control flow
IF: 'if';
DO: 'do';
WHILE: 'while';

// Operators
COLON: ':';
COLON_COLON: '::';
ASSIGN_PLUS: '+:';
ASSIGN_MINUS: '-:';
ASSIGN_MULT: '*:';
ASSIGN_DIV: '%:';
EQUALS: '=';
NOT_EQUALS: '<>';
MATCH: '~';
NOT_MATCH: '!~';
LT: '<';
GT: '>';
LE: '<=';
GE: '>=';
PLUS: '+';
MINUS: '-';
MULT: '*';
DIV: '%';
POWER: 'xexp';
COMMA: ',';
SEMICOLON: ';';
LPAREN: '(';
RPAREN: ')';
LBRACKET: '[';
RBRACKET: ']';
LBRACE: '{';
RBRACE: '}';
DOT: '.';
DOLLAR: '$';
QUESTION: '?';
EXCLAIM: '!';
BACKTICK: '`';
UNDERSCORE: '_';
AMPERSAND: '&';
PIPE: '|';
AT: '@';
HASH: '#';
CARET: '^';

// Special values
NULL_VALUE: '0N' [hijfdpmnuvt]?;
INFINITY: '0W' [hijfd]?;
NEG_INFINITY: '-0W' [hijfd]?;

// Literals (order matters!)
// Temporal types
DATE: [0-9][0-9][0-9][0-9] '.' [0-9][0-9] '.' [0-9][0-9];
MONTH: [0-9][0-9][0-9][0-9] '.' [0-9][0-9] 'm';
DATETIME: [0-9][0-9][0-9][0-9] '.' [0-9][0-9] '.' [0-9][0-9] 'D' [0-9][0-9] ':' [0-9][0-9] ':' [0-9][0-9] ('.' [0-9]+)?;
TIMESTAMP: [0-9][0-9][0-9][0-9] '.' [0-9][0-9] '.' [0-9][0-9] 'D' [0-9][0-9] ':' [0-9][0-9] ':' [0-9][0-9] '.' [0-9]+ 'p'?;
TIME: [0-9][0-9] ':' [0-9][0-9] ':' [0-9][0-9] ('.' [0-9]+)?;
MINUTE: [0-9][0-9] ':' [0-9][0-9] 'u';
SECOND: [0-9][0-9] ':' [0-9][0-9] 'v';
TIMESPAN: [0-9]+ 'D' [0-9][0-9] ':' [0-9][0-9] ':' [0-9][0-9] ('.' [0-9]+)? 'n'?;

// Numeric literals with type suffix
GUID: [0-9a-f][0-9a-f][0-9a-f][0-9a-f][0-9a-f][0-9a-f][0-9a-f][0-9a-f] '-' [0-9a-f][0-9a-f][0-9a-f][0-9a-f] '-' [0-9a-f][0-9a-f][0-9a-f][0-9a-f] '-' [0-9a-f][0-9a-f][0-9a-f][0-9a-f] '-' [0-9a-f][0-9a-f][0-9a-f][0-9a-f][0-9a-f][0-9a-f][0-9a-f][0-9a-f][0-9a-f][0-9a-f][0-9a-f][0-9a-f] 'g';
FLOAT_LIT: ([0-9]+ ('.' [0-9]+)? | [0-9]* '.' [0-9]+) ([eE] [+-]? [0-9]+)? 'f'?;
LONG_LIT: [0-9]+ 'j';
INT_LIT: [0-9]+ 'i';
SHORT_LIT: [0-9]+ 'h';
BYTE_LIT: '0x' [0-9a-fA-F]+;

// Strings and symbols
STRING: '"' (~["\r\n] | '""')* '"';
CHAR: '"' . '"';

// Symbol list must come BEFORE single symbol to match correctly
SYMBOL_LIST: '`' [A-Za-z0-9_]* ('`' [A-Za-z0-9_]*)+;
SYMBOL: '`' [A-Za-z0-9_]*;

// Numbers (must come after typed literals)
NUMBER: [0-9]+ ('.' [0-9]+)? ([eE] [+-]? [0-9]+)?;

// Identifiers (must come last)
IDENTIFIER: [a-zA-Z_] [a-zA-Z0-9_]*;
DOT_IDENTIFIER: '.' [a-zA-Z_] [a-zA-Z0-9_]*;

// Whitespace and comments
WS: [ \t\r\n]+ -> skip;

// Single-line comment: / with mandatory space after
COMMENT: '/' ' ' ~[\r\n]* -> skip;

// Multi-line comment: starts at beginning of line with '/'
// and ends with '\' at beginning of line
MULTILINE_COMMENT: '\n' '/' ~[\r\n]* '\n' .*? '\n' '\\' -> skip;