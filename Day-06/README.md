<!-- markdownlint-disable MD013 MD033 MD041 -->
<div align="center">

<a href="../README.md">
  <img src="../assets/day-06.svg" alt="UNSTOP 100 - Day 06 Dashboard" width="100%" />
</a>

<br /><br />

<p>
  <a href="../Day-05/README.md"><img src="https://img.shields.io/badge/Prev-Day_05-64748B?style=flat-square&labelColor=0F172A" alt="Previous Day 05" /></a>
  <a href="../README.md"><img src="https://img.shields.io/badge/Home-UNSTOP__100-2563EB?style=flat-square&labelColor=0F172A" alt="Home" /></a>
  <a href="../Day-07/README.md"><img src="https://img.shields.io/badge/Next-Day_07-38BDF8?style=flat-square&labelColor=0F172A" alt="Next Day 07" /></a>
  <img src="https://img.shields.io/badge/Status-4_%2F_4_Solved-22C55E?style=flat-square&labelColor=0F172A" alt="4 of 4 Solved" />
</p>

</div>

> [!NOTE]
> **Day 06 Focus:** Running prefix maximums, sorted two-pointer search, greedy interval scheduling, and sorting + prefix sums (`Array`, `Sorting`).

---

## 🧩 Day 06 Problems

| # | Problem | Topics | Difficulty | Time | Space | Solution | Notes |
| :---: | :--- | :--- | :---: | :---: | :---: | :---: | :---: |
| **20** | [**Convert it**](https://unstop.com/code/challenge-assessment/306079?moduleId=410) | `Prefix Sum` `Array` `Data structure and algorithm` | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) | `O(N)` | `O(N)` | [`Java`](./020-convert-it/020-convert-it.java) | [`Notes`](./020-convert-it/README.md) |
| **21** | [**Mary and Flowers**](https://unstop.com/code/challenge-assessment/250137?moduleId=410) | `Two Pointers` `Binary Search` `Sorting` `Array` | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) | `O(N)` | `O(N)` | [`Java`](./021-mary-and-flowers/021-mary-and-flowers.java) | [`Notes`](./021-mary-and-flowers/README.md) |
| **22** | [**Non-overlapping Intervals**](https://unstop.com/code/challenge-assessment/250531?moduleId=410) | `Greedy` `Sorting` | ![Medium](https://img.shields.io/badge/Medium-D97706?style=flat-square) | `O(n log n)` | `O(n)` | [`Java`](./022-non-overlapping-intervals/022-non-overlapping-intervals.java) | [`Notes`](./022-non-overlapping-intervals/README.md) |
| **23** | [**Beer Purchase**](https://unstop.com/code/challenge-assessment/306969?moduleId=410) | `Binary Search` `Math` `Array` | ![Medium](https://img.shields.io/badge/Medium-D97706?style=flat-square) | `O(N log N)` | `O(N)` | [`Java`](./023-beer-purchase/023-beer-purchase.java) | [`Notes`](./023-beer-purchase/README.md) |

---

## 💡 Quick Intuition Previews

<details>
<summary><strong>20. Convert it</strong> — Single-pass running prefix maximum transformation</summary>

- Track `maxSoFar = Math.max(maxSoFar, arr[i])` while scanning left-to-right and update each entry via `arr[i] = arr[i] + maxSoFar`.
- Outputs all transformed integers in a single `O(N)` pass without recomputing prefix maxima per index.
- Full breakdown: [`020-convert-it/README.md`](./020-convert-it/README.md) · [`020-convert-it.java`](./020-convert-it/020-convert-it.java)

</details>

<details>
<summary><strong>21. Mary and Flowers</strong> — Two-pointer scan with duplicate tie-breaking</summary>

- Start `left = 0` and `right = n - 1` on the sorted array and adjust the pointer with `sum < t` (`left++`) or `sum > t` (`right--`).
- On `sum == t`, shift `right` leftward over equal duplicates (`while (right > left + 1 && a[right - 1] == a[right]) right--;`) to print the earliest pair `(left, right)`.
- Full breakdown: [`021-mary-and-flowers/README.md`](./021-mary-and-flowers/README.md) · [`021-mary-and-flowers.java`](./021-mary-and-flowers/021-mary-and-flowers.java)

</details>

<details>
<summary><strong>22. Non-overlapping Intervals</strong> — Greedy earliest-end-time interval scheduling</summary>

- Sort all intervals ascending by end time (`Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]))`) so each kept interval leaves maximum room ahead.
- Track `lastEnd = Integer.MIN_VALUE`: whenever `interval[0] < lastEnd`, discard the interval (`removals++`); otherwise update `lastEnd = interval[1]`.
- Full breakdown: [`022-non-overlapping-intervals/README.md`](./022-non-overlapping-intervals/README.md) · [`022-non-overlapping-intervals.java`](./022-non-overlapping-intervals/022-non-overlapping-intervals.java)

</details>

<details open>
<summary><strong>23. Beer Purchase</strong> — Greedy sorted prefix sums with closed-form day count</summary>

- Sort initial prices ascending (`Arrays.sort(a)`) and accumulate `prefixSum` of the `k` cheapest shops (`k = 1 .. N`).
- If `prefixSum > x`, stop early; otherwise add `days = (x - prefixSum) / k + 1` to accumulate total bottles safely in `long`.
- Full breakdown: [`023-beer-purchase/README.md`](./023-beer-purchase/README.md) · [`023-beer-purchase.java`](./023-beer-purchase/023-beer-purchase.java)

</details>

---

<div align="center">

[← Previous: Day 05](../Day-05/README.md) &nbsp;•&nbsp; [Root Dashboard](../README.md) &nbsp;•&nbsp; [Next: Day 07 →](../Day-07/README.md)

</div>
