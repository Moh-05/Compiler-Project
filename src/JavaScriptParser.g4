parser grammar JavaScriptParser;

options {
    tokenVocab = JavaScriptLexer;
}

// ============================================================================
// PART 1: Core Skeleton, Program Entry & Basic Statements
// Teammate 1: Edit only inside this section.
// Add: multi-var (let a = 1, b = 2;), break, continue, throw, debugger
// ============================================================================

program
    : statement* EOF
    ;

statement
    : block                 // Part 1
    | varDecl               // Part 1
    | returnStmt            // Part 1
    | ifStmt                // Part 3
    | loopStmt              // Part 3
    | switchStmt            // Part 3
    | tryStmt               // Part 3
    | functionDecl          // Part 5
    | exprStmt              // Part 1
    | SEMI                  // Empty statement
    ;

block
    : LBRACE statement* RBRACE
    ;

varDecl
    : (LET | CONST | VAR) IDENTIFIER (ASSIGN expression)? SEMI
    ;

returnStmt
    : RETURN expression? SEMI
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

expression
    : accessExpr                                                           # AccessExpression
    // ========================================================================
    // EDITED BY DARK ME (aka Ibrahim) - Added AWAIT to the unary operators.
    // ========================================================================
    | <assoc=right> op=(NOT | BIT_NOT | PLUS | MINUS | TYPEOF | AWAIT) expression # UnaryExpr
    | <assoc=right> expression EXP expression                              # PowerExpr
    | expression op=(MULT | DIV | MOD) expression                          # MulDivExpr
    | expression op=(PLUS | MINUS) expression                              # AddSubExpr
    | expression op=(LT | GT | LTE | GTE) expression                       # RelationalExpr
    | expression op=(EQ | NEQ | STRICT_EQ | STRICT_NEQ) expression         # EqualityExpr
    | expression AND expression                                            # LogicalAndExpr
    | expression op=(OR | NULLISH) expression                              # LogicalOrExpr
    | <assoc=right> expression QUESTION expression COLON expression        # TernaryExpr
    | <assoc=right> IDENTIFIER ASSIGN expression                           # AssignExpr
    // ========================================================================
    // EDITED BY DARK ME (aka Ibrahim) - Enabled yield and yield* via Part 5.
    // ========================================================================
    | yieldExpr                                                            # YieldExpression
    ;

// ============================================================================
// PART 3: Control Flow & Error Handling Statements
// Teammate 3: Edit only inside this section.
// Replace placeholders with full rules: if/else, while, do-while, for,
// for-in, for-of, switch/case/default, try/catch/finally.
// ============================================================================

ifStmt
    : IF LPAREN expression RPAREN statement (ELSE statement)?
    ;

// Placeholder - expand with for, do-while, for-in, for-of
loopStmt
    : WHILE LPAREN expression RPAREN statement
    ;

// Placeholder - add case/default clauses
switchStmt
    : SWITCH LPAREN expression RPAREN LBRACE RBRACE
    ;

// Placeholder - add optional catch param and finally block
tryStmt
    : TRY block CATCH LPAREN IDENTIFIER RPAREN block
    ;

// ============================================================================
// PART 4: Level 1 Access (a.b[0](1)), Objects, Arrays & Literals
// Teammate 4: Edit only inside this section.
// Add: new calls, spread (...arr), full object pairs (computed/method keys),
// and check {} (object vs block) ambiguity cases.
// ============================================================================

accessExpr
    : primaryExpr (DOT IDENTIFIER | LBRACK expression RBRACK | LPAREN argList? RPAREN)*
    ;

argList
    : expression (COMMA expression)*
    ;

primaryExpr
    : LPAREN expression RPAREN                                             # ParenExpr
    | functionExpr                                                         # FuncExprWrapper
    | arrayLiteral                                                         # ArrayExpr
    | objectLiteral                                                        # ObjectExpr
    | templateLiteral                                                      # TemplateExpr
    | IDENTIFIER                                                           # IdExpr
    | (INTEGER | FLOAT | HEX_NUMBER | OCTAL_NUMBER | BINARY_NUMBER)        # NumberExpr
    | STRING                                                               # StringExpr
    | (TRUE | FALSE | NULL_LITERAL | UNDEFINED)                            # LiteralExpr
    ;

arrayLiteral
    : LBRACK (expression (COMMA expression)*)? RBRACK
    ;

objectLiteral
    : LBRACE (IDENTIFIER COLON expression (COMMA IDENTIFIER COLON expression)*)? RBRACE
    ;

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
