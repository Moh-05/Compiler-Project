// Run Main test_part5.js for the valid cases.
function add(a, b) { return a + b; }
const identity = function(x) { return x; };
const named = function square(x) { return x * x; };
const double = x => x * 2;
const empty = () => {};
const zero = () => 0;
const sum = (a, b) => a + b;
const increment = x => { return x + 1; };
const pair = (x, y) => { return [x, y]; };
const wrap = x => ({value: x});
function collect(a = 1, b = a + 2, ...rest) { return rest; }
const all = (...args) => args;
const first = (x = 1, ...others) => x;
const trailing = (x,) => x;
async function load(id) { return fetch(id); }
const request = async function(id) { return load(id); };
const later = async x => load(x);
const start = async () => { return load(1); };
function* gen() {}
const iter = function* (x) { return x; };
async function* stream() {}
(function() { return 42; })();
((x) => x + 1)(2);
fn(x => x + 1);
items.map(function(item) { return item.value; });
const makeAdder = a => b => a + b;

// For each case below, remove its comment prefix and test separately.
// INVALID: function misplaced(...xs, y) {}
// INVALID: function twice(...xs, ...ys) {}
// INVALID: function bad(...xs,) {}
// INVALID: const bad = (...xs = 1) => xs;
// INVALID: const bad = (x = ) => x;
// INVALID: const bad = (x,,y) => y;
// INVALID: const bad = x => ;
// INVALID: const bad = (x, y) => { return x + y; ;
// INVALID: const bad = function* () => {};
// INVALID: const bad = async => ;

// Async and generator expressions using Part 2.
async function read(id) { const x = await load(id); return x; }
const readOne = async (x) => await load(x) + 1;
function* values() { yield; yield 1; yield* other; }
const next = function* () { const x = yield 2 + 3; yield* more(x); };
async function* events() { yield await read(1); }
// INVALID: function* broken() { yield*; }
// INVALID: async function broken() { return await; }
