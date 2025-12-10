// Generated from D:/dev/qtrans/src/main/antlr4/QParser.g4 by ANTLR 4.13.1
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue"})
public class QParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		SELECT=1, EXEC=2, UPDATE=3, DELETE=4, FROM=5, WHERE=6, BY=7, DISTINCT=8, 
		NOT=9, IN=10, WITHIN=11, LIKE=12, AND=13, OR=14, XOR=15, MOD=16, DIV_KW=17, 
		SCAN=18, OVER=19, EACH=20, PRIOR=21, IJ=22, LJ=23, UJ=24, AJ=25, ASOF=26, 
		PJ=27, WJ=28, FBY=29, XASC=30, XDESC=31, COLON=32, COLON_COLON=33, EQUALS=34, 
		NOT_EQUALS=35, MATCH=36, LT=37, GT=38, LE=39, GE=40, PLUS=41, MINUS=42, 
		MULT=43, DIV=44, POWER=45, COMMA=46, SEMICOLON=47, LPAREN=48, RPAREN=49, 
		LBRACKET=50, RBRACKET=51, LBRACE=52, RBRACE=53, DOT=54, DOLLAR=55, QUESTION=56, 
		EXCLAIM=57, BACKTICK=58, UNDERSCORE=59, AMPERSAND=60, PIPE=61, NULL_VALUE=62, 
		DATE=63, DATETIME=64, TIME=65, FLOAT_LIT=66, LONG_LIT=67, INT_LIT=68, 
		SHORT_LIT=69, STRING=70, SYMBOL=71, NUMBER=72, IDENTIFIER=73, WS=74, COMMENT=75, 
		MULTILINE_COMMENT=76;
	public static final int
		RULE_program = 0, RULE_statement = 1, RULE_adverbExpression = 2, RULE_infixOp = 3, 
		RULE_adverb = 4, RULE_assignment = 5, RULE_tableDefinition = 6, RULE_tableConstructor = 7, 
		RULE_columnDefinitions = 8, RULE_columnDefinition = 9, RULE_valueList = 10, 
		RULE_value = 11, RULE_asofJoinExpr = 12, RULE_symbolList = 13, RULE_query = 14, 
		RULE_selectList = 15, RULE_updateStmt = 16, RULE_deleteStmt = 17, RULE_aggregations = 18, 
		RULE_aggregation = 19, RULE_groupColumns = 20, RULE_groupColumn = 21, 
		RULE_tableExpr = 22, RULE_joinOp = 23, RULE_tableName = 24, RULE_whereClause = 25, 
		RULE_condition = 26, RULE_conditionalExpr = 27, RULE_expression = 28, 
		RULE_atom = 29, RULE_lambda = 30, RULE_lambdaBody = 31, RULE_simpleList = 32, 
		RULE_argumentList = 33;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "statement", "adverbExpression", "infixOp", "adverb", "assignment", 
			"tableDefinition", "tableConstructor", "columnDefinitions", "columnDefinition", 
			"valueList", "value", "asofJoinExpr", "symbolList", "query", "selectList", 
			"updateStmt", "deleteStmt", "aggregations", "aggregation", "groupColumns", 
			"groupColumn", "tableExpr", "joinOp", "tableName", "whereClause", "condition", 
			"conditionalExpr", "expression", "atom", "lambda", "lambdaBody", "simpleList", 
			"argumentList"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'select'", "'exec'", "'update'", "'delete'", "'from'", "'where'", 
			"'by'", "'distinct'", "'not'", "'in'", "'within'", "'like'", null, null, 
			"'xor'", "'mod'", "'div'", "'scan'", "'over'", "'each'", "'prior'", "'ij'", 
			"'lj'", "'uj'", "'aj'", "'asof'", "'pj'", "'wj'", "'fby'", "'xasc'", 
			"'xdesc'", "':'", "'::'", "'='", "'<>'", "'~'", "'<'", "'>'", "'<='", 
			"'>='", "'+'", "'-'", "'*'", "'%'", "'xexp'", "','", "';'", "'('", "')'", 
			"'['", "']'", "'{'", "'}'", "'.'", "'$'", "'?'", "'!'", "'`'", "'_'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "SELECT", "EXEC", "UPDATE", "DELETE", "FROM", "WHERE", "BY", "DISTINCT", 
			"NOT", "IN", "WITHIN", "LIKE", "AND", "OR", "XOR", "MOD", "DIV_KW", "SCAN", 
			"OVER", "EACH", "PRIOR", "IJ", "LJ", "UJ", "AJ", "ASOF", "PJ", "WJ", 
			"FBY", "XASC", "XDESC", "COLON", "COLON_COLON", "EQUALS", "NOT_EQUALS", 
			"MATCH", "LT", "GT", "LE", "GE", "PLUS", "MINUS", "MULT", "DIV", "POWER", 
			"COMMA", "SEMICOLON", "LPAREN", "RPAREN", "LBRACKET", "RBRACKET", "LBRACE", 
			"RBRACE", "DOT", "DOLLAR", "QUESTION", "EXCLAIM", "BACKTICK", "UNDERSCORE", 
			"AMPERSAND", "PIPE", "NULL_VALUE", "DATE", "DATETIME", "TIME", "FLOAT_LIT", 
			"LONG_LIT", "INT_LIT", "SHORT_LIT", "STRING", "SYMBOL", "NUMBER", "IDENTIFIER", 
			"WS", "COMMENT", "MULTILINE_COMMENT"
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
	public String getGrammarFileName() { return "QParser.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public QParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramContext extends ParserRuleContext {
		public TerminalNode EOF() { return getToken(QParser.EOF, 0); }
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
			if ( listener instanceof QParserListener ) ((QParserListener)listener).enterProgram(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).exitProgram(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof QParserVisitor ) return ((QParserVisitor<? extends T>)visitor).visitProgram(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProgramContext program() throws RecognitionException {
		ProgramContext _localctx = new ProgramContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_program);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(71);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & -4570867748724276706L) != 0) || ((((_la - 64)) & ~0x3f) == 0 && ((1L << (_la - 64)) & 1023L) != 0)) {
				{
				{
				setState(68);
				statement();
				}
				}
				setState(73);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(74);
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
		public AssignmentContext assignment() {
			return getRuleContext(AssignmentContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(QParser.SEMICOLON, 0); }
		public TableDefinitionContext tableDefinition() {
			return getRuleContext(TableDefinitionContext.class,0);
		}
		public QueryContext query() {
			return getRuleContext(QueryContext.class,0);
		}
		public UpdateStmtContext updateStmt() {
			return getRuleContext(UpdateStmtContext.class,0);
		}
		public DeleteStmtContext deleteStmt() {
			return getRuleContext(DeleteStmtContext.class,0);
		}
		public AsofJoinExprContext asofJoinExpr() {
			return getRuleContext(AsofJoinExprContext.class,0);
		}
		public AdverbExpressionContext adverbExpression() {
			return getRuleContext(AdverbExpressionContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public StatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).enterStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).exitStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof QParserVisitor ) return ((QParserVisitor<? extends T>)visitor).visitStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StatementContext statement() throws RecognitionException {
		StatementContext _localctx = new StatementContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_statement);
		int _la;
		try {
			setState(108);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,9,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(76);
				assignment();
				setState(78);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==SEMICOLON) {
					{
					setState(77);
					match(SEMICOLON);
					}
				}

				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(80);
				tableDefinition();
				setState(82);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==SEMICOLON) {
					{
					setState(81);
					match(SEMICOLON);
					}
				}

				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(84);
				query();
				setState(86);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==SEMICOLON) {
					{
					setState(85);
					match(SEMICOLON);
					}
				}

				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(88);
				updateStmt();
				setState(90);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==SEMICOLON) {
					{
					setState(89);
					match(SEMICOLON);
					}
				}

				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(92);
				deleteStmt();
				setState(94);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==SEMICOLON) {
					{
					setState(93);
					match(SEMICOLON);
					}
				}

				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(96);
				asofJoinExpr();
				setState(98);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==SEMICOLON) {
					{
					setState(97);
					match(SEMICOLON);
					}
				}

				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(100);
				adverbExpression();
				setState(102);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==SEMICOLON) {
					{
					setState(101);
					match(SEMICOLON);
					}
				}

				}
				break;
			case 8:
				enterOuterAlt(_localctx, 8);
				{
				setState(104);
				expression(0);
				setState(106);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==SEMICOLON) {
					{
					setState(105);
					match(SEMICOLON);
					}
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
	public static class AdverbExpressionContext extends ParserRuleContext {
		public InfixOpContext infixOp() {
			return getRuleContext(InfixOpContext.class,0);
		}
		public AdverbContext adverb() {
			return getRuleContext(AdverbContext.class,0);
		}
		public ValueListContext valueList() {
			return getRuleContext(ValueListContext.class,0);
		}
		public TerminalNode IDENTIFIER() { return getToken(QParser.IDENTIFIER, 0); }
		public TerminalNode LBRACKET() { return getToken(QParser.LBRACKET, 0); }
		public ArgumentListContext argumentList() {
			return getRuleContext(ArgumentListContext.class,0);
		}
		public TerminalNode RBRACKET() { return getToken(QParser.RBRACKET, 0); }
		public AdverbExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_adverbExpression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).enterAdverbExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).exitAdverbExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof QParserVisitor ) return ((QParserVisitor<? extends T>)visitor).visitAdverbExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AdverbExpressionContext adverbExpression() throws RecognitionException {
		AdverbExpressionContext _localctx = new AdverbExpressionContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_adverbExpression);
		try {
			setState(125);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,10,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(110);
				infixOp();
				setState(111);
				adverb();
				setState(112);
				valueList();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(114);
				match(IDENTIFIER);
				setState(115);
				adverb();
				setState(116);
				valueList();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(118);
				match(IDENTIFIER);
				setState(119);
				match(LBRACKET);
				setState(120);
				argumentList();
				setState(121);
				match(RBRACKET);
				setState(122);
				adverb();
				setState(123);
				valueList();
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
	public static class InfixOpContext extends ParserRuleContext {
		public Token op;
		public TerminalNode LPAREN() { return getToken(QParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(QParser.RPAREN, 0); }
		public TerminalNode PLUS() { return getToken(QParser.PLUS, 0); }
		public TerminalNode MINUS() { return getToken(QParser.MINUS, 0); }
		public TerminalNode MULT() { return getToken(QParser.MULT, 0); }
		public TerminalNode DIV() { return getToken(QParser.DIV, 0); }
		public TerminalNode AMPERSAND() { return getToken(QParser.AMPERSAND, 0); }
		public TerminalNode PIPE() { return getToken(QParser.PIPE, 0); }
		public InfixOpContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_infixOp; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).enterInfixOp(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).exitInfixOp(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof QParserVisitor ) return ((QParserVisitor<? extends T>)visitor).visitInfixOp(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InfixOpContext infixOp() throws RecognitionException {
		InfixOpContext _localctx = new InfixOpContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_infixOp);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(127);
			match(LPAREN);
			setState(128);
			((InfixOpContext)_localctx).op = _input.LT(1);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 3458797499169374208L) != 0)) ) {
				((InfixOpContext)_localctx).op = (Token)_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(129);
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
	public static class AdverbContext extends ParserRuleContext {
		public TerminalNode SCAN() { return getToken(QParser.SCAN, 0); }
		public TerminalNode OVER() { return getToken(QParser.OVER, 0); }
		public TerminalNode EACH() { return getToken(QParser.EACH, 0); }
		public TerminalNode PRIOR() { return getToken(QParser.PRIOR, 0); }
		public AdverbContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_adverb; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).enterAdverb(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).exitAdverb(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof QParserVisitor ) return ((QParserVisitor<? extends T>)visitor).visitAdverb(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AdverbContext adverb() throws RecognitionException {
		AdverbContext _localctx = new AdverbContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_adverb);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(131);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 3932160L) != 0)) ) {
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
	public static class AssignmentContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(QParser.IDENTIFIER, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode COLON() { return getToken(QParser.COLON, 0); }
		public TerminalNode COLON_COLON() { return getToken(QParser.COLON_COLON, 0); }
		public AssignmentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_assignment; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).enterAssignment(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).exitAssignment(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof QParserVisitor ) return ((QParserVisitor<? extends T>)visitor).visitAssignment(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AssignmentContext assignment() throws RecognitionException {
		AssignmentContext _localctx = new AssignmentContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_assignment);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(133);
			match(IDENTIFIER);
			setState(134);
			_la = _input.LA(1);
			if ( !(_la==COLON || _la==COLON_COLON) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(135);
			expression(0);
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
	public static class TableDefinitionContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(QParser.IDENTIFIER, 0); }
		public TerminalNode COLON() { return getToken(QParser.COLON, 0); }
		public TableConstructorContext tableConstructor() {
			return getRuleContext(TableConstructorContext.class,0);
		}
		public TableDefinitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_tableDefinition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).enterTableDefinition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).exitTableDefinition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof QParserVisitor ) return ((QParserVisitor<? extends T>)visitor).visitTableDefinition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TableDefinitionContext tableDefinition() throws RecognitionException {
		TableDefinitionContext _localctx = new TableDefinitionContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_tableDefinition);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(137);
			match(IDENTIFIER);
			setState(138);
			match(COLON);
			setState(139);
			tableConstructor();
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
	public static class TableConstructorContext extends ParserRuleContext {
		public TerminalNode LPAREN() { return getToken(QParser.LPAREN, 0); }
		public TerminalNode LBRACKET() { return getToken(QParser.LBRACKET, 0); }
		public TerminalNode RBRACKET() { return getToken(QParser.RBRACKET, 0); }
		public ColumnDefinitionsContext columnDefinitions() {
			return getRuleContext(ColumnDefinitionsContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(QParser.RPAREN, 0); }
		public TableConstructorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_tableConstructor; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).enterTableConstructor(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).exitTableConstructor(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof QParserVisitor ) return ((QParserVisitor<? extends T>)visitor).visitTableConstructor(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TableConstructorContext tableConstructor() throws RecognitionException {
		TableConstructorContext _localctx = new TableConstructorContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_tableConstructor);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(141);
			match(LPAREN);
			setState(142);
			match(LBRACKET);
			setState(143);
			match(RBRACKET);
			setState(144);
			columnDefinitions();
			setState(145);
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
	public static class ColumnDefinitionsContext extends ParserRuleContext {
		public List<ColumnDefinitionContext> columnDefinition() {
			return getRuleContexts(ColumnDefinitionContext.class);
		}
		public ColumnDefinitionContext columnDefinition(int i) {
			return getRuleContext(ColumnDefinitionContext.class,i);
		}
		public List<TerminalNode> SEMICOLON() { return getTokens(QParser.SEMICOLON); }
		public TerminalNode SEMICOLON(int i) {
			return getToken(QParser.SEMICOLON, i);
		}
		public ColumnDefinitionsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_columnDefinitions; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).enterColumnDefinitions(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).exitColumnDefinitions(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof QParserVisitor ) return ((QParserVisitor<? extends T>)visitor).visitColumnDefinitions(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ColumnDefinitionsContext columnDefinitions() throws RecognitionException {
		ColumnDefinitionsContext _localctx = new ColumnDefinitionsContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_columnDefinitions);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(147);
			columnDefinition();
			setState(152);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==SEMICOLON) {
				{
				{
				setState(148);
				match(SEMICOLON);
				setState(149);
				columnDefinition();
				}
				}
				setState(154);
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
	public static class ColumnDefinitionContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(QParser.IDENTIFIER, 0); }
		public TerminalNode COLON() { return getToken(QParser.COLON, 0); }
		public ValueListContext valueList() {
			return getRuleContext(ValueListContext.class,0);
		}
		public ColumnDefinitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_columnDefinition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).enterColumnDefinition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).exitColumnDefinition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof QParserVisitor ) return ((QParserVisitor<? extends T>)visitor).visitColumnDefinition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ColumnDefinitionContext columnDefinition() throws RecognitionException {
		ColumnDefinitionContext _localctx = new ColumnDefinitionContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_columnDefinition);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(155);
			match(IDENTIFIER);
			setState(156);
			match(COLON);
			setState(157);
			valueList();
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
	public static class ValueListContext extends ParserRuleContext {
		public List<ValueContext> value() {
			return getRuleContexts(ValueContext.class);
		}
		public ValueContext value(int i) {
			return getRuleContext(ValueContext.class,i);
		}
		public TerminalNode LPAREN() { return getToken(QParser.LPAREN, 0); }
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode RPAREN() { return getToken(QParser.RPAREN, 0); }
		public List<TerminalNode> SEMICOLON() { return getTokens(QParser.SEMICOLON); }
		public TerminalNode SEMICOLON(int i) {
			return getToken(QParser.SEMICOLON, i);
		}
		public ValueListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_valueList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).enterValueList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).exitValueList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof QParserVisitor ) return ((QParserVisitor<? extends T>)visitor).visitValueList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ValueListContext valueList() throws RecognitionException {
		ValueListContext _localctx = new ValueListContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_valueList);
		int _la;
		try {
			int _alt;
			setState(175);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NULL_VALUE:
			case DATE:
			case DATETIME:
			case TIME:
			case FLOAT_LIT:
			case LONG_LIT:
			case INT_LIT:
			case SHORT_LIT:
			case STRING:
			case SYMBOL:
			case NUMBER:
			case IDENTIFIER:
				enterOuterAlt(_localctx, 1);
				{
				setState(160); 
				_errHandler.sync(this);
				_alt = 1;
				do {
					switch (_alt) {
					case 1:
						{
						{
						setState(159);
						value();
						}
						}
						break;
					default:
						throw new NoViableAltException(this);
					}
					setState(162); 
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,12,_ctx);
				} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
				}
				break;
			case LPAREN:
				enterOuterAlt(_localctx, 2);
				{
				setState(164);
				match(LPAREN);
				setState(165);
				expression(0);
				setState(170);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==SEMICOLON) {
					{
					{
					setState(166);
					match(SEMICOLON);
					setState(167);
					expression(0);
					}
					}
					setState(172);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(173);
				match(RPAREN);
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
	public static class ValueContext extends ParserRuleContext {
		public TerminalNode NUMBER() { return getToken(QParser.NUMBER, 0); }
		public TerminalNode FLOAT_LIT() { return getToken(QParser.FLOAT_LIT, 0); }
		public TerminalNode LONG_LIT() { return getToken(QParser.LONG_LIT, 0); }
		public TerminalNode INT_LIT() { return getToken(QParser.INT_LIT, 0); }
		public TerminalNode SHORT_LIT() { return getToken(QParser.SHORT_LIT, 0); }
		public TerminalNode DATE() { return getToken(QParser.DATE, 0); }
		public TerminalNode DATETIME() { return getToken(QParser.DATETIME, 0); }
		public TerminalNode TIME() { return getToken(QParser.TIME, 0); }
		public TerminalNode STRING() { return getToken(QParser.STRING, 0); }
		public TerminalNode SYMBOL() { return getToken(QParser.SYMBOL, 0); }
		public TerminalNode IDENTIFIER() { return getToken(QParser.IDENTIFIER, 0); }
		public TerminalNode NULL_VALUE() { return getToken(QParser.NULL_VALUE, 0); }
		public ValueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_value; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).enterValue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).exitValue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof QParserVisitor ) return ((QParserVisitor<? extends T>)visitor).visitValue(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ValueContext value() throws RecognitionException {
		ValueContext _localctx = new ValueContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_value);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(177);
			_la = _input.LA(1);
			if ( !(((((_la - 62)) & ~0x3f) == 0 && ((1L << (_la - 62)) & 4095L) != 0)) ) {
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
	public static class AsofJoinExprContext extends ParserRuleContext {
		public TerminalNode AJ() { return getToken(QParser.AJ, 0); }
		public TerminalNode LBRACKET() { return getToken(QParser.LBRACKET, 0); }
		public SymbolListContext symbolList() {
			return getRuleContext(SymbolListContext.class,0);
		}
		public List<TerminalNode> SEMICOLON() { return getTokens(QParser.SEMICOLON); }
		public TerminalNode SEMICOLON(int i) {
			return getToken(QParser.SEMICOLON, i);
		}
		public List<TerminalNode> IDENTIFIER() { return getTokens(QParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(QParser.IDENTIFIER, i);
		}
		public TerminalNode RBRACKET() { return getToken(QParser.RBRACKET, 0); }
		public AsofJoinExprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_asofJoinExpr; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).enterAsofJoinExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).exitAsofJoinExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof QParserVisitor ) return ((QParserVisitor<? extends T>)visitor).visitAsofJoinExpr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AsofJoinExprContext asofJoinExpr() throws RecognitionException {
		AsofJoinExprContext _localctx = new AsofJoinExprContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_asofJoinExpr);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(179);
			match(AJ);
			setState(180);
			match(LBRACKET);
			setState(181);
			symbolList();
			setState(182);
			match(SEMICOLON);
			setState(183);
			match(IDENTIFIER);
			setState(184);
			match(SEMICOLON);
			setState(185);
			match(IDENTIFIER);
			setState(186);
			match(RBRACKET);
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
	public static class SymbolListContext extends ParserRuleContext {
		public List<TerminalNode> SYMBOL() { return getTokens(QParser.SYMBOL); }
		public TerminalNode SYMBOL(int i) {
			return getToken(QParser.SYMBOL, i);
		}
		public SymbolListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_symbolList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).enterSymbolList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).exitSymbolList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof QParserVisitor ) return ((QParserVisitor<? extends T>)visitor).visitSymbolList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SymbolListContext symbolList() throws RecognitionException {
		SymbolListContext _localctx = new SymbolListContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_symbolList);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(189); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(188);
				match(SYMBOL);
				}
				}
				setState(191); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==SYMBOL );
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
	public static class QueryContext extends ParserRuleContext {
		public TerminalNode SELECT() { return getToken(QParser.SELECT, 0); }
		public SelectListContext selectList() {
			return getRuleContext(SelectListContext.class,0);
		}
		public TerminalNode FROM() { return getToken(QParser.FROM, 0); }
		public TableExprContext tableExpr() {
			return getRuleContext(TableExprContext.class,0);
		}
		public TerminalNode DISTINCT() { return getToken(QParser.DISTINCT, 0); }
		public TerminalNode BY() { return getToken(QParser.BY, 0); }
		public GroupColumnsContext groupColumns() {
			return getRuleContext(GroupColumnsContext.class,0);
		}
		public WhereClauseContext whereClause() {
			return getRuleContext(WhereClauseContext.class,0);
		}
		public TerminalNode EXEC() { return getToken(QParser.EXEC, 0); }
		public QueryContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_query; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).enterQuery(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).exitQuery(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof QParserVisitor ) return ((QParserVisitor<? extends T>)visitor).visitQuery(this);
			else return visitor.visitChildren(this);
		}
	}

	public final QueryContext query() throws RecognitionException {
		QueryContext _localctx = new QueryContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_query);
		int _la;
		try {
			setState(221);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case SELECT:
				enterOuterAlt(_localctx, 1);
				{
				setState(193);
				match(SELECT);
				setState(195);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==DISTINCT) {
					{
					setState(194);
					match(DISTINCT);
					}
				}

				setState(197);
				selectList();
				setState(200);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==BY) {
					{
					setState(198);
					match(BY);
					setState(199);
					groupColumns();
					}
				}

				setState(202);
				match(FROM);
				setState(203);
				tableExpr();
				setState(205);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==WHERE) {
					{
					setState(204);
					whereClause();
					}
				}

				}
				break;
			case EXEC:
				enterOuterAlt(_localctx, 2);
				{
				setState(207);
				match(EXEC);
				setState(209);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==DISTINCT) {
					{
					setState(208);
					match(DISTINCT);
					}
				}

				setState(211);
				selectList();
				setState(214);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==BY) {
					{
					setState(212);
					match(BY);
					setState(213);
					groupColumns();
					}
				}

				setState(216);
				match(FROM);
				setState(217);
				tableExpr();
				setState(219);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==WHERE) {
					{
					setState(218);
					whereClause();
					}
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
	public static class SelectListContext extends ParserRuleContext {
		public AggregationsContext aggregations() {
			return getRuleContext(AggregationsContext.class,0);
		}
		public SelectListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_selectList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).enterSelectList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).exitSelectList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof QParserVisitor ) return ((QParserVisitor<? extends T>)visitor).visitSelectList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SelectListContext selectList() throws RecognitionException {
		SelectListContext _localctx = new SelectListContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_selectList);
		try {
			setState(225);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NOT:
			case MINUS:
			case LPAREN:
			case LBRACE:
			case DOLLAR:
			case NULL_VALUE:
			case DATE:
			case DATETIME:
			case TIME:
			case FLOAT_LIT:
			case LONG_LIT:
			case INT_LIT:
			case SHORT_LIT:
			case STRING:
			case SYMBOL:
			case NUMBER:
			case IDENTIFIER:
				enterOuterAlt(_localctx, 1);
				{
				setState(223);
				aggregations();
				}
				break;
			case FROM:
			case BY:
				enterOuterAlt(_localctx, 2);
				{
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
	public static class UpdateStmtContext extends ParserRuleContext {
		public TerminalNode UPDATE() { return getToken(QParser.UPDATE, 0); }
		public AggregationsContext aggregations() {
			return getRuleContext(AggregationsContext.class,0);
		}
		public TerminalNode FROM() { return getToken(QParser.FROM, 0); }
		public TableNameContext tableName() {
			return getRuleContext(TableNameContext.class,0);
		}
		public WhereClauseContext whereClause() {
			return getRuleContext(WhereClauseContext.class,0);
		}
		public UpdateStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_updateStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).enterUpdateStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).exitUpdateStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof QParserVisitor ) return ((QParserVisitor<? extends T>)visitor).visitUpdateStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final UpdateStmtContext updateStmt() throws RecognitionException {
		UpdateStmtContext _localctx = new UpdateStmtContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_updateStmt);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(227);
			match(UPDATE);
			setState(228);
			aggregations();
			setState(229);
			match(FROM);
			setState(230);
			tableName();
			setState(232);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==WHERE) {
				{
				setState(231);
				whereClause();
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
	public static class DeleteStmtContext extends ParserRuleContext {
		public TerminalNode DELETE() { return getToken(QParser.DELETE, 0); }
		public TerminalNode FROM() { return getToken(QParser.FROM, 0); }
		public TableNameContext tableName() {
			return getRuleContext(TableNameContext.class,0);
		}
		public WhereClauseContext whereClause() {
			return getRuleContext(WhereClauseContext.class,0);
		}
		public DeleteStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_deleteStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).enterDeleteStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).exitDeleteStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof QParserVisitor ) return ((QParserVisitor<? extends T>)visitor).visitDeleteStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeleteStmtContext deleteStmt() throws RecognitionException {
		DeleteStmtContext _localctx = new DeleteStmtContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_deleteStmt);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(234);
			match(DELETE);
			setState(235);
			match(FROM);
			setState(236);
			tableName();
			setState(238);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==WHERE) {
				{
				setState(237);
				whereClause();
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
	public static class AggregationsContext extends ParserRuleContext {
		public List<AggregationContext> aggregation() {
			return getRuleContexts(AggregationContext.class);
		}
		public AggregationContext aggregation(int i) {
			return getRuleContext(AggregationContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(QParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(QParser.COMMA, i);
		}
		public AggregationsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_aggregations; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).enterAggregations(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).exitAggregations(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof QParserVisitor ) return ((QParserVisitor<? extends T>)visitor).visitAggregations(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AggregationsContext aggregations() throws RecognitionException {
		AggregationsContext _localctx = new AggregationsContext(_ctx, getState());
		enterRule(_localctx, 36, RULE_aggregations);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(240);
			aggregation();
			setState(245);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(241);
				match(COMMA);
				setState(242);
				aggregation();
				}
				}
				setState(247);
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
	public static class AggregationContext extends ParserRuleContext {
		public List<TerminalNode> IDENTIFIER() { return getTokens(QParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(QParser.IDENTIFIER, i);
		}
		public TerminalNode COLON() { return getToken(QParser.COLON, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public AggregationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_aggregation; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).enterAggregation(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).exitAggregation(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof QParserVisitor ) return ((QParserVisitor<? extends T>)visitor).visitAggregation(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AggregationContext aggregation() throws RecognitionException {
		AggregationContext _localctx = new AggregationContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_aggregation);
		try {
			setState(256);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,27,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(248);
				match(IDENTIFIER);
				setState(249);
				match(COLON);
				setState(250);
				match(IDENTIFIER);
				setState(251);
				match(IDENTIFIER);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(252);
				match(IDENTIFIER);
				setState(253);
				match(COLON);
				setState(254);
				expression(0);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(255);
				expression(0);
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
	public static class GroupColumnsContext extends ParserRuleContext {
		public List<GroupColumnContext> groupColumn() {
			return getRuleContexts(GroupColumnContext.class);
		}
		public GroupColumnContext groupColumn(int i) {
			return getRuleContext(GroupColumnContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(QParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(QParser.COMMA, i);
		}
		public GroupColumnsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_groupColumns; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).enterGroupColumns(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).exitGroupColumns(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof QParserVisitor ) return ((QParserVisitor<? extends T>)visitor).visitGroupColumns(this);
			else return visitor.visitChildren(this);
		}
	}

	public final GroupColumnsContext groupColumns() throws RecognitionException {
		GroupColumnsContext _localctx = new GroupColumnsContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_groupColumns);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(258);
			groupColumn();
			setState(263);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(259);
				match(COMMA);
				setState(260);
				groupColumn();
				}
				}
				setState(265);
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
	public static class GroupColumnContext extends ParserRuleContext {
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public GroupColumnContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_groupColumn; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).enterGroupColumn(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).exitGroupColumn(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof QParserVisitor ) return ((QParserVisitor<? extends T>)visitor).visitGroupColumn(this);
			else return visitor.visitChildren(this);
		}
	}

	public final GroupColumnContext groupColumn() throws RecognitionException {
		GroupColumnContext _localctx = new GroupColumnContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_groupColumn);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(266);
			expression(0);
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
	public static class TableExprContext extends ParserRuleContext {
		public List<TableNameContext> tableName() {
			return getRuleContexts(TableNameContext.class);
		}
		public TableNameContext tableName(int i) {
			return getRuleContext(TableNameContext.class,i);
		}
		public JoinOpContext joinOp() {
			return getRuleContext(JoinOpContext.class,0);
		}
		public TableExprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_tableExpr; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).enterTableExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).exitTableExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof QParserVisitor ) return ((QParserVisitor<? extends T>)visitor).visitTableExpr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TableExprContext tableExpr() throws RecognitionException {
		TableExprContext _localctx = new TableExprContext(_ctx, getState());
		enterRule(_localctx, 44, RULE_tableExpr);
		try {
			setState(273);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,29,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(268);
				tableName();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(269);
				tableName();
				setState(270);
				joinOp();
				setState(271);
				tableName();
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
	public static class JoinOpContext extends ParserRuleContext {
		public TerminalNode IJ() { return getToken(QParser.IJ, 0); }
		public TerminalNode LJ() { return getToken(QParser.LJ, 0); }
		public TerminalNode UJ() { return getToken(QParser.UJ, 0); }
		public TerminalNode AJ() { return getToken(QParser.AJ, 0); }
		public TerminalNode ASOF() { return getToken(QParser.ASOF, 0); }
		public JoinOpContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_joinOp; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).enterJoinOp(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).exitJoinOp(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof QParserVisitor ) return ((QParserVisitor<? extends T>)visitor).visitJoinOp(this);
			else return visitor.visitChildren(this);
		}
	}

	public final JoinOpContext joinOp() throws RecognitionException {
		JoinOpContext _localctx = new JoinOpContext(_ctx, getState());
		enterRule(_localctx, 46, RULE_joinOp);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(275);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 130023424L) != 0)) ) {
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
	public static class TableNameContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(QParser.IDENTIFIER, 0); }
		public TableNameContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_tableName; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).enterTableName(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).exitTableName(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof QParserVisitor ) return ((QParserVisitor<? extends T>)visitor).visitTableName(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TableNameContext tableName() throws RecognitionException {
		TableNameContext _localctx = new TableNameContext(_ctx, getState());
		enterRule(_localctx, 48, RULE_tableName);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(277);
			match(IDENTIFIER);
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
	public static class WhereClauseContext extends ParserRuleContext {
		public TerminalNode WHERE() { return getToken(QParser.WHERE, 0); }
		public List<ConditionContext> condition() {
			return getRuleContexts(ConditionContext.class);
		}
		public ConditionContext condition(int i) {
			return getRuleContext(ConditionContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(QParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(QParser.COMMA, i);
		}
		public WhereClauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_whereClause; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).enterWhereClause(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).exitWhereClause(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof QParserVisitor ) return ((QParserVisitor<? extends T>)visitor).visitWhereClause(this);
			else return visitor.visitChildren(this);
		}
	}

	public final WhereClauseContext whereClause() throws RecognitionException {
		WhereClauseContext _localctx = new WhereClauseContext(_ctx, getState());
		enterRule(_localctx, 50, RULE_whereClause);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(279);
			match(WHERE);
			setState(280);
			condition();
			setState(285);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(281);
				match(COMMA);
				setState(282);
				condition();
				}
				}
				setState(287);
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
	public static class ConditionContext extends ParserRuleContext {
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ConditionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_condition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).enterCondition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).exitCondition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof QParserVisitor ) return ((QParserVisitor<? extends T>)visitor).visitCondition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ConditionContext condition() throws RecognitionException {
		ConditionContext _localctx = new ConditionContext(_ctx, getState());
		enterRule(_localctx, 52, RULE_condition);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(288);
			expression(0);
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
	public static class ConditionalExprContext extends ParserRuleContext {
		public TerminalNode DOLLAR() { return getToken(QParser.DOLLAR, 0); }
		public TerminalNode LBRACKET() { return getToken(QParser.LBRACKET, 0); }
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public List<TerminalNode> SEMICOLON() { return getTokens(QParser.SEMICOLON); }
		public TerminalNode SEMICOLON(int i) {
			return getToken(QParser.SEMICOLON, i);
		}
		public TerminalNode RBRACKET() { return getToken(QParser.RBRACKET, 0); }
		public ConditionalExprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_conditionalExpr; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).enterConditionalExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).exitConditionalExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof QParserVisitor ) return ((QParserVisitor<? extends T>)visitor).visitConditionalExpr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ConditionalExprContext conditionalExpr() throws RecognitionException {
		ConditionalExprContext _localctx = new ConditionalExprContext(_ctx, getState());
		enterRule(_localctx, 54, RULE_conditionalExpr);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(290);
			match(DOLLAR);
			setState(291);
			match(LBRACKET);
			setState(292);
			expression(0);
			setState(293);
			match(SEMICOLON);
			setState(294);
			expression(0);
			setState(295);
			match(SEMICOLON);
			setState(296);
			expression(0);
			setState(297);
			match(RBRACKET);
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
	public static class WithinExprContext extends ExpressionContext {
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode WITHIN() { return getToken(QParser.WITHIN, 0); }
		public SimpleListContext simpleList() {
			return getRuleContext(SimpleListContext.class,0);
		}
		public WithinExprContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).enterWithinExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).exitWithinExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof QParserVisitor ) return ((QParserVisitor<? extends T>)visitor).visitWithinExpr(this);
			else return visitor.visitChildren(this);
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
		public TerminalNode POWER() { return getToken(QParser.POWER, 0); }
		public PowerExprContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).enterPowerExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).exitPowerExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof QParserVisitor ) return ((QParserVisitor<? extends T>)visitor).visitPowerExpr(this);
			else return visitor.visitChildren(this);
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
		public TerminalNode PLUS() { return getToken(QParser.PLUS, 0); }
		public TerminalNode MINUS() { return getToken(QParser.MINUS, 0); }
		public AddSubExprContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).enterAddSubExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).exitAddSubExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof QParserVisitor ) return ((QParserVisitor<? extends T>)visitor).visitAddSubExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class QFunctionCallContext extends ExpressionContext {
		public List<TerminalNode> IDENTIFIER() { return getTokens(QParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(QParser.IDENTIFIER, i);
		}
		public QFunctionCallContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).enterQFunctionCall(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).exitQFunctionCall(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof QParserVisitor ) return ((QParserVisitor<? extends T>)visitor).visitQFunctionCall(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ConditionalExpressionContext extends ExpressionContext {
		public ConditionalExprContext conditionalExpr() {
			return getRuleContext(ConditionalExprContext.class,0);
		}
		public ConditionalExpressionContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).enterConditionalExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).exitConditionalExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof QParserVisitor ) return ((QParserVisitor<? extends T>)visitor).visitConditionalExpression(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class InExprContext extends ExpressionContext {
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode IN() { return getToken(QParser.IN, 0); }
		public SimpleListContext simpleList() {
			return getRuleContext(SimpleListContext.class,0);
		}
		public InExprContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).enterInExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).exitInExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof QParserVisitor ) return ((QParserVisitor<? extends T>)visitor).visitInExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AtomExprContext extends ExpressionContext {
		public AtomContext atom() {
			return getRuleContext(AtomContext.class,0);
		}
		public AtomExprContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).enterAtomExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).exitAtomExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof QParserVisitor ) return ((QParserVisitor<? extends T>)visitor).visitAtomExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class OrExprContext extends ExpressionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode OR() { return getToken(QParser.OR, 0); }
		public OrExprContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).enterOrExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).exitOrExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof QParserVisitor ) return ((QParserVisitor<? extends T>)visitor).visitOrExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class MulDivModExprContext extends ExpressionContext {
		public Token op;
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode MULT() { return getToken(QParser.MULT, 0); }
		public TerminalNode DIV() { return getToken(QParser.DIV, 0); }
		public TerminalNode MOD() { return getToken(QParser.MOD, 0); }
		public TerminalNode DIV_KW() { return getToken(QParser.DIV_KW, 0); }
		public MulDivModExprContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).enterMulDivModExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).exitMulDivModExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof QParserVisitor ) return ((QParserVisitor<? extends T>)visitor).visitMulDivModExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class XorExprContext extends ExpressionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode XOR() { return getToken(QParser.XOR, 0); }
		public XorExprContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).enterXorExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).exitXorExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof QParserVisitor ) return ((QParserVisitor<? extends T>)visitor).visitXorExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class DotAccessExprContext extends ExpressionContext {
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode DOT() { return getToken(QParser.DOT, 0); }
		public TerminalNode IDENTIFIER() { return getToken(QParser.IDENTIFIER, 0); }
		public DotAccessExprContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).enterDotAccessExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).exitDotAccessExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof QParserVisitor ) return ((QParserVisitor<? extends T>)visitor).visitDotAccessExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NegateExprContext extends ExpressionContext {
		public TerminalNode MINUS() { return getToken(QParser.MINUS, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public NegateExprContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).enterNegateExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).exitNegateExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof QParserVisitor ) return ((QParserVisitor<? extends T>)visitor).visitNegateExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NotExprContext extends ExpressionContext {
		public TerminalNode NOT() { return getToken(QParser.NOT, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public NotExprContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).enterNotExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).exitNotExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof QParserVisitor ) return ((QParserVisitor<? extends T>)visitor).visitNotExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class FunctionCallExprContext extends ExpressionContext {
		public TerminalNode IDENTIFIER() { return getToken(QParser.IDENTIFIER, 0); }
		public TerminalNode LBRACKET() { return getToken(QParser.LBRACKET, 0); }
		public ArgumentListContext argumentList() {
			return getRuleContext(ArgumentListContext.class,0);
		}
		public TerminalNode RBRACKET() { return getToken(QParser.RBRACKET, 0); }
		public FunctionCallExprContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).enterFunctionCallExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).exitFunctionCallExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof QParserVisitor ) return ((QParserVisitor<? extends T>)visitor).visitFunctionCallExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LikeExprContext extends ExpressionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode LIKE() { return getToken(QParser.LIKE, 0); }
		public LikeExprContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).enterLikeExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).exitLikeExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof QParserVisitor ) return ((QParserVisitor<? extends T>)visitor).visitLikeExpr(this);
			else return visitor.visitChildren(this);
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
		public TerminalNode EQUALS() { return getToken(QParser.EQUALS, 0); }
		public TerminalNode NOT_EQUALS() { return getToken(QParser.NOT_EQUALS, 0); }
		public TerminalNode MATCH() { return getToken(QParser.MATCH, 0); }
		public EqualityExprContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).enterEqualityExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).exitEqualityExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof QParserVisitor ) return ((QParserVisitor<? extends T>)visitor).visitEqualityExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class CompareExprContext extends ExpressionContext {
		public Token op;
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode LT() { return getToken(QParser.LT, 0); }
		public TerminalNode LE() { return getToken(QParser.LE, 0); }
		public TerminalNode GT() { return getToken(QParser.GT, 0); }
		public TerminalNode GE() { return getToken(QParser.GE, 0); }
		public CompareExprContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).enterCompareExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).exitCompareExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof QParserVisitor ) return ((QParserVisitor<? extends T>)visitor).visitCompareExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AndExprContext extends ExpressionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode AND() { return getToken(QParser.AND, 0); }
		public AndExprContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).enterAndExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).exitAndExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof QParserVisitor ) return ((QParserVisitor<? extends T>)visitor).visitAndExpr(this);
			else return visitor.visitChildren(this);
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
		int _startState = 56;
		enterRecursionRule(_localctx, 56, RULE_expression, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(313);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,31,_ctx) ) {
			case 1:
				{
				_localctx = new ConditionalExpressionContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;

				setState(300);
				conditionalExpr();
				}
				break;
			case 2:
				{
				_localctx = new FunctionCallExprContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(301);
				match(IDENTIFIER);
				setState(302);
				match(LBRACKET);
				setState(303);
				argumentList();
				setState(304);
				match(RBRACKET);
				}
				break;
			case 3:
				{
				_localctx = new QFunctionCallContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(306);
				match(IDENTIFIER);
				setState(307);
				match(IDENTIFIER);
				}
				break;
			case 4:
				{
				_localctx = new NotExprContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(308);
				match(NOT);
				setState(309);
				expression(14);
				}
				break;
			case 5:
				{
				_localctx = new NegateExprContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(310);
				match(MINUS);
				setState(311);
				expression(13);
				}
				break;
			case 6:
				{
				_localctx = new AtomExprContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(312);
				atom();
				}
				break;
			}
			_ctx.stop = _input.LT(-1);
			setState(353);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,33,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(351);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,32,_ctx) ) {
					case 1:
						{
						_localctx = new PowerExprContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(315);
						if (!(precpred(_ctx, 12))) throw new FailedPredicateException(this, "precpred(_ctx, 12)");
						setState(316);
						match(POWER);
						setState(317);
						expression(13);
						}
						break;
					case 2:
						{
						_localctx = new MulDivModExprContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(318);
						if (!(precpred(_ctx, 11))) throw new FailedPredicateException(this, "precpred(_ctx, 11)");
						setState(319);
						((MulDivModExprContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 26388279263232L) != 0)) ) {
							((MulDivModExprContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(320);
						expression(12);
						}
						break;
					case 3:
						{
						_localctx = new AddSubExprContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(321);
						if (!(precpred(_ctx, 10))) throw new FailedPredicateException(this, "precpred(_ctx, 10)");
						setState(322);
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
						setState(323);
						expression(11);
						}
						break;
					case 4:
						{
						_localctx = new CompareExprContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(324);
						if (!(precpred(_ctx, 9))) throw new FailedPredicateException(this, "precpred(_ctx, 9)");
						setState(325);
						((CompareExprContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 2061584302080L) != 0)) ) {
							((CompareExprContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(326);
						expression(10);
						}
						break;
					case 5:
						{
						_localctx = new EqualityExprContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(327);
						if (!(precpred(_ctx, 8))) throw new FailedPredicateException(this, "precpred(_ctx, 8)");
						setState(328);
						((EqualityExprContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 120259084288L) != 0)) ) {
							((EqualityExprContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(329);
						expression(9);
						}
						break;
					case 6:
						{
						_localctx = new AndExprContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(330);
						if (!(precpred(_ctx, 7))) throw new FailedPredicateException(this, "precpred(_ctx, 7)");
						setState(331);
						match(AND);
						setState(332);
						expression(8);
						}
						break;
					case 7:
						{
						_localctx = new OrExprContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(333);
						if (!(precpred(_ctx, 6))) throw new FailedPredicateException(this, "precpred(_ctx, 6)");
						setState(334);
						match(OR);
						setState(335);
						expression(7);
						}
						break;
					case 8:
						{
						_localctx = new XorExprContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(336);
						if (!(precpred(_ctx, 5))) throw new FailedPredicateException(this, "precpred(_ctx, 5)");
						setState(337);
						match(XOR);
						setState(338);
						expression(6);
						}
						break;
					case 9:
						{
						_localctx = new LikeExprContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(339);
						if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
						setState(340);
						match(LIKE);
						setState(341);
						expression(3);
						}
						break;
					case 10:
						{
						_localctx = new DotAccessExprContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(342);
						if (!(precpred(_ctx, 17))) throw new FailedPredicateException(this, "precpred(_ctx, 17)");
						setState(343);
						match(DOT);
						setState(344);
						match(IDENTIFIER);
						}
						break;
					case 11:
						{
						_localctx = new InExprContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(345);
						if (!(precpred(_ctx, 4))) throw new FailedPredicateException(this, "precpred(_ctx, 4)");
						setState(346);
						match(IN);
						setState(347);
						simpleList();
						}
						break;
					case 12:
						{
						_localctx = new WithinExprContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(348);
						if (!(precpred(_ctx, 3))) throw new FailedPredicateException(this, "precpred(_ctx, 3)");
						setState(349);
						match(WITHIN);
						setState(350);
						simpleList();
						}
						break;
					}
					} 
				}
				setState(355);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,33,_ctx);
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
	public static class AtomContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(QParser.IDENTIFIER, 0); }
		public TerminalNode NUMBER() { return getToken(QParser.NUMBER, 0); }
		public TerminalNode FLOAT_LIT() { return getToken(QParser.FLOAT_LIT, 0); }
		public TerminalNode LONG_LIT() { return getToken(QParser.LONG_LIT, 0); }
		public TerminalNode INT_LIT() { return getToken(QParser.INT_LIT, 0); }
		public TerminalNode SHORT_LIT() { return getToken(QParser.SHORT_LIT, 0); }
		public TerminalNode DATE() { return getToken(QParser.DATE, 0); }
		public TerminalNode DATETIME() { return getToken(QParser.DATETIME, 0); }
		public TerminalNode TIME() { return getToken(QParser.TIME, 0); }
		public TerminalNode STRING() { return getToken(QParser.STRING, 0); }
		public TerminalNode SYMBOL() { return getToken(QParser.SYMBOL, 0); }
		public TerminalNode NULL_VALUE() { return getToken(QParser.NULL_VALUE, 0); }
		public TerminalNode LPAREN() { return getToken(QParser.LPAREN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(QParser.RPAREN, 0); }
		public LambdaContext lambda() {
			return getRuleContext(LambdaContext.class,0);
		}
		public AtomContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_atom; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).enterAtom(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).exitAtom(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof QParserVisitor ) return ((QParserVisitor<? extends T>)visitor).visitAtom(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AtomContext atom() throws RecognitionException {
		AtomContext _localctx = new AtomContext(_ctx, getState());
		enterRule(_localctx, 58, RULE_atom);
		try {
			setState(373);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case IDENTIFIER:
				enterOuterAlt(_localctx, 1);
				{
				setState(356);
				match(IDENTIFIER);
				}
				break;
			case NUMBER:
				enterOuterAlt(_localctx, 2);
				{
				setState(357);
				match(NUMBER);
				}
				break;
			case FLOAT_LIT:
				enterOuterAlt(_localctx, 3);
				{
				setState(358);
				match(FLOAT_LIT);
				}
				break;
			case LONG_LIT:
				enterOuterAlt(_localctx, 4);
				{
				setState(359);
				match(LONG_LIT);
				}
				break;
			case INT_LIT:
				enterOuterAlt(_localctx, 5);
				{
				setState(360);
				match(INT_LIT);
				}
				break;
			case SHORT_LIT:
				enterOuterAlt(_localctx, 6);
				{
				setState(361);
				match(SHORT_LIT);
				}
				break;
			case DATE:
				enterOuterAlt(_localctx, 7);
				{
				setState(362);
				match(DATE);
				}
				break;
			case DATETIME:
				enterOuterAlt(_localctx, 8);
				{
				setState(363);
				match(DATETIME);
				}
				break;
			case TIME:
				enterOuterAlt(_localctx, 9);
				{
				setState(364);
				match(TIME);
				}
				break;
			case STRING:
				enterOuterAlt(_localctx, 10);
				{
				setState(365);
				match(STRING);
				}
				break;
			case SYMBOL:
				enterOuterAlt(_localctx, 11);
				{
				setState(366);
				match(SYMBOL);
				}
				break;
			case NULL_VALUE:
				enterOuterAlt(_localctx, 12);
				{
				setState(367);
				match(NULL_VALUE);
				}
				break;
			case LPAREN:
				enterOuterAlt(_localctx, 13);
				{
				setState(368);
				match(LPAREN);
				setState(369);
				expression(0);
				setState(370);
				match(RPAREN);
				}
				break;
			case LBRACE:
				enterOuterAlt(_localctx, 14);
				{
				setState(372);
				lambda();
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
	public static class LambdaContext extends ParserRuleContext {
		public TerminalNode LBRACE() { return getToken(QParser.LBRACE, 0); }
		public LambdaBodyContext lambdaBody() {
			return getRuleContext(LambdaBodyContext.class,0);
		}
		public TerminalNode RBRACE() { return getToken(QParser.RBRACE, 0); }
		public LambdaContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_lambda; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).enterLambda(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).exitLambda(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof QParserVisitor ) return ((QParserVisitor<? extends T>)visitor).visitLambda(this);
			else return visitor.visitChildren(this);
		}
	}

	public final LambdaContext lambda() throws RecognitionException {
		LambdaContext _localctx = new LambdaContext(_ctx, getState());
		enterRule(_localctx, 60, RULE_lambda);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(375);
			match(LBRACE);
			setState(376);
			lambdaBody();
			setState(377);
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
	public static class LambdaBodyContext extends ParserRuleContext {
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public LambdaBodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_lambdaBody; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).enterLambdaBody(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).exitLambdaBody(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof QParserVisitor ) return ((QParserVisitor<? extends T>)visitor).visitLambdaBody(this);
			else return visitor.visitChildren(this);
		}
	}

	public final LambdaBodyContext lambdaBody() throws RecognitionException {
		LambdaBodyContext _localctx = new LambdaBodyContext(_ctx, getState());
		enterRule(_localctx, 62, RULE_lambdaBody);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(382);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & -4570867748724276706L) != 0) || ((((_la - 64)) & ~0x3f) == 0 && ((1L << (_la - 64)) & 1023L) != 0)) {
				{
				{
				setState(379);
				statement();
				}
				}
				setState(384);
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
	public static class SimpleListContext extends ParserRuleContext {
		public TerminalNode LPAREN() { return getToken(QParser.LPAREN, 0); }
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode RPAREN() { return getToken(QParser.RPAREN, 0); }
		public List<TerminalNode> SEMICOLON() { return getTokens(QParser.SEMICOLON); }
		public TerminalNode SEMICOLON(int i) {
			return getToken(QParser.SEMICOLON, i);
		}
		public SimpleListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_simpleList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).enterSimpleList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).exitSimpleList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof QParserVisitor ) return ((QParserVisitor<? extends T>)visitor).visitSimpleList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SimpleListContext simpleList() throws RecognitionException {
		SimpleListContext _localctx = new SimpleListContext(_ctx, getState());
		enterRule(_localctx, 64, RULE_simpleList);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(385);
			match(LPAREN);
			setState(386);
			expression(0);
			setState(391);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==SEMICOLON) {
				{
				{
				setState(387);
				match(SEMICOLON);
				setState(388);
				expression(0);
				}
				}
				setState(393);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(394);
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
	public static class ArgumentListContext extends ParserRuleContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public List<TerminalNode> SEMICOLON() { return getTokens(QParser.SEMICOLON); }
		public TerminalNode SEMICOLON(int i) {
			return getToken(QParser.SEMICOLON, i);
		}
		public ArgumentListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_argumentList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).enterArgumentList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof QParserListener ) ((QParserListener)listener).exitArgumentList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof QParserVisitor ) return ((QParserVisitor<? extends T>)visitor).visitArgumentList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArgumentListContext argumentList() throws RecognitionException {
		ArgumentListContext _localctx = new ArgumentListContext(_ctx, getState());
		enterRule(_localctx, 66, RULE_argumentList);
		int _la;
		try {
			setState(405);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NOT:
			case MINUS:
			case LPAREN:
			case LBRACE:
			case DOLLAR:
			case NULL_VALUE:
			case DATE:
			case DATETIME:
			case TIME:
			case FLOAT_LIT:
			case LONG_LIT:
			case INT_LIT:
			case SHORT_LIT:
			case STRING:
			case SYMBOL:
			case NUMBER:
			case IDENTIFIER:
				enterOuterAlt(_localctx, 1);
				{
				setState(396);
				expression(0);
				setState(401);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==SEMICOLON) {
					{
					{
					setState(397);
					match(SEMICOLON);
					setState(398);
					expression(0);
					}
					}
					setState(403);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
				break;
			case RBRACKET:
				enterOuterAlt(_localctx, 2);
				{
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

	public boolean sempred(RuleContext _localctx, int ruleIndex, int predIndex) {
		switch (ruleIndex) {
		case 28:
			return expression_sempred((ExpressionContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean expression_sempred(ExpressionContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return precpred(_ctx, 12);
		case 1:
			return precpred(_ctx, 11);
		case 2:
			return precpred(_ctx, 10);
		case 3:
			return precpred(_ctx, 9);
		case 4:
			return precpred(_ctx, 8);
		case 5:
			return precpred(_ctx, 7);
		case 6:
			return precpred(_ctx, 6);
		case 7:
			return precpred(_ctx, 5);
		case 8:
			return precpred(_ctx, 2);
		case 9:
			return precpred(_ctx, 17);
		case 10:
			return precpred(_ctx, 4);
		case 11:
			return precpred(_ctx, 3);
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001L\u0198\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007\u0012"+
		"\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0002\u0015\u0007\u0015"+
		"\u0002\u0016\u0007\u0016\u0002\u0017\u0007\u0017\u0002\u0018\u0007\u0018"+
		"\u0002\u0019\u0007\u0019\u0002\u001a\u0007\u001a\u0002\u001b\u0007\u001b"+
		"\u0002\u001c\u0007\u001c\u0002\u001d\u0007\u001d\u0002\u001e\u0007\u001e"+
		"\u0002\u001f\u0007\u001f\u0002 \u0007 \u0002!\u0007!\u0001\u0000\u0005"+
		"\u0000F\b\u0000\n\u0000\f\u0000I\t\u0000\u0001\u0000\u0001\u0000\u0001"+
		"\u0001\u0001\u0001\u0003\u0001O\b\u0001\u0001\u0001\u0001\u0001\u0003"+
		"\u0001S\b\u0001\u0001\u0001\u0001\u0001\u0003\u0001W\b\u0001\u0001\u0001"+
		"\u0001\u0001\u0003\u0001[\b\u0001\u0001\u0001\u0001\u0001\u0003\u0001"+
		"_\b\u0001\u0001\u0001\u0001\u0001\u0003\u0001c\b\u0001\u0001\u0001\u0001"+
		"\u0001\u0003\u0001g\b\u0001\u0001\u0001\u0001\u0001\u0003\u0001k\b\u0001"+
		"\u0003\u0001m\b\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0003\u0002"+
		"~\b\u0002\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0004"+
		"\u0001\u0004\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\b\u0001\b\u0001\b\u0005\b\u0097"+
		"\b\b\n\b\f\b\u009a\t\b\u0001\t\u0001\t\u0001\t\u0001\t\u0001\n\u0004\n"+
		"\u00a1\b\n\u000b\n\f\n\u00a2\u0001\n\u0001\n\u0001\n\u0001\n\u0005\n\u00a9"+
		"\b\n\n\n\f\n\u00ac\t\n\u0001\n\u0001\n\u0003\n\u00b0\b\n\u0001\u000b\u0001"+
		"\u000b\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f"+
		"\u0001\f\u0001\r\u0004\r\u00be\b\r\u000b\r\f\r\u00bf\u0001\u000e\u0001"+
		"\u000e\u0003\u000e\u00c4\b\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0003"+
		"\u000e\u00c9\b\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0003\u000e\u00ce"+
		"\b\u000e\u0001\u000e\u0001\u000e\u0003\u000e\u00d2\b\u000e\u0001\u000e"+
		"\u0001\u000e\u0001\u000e\u0003\u000e\u00d7\b\u000e\u0001\u000e\u0001\u000e"+
		"\u0001\u000e\u0003\u000e\u00dc\b\u000e\u0003\u000e\u00de\b\u000e\u0001"+
		"\u000f\u0001\u000f\u0003\u000f\u00e2\b\u000f\u0001\u0010\u0001\u0010\u0001"+
		"\u0010\u0001\u0010\u0001\u0010\u0003\u0010\u00e9\b\u0010\u0001\u0011\u0001"+
		"\u0011\u0001\u0011\u0001\u0011\u0003\u0011\u00ef\b\u0011\u0001\u0012\u0001"+
		"\u0012\u0001\u0012\u0005\u0012\u00f4\b\u0012\n\u0012\f\u0012\u00f7\t\u0012"+
		"\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013"+
		"\u0001\u0013\u0001\u0013\u0003\u0013\u0101\b\u0013\u0001\u0014\u0001\u0014"+
		"\u0001\u0014\u0005\u0014\u0106\b\u0014\n\u0014\f\u0014\u0109\t\u0014\u0001"+
		"\u0015\u0001\u0015\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0001"+
		"\u0016\u0003\u0016\u0112\b\u0016\u0001\u0017\u0001\u0017\u0001\u0018\u0001"+
		"\u0018\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0005\u0019\u011c"+
		"\b\u0019\n\u0019\f\u0019\u011f\t\u0019\u0001\u001a\u0001\u001a\u0001\u001b"+
		"\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b"+
		"\u0001\u001b\u0001\u001b\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c"+
		"\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c"+
		"\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0003\u001c\u013a\b\u001c"+
		"\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c"+
		"\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c"+
		"\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c"+
		"\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c"+
		"\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c"+
		"\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c"+
		"\u0005\u001c\u0160\b\u001c\n\u001c\f\u001c\u0163\t\u001c\u0001\u001d\u0001"+
		"\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0001"+
		"\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0001"+
		"\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0003\u001d\u0176\b\u001d\u0001"+
		"\u001e\u0001\u001e\u0001\u001e\u0001\u001e\u0001\u001f\u0005\u001f\u017d"+
		"\b\u001f\n\u001f\f\u001f\u0180\t\u001f\u0001 \u0001 \u0001 \u0001 \u0005"+
		" \u0186\b \n \f \u0189\t \u0001 \u0001 \u0001!\u0001!\u0001!\u0005!\u0190"+
		"\b!\n!\f!\u0193\t!\u0001!\u0003!\u0196\b!\u0001!\u0000\u00018\"\u0000"+
		"\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018\u001a\u001c"+
		"\u001e \"$&(*,.02468:<>@B\u0000\t\u0002\u0000),<=\u0001\u0000\u0012\u0015"+
		"\u0001\u0000 !\u0001\u0000>I\u0001\u0000\u0016\u001a\u0002\u0000\u0010"+
		"\u0011+,\u0001\u0000)*\u0001\u0000%(\u0001\u0000\"$\u01be\u0000G\u0001"+
		"\u0000\u0000\u0000\u0002l\u0001\u0000\u0000\u0000\u0004}\u0001\u0000\u0000"+
		"\u0000\u0006\u007f\u0001\u0000\u0000\u0000\b\u0083\u0001\u0000\u0000\u0000"+
		"\n\u0085\u0001\u0000\u0000\u0000\f\u0089\u0001\u0000\u0000\u0000\u000e"+
		"\u008d\u0001\u0000\u0000\u0000\u0010\u0093\u0001\u0000\u0000\u0000\u0012"+
		"\u009b\u0001\u0000\u0000\u0000\u0014\u00af\u0001\u0000\u0000\u0000\u0016"+
		"\u00b1\u0001\u0000\u0000\u0000\u0018\u00b3\u0001\u0000\u0000\u0000\u001a"+
		"\u00bd\u0001\u0000\u0000\u0000\u001c\u00dd\u0001\u0000\u0000\u0000\u001e"+
		"\u00e1\u0001\u0000\u0000\u0000 \u00e3\u0001\u0000\u0000\u0000\"\u00ea"+
		"\u0001\u0000\u0000\u0000$\u00f0\u0001\u0000\u0000\u0000&\u0100\u0001\u0000"+
		"\u0000\u0000(\u0102\u0001\u0000\u0000\u0000*\u010a\u0001\u0000\u0000\u0000"+
		",\u0111\u0001\u0000\u0000\u0000.\u0113\u0001\u0000\u0000\u00000\u0115"+
		"\u0001\u0000\u0000\u00002\u0117\u0001\u0000\u0000\u00004\u0120\u0001\u0000"+
		"\u0000\u00006\u0122\u0001\u0000\u0000\u00008\u0139\u0001\u0000\u0000\u0000"+
		":\u0175\u0001\u0000\u0000\u0000<\u0177\u0001\u0000\u0000\u0000>\u017e"+
		"\u0001\u0000\u0000\u0000@\u0181\u0001\u0000\u0000\u0000B\u0195\u0001\u0000"+
		"\u0000\u0000DF\u0003\u0002\u0001\u0000ED\u0001\u0000\u0000\u0000FI\u0001"+
		"\u0000\u0000\u0000GE\u0001\u0000\u0000\u0000GH\u0001\u0000\u0000\u0000"+
		"HJ\u0001\u0000\u0000\u0000IG\u0001\u0000\u0000\u0000JK\u0005\u0000\u0000"+
		"\u0001K\u0001\u0001\u0000\u0000\u0000LN\u0003\n\u0005\u0000MO\u0005/\u0000"+
		"\u0000NM\u0001\u0000\u0000\u0000NO\u0001\u0000\u0000\u0000Om\u0001\u0000"+
		"\u0000\u0000PR\u0003\f\u0006\u0000QS\u0005/\u0000\u0000RQ\u0001\u0000"+
		"\u0000\u0000RS\u0001\u0000\u0000\u0000Sm\u0001\u0000\u0000\u0000TV\u0003"+
		"\u001c\u000e\u0000UW\u0005/\u0000\u0000VU\u0001\u0000\u0000\u0000VW\u0001"+
		"\u0000\u0000\u0000Wm\u0001\u0000\u0000\u0000XZ\u0003 \u0010\u0000Y[\u0005"+
		"/\u0000\u0000ZY\u0001\u0000\u0000\u0000Z[\u0001\u0000\u0000\u0000[m\u0001"+
		"\u0000\u0000\u0000\\^\u0003\"\u0011\u0000]_\u0005/\u0000\u0000^]\u0001"+
		"\u0000\u0000\u0000^_\u0001\u0000\u0000\u0000_m\u0001\u0000\u0000\u0000"+
		"`b\u0003\u0018\f\u0000ac\u0005/\u0000\u0000ba\u0001\u0000\u0000\u0000"+
		"bc\u0001\u0000\u0000\u0000cm\u0001\u0000\u0000\u0000df\u0003\u0004\u0002"+
		"\u0000eg\u0005/\u0000\u0000fe\u0001\u0000\u0000\u0000fg\u0001\u0000\u0000"+
		"\u0000gm\u0001\u0000\u0000\u0000hj\u00038\u001c\u0000ik\u0005/\u0000\u0000"+
		"ji\u0001\u0000\u0000\u0000jk\u0001\u0000\u0000\u0000km\u0001\u0000\u0000"+
		"\u0000lL\u0001\u0000\u0000\u0000lP\u0001\u0000\u0000\u0000lT\u0001\u0000"+
		"\u0000\u0000lX\u0001\u0000\u0000\u0000l\\\u0001\u0000\u0000\u0000l`\u0001"+
		"\u0000\u0000\u0000ld\u0001\u0000\u0000\u0000lh\u0001\u0000\u0000\u0000"+
		"m\u0003\u0001\u0000\u0000\u0000no\u0003\u0006\u0003\u0000op\u0003\b\u0004"+
		"\u0000pq\u0003\u0014\n\u0000q~\u0001\u0000\u0000\u0000rs\u0005I\u0000"+
		"\u0000st\u0003\b\u0004\u0000tu\u0003\u0014\n\u0000u~\u0001\u0000\u0000"+
		"\u0000vw\u0005I\u0000\u0000wx\u00052\u0000\u0000xy\u0003B!\u0000yz\u0005"+
		"3\u0000\u0000z{\u0003\b\u0004\u0000{|\u0003\u0014\n\u0000|~\u0001\u0000"+
		"\u0000\u0000}n\u0001\u0000\u0000\u0000}r\u0001\u0000\u0000\u0000}v\u0001"+
		"\u0000\u0000\u0000~\u0005\u0001\u0000\u0000\u0000\u007f\u0080\u00050\u0000"+
		"\u0000\u0080\u0081\u0007\u0000\u0000\u0000\u0081\u0082\u00051\u0000\u0000"+
		"\u0082\u0007\u0001\u0000\u0000\u0000\u0083\u0084\u0007\u0001\u0000\u0000"+
		"\u0084\t\u0001\u0000\u0000\u0000\u0085\u0086\u0005I\u0000\u0000\u0086"+
		"\u0087\u0007\u0002\u0000\u0000\u0087\u0088\u00038\u001c\u0000\u0088\u000b"+
		"\u0001\u0000\u0000\u0000\u0089\u008a\u0005I\u0000\u0000\u008a\u008b\u0005"+
		" \u0000\u0000\u008b\u008c\u0003\u000e\u0007\u0000\u008c\r\u0001\u0000"+
		"\u0000\u0000\u008d\u008e\u00050\u0000\u0000\u008e\u008f\u00052\u0000\u0000"+
		"\u008f\u0090\u00053\u0000\u0000\u0090\u0091\u0003\u0010\b\u0000\u0091"+
		"\u0092\u00051\u0000\u0000\u0092\u000f\u0001\u0000\u0000\u0000\u0093\u0098"+
		"\u0003\u0012\t\u0000\u0094\u0095\u0005/\u0000\u0000\u0095\u0097\u0003"+
		"\u0012\t\u0000\u0096\u0094\u0001\u0000\u0000\u0000\u0097\u009a\u0001\u0000"+
		"\u0000\u0000\u0098\u0096\u0001\u0000\u0000\u0000\u0098\u0099\u0001\u0000"+
		"\u0000\u0000\u0099\u0011\u0001\u0000\u0000\u0000\u009a\u0098\u0001\u0000"+
		"\u0000\u0000\u009b\u009c\u0005I\u0000\u0000\u009c\u009d\u0005 \u0000\u0000"+
		"\u009d\u009e\u0003\u0014\n\u0000\u009e\u0013\u0001\u0000\u0000\u0000\u009f"+
		"\u00a1\u0003\u0016\u000b\u0000\u00a0\u009f\u0001\u0000\u0000\u0000\u00a1"+
		"\u00a2\u0001\u0000\u0000\u0000\u00a2\u00a0\u0001\u0000\u0000\u0000\u00a2"+
		"\u00a3\u0001\u0000\u0000\u0000\u00a3\u00b0\u0001\u0000\u0000\u0000\u00a4"+
		"\u00a5\u00050\u0000\u0000\u00a5\u00aa\u00038\u001c\u0000\u00a6\u00a7\u0005"+
		"/\u0000\u0000\u00a7\u00a9\u00038\u001c\u0000\u00a8\u00a6\u0001\u0000\u0000"+
		"\u0000\u00a9\u00ac\u0001\u0000\u0000\u0000\u00aa\u00a8\u0001\u0000\u0000"+
		"\u0000\u00aa\u00ab\u0001\u0000\u0000\u0000\u00ab\u00ad\u0001\u0000\u0000"+
		"\u0000\u00ac\u00aa\u0001\u0000\u0000\u0000\u00ad\u00ae\u00051\u0000\u0000"+
		"\u00ae\u00b0\u0001\u0000\u0000\u0000\u00af\u00a0\u0001\u0000\u0000\u0000"+
		"\u00af\u00a4\u0001\u0000\u0000\u0000\u00b0\u0015\u0001\u0000\u0000\u0000"+
		"\u00b1\u00b2\u0007\u0003\u0000\u0000\u00b2\u0017\u0001\u0000\u0000\u0000"+
		"\u00b3\u00b4\u0005\u0019\u0000\u0000\u00b4\u00b5\u00052\u0000\u0000\u00b5"+
		"\u00b6\u0003\u001a\r\u0000\u00b6\u00b7\u0005/\u0000\u0000\u00b7\u00b8"+
		"\u0005I\u0000\u0000\u00b8\u00b9\u0005/\u0000\u0000\u00b9\u00ba\u0005I"+
		"\u0000\u0000\u00ba\u00bb\u00053\u0000\u0000\u00bb\u0019\u0001\u0000\u0000"+
		"\u0000\u00bc\u00be\u0005G\u0000\u0000\u00bd\u00bc\u0001\u0000\u0000\u0000"+
		"\u00be\u00bf\u0001\u0000\u0000\u0000\u00bf\u00bd\u0001\u0000\u0000\u0000"+
		"\u00bf\u00c0\u0001\u0000\u0000\u0000\u00c0\u001b\u0001\u0000\u0000\u0000"+
		"\u00c1\u00c3\u0005\u0001\u0000\u0000\u00c2\u00c4\u0005\b\u0000\u0000\u00c3"+
		"\u00c2\u0001\u0000\u0000\u0000\u00c3\u00c4\u0001\u0000\u0000\u0000\u00c4"+
		"\u00c5\u0001\u0000\u0000\u0000\u00c5\u00c8\u0003\u001e\u000f\u0000\u00c6"+
		"\u00c7\u0005\u0007\u0000\u0000\u00c7\u00c9\u0003(\u0014\u0000\u00c8\u00c6"+
		"\u0001\u0000\u0000\u0000\u00c8\u00c9\u0001\u0000\u0000\u0000\u00c9\u00ca"+
		"\u0001\u0000\u0000\u0000\u00ca\u00cb\u0005\u0005\u0000\u0000\u00cb\u00cd"+
		"\u0003,\u0016\u0000\u00cc\u00ce\u00032\u0019\u0000\u00cd\u00cc\u0001\u0000"+
		"\u0000\u0000\u00cd\u00ce\u0001\u0000\u0000\u0000\u00ce\u00de\u0001\u0000"+
		"\u0000\u0000\u00cf\u00d1\u0005\u0002\u0000\u0000\u00d0\u00d2\u0005\b\u0000"+
		"\u0000\u00d1\u00d0\u0001\u0000\u0000\u0000\u00d1\u00d2\u0001\u0000\u0000"+
		"\u0000\u00d2\u00d3\u0001\u0000\u0000\u0000\u00d3\u00d6\u0003\u001e\u000f"+
		"\u0000\u00d4\u00d5\u0005\u0007\u0000\u0000\u00d5\u00d7\u0003(\u0014\u0000"+
		"\u00d6\u00d4\u0001\u0000\u0000\u0000\u00d6\u00d7\u0001\u0000\u0000\u0000"+
		"\u00d7\u00d8\u0001\u0000\u0000\u0000\u00d8\u00d9\u0005\u0005\u0000\u0000"+
		"\u00d9\u00db\u0003,\u0016\u0000\u00da\u00dc\u00032\u0019\u0000\u00db\u00da"+
		"\u0001\u0000\u0000\u0000\u00db\u00dc\u0001\u0000\u0000\u0000\u00dc\u00de"+
		"\u0001\u0000\u0000\u0000\u00dd\u00c1\u0001\u0000\u0000\u0000\u00dd\u00cf"+
		"\u0001\u0000\u0000\u0000\u00de\u001d\u0001\u0000\u0000\u0000\u00df\u00e2"+
		"\u0003$\u0012\u0000\u00e0\u00e2\u0001\u0000\u0000\u0000\u00e1\u00df\u0001"+
		"\u0000\u0000\u0000\u00e1\u00e0\u0001\u0000\u0000\u0000\u00e2\u001f\u0001"+
		"\u0000\u0000\u0000\u00e3\u00e4\u0005\u0003\u0000\u0000\u00e4\u00e5\u0003"+
		"$\u0012\u0000\u00e5\u00e6\u0005\u0005\u0000\u0000\u00e6\u00e8\u00030\u0018"+
		"\u0000\u00e7\u00e9\u00032\u0019\u0000\u00e8\u00e7\u0001\u0000\u0000\u0000"+
		"\u00e8\u00e9\u0001\u0000\u0000\u0000\u00e9!\u0001\u0000\u0000\u0000\u00ea"+
		"\u00eb\u0005\u0004\u0000\u0000\u00eb\u00ec\u0005\u0005\u0000\u0000\u00ec"+
		"\u00ee\u00030\u0018\u0000\u00ed\u00ef\u00032\u0019\u0000\u00ee\u00ed\u0001"+
		"\u0000\u0000\u0000\u00ee\u00ef\u0001\u0000\u0000\u0000\u00ef#\u0001\u0000"+
		"\u0000\u0000\u00f0\u00f5\u0003&\u0013\u0000\u00f1\u00f2\u0005.\u0000\u0000"+
		"\u00f2\u00f4\u0003&\u0013\u0000\u00f3\u00f1\u0001\u0000\u0000\u0000\u00f4"+
		"\u00f7\u0001\u0000\u0000\u0000\u00f5\u00f3\u0001\u0000\u0000\u0000\u00f5"+
		"\u00f6\u0001\u0000\u0000\u0000\u00f6%\u0001\u0000\u0000\u0000\u00f7\u00f5"+
		"\u0001\u0000\u0000\u0000\u00f8\u00f9\u0005I\u0000\u0000\u00f9\u00fa\u0005"+
		" \u0000\u0000\u00fa\u00fb\u0005I\u0000\u0000\u00fb\u0101\u0005I\u0000"+
		"\u0000\u00fc\u00fd\u0005I\u0000\u0000\u00fd\u00fe\u0005 \u0000\u0000\u00fe"+
		"\u0101\u00038\u001c\u0000\u00ff\u0101\u00038\u001c\u0000\u0100\u00f8\u0001"+
		"\u0000\u0000\u0000\u0100\u00fc\u0001\u0000\u0000\u0000\u0100\u00ff\u0001"+
		"\u0000\u0000\u0000\u0101\'\u0001\u0000\u0000\u0000\u0102\u0107\u0003*"+
		"\u0015\u0000\u0103\u0104\u0005.\u0000\u0000\u0104\u0106\u0003*\u0015\u0000"+
		"\u0105\u0103\u0001\u0000\u0000\u0000\u0106\u0109\u0001\u0000\u0000\u0000"+
		"\u0107\u0105\u0001\u0000\u0000\u0000\u0107\u0108\u0001\u0000\u0000\u0000"+
		"\u0108)\u0001\u0000\u0000\u0000\u0109\u0107\u0001\u0000\u0000\u0000\u010a"+
		"\u010b\u00038\u001c\u0000\u010b+\u0001\u0000\u0000\u0000\u010c\u0112\u0003"+
		"0\u0018\u0000\u010d\u010e\u00030\u0018\u0000\u010e\u010f\u0003.\u0017"+
		"\u0000\u010f\u0110\u00030\u0018\u0000\u0110\u0112\u0001\u0000\u0000\u0000"+
		"\u0111\u010c\u0001\u0000\u0000\u0000\u0111\u010d\u0001\u0000\u0000\u0000"+
		"\u0112-\u0001\u0000\u0000\u0000\u0113\u0114\u0007\u0004\u0000\u0000\u0114"+
		"/\u0001\u0000\u0000\u0000\u0115\u0116\u0005I\u0000\u0000\u01161\u0001"+
		"\u0000\u0000\u0000\u0117\u0118\u0005\u0006\u0000\u0000\u0118\u011d\u0003"+
		"4\u001a\u0000\u0119\u011a\u0005.\u0000\u0000\u011a\u011c\u00034\u001a"+
		"\u0000\u011b\u0119\u0001\u0000\u0000\u0000\u011c\u011f\u0001\u0000\u0000"+
		"\u0000\u011d\u011b\u0001\u0000\u0000\u0000\u011d\u011e\u0001\u0000\u0000"+
		"\u0000\u011e3\u0001\u0000\u0000\u0000\u011f\u011d\u0001\u0000\u0000\u0000"+
		"\u0120\u0121\u00038\u001c\u0000\u01215\u0001\u0000\u0000\u0000\u0122\u0123"+
		"\u00057\u0000\u0000\u0123\u0124\u00052\u0000\u0000\u0124\u0125\u00038"+
		"\u001c\u0000\u0125\u0126\u0005/\u0000\u0000\u0126\u0127\u00038\u001c\u0000"+
		"\u0127\u0128\u0005/\u0000\u0000\u0128\u0129\u00038\u001c\u0000\u0129\u012a"+
		"\u00053\u0000\u0000\u012a7\u0001\u0000\u0000\u0000\u012b\u012c\u0006\u001c"+
		"\uffff\uffff\u0000\u012c\u013a\u00036\u001b\u0000\u012d\u012e\u0005I\u0000"+
		"\u0000\u012e\u012f\u00052\u0000\u0000\u012f\u0130\u0003B!\u0000\u0130"+
		"\u0131\u00053\u0000\u0000\u0131\u013a\u0001\u0000\u0000\u0000\u0132\u0133"+
		"\u0005I\u0000\u0000\u0133\u013a\u0005I\u0000\u0000\u0134\u0135\u0005\t"+
		"\u0000\u0000\u0135\u013a\u00038\u001c\u000e\u0136\u0137\u0005*\u0000\u0000"+
		"\u0137\u013a\u00038\u001c\r\u0138\u013a\u0003:\u001d\u0000\u0139\u012b"+
		"\u0001\u0000\u0000\u0000\u0139\u012d\u0001\u0000\u0000\u0000\u0139\u0132"+
		"\u0001\u0000\u0000\u0000\u0139\u0134\u0001\u0000\u0000\u0000\u0139\u0136"+
		"\u0001\u0000\u0000\u0000\u0139\u0138\u0001\u0000\u0000\u0000\u013a\u0161"+
		"\u0001\u0000\u0000\u0000\u013b\u013c\n\f\u0000\u0000\u013c\u013d\u0005"+
		"-\u0000\u0000\u013d\u0160\u00038\u001c\r\u013e\u013f\n\u000b\u0000\u0000"+
		"\u013f\u0140\u0007\u0005\u0000\u0000\u0140\u0160\u00038\u001c\f\u0141"+
		"\u0142\n\n\u0000\u0000\u0142\u0143\u0007\u0006\u0000\u0000\u0143\u0160"+
		"\u00038\u001c\u000b\u0144\u0145\n\t\u0000\u0000\u0145\u0146\u0007\u0007"+
		"\u0000\u0000\u0146\u0160\u00038\u001c\n\u0147\u0148\n\b\u0000\u0000\u0148"+
		"\u0149\u0007\b\u0000\u0000\u0149\u0160\u00038\u001c\t\u014a\u014b\n\u0007"+
		"\u0000\u0000\u014b\u014c\u0005\r\u0000\u0000\u014c\u0160\u00038\u001c"+
		"\b\u014d\u014e\n\u0006\u0000\u0000\u014e\u014f\u0005\u000e\u0000\u0000"+
		"\u014f\u0160\u00038\u001c\u0007\u0150\u0151\n\u0005\u0000\u0000\u0151"+
		"\u0152\u0005\u000f\u0000\u0000\u0152\u0160\u00038\u001c\u0006\u0153\u0154"+
		"\n\u0002\u0000\u0000\u0154\u0155\u0005\f\u0000\u0000\u0155\u0160\u0003"+
		"8\u001c\u0003\u0156\u0157\n\u0011\u0000\u0000\u0157\u0158\u00056\u0000"+
		"\u0000\u0158\u0160\u0005I\u0000\u0000\u0159\u015a\n\u0004\u0000\u0000"+
		"\u015a\u015b\u0005\n\u0000\u0000\u015b\u0160\u0003@ \u0000\u015c\u015d"+
		"\n\u0003\u0000\u0000\u015d\u015e\u0005\u000b\u0000\u0000\u015e\u0160\u0003"+
		"@ \u0000\u015f\u013b\u0001\u0000\u0000\u0000\u015f\u013e\u0001\u0000\u0000"+
		"\u0000\u015f\u0141\u0001\u0000\u0000\u0000\u015f\u0144\u0001\u0000\u0000"+
		"\u0000\u015f\u0147\u0001\u0000\u0000\u0000\u015f\u014a\u0001\u0000\u0000"+
		"\u0000\u015f\u014d\u0001\u0000\u0000\u0000\u015f\u0150\u0001\u0000\u0000"+
		"\u0000\u015f\u0153\u0001\u0000\u0000\u0000\u015f\u0156\u0001\u0000\u0000"+
		"\u0000\u015f\u0159\u0001\u0000\u0000\u0000\u015f\u015c\u0001\u0000\u0000"+
		"\u0000\u0160\u0163\u0001\u0000\u0000\u0000\u0161\u015f\u0001\u0000\u0000"+
		"\u0000\u0161\u0162\u0001\u0000\u0000\u0000\u01629\u0001\u0000\u0000\u0000"+
		"\u0163\u0161\u0001\u0000\u0000\u0000\u0164\u0176\u0005I\u0000\u0000\u0165"+
		"\u0176\u0005H\u0000\u0000\u0166\u0176\u0005B\u0000\u0000\u0167\u0176\u0005"+
		"C\u0000\u0000\u0168\u0176\u0005D\u0000\u0000\u0169\u0176\u0005E\u0000"+
		"\u0000\u016a\u0176\u0005?\u0000\u0000\u016b\u0176\u0005@\u0000\u0000\u016c"+
		"\u0176\u0005A\u0000\u0000\u016d\u0176\u0005F\u0000\u0000\u016e\u0176\u0005"+
		"G\u0000\u0000\u016f\u0176\u0005>\u0000\u0000\u0170\u0171\u00050\u0000"+
		"\u0000\u0171\u0172\u00038\u001c\u0000\u0172\u0173\u00051\u0000\u0000\u0173"+
		"\u0176\u0001\u0000\u0000\u0000\u0174\u0176\u0003<\u001e\u0000\u0175\u0164"+
		"\u0001\u0000\u0000\u0000\u0175\u0165\u0001\u0000\u0000\u0000\u0175\u0166"+
		"\u0001\u0000\u0000\u0000\u0175\u0167\u0001\u0000\u0000\u0000\u0175\u0168"+
		"\u0001\u0000\u0000\u0000\u0175\u0169\u0001\u0000\u0000\u0000\u0175\u016a"+
		"\u0001\u0000\u0000\u0000\u0175\u016b\u0001\u0000\u0000\u0000\u0175\u016c"+
		"\u0001\u0000\u0000\u0000\u0175\u016d\u0001\u0000\u0000\u0000\u0175\u016e"+
		"\u0001\u0000\u0000\u0000\u0175\u016f\u0001\u0000\u0000\u0000\u0175\u0170"+
		"\u0001\u0000\u0000\u0000\u0175\u0174\u0001\u0000\u0000\u0000\u0176;\u0001"+
		"\u0000\u0000\u0000\u0177\u0178\u00054\u0000\u0000\u0178\u0179\u0003>\u001f"+
		"\u0000\u0179\u017a\u00055\u0000\u0000\u017a=\u0001\u0000\u0000\u0000\u017b"+
		"\u017d\u0003\u0002\u0001\u0000\u017c\u017b\u0001\u0000\u0000\u0000\u017d"+
		"\u0180\u0001\u0000\u0000\u0000\u017e\u017c\u0001\u0000\u0000\u0000\u017e"+
		"\u017f\u0001\u0000\u0000\u0000\u017f?\u0001\u0000\u0000\u0000\u0180\u017e"+
		"\u0001\u0000\u0000\u0000\u0181\u0182\u00050\u0000\u0000\u0182\u0187\u0003"+
		"8\u001c\u0000\u0183\u0184\u0005/\u0000\u0000\u0184\u0186\u00038\u001c"+
		"\u0000\u0185\u0183\u0001\u0000\u0000\u0000\u0186\u0189\u0001\u0000\u0000"+
		"\u0000\u0187\u0185\u0001\u0000\u0000\u0000\u0187\u0188\u0001\u0000\u0000"+
		"\u0000\u0188\u018a\u0001\u0000\u0000\u0000\u0189\u0187\u0001\u0000\u0000"+
		"\u0000\u018a\u018b\u00051\u0000\u0000\u018bA\u0001\u0000\u0000\u0000\u018c"+
		"\u0191\u00038\u001c\u0000\u018d\u018e\u0005/\u0000\u0000\u018e\u0190\u0003"+
		"8\u001c\u0000\u018f\u018d\u0001\u0000\u0000\u0000\u0190\u0193\u0001\u0000"+
		"\u0000\u0000\u0191\u018f\u0001\u0000\u0000\u0000\u0191\u0192\u0001\u0000"+
		"\u0000\u0000\u0192\u0196\u0001\u0000\u0000\u0000\u0193\u0191\u0001\u0000"+
		"\u0000\u0000\u0194\u0196\u0001\u0000\u0000\u0000\u0195\u018c\u0001\u0000"+
		"\u0000\u0000\u0195\u0194\u0001\u0000\u0000\u0000\u0196C\u0001\u0000\u0000"+
		"\u0000\'GNRVZ^bfjl}\u0098\u00a2\u00aa\u00af\u00bf\u00c3\u00c8\u00cd\u00d1"+
		"\u00d6\u00db\u00dd\u00e1\u00e8\u00ee\u00f5\u0100\u0107\u0111\u011d\u0139"+
		"\u015f\u0161\u0175\u017e\u0187\u0191\u0195";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}