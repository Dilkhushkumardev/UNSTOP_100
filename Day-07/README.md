<!-- markdownlint-disable MD013 MD033 MD041 -->
<div align="center">

<a href="../README.md">
  <img src="../assets/day-07.svg" alt="UNSTOP 100 - Day 07 Dashboard" width="100%" />
</a>

<br /><br />

<p>
  <a href="../Day-06/README.md"><img src="https://img.shields.io/badge/Prev-Day_06-64748B?style=flat-square&labelColor=0F172A" alt="Previous Day 06" /></a>
  <a href="../README.md"><img src="https://img.shields.io/badge/Home-UNSTOP__100-2563EB?style=flat-square&labelColor=0F172A" alt="Home" /></a>
  <a href="../Day-08/README.md"><img src="https://img.shields.io/badge/Next-Day_08-38BDF8?style=flat-square&labelColor=0F172A" alt="Next Day 08" /></a>
  <img src="https://img.shields.io/badge/Status-4_%2F_4_Solved-22C55E?style=flat-square&labelColor=0F172A" alt="4 of 4 Solved" />
</p>

</div>

> [!NOTE]
> **Day 07 Focus:** Sliding-window queue tracking, array greedy partitioning, string indexing, and squared-distance coordinate sorting (`Array`, `Strings`, `Sorting`).

---

## 🧩 Day 07 Problems

| # | Problem | Topics | Difficulty | Time | Space | Solution | Notes |
| :---: | :--- | :--- | :---: | :---: | :---: | :---: | :---: |
| **24** | [**Recent Submissions**](https://unstop.com/code/challenge-assessment/250231?moduleId=411) | `Array` `Binary Search` `Queue` `Hash Map` `Hashing` | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) | `O(N)` | `O(N)` | [`Java`](./024-recent-submissions/024-recent-submissions.java) | [`Notes`](./024-recent-submissions/README.md) |
| **25** | [**Reena and Fruits**](https://unstop.com/code/challenge-assessment/250233?moduleId=411) | `Greedy` `Sorting` `Array` | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) | `O(N log N)` | `O(N)` | [`Java`](./025-reena-and-fruits/025-reena-and-fruits.java) | [`Notes`](./025-reena-and-fruits/README.md) |
| **26** | [**Kth Character**](https://unstop.com/code/challenge-assessment/250173?moduleId=411) | `Math` `Strings` `Two Pointers` | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) | `O(N)` | `O(N)` | [`Java`](./026-kth-character/026-kth-character.java) | [`Notes`](./026-kth-character/README.md) |
| **27** | [**At the center**](https://unstop.com/code/challenge-assessment/295026?moduleId=411) | `Array` `Sorting` | ![Medium](https://img.shields.io/badge/Medium-D97706?style=flat-square) | `O(N log N)` | `O(N)` | [`Java`](./027-at-the-center/027-at-the-center.java) | [`Notes`](./027-at-the-center/README.md) |

---

## 💡 Quick Intuition Previews

<details>
<summary><strong>24. Recent Submissions</strong> — Monotonic sliding window for active timestamps</summary>

- Maintain window bounds `left .. right` over strictly increasing timestamps `arr[]`.
- While `arr[right] - arr[left] >= 5000`, advance `left++` to expire older submissions, then track `Math.max(maxQueueSize, right - left + 1)`.
- Full breakdown: [`024-recent-submissions/README.md`](./024-recent-submissions/README.md) · [`024-recent-submissions.java`](./024-recent-submissions/024-recent-submissions.java)

</details>

<details>
<summary><strong>25. Reena and Fruits</strong> — Greedy sorted adjacent pairing</summary>

- Sort all `2N` fruit values ascending (`Arrays.sort(arr)`) so consecutive elements minimize loss under pairwise `min(a_i, b_i)`.
- Accumulate every even-indexed value (`arr[0], arr[2], ...`) in a `long` total `maxSum`.
- Full breakdown: [`025-reena-and-fruits/README.md`](./025-reena-and-fruits/README.md) · [`025-reena-and-fruits.java`](./025-reena-and-fruits/025-reena-and-fruits.java)

</details>

<details>
<summary><strong>26. Kth Character</strong> — Direct reverse-index lookup in <code>O(1)</code> after read</summary>

- After reversing a string of length `n`, the `k`-th (`1`-based) character is simply the character at index `(n - k)` in `s`.
- Avoid allocating a reversed copy and print `s.charAt(n - k)` directly.
- Full breakdown: [`026-kth-character/README.md`](./026-kth-character/README.md) · [`026-kth-character.java`](./026-kth-character/026-kth-character.java)

</details>

<details open>
<summary><strong>27. At the center</strong> — Squared Euclidean distance sorting in <code>O(N log N)</code></summary>

- Sort all `N` coordinates by `distSq = (long) x * x + (long) y * y` using a `Comparable<Person>` wrapper to avoid floating-point `Math.sqrt`.
- After `Arrays.sort(people)`, print the first `K` `(x, y)` pairs buffered in a `StringBuilder`.
- Full breakdown: [`027-at-the-center/README.md`](./027-at-the-center/README.md) · [`027-at-the-center.java`](./027-at-the-center/027-at-the-center.java)

</details>

---

<div align="center">

[← Previous: Day 06](../Day-06/README.md) &nbsp;•&nbsp; [Root Dashboard](../README.md) &nbsp;•&nbsp; [Next: Day 08 →](../Day-08/README.md)

</div>
