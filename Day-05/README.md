<!-- markdownlint-disable MD013 MD033 MD041 -->
<div align="center">

<a href="../README.md">
  <img src="../assets/day-05.svg" alt="UNSTOP 100 - Day 05 Dashboard" width="100%" />
</a>

<br /><br />

<p>
  <a href="../Day-04/README.md"><img src="https://img.shields.io/badge/Prev-Day_04-64748B?style=flat-square&labelColor=0F172A" alt="Previous Day 04" /></a>
  <a href="../README.md"><img src="https://img.shields.io/badge/Home-UNSTOP__100-2563EB?style=flat-square&labelColor=0F172A" alt="Home" /></a>
  <a href="../Day-06/README.md"><img src="https://img.shields.io/badge/Next-Day_06-38BDF8?style=flat-square&labelColor=0F172A" alt="Next Day 06" /></a>
  <img src="https://img.shields.io/badge/Status-4_%2F_4_Solved-22C55E?style=flat-square&labelColor=0F172A" alt="4 of 4 Solved" />
</p>

</div>

> [!NOTE]
> **Day 05 Focus:** Direct-addressed frequency counting, ad-hoc simulation, and string processing (`Array`, `AD HOC`, `Strings`).

---

## 🧩 Day 05 Problems

| # | Problem | Topics | Difficulty | Time | Space | Solution | Notes |
| :---: | :--- | :--- | :---: | :---: | :---: | :---: | :---: |
| **16** | [**Repeating Box**](https://unstop.com/code/challenge-assessment/250490?moduleId=409) | `Hash Table` `Array` | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) | `O(n + U)` | `O(U)` | [`Java`](./016-repeating-box/016-repeating-box.java) | [`Notes`](./016-repeating-box/README.md) |
| **17** | [**Chocolate Store**](https://unstop.com/code/challenge-assessment/307596?moduleId=409) | `String` `Array` | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) | `O(Q · L)` | `O(Q · L)` | [`Java`](./017-chocolate-store/017-chocolate-store.java) | [`Notes`](./017-chocolate-store/README.md) |
| **18** | [**Basic Encoding**](https://unstop.com/code/challenge-assessment/250902?moduleId=409) | `Hash Map` `Math` `Array` `AD HOC` | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) | `O(Q + M)` | `O(M)` | [`Java`](./018-basic-encoding/018-basic-encoding.java) | [`Notes`](./018-basic-encoding/README.md) |
| **19** | [**Backspace String Compare**](https://unstop.com/code/challenge-assessment/250155?moduleId=409) | `Stack` `Simulation` `Two Pointers` `Strings` | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) | `O(N + M)` | `O(N + M)` | [`Java`](./019-backspace-string-compare/019-backspace-string-compare.java) | [`Notes`](./019-backspace-string-compare/README.md) |

---

## 💡 Quick Intuition Previews

<details>
<summary><strong>16. Repeating Box</strong> — Direct-addressed frequency array for the repeated label</summary>

- Given `boxes = 2 * n` and one box label occurring `required = boxes / 2` (`n`) times, count frequencies directly in `int[10001]` because `0 <= label[i] <= 10^4`.
- Scan `0..10000` and output the label with `freq[label] == required`.
- Full breakdown: [`016-repeating-box/README.md`](./016-repeating-box/README.md) · [`016-repeating-box.java`](./016-repeating-box/016-repeating-box.java)

</details>

<details>
<summary><strong>17. Chocolate Store</strong> — Overflow-safe stock tracking via HashMap and buffered I/O</summary>

- Track available inventory per chocolate name using `Map<String, Long> stock = new HashMap<>()` so cumulative restocks never overflow 32-bit `int`.
- For purchase queries (type `2`), output `sold = Math.min(available, quantity)` buffered in a `StringBuilder` and deduct `sold` from stock.
- Full breakdown: [`017-chocolate-store/README.md`](./017-chocolate-store/README.md) · [`017-chocolate-store.java`](./017-chocolate-store/017-chocolate-store.java)

</details>

<details>
<summary><strong>18. Basic Encoding</strong> — Bounded <code>long[]</code> frequency array with min/max tie-breaking</summary>

- Accumulate `freq[b] += a` in `long[100001]` (`b <= 100,000`, cumulative count can reach <code>10<sup>10</sup></code>).
- Find `minFreq` and `maxFreq` in Pass 1 (`0` if `minFreq == maxFreq`), then pick smallest `b` for `minFreq` and largest `b` for `maxFreq` in Pass 2 to maximize `|largestForMaxFreq - smallestForMinFreq|`.
- Full breakdown: [`018-basic-encoding/README.md`](./018-basic-encoding/README.md) · [`018-basic-encoding.java`](./018-basic-encoding/018-basic-encoding.java)

</details>

<details open>
<summary><strong>19. Backspace String Compare</strong> — Linear <code>StringBuilder</code> stack simulation</summary>

- Process `bob` and `alice` left-to-right with `process(s)`: append characters to a `StringBuilder` and delete the last character (`sb.deleteCharAt(sb.length() - 1)`) whenever `'#'` appears on a non-empty buffer.
- Compare the normalized strings with `finalBob.equals(finalAlice)` to print `"YES"` or `"NO"`.
- Full breakdown: [`019-backspace-string-compare/README.md`](./019-backspace-string-compare/README.md) · [`019-backspace-string-compare.java`](./019-backspace-string-compare/019-backspace-string-compare.java)

</details>

---

<div align="center">

[← Previous: Day 04](../Day-04/README.md) &nbsp;•&nbsp; [Root Dashboard](../README.md) &nbsp;•&nbsp; [Next: Day 06 →](../Day-06/README.md)

</div>
