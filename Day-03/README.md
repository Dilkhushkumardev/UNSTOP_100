<!-- markdownlint-disable MD013 MD033 MD041 -->
<div align="center">

<a href="../README.md">
  <img src="../assets/day-03.svg" alt="UNSTOP 100 - Day 03 Dashboard" width="100%" />
</a>

<br /><br />

<p>
  <a href="../Day-02/README.md"><img src="https://img.shields.io/badge/Prev-Day_02-64748B?style=flat-square&labelColor=0F172A" alt="Previous Day 02" /></a>
  <a href="../README.md"><img src="https://img.shields.io/badge/Home-UNSTOP__100-2563EB?style=flat-square&labelColor=0F172A" alt="Home" /></a>
  <a href="../Day-04/README.md"><img src="https://img.shields.io/badge/Next-Day_04-38BDF8?style=flat-square&labelColor=0F172A" alt="Next Day 04" /></a>
  <img src="https://img.shields.io/badge/Status-4_%2F_4_Solved-22C55E?style=flat-square&labelColor=0F172A" alt="4 of 4 Solved" />
</p>

</div>

> [!NOTE]
> **Day 03 Focus:** Dynamic score stack simulation, in-place two-pointer partitioning, ASCII boolean lookup sets, and sliding-window bit contribution via prefix sums.

---

## 🧩 Day 03 Problems

| # | Problem | Topics | Difficulty | Time | Space | Solution | Notes |
| :---: | :--- | :--- | :---: | :---: | :---: | :---: | :---: |
| **08** | [**Basketball Game**](https://unstop.com/code/challenge-assessment/250404?moduleId=407) | `Stack` `Array` | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) | `O(n)` | `O(n)` | [`Java`](./008-basketball-game/008-basketball-game.java) | [`Notes`](./008-basketball-game/README.md) |
| **09** | [**Push the Zeroes**](https://unstop.com/code/challenge-assessment/250721?moduleId=407) | `Two Pointers` `Array` | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) | `O(n)` | `O(1)` | [`Java`](./009-push-the-zeroes/009-push-the-zeroes.java) | [`Notes`](./009-push-the-zeroes/README.md) |
| **10** | [**Consistent Car Models**](https://unstop.com/code/challenge-assessment/250500?moduleId=407) | `Strings` `Hash Table` | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) | `O(n·L)` | `O(1)` | [`Java`](./010-consistent-car-models/010-consistent-car-models.java) | [`Notes`](./010-consistent-car-models/README.md) |
| **11** | [**Sum of Different Bits**](https://unstop.com/code/challenge-assessment/250546?moduleId=407) | `Prefix Sum` `Sliding Window` | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) | `O(n+m)` | `O(m)` | [`Java`](./011-sum-of-different-bits/011-sum-of-different-bits.java) | [`Notes`](./011-sum-of-different-bits/README.md) |

---

## 💡 Quick Intuition Previews

<details open>
<summary><strong>08. Basketball Game</strong> — Score history list simulation</summary>

- Maintain an `ArrayList<Integer>` of valid round scores.
- Process integer values, `"C"` (remove last), `"D"` (double last), and `"+"` (sum last two), then total the remaining list.
- Full breakdown: [`008-basketball-game/README.md`](./008-basketball-game/README.md) · [`008-basketball-game.java`](./008-basketball-game/008-basketball-game.java)

</details>

<details>
<summary><strong>09. Push the Zeroes</strong> — In-place two-pointer compaction</summary>

- Maintain `nonZeroIndex` to overwrite non-zero values toward the front in original relative order.
- Fill indices `[nonZeroIndex .. n - 1]` with `0`.
- Full breakdown: [`009-push-the-zeroes/README.md`](./009-push-the-zeroes/README.md) · [`009-push-the-zeroes.java`](./009-push-the-zeroes/009-push-the-zeroes.java)

</details>

<details>
<summary><strong>10. Consistent Car Models</strong> — <code>boolean[256]</code> allowed-character filter</summary>

- Mark every character in `components` in a fixed `boolean[256]` lookup array.
- Count models whose every character has `allowed[ch] == true`.
- Full breakdown: [`010-consistent-car-models/README.md`](./010-consistent-car-models/README.md) · [`010-consistent-car-models.java`](./010-consistent-car-models/010-consistent-car-models.java)

</details>

<details>
<summary><strong>11. Sum of Different Bits</strong> — Bit-by-bit sliding window range count via prefix sums</summary>

- Position `a[j]` aligns with `b[j .. j + (m - n)]` across all `m - n + 1` substrings of `b`.
- Precompute `prefixOnes` on `b` to count mismatches (`ones` if `a[j] == '0'`, else `zeros`) in `O(1)` per index of `a`.
- Full breakdown: [`011-sum-of-different-bits/README.md`](./011-sum-of-different-bits/README.md) · [`011-sum-of-different-bits.java`](./011-sum-of-different-bits/011-sum-of-different-bits.java)

</details>

---

<div align="center">

[← Previous: Day 02](../Day-02/README.md) &nbsp;•&nbsp; [Root Dashboard](../README.md) &nbsp;•&nbsp; [Next: Day 04 →](../Day-04/README.md)

</div>
