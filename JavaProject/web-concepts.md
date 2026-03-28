# Web Development Concepts

---

## HTML

HTML (HyperText Markup Language) is the structure of a web page.

### Common Tags

```html
<h1>       <!-- Heading level 1 -->
<header>   <!-- Page or section header -->
<meta>     <!-- Metadata (charset, viewport, description) -->
```

### Semantic Tags
Semantic tags clearly describe their meaning to the browser and developer.

| Tag | Purpose |
|---|---|
| `<header>` | Page or section header |
| `<article>` | Independent, self-contained content |
| `<h1>` – `<h6>` | Headings |
| `<img>` | Image |
| `<table>` | Tabular data |
| `<input>` | User input field |
| `<nav>` | Navigation links |
| `<footer>` | Page or section footer |

### Non-Semantic Tags
Non-semantic tags give no information about their content.

| Tag | Purpose |
|---|---|
| `<div>` | Block-level container |
| `<span>` | Inline container |

---

## CSS

CSS (Cascading Style Sheets) controls the visual presentation of HTML.

### Box Model

Every element is a box made of four layers:

```
┌─────────────────────────┐
│         Margin          │
│  ┌───────────────────┐  │
│  │      Border       │  │
│  │  ┌─────────────┐  │  │
│  │  │   Padding   │  │  │
│  │  │  ┌───────┐  │  │  │
│  │  │  │Content│  │  │  │
│  │  │  └───────┘  │  │  │
│  │  └─────────────┘  │  │
│  └───────────────────┘  │
└─────────────────────────┘
```

| Layer | Description |
|---|---|
| **Content** | The actual text or image |
| **Padding** | Space between content and border |
| **Border** | The border around the padding |
| **Margin** | Space outside the border (between elements) |

### CSS Priority (Specificity)

Styles are applied in this priority order (highest to lowest):

```
Inline styles  >  Internal (<style> tag)  >  External stylesheet
```

```html
<!-- 1. Inline (highest priority) -->
<p style="color: red;">Text</p>

<!-- 2. Internal -->
<style> p { color: blue; } </style>

<!-- 3. External (lowest priority) -->
<link rel="stylesheet" href="styles.css">
```

---

## JavaScript

### Variables

| Keyword | Scope | Re-declarable | Re-assignable | Hoisted |
|---|---|---|---|---|
| `var` | Function | Yes | Yes | Yes (as `undefined`) |
| `let` | Block | No | Yes | No |
| `const` | Block | No | No | No |

---

### Operators

#### Arithmetic
```
+   Addition
-   Subtraction
*   Multiplication
/   Division
%   Modulus (remainder)
**  Exponentiation  → 2 ** 3 = 8,  2 ** 4 = 16
++  Increment
--  Decrement
```

#### Increment / Decrement Examples
```js
x = 5
y = +x   // y = 5  (unary plus, no change)
x++      // returns 5, then x becomes 6  (post-increment)
++x      // x becomes 7, then returns 7  (pre-increment)
--y      // y becomes 4, then returns 4  (pre-decrement)
y--      // returns 4, then y becomes 3  (post-decrement)
```

#### Comparison
```
==    Equal (loose, type coercion)    → "2" == 2   is true
!=    Not equal (loose)
===   Strictly equal (no coercion)   → "2" === 2  is false
!==   Strictly not equal
>     Greater than
<     Less than
>=    Greater than or equal
<=    Less than or equal
```

#### Logical
```
&&   AND  → both must be true
||   OR   → at least one must be true
!    NOT  → inverts the boolean
```

#### Assignment
```
=    Assign
+=   Add and assign      → var += 2
-=   Subtract and assign → var -= 2   (e.g. var=8, var-=2 → var=6)
*=   Multiply and assign
/=   Divide and assign
%=   Modulus and assign
```

#### Unary
```
+x   Converts to number
-x   Negates value
++   Increment
--   Decrement
typeof   Returns data type as string  → typeof "hello" = "string"
```

#### Bitwise
```
&    AND  → (x & y)
|    OR   → (x | y)
~    NOT
<<   Left shift
>>   Right shift
>>>  Unsigned right shift
```

**Bitwise Example:**
```
x = 2  →  binary: 010
y = 3  →  binary: 011

(x & y) = 010  →  2
(x | y) = 011  →  3
```

**Binary counting:**
```
01  = 1
10  = 2
11  = 3
110 = 6
111 = 7
```

**Hexadecimal:**
```
0x2  = 2
0x8  = 8
0x16 = 22
```

---

### Control Flow

```
if
├── if / else
└── if / else if / else

switch          → matches a value to a case

Loops:
├── while       → runs while condition is true
├── for         → classic counter loop
├── for...in    → iterates over object keys
└── for...of    → iterates over iterable values (arrays, strings)

Loop Control:
├── break       → exits the loop
└── continue    → skips to next iteration
```

---

### DOM & Events

The **DOM (Document Object Model)** represents the HTML page as a tree of objects that JavaScript can manipulate.

| Event | Triggered When |
|---|---|
| `MouseEvent` | Mouse is clicked, moved, etc. |
| `FocusEvent` | Element gains or loses focus |
| `DragEvent` | Element is dragged |
| `ClipboardEvent` | Copy, cut, or paste action |
| `AnimationEvent` | CSS animation starts, ends, or repeats |
| `HashChangeEvent` | URL hash (`#`) changes |
| `PageTransitionEvent` | Page is loaded or unloaded |

---

### Async Programming

**Synchronous** — tasks run one by one (each waits for the previous to finish):
```
Task 1 → Task 2 → Task 3
```

**Asynchronous** — tasks can run in parallel without blocking:
```
Task 1 ─┐
Task 2 ─┼─ running in parallel
Task 3 ─┘
```

#### Promise

A **Promise** represents a value that will be available in the future.

| State | Meaning |
|---|---|
| `pending` | Operation not yet complete |
| `fulfilled` | Operation succeeded |
| `rejected` | Operation failed |

```js
fetch('https://api.example.com/data')
  .then(response => response.json())   // fulfilled
  .then(data => console.log(data))
  .catch(error => console.error(error)); // rejected
```

**Analogy:**
```
Sending a 1 MB file all at once  →  Promise (resolves when fully done)
Sending a 1 MB file in chunks    →  Stream  (data flows continuously: 1kb → 2kb → 3kb...)
```

#### async / await (cleaner Promise syntax)
```js
async function getData() {
  try {
    const response = await fetch('https://api.example.com/data');
    const data = await response.json();
    console.log(data);
  } catch (error) {
    console.error(error);
  }
}
```

---

## jQuery

jQuery is a JavaScript library that simplifies DOM manipulation, event handling, and animations.

### Syntax
```js
$(selector).action()
```

### Common Methods

| Method | Description | Example |
|---|---|---|
| `.click()` | Handles click event | `$("btn").click(fn)` |
| `.slideDown()` | Slides element down (shows it) | `$("#box").slideDown(500)` |
| `.slideUp()` | Slides element up (hides it) | `$("#box").slideUp(500)` |
| `.stop()` | Stops the current animation | `$("#box").stop()` |
| `.animate()` | Custom animation on CSS properties | `$("#box").animate({width: "200px"})` |

### Example
```js
$("#btn").click(function() {
  $("#box").slideDown(400);       // show with slide
});

$("#closeBtn").click(function() {
  $("#box").stop().slideUp(400);  // stop any running animation, then hide
});
```
