# Phase 2 Workflow — JavaScript Parser (ANTLR4)

Each teammate takes **1 part** (`Part 1` to `Part 5`) so all 5 of us can code **at the same time** on separate branches without merge conflicts.

> **Important Rule:** All parser code lives inside [`src/JavaScriptParser.g4`](src/JavaScriptParser.g4). Only edit **your own `// PART X` section** and write your tests in **your own test file**.

---

## 1. The 5 Parts (Pick One)

### Part 1 — Core Skeleton, Basic Statements & Runner
* **Branch name:** `phase2_part1_<yourName>` (example: `phase2_part1_moh`)
* **Test file:** `test_part1.js`
* **Where you edit:** `// PART 1` in [`src/JavaScriptParser.g4`](src/JavaScriptParser.g4) + [`src/Main.java`](src/Main.java)
* **What to build:**
  * Keep `program`, `statement`, and `block` (`{ ... }`) wired properly.
  * Expand `varDecl` for multiple declarations (`let a = 1, b = 2;`).
  * Keep `returnStmt` (`return x;`) and `exprStmt`.
  * Add `break;`, `continue;`, `throw expr;`, `debugger;` (and labeled statements if needed).
  * Improve syntax error messages in [`src/Main.java`](src/Main.java) if needed.

---

### Part 2 — Expressions, Precedence & Associativity (Levels 2–12)
* **Branch name:** `phase2_part2_<yourName>`
* **Test file:** `test_part2.js`
* **Where you edit:** `// PART 2` (`expression` rule) in [`src/JavaScriptParser.g4`](src/JavaScriptParser.g4)
* **What to build:**
  * Complete all operator precedence levels from **strongest (top)** to **weakest (bottom)**:
    1. Postfix/Prefix: `++`, `--`, `!`, `~`, `+`, `-`, `typeof`, `void`, `delete`
    2. Power: `**` *(use `<assoc=right>` -> `2 ** 3 ** 2` = `512`)*
    3. Math: `* / %`, then `+ -`
    4. Bitwise shifts & comparisons: `<< >> >>>`, `< <= > >=`, `in`, `instanceof`
    5. Equality: `== != === !==`
    6. Bitwise logic: `&`, `^`, `|`
    7. Logical & Nullish: `&&`, `||`, `??`
    8. Ternary: `cond ? a : b` *(use `<assoc=right>`)*
    9. Assignment: `= += -= *= /= %=` *(use `<assoc=right>`)*

---

### Part 3 — Control Flow & Error Handling Statements
* **Branch name:** `phase2_part3_<yourName>`
* **Test file:** `test_part3.js`
* **Where you edit:** `// PART 3` in [`src/JavaScriptParser.g4`](src/JavaScriptParser.g4)
* **What to build:**
  * `ifStmt`: `if (...) ... else if (...) ... else ...`
  * `loopStmt`:
    * `while (...) ...`
    * `do ... while (...);`
    * `for (init; cond; update) ...` *(each part optional, including `let`/`var` in `init`)*
    * `for (var/let/const x in expr) ...` and `for (... of expr) ...`
  * `switchStmt`: `switch (expr) { case expr: ... default: ... }`
  * `tryStmt`: `try block (catch (id)? block)? (finally block)?`

---

### Part 4 — Member Access (Level 1), Objects, Arrays & Literals
* **Branch name:** `phase2_part4_<yourName>`
* **Test file:** `test_part4.js`
* **Where you edit:** `// PART 4` (`accessExpr`, `argList`, `primaryExpr`, `arrayLiteral`, `objectLiteral`, `templateLiteral`) in [`src/JavaScriptParser.g4`](src/JavaScriptParser.g4)
* **What to build:**
  * Chained Level 1 access left-to-right: `a.b[0](1).c`
  * `new` constructor expressions (e.g. `new Foo(1, 2)`)
  * `arrayLiteral`: `[1, 2, ...arr]` (empty slots/trailing commas if needed)
  * `objectLiteral`: `{ a: 1, "b": 2, method() {}, ...obj }`
  * Verify `templateLiteral` and literals (`true`, `false`, `null`, `undefined`, numbers, strings).
  * Note any `{}` object-vs-block edge cases you discover.

---

### Part 5 — All Function Forms
* **Branch name:** `phase2_part5_<yourName>`
* **Test file:** `test_part5.js`
* **Where you edit:** `// PART 5` (`functionDecl`, `functionExpr`, `paramList`) in [`src/JavaScriptParser.g4`](src/JavaScriptParser.g4)
* **What to build:**
  * Normal & anonymous functions: `function foo(a, b) {}`, `function(x) {}`
  * Arrow functions: `x => x * 2`, `() => {}`, `(a, b) => a + b`
  * Async functions: `async function f() {}`, `async (x) => await y`, `await expr`
  * Generator functions: `function* gen() { yield 1; yield* other; }`
  * Default & rest parameters: `function f(a = 1, ...rest) {}`
  * Verify IIFEs `(function() { ... })()` and higher-order callbacks `fn(x => x + 1)` parse cleanly.

---

## 2. Step-by-Step Git & Testing Guide

### Step 1: Pull `main` and create your branch
```powershell
git checkout main
git pull origin main
git checkout -b phase2_partX_yourName
```

### Step 2: Code your section + create your test file
1. Edit **only** your `// PART X` section inside [`src/JavaScriptParser.g4`](src/JavaScriptParser.g4).
2. Keep `# Labels` on rule alternatives (example: `# AddSubExpr`)—we will need them in Phase 3 (AST).
3. Put your valid JS tests and invalid syntax tests in your own file at the project root: `test_partX.js` (do **not** modify `input.txt` so we don't clash).

### Step 3: Compile and test your code
Run these 3 commands from the project root:
```powershell
# 1. Regenerate Lexer & Parser from .g4
java -jar lib/antlr-4.13.2-complete.jar -lib src src/JavaScriptLexer.g4 src/JavaScriptParser.g4 -o src

# 2. Compile Java files
javac -cp "lib/*" src/*.java

# 3. Run on YOUR test file
java -cp "src;lib/*" Main test_partX.js
```

To pop up the visual Parse Tree window for your test file:
```powershell
java -cp "src;lib/*" org.antlr.v4.gui.TestRig JavaScript program -gui test_partX.js
```

*(Note for IntelliJ users: use the terminal above or make sure your run config passes `test_partX.js` as a program argument.)*

### Step 4: Push your branch when finished
```powershell
git add src/ test_partX.js
git commit -m "Phase 2 Part X: <short summary>"
git push -u origin phase2_partX_yourName
```

After everyone pushes, all 5 branches will be merged into `main` and verified together!
