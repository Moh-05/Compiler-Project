parser grammar JavaScriptParser;

options {
    tokenVocab = JavaScriptLexer;
}

// ============================================================================
// PART 1: Core Skeleton, Program Entry & Basic Statements
// (Mohamad)
// ============================================================================

program
    : statement* EOF
    ;

statement
    : block                 # BlockStmt
    | varDecl               # VarDeclStmt
    | returnStmt            # ReturnStmtRule
    | breakStmt             # BreakStmtRule
    | continueStmt          # ContinueStmtRule
    | throwStmt             # ThrowStmtRule
    | debuggerStmt          # DebuggerStmtRule
    | ifStmt                # IfStmtRule
    | loopStmt              # LoopStmtRule
    | switchStmt            # SwitchStmtRule
    | tryStmt               # TryStmtRule
    | functionDecl          # FunctionDeclRule
    | labeledStmt           # LabeledStmtRule
    | exprStmt              # ExprStmtRule
    | SEMI                  # EmptyStmt
    ;

block
    : LBRACE statement* RBRACE
    ;

// Supports single or comma-separated variables: let a = 1, b, c = 3;
varDecl
    : (LET | CONST | VAR) varDeclarator (COMMA varDeclarator)* SEMI
    ;

varDeclarator
    : IDENTIFIER (ASSIGN expression)?
    ;

returnStmt
    : RETURN expression? SEMI
    ;

breakStmt
    : BREAK IDENTIFIER? SEMI
    ;

continueStmt
    : CONTINUE IDENTIFIER? SEMI
    ;

throwStmt
    : THROW expression SEMI
    ;

debuggerStmt
    : DEBUGGER SEMI
    ;

labeledStmt
    : IDENTIFIER COLON statement
    ;

exprStmt
    : expression SEMI
    ;

// ============================================================================
// PART 2: Expressions, Precedence & Associativity (Levels 2 - 12)
// Teammate 2: Edit only inside this section.
// Order = Strongest (top) to Weakest (bottom).
// Add missing operators: ++/--, < <= > >=, += -= *= /= %=, ?: ternary, etc.
// Use <assoc=right> on right-associative operators (**, unary, ?:, =).
// ============================================================================

// كل سطر أقوى من يلي تحته (الأقوى فوق، الأضعف تحت)
// <assoc=right> = بتتنفذ من اليمين لليسار
expression
    // Level 1: a.b, a[0], f(x)  (Part 4)
    : accessExpr                                                           # AccessExpression
    // Level 2: x++  x--
    | expression op=(INCREMENT | DECREMENT)                                # PostfixExpr
    // Level 3: ++x --x !x ~x +x -x typeof void delete await
    | <assoc=right> op=(INCREMENT | DECREMENT | NOT | BIT_NOT | PLUS | MINUS
                        | TYPEOF | VOID | DELETE | AWAIT) expression       # UnaryExpr
    // Level 4: 2 ** 3 ** 2 = 2 ** 9 = 512 (من اليمين)
    | <assoc=right> expression EXP expression                              # PowerExpr
    // Level 5: * / %
    | expression op=(MULT | DIV | MOD) expression                          # MulDivExpr
    // Level 6: + -
    | expression op=(PLUS | MINUS) expression                              # AddSubExpr
    // Level 7: << >> >>>
    | expression op=(LSHIFT | RSHIFT | URSHIFT) expression                 # ShiftExpr
    // Level 8: < > <= >= in instanceof
    | expression op=(LT | GT | LTE | GTE | IN | INSTANCEOF) expression     # RelationalExpr
    // Level 9: == != === !==
    | expression op=(EQ | NEQ | STRICT_EQ | STRICT_NEQ) expression         # EqualityExpr
    // Level 10: &
    | expression BIT_AND expression                                        # BitAndExpr
    // Level 11: ^
    | expression BIT_XOR expression                                        # BitXorExpr
    // Level 12: |
    | expression BIT_OR expression                                         # BitOrExpr
    // Level 13: &&
    | expression AND expression                                            # LogicalAndExpr
    // Level 14: ||
    | expression OR expression                                             # LogicalOrExpr
    // Level 15: ??
    | expression NULLISH expression                                        # NullishExpr
    // Level 16: cond ? a : b (من اليمين)
    | <assoc=right> expression QUESTION expression COLON expression        # TernaryExpr
    // Level 17: = += -= *= /= %= (من اليمين: a = b = 5)
    // اليسار expression لحتى يقبل a.b = 1 و arr[0] = 2
    | <assoc=right> expression op=(ASSIGN | PLUS_ASSIGN | MINUS_ASSIGN
                                   | MULT_ASSIGN | DIV_ASSIGN | MOD_ASSIGN)
                    expression                                             # AssignExpr
    // ------------------------------------------------------------------------
    // EDITED BY DARK ME (aka Ibrahim) - Connect Part 5 yield and yield*.
    | yieldExpr                                                            # YieldExpression
    // ------------------------------------------------------------------------
    ;

