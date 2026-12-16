// =====================================================================
// Part 2 tests: Expressions, Precedence & Associativity
// كل سطر لازم ينقرأ بدون Syntax Errors
// =====================================================================

// ---- Postfix / Prefix ----
count++;
count--;
++count;
--count;
let notDone = !finished;
let bits = ~mask;
let neg = -value;
let pos = +text;
let kind = typeof value;
let nothing = void 0;
delete cache;

// ---- Power: right associative -> 2 ** (3 ** 2) = 512 ----
let power = 2 ** 3 ** 2;

// ---- Math: * before + ----
let math = 1 + 2 * 3 - 4 / 2 % 3;
let grouped = (1 + 2) * 3;
let leftToRight = 10 - 3 - 2;

// ---- Shifts ----
let shifted = a << 2 >> 1 >>> 3;

// ---- Comparisons, in, instanceof ----
let cmp = a < b;
let cmp2 = a <= b && c >= d && e > f;
let hasKey = key in table;
let isList = items instanceof Array;

// ---- Equality ----
let same = a == b;
let strict = a === b;
let diff = a != b;
let strictDiff = a !== b;

// ---- Bitwise logic: & then ^ then | ----
let bitMix = a & b ^ c | d;

// ---- Logical and nullish ----
let both = ready && loaded;
let either = cached || fetched;
let fallback = userName ?? "guest";

// ---- Ternary: right associative ----
let grade = score > 90 ? "A" : score > 80 ? "B" : "C";

// ---- Assignment: right associative ----
x = y = 5;
total += 10;
total -= 1;
total *= 2;
total /= 4;
total %= 3;

// ---- Everything together ----
result = a + b * c ** 2 > limit && !done ? x++ : y ?? 0;

// =====================================================================
// Invalid tests: شيل الـ // عن أي سطر لتشوف الـ Syntax Error
// =====================================================================
// a + ;          // ناقص رقم بعد +
// x = ;          // ناقص قيمة بعد =
// a ? b ;        // الـ ternary ناقصها :
// * 5;           // ما في شي قبل *
// a === === b;   // عمليتين ورا بعض
