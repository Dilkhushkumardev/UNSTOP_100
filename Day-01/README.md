<!-- markdownlint-disable MD013 MD033 MD041 -->
<div align="center">

<a href="../README.md">
  <img src="../assets/day-01.svg" alt="UNSTOP 100 - Day 01 Dashboard" width="100%" />
</a>

<br /><br />

<p>
  <a href="../README.md"><img src="https://img.shields.io/badge/Home-UNSTOP__100-2563EB?style=flat-square&labelColor=0F172A" alt="Home" /></a>
  <a href="../Day-02/README.md"><img src="https://img.shields.io/badge/Next-Day_02-38BDF8?style=flat-square&labelColor=0F172A" alt="Next Day 02" /></a>
  <a href="https://unstop.com/practice/100-days-of-code"><img src="https://img.shields.io/badge/Track-100_Day_Sprint-818CF8?style=flat-square&labelColor=0F172A" alt="Unstop Sprint" /></a>
  <img src="https://img.shields.io/badge/Status-3_%2F_3_Solved-22C55E?style=flat-square&labelColor=0F172A" alt="3 of 3 Solved" />
</p>

</div>

> [!NOTE]
> **Day 01 Focus:** Coordinate parity on grids (`O(1)`), directed graph in-degree/out-degree counting, and insertion-order `HashMap` frequency lookups.

---

## 🧩 Day 01 Problems

| # | Problem | Topics | Difficulty | Time | Space | Solution | Notes |
| :---: | :--- | :--- | :---: | :---: | :---: | :---: | :---: |
| **01** | [**CHESSBOARD**](https://unstop.com/code/challenge-assessment/250904?moduleId=372) | `String` `Array` | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) | `O(1)` | `O(1)` | [`Java`](./001-chessboard/001-chessboard.java) | [`Notes`](./001-chessboard/README.md) |
| **02** | [**Exchanging Gifts**](https://unstop.com/code/challenge-assessment/250196?moduleId=372) | `Graph` `Hashing` | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) | `O(n+m)` | `O(n)` | [`Java`](./002-exchanging-gifts/002-exchanging-gifts.java) | [`Notes`](./002-exchanging-gifts/README.md) |
| **03** | [**Distinct K**](https://unstop.com/code/challenge-assessment/250739?moduleId=372) | `Hash Map` `Strings` | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) | `O(N·L)` | `O(N·L)` | [`Java`](./003-distinct-k/003-distinct-k.java) | [`Notes`](./003-distinct-k/README.md) |

---

## 💡 Quick Intuition Previews

<details open>
<summary><strong>01. CHESSBOARD</strong> — Parity of 1-indexed column + row coordinates</summary>

- Map column `'a'..'h'` to `1..8` (`colChar - 'a' + 1`) and row `'1'..'8'` to `1..8`.
- Even `(col + row)` gives `"Black"`, odd gives `"White"`.
- Full breakdown: [`001-chessboard/README.md`](./001-chessboard/README.md) · [`001-chessboard.java`](./001-chessboard/001-chessboard.java)

</details>

<details>
<summary><strong>02. Exchanging Gifts</strong> — In-degree and out-degree tracking</summary>

- Track `given[i]` (out-degree) and `received[i]` (in-degree) across `m` gift pairs.
- The youngest member receives from all `n - 1` others (`received[i] == n - 1`) and gives none (`given[i] == 0`).
- Full breakdown: [`002-exchanging-gifts/README.md`](./002-exchanging-gifts/README.md) · [`002-exchanging-gifts.java`](./002-exchanging-gifts/002-exchanging-gifts.java)

</details>

<details>
<summary><strong>03. Distinct K</strong> — Frequency map + ordered array scan</summary>

- Store all `N` strings in an array to preserve insertion order while counting occurrences in a `HashMap`.
- Scan the array left to right and return the `k`-th string with `freq.get(s) == 1` (or `-1`).
- Full breakdown: [`003-distinct-k/README.md`](./003-distinct-k/README.md) · [`003-distinct-k.java`](./003-distinct-k/003-distinct-k.java)

</details>

---

<div align="center">

[← Back to Root Dashboard](../README.md) &nbsp;•&nbsp; [Next: Day 02 →](../Day-02/README.md)

</div>