// ============================================================================
// PART 3: Control Flow & Error Handling Statements
// Teammate 3: Edit only inside this section.
// Replace placeholders with full rules: if/else, while, do-while, for,
// for-in, for-of, switch/case/default, try/catch/finally.
// ============================================================================

ifStmt
    : IF LPAREN expression RPAREN statement (ELSE statement)?              # IfElseStmt
    ;

loopStmt
    : WHILE LPAREN expression RPAREN statement                          # WhileStmt
    | DO statement WHILE LPAREN expression RPAREN SEMI?                 # DoWhileStmt
    | FOR LPAREN forInit? SEMI expression? SEMI expression? RPAREN statement  # ClassicForStmt
    | FOR LPAREN varKind? IDENTIFIER IN expression RPAREN statement     # ForInStmt
    | FOR LPAREN varKind? IDENTIFIER OF expression RPAREN statement     # ForOfStmt
    ;

forInit
    : varKind IDENTIFIER (ASSIGN expression)? (COMMA IDENTIFIER (ASSIGN expression)?)* # ForVarDeclInit
    | expression                                                        # ForExprInit
    ;

varKind
    : VAR                                                               # VarKeyword
    | LET                                                               # LetKeyword
    | CONST                                                             # ConstKeyword
    ;

switchStmt
    : SWITCH LPAREN expression RPAREN LBRACE switchCase* defaultClause? RBRACE # SwitchBlockStmt
    ;

switchCase
    : CASE expression COLON statement*                                  # SwitchCaseClause
    ;

defaultClause
    : DEFAULT COLON statement*                                          # DefaultCaseClause
    ;

tryStmt
    : TRY block catchClause? finallyClause?                             # TryCatchStmt
    ;

catchClause
    : CATCH (LPAREN IDENTIFIER RPAREN)? block                           # CatchClauseBlock
    ;

finallyClause
    : FINALLY block                                                     # FinallyClauseBlock
    ;
// ============================================================================
// PART 4: Level 1 access, constructors, arrays, objects and literals
// ============================================================================

// Read suffixes in source order. Each step applies to the result of the last.
accessExpr
    : (constructorExpr | primaryExpr) accessSuffix*
    ;

accessSuffix
    : memberSuffix                                                         # PropertyAccess
    | arguments                                                            # CallAccess
    ;

memberSuffix
    : DOT identifierName                                                   # DotAccess
    | LBRACK expression RBRACK                                             # IndexAccess
    ;

// In new ns.Foo(1).bar(), only (1) belongs to the constructor.
// A call on a constructor's result belongs to the outer access chain.
constructorExpr
    : NEW (constructorExpr | primaryExpr) memberSuffix* arguments?
    ;

arguments
    : LPAREN argList? RPAREN
    ;

argList
    : argument (COMMA argument)* COMMA?
    ;

argument
    : ELLIPSIS expression                                                  # SpreadArgument
    | expression                                                           # ValueArgument
    ;

