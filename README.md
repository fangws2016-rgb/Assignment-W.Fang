# Lab U4.8 — Algorithms with Loops

Three required problems. AP 2.9, AP 2.10, IB B2.3.3.

| # | Method |  |
|---|---|---|
| 1 | `addOdds(int n)` |  |
| 2 | `printSumUpTo(int n)` |  |
| 3 | `isPerfectSquare(int n)` |  |

## 1 — addOdds

Sum the odd integers from 1 to n with a `for` loop.
`addOdds(10)` returns **25**, which is 1 + 3 + 5 + 7 + 9.

## 2 — printSumUpTo

`printSumUpTo(6)` returns the String `"1 + 2 + 3 + 4 + 5 + 6 = 21"`.

**It returns a String. It does not print.** Note the return type in the starter
code — the older version of this lab declared it `void` and then described it as
returning the string, which cannot both be true.

The hard part is the separator. There are six numbers and **five** `+` signs. Work
out where the separator goes before you start typing.

## 3 — isPerfectSquare

**Addition only.** No `Math.sqrt`, no division, no nested loops.

For any integer x ≥ 1, x² is the sum of the odd integers starting at 1:

```
1 = 1          1
4 = 1 + 3      2²
9 = 1 + 3 + 5  3²
```

So add successive odd numbers until the running total meets or passes n. If it
lands exactly on n, n is a perfect square. Check that `isPerfectSquare(1)` is true.

## Extra credit

Only after the three required problems work. The stubs are already in
`AlgorithmsWithLoops.java`, below the required problems, and `main` already calls them.

**Lab U4.8 extra credit**

- `isPerfect(int number)` — a perfect number equals the sum of its proper divisors. 6 and 28 are the small ones.
- `fibonacci(int n)` **iteratively** — two rolling variables. Compare it with the recursive version you wrote on CodingBat.

Ask before starting `closestFraction` — the original specification for it is incomplete.

**Lab U4.9 — More Algorithms with Iteration (10  each)**

- `heronSqrt(double n)` — Heron's method: keep averaging `guess` and `n / guess` until it stops changing.
- `expSeries(double x)` — e<sup>x</sup> as 1 + x + x²/2! + x³/3! + … until the next term is under 0.000001. Use `double` for the factorial.
- `estimatePi(int )` — random points in a unit square; the fraction inside the quarter circle approaches π/4. Start with this one.

Scored per problem.

## Getting started

1. On the template repository's page, click **Use this template → Create a new
   repository**. Make it yours (your account), then create it.
2. In IntelliJ: **File → New → Project from Version Control**, paste YOUR new
   repository's URL, **Clone**. The project is already set up: there is nothing to
   configure. If IntelliJ says the project SDK is missing, pick any Java 17 or newer
   from the list it offers.
3. Open `AlgorithmsWithLoops.java` and click the green ▶ next to `main`.

## Submitting

Commit and push each time you stop — **Git → Commit**, then **Git → Push**. Pushing is
what submits it.
