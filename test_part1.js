// Part 1 tests: declarations, blocks, return, break, continue, throw, debugger

// Variable declarations (single and multiple)
let x;
let y = 10;
const a = 1, b = 2, c = a + b;
var name = "Moh", flag = true;

// Code blocks and empty statements
{
    let inner = 5;
    ;
}

// Labeled loop + break / continue
outerLoop: while (x > 0) {
    if (x === 3) {
        continue outerLoop;
    }
    if (x === 1) {
        break;
    }
    x--;
}

// Return, throw, debugger inside a function
function check(val) {
    debugger;
    if (val < 0) {
        throw "Invalid value";
    }
    return val * 2;
}

// Expression statements
y = 20;
check(y);

// Invalid syntax tests (uncomment one line at a time to verify Syntax Errors):
// let = 5;
// const a = 1, ;
// throw ;
// break 123;
