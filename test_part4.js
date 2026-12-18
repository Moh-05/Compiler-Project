// Phase 2 / Part 4 - parser input only. Run Main test_part4.js.
// Access and calls bind more tightly than arithmetic and assignment.
a.b[0](1).c;
const product = 1 + a.b[0](1).c * 3;
const item = rows[i + 1][key].value;
const chosen = (ready ? left : right).get().name;
factory()()(x, ...args,).items[0].run();
rows[i].value = f(x) + 2;
obj.default.class;
items.map(x => x.id);
(function(x) { return x; })(42);

// Constructor arguments belong to new, then access continues on its result.
const foo = new Foo(1, 2);
const blank = new Foo;
const result = new ns.Foo(1).bar()[0];
const instance = new registry[key](...args);
const wrapped = new Box(new Box(1)).value;
new Factory()();

// Array holes are allowed. A call argument cannot be empty between commas.
const empty = [];
const holes = [,,];
const values = [1, 2, ...arr];
const sparse = [, 1,, ...values, 4,];
const nested = [[1], [2, 3], {items: [x, y]}];
const first = [1, 2][0];

// Object keys, methods, shorthand, spread and nesting.
const opts = {a: 1, "b": 2, method() {}, ...obj};
const config = {name, 7: "seven", default: true, [key + 1]: values,};
const counter = {n: 0, add(x) { this.n += x; return this.n; }};
const methods = {[key](a, b) { return a + b; }, "reset"() {}};
const data = {child: {list: [1, ...values]}, ...config};
const read = data.child.list[0];

// Statement position selects block. Parentheses force object expression.
{}
{ let local = {}; }
const record = {};
({a: 1}).a;
function make() { return {ok: true}; }

// All literal families exposed by the shared lexer.
const literals = [true, false, null, undefined, 0, 1_000, 3.14, .5, 1e3, 0xFF, 0o17, 0b10, 'a', "b"];
const emptyText = ``;
const greeting = `Hello ${name}, id ${user.id}!`;
const lines = `first
second`;

// Test each INVALID snippet separately. Expect Syntax Errors > 0.
// INVALID: obj.;
// INVALID: obj[];
// INVALID: a.b[1;
// INVALID: fn(,x);
// INVALID: fn(x,,y);
// INVALID: fn(...);
// INVALID: new ;
// INVALID: new Foo(1,;
// INVALID: const a = [1 2];
// INVALID: const a = [...];
// INVALID: const a = [1, 2;
// INVALID: const o = {a: };
// INVALID: const o = {a: 1 b: 2};
// INVALID: const o = {,};
// INVALID: const o = {[ ]: 1};
// INVALID: const o = {...};
// INVALID: const o = {run(x)};
// INVALID: const o = {name: 1;
// INVALID: const s = `unfinished
