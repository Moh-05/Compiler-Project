
if (x > 0) {
  x = x - 1;
} else if (x < 0) {
  x = x + 1;
} else {
  x = 0;
}


while (x > 0) x = x - 1;
do {
  x = x + 1;
} while (x < 5);

for (let i = 0; i < 3; i = i + 1) {
  x = x + i;
}
for (;;) {
  break;
}
for (const item of items) {
  total = total + item;
}
for (let key in obj) {
  count = count + 1;
}


switch (mode) {
  case 1:
    res = "one";
    break;
  case 2:
  case 3:
    res = "two or three";
    break;
  default:
    res = "other";
}

try {
  risky();
} catch (err) {
  handle(err);
} finally {
  cleanup();
}

try {
  risky();
} catch {
  fallback();
}

try {
  risky();
} finally {
  cleanup();
}