primaryExpr
    : LPAREN expression RPAREN                                             # ParenExpr
    | functionExpr                                                         # FuncExprWrapper
    | arrayLiteral                                                         # ArrayExpr
    | objectLiteral                                                        # ObjectExpr
    | templateLiteral                                                      # TemplateExpr
    | THIS                                                                 # ThisExpr
    | IDENTIFIER                                                           # IdExpr
    | (INTEGER | FLOAT | HEX_NUMBER | OCTAL_NUMBER | BINARY_NUMBER)         # NumberExpr
    | STRING                                                               # StringExpr
    | (TRUE | FALSE | NULL_LITERAL | UNDEFINED)                            # LiteralExpr
    ;

// Every iteration consumes a comma, even for empty slots such as [,,x,].
arrayLiteral
    : LBRACK (arrayElement? COMMA)* arrayElement? RBRACK
    ;

arrayElement
    : ELLIPSIS expression                                                  # SpreadElement
    | expression                                                           # ValueElement
    ;

// At statement start {} is a block (Part 1). Use ({}) for an object
// expression there. After '=' or 'return', {} is already in expression context.
objectLiteral
    : LBRACE (objectProperty (COMMA objectProperty)* COMMA?)? RBRACE
    ;

objectProperty
    : ELLIPSIS expression                                                  # SpreadProperty
    | propertyName LPAREN paramList? RPAREN block                          # MethodProperty
    | propertyName COLON expression                                        # KeyValueProperty
    | IDENTIFIER                                                           # ShorthandProperty
    ;

propertyName
    : LBRACK expression RBRACK                                             # ComputedKey
    | identifierName                                                       # NamedKey
    | STRING                                                               # StringKey
    | (INTEGER | FLOAT | HEX_NUMBER | OCTAL_NUMBER | BINARY_NUMBER)         # NumericKey
    ;

// Keywords are legal property names (obj.default, {class: 1}).
identifierName
    : IDENTIFIER | AWAIT | BREAK | CASE | CATCH | CLASS | CONST | CONTINUE
    | DEBUGGER | DEFAULT | DELETE | DO | ELSE | EXPORT | EXTENDS | FINALLY
    | FOR | FUNCTION | IF | IMPORT | IN | OF | INSTANCEOF | NEW | RETURN
    | SUPER | SWITCH | THIS | THROW | TRY | TYPEOF | VAR | VOID | WHILE
    | WITH | YIELD | LET | STATIC | IMPLEMENTS | INTERFACE | PACKAGE
    | PRIVATE | PROTECTED | PUBLIC | ASYNC | NULL_LITERAL | UNDEFINED
    | TRUE | FALSE
    ;

// The shared lexer delivers each interpolation as one TEMPLATE_INTERP token.
templateLiteral
    : TEMPLATE_START (TEMPLATE_CHARS | TEMPLATE_INTERP)* TEMPLATE_END
    ;

// ============================================================================
// PART 5: Function Forms (Normal, Anonymous, Arrow, Async, Generator, IIFE)
// Teammate 5: Edit only inside this section.
// Add: arrow with block/multiple params, async function / await,
// generator function* / yield, default params (a = 1), rest params (...args).
// ============================================================================

functionDecl
    : ASYNC? FUNCTION MULT? IDENTIFIER LPAREN paramList? RPAREN block
    ;

functionExpr
    : ASYNC? FUNCTION MULT? IDENTIFIER? LPAREN paramList? RPAREN block     # NormalFuncExpr
    | ASYNC? IDENTIFIER ARROW arrowBody                                    # ArrowFuncSimple
    | ASYNC? LPAREN paramList? RPAREN ARROW arrowBody                      # ArrowFuncParen
    ;

arrowBody
    : block
    // A leading { starts a block. Wrap an object result in parentheses.
    | {_input.LA(1) != LBRACE}? expression
    ;

paramList
    : parameter (COMMA parameter)* (COMMA restParameter?)?
    | restParameter
    ;

parameter
    : IDENTIFIER (ASSIGN expression)?
    ;

restParameter
    : ELLIPSIS IDENTIFIER
    ;

// Part 2 references this rule from expression. Delegation needs an operand.
yieldExpr
    : YIELD (MULT expression | expression)?
    ;
