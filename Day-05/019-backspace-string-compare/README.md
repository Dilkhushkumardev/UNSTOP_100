<!-- markdownlint-disable MD013 MD033 MD041 -->
# 19. Backspace String Compare

> **Unstop 100-Day Coding Sprint (`#100DaysOfCode`)** • Day 05 • Problem 04

<p>
  <a href="../../README.md"><img src="https://img.shields.io/badge/Home-UNSTOP__100-2563EB?style=flat-square&labelColor=0F172A" alt="Home" /></a>
  <a href="../README.md"><img src="https://img.shields.io/badge/Day_05-Dashboard-38BDF8?style=flat-square&labelColor=0F172A" alt="Day 05 Dashboard" /></a>
  <a href="./019-backspace-string-compare.java"><img src="https://img.shields.io/badge/Java_21-Solution-22C55E?style=flat-square&labelColor=0F172A" alt="Java Solution" /></a>
  <a href="https://unstop.com/code/challenge-assessment/250155?moduleId=409"><img src="https://img.shields.io/badge/Unstop-Problem_Page-818CF8?style=flat-square&labelColor=0F172A" alt="Unstop Problem" /></a>
</p>

| Metric | Details |
| :--- | :--- |
| **Problem** | [Backspace String Compare](https://unstop.com/code/challenge-assessment/250155?moduleId=409) |
| **Difficulty** | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) (`100 Points`) |
| **Topics** | `Stack`, `Simulation`, `Two Pointers`, `Strings` |
| **Companies** | TCS, Avizva, Wipro, Infosys |
| **Submission** | ✅ Accepted (`10 / 10` test cases passed) |
| **Complexity** | Time: `O(N + M)` • Space: `O(N + M)` |
| **Solution File** | [`019-backspace-string-compare.java`](./019-backspace-string-compare.java) |

---

## 🧩 Problem Summary

Alice and Bob each type a string on a typewriter where the `'#'` key acts as a **backspace**, deleting the last typed character (or doing nothing if the current text buffer is already empty). Given both keystroke sequences `Bob` and `Alice`, determine whether they produce the exact same final word.

### Input & Output Format

- **Input:** First line contains string `Bob`; second line contains string `Alice`.
- **Output:** Print `"YES"` if both final typed strings match after processing all `'#'` backspaces, otherwise print `"NO"`.

### Examples

- **Input:** `ab#c` / `ad#c` → **Output:** `YES` *(Bob produces `"ac"` and Alice produces `"ac"`, so they match)*
- **Input:** `a#c` / `b` → **Output:** `NO` *(Bob produces `"c"` and Alice produces `"b"`, so they do not match)*

### Constraints

- $1 \le |Bob|, |Alice| \le 10^5$
- `Bob` and `Alice` contain only lowercase English letters (`'a'`–`'z'`) and `'#'` characters.

---

## 💡 Intuition & Approach

1. Simulate typing left-to-right with `process(String s)` backed by a `StringBuilder` acting as a character stack.
2. For each character `ch`:
   - If `ch == '#'` and `sb.length() > 0`, delete the top character with `sb.deleteCharAt(sb.length() - 1)` (ignoring extra backspaces when `sb` is empty).
   - Otherwise, append `ch` to `sb`.
3. Compare `process(bob).equals(process(alice))` and print `"YES"` if equal, or `"NO"` otherwise.

---

## ⏱️ Complexity Analysis

- **Time Complexity:** `O(N + M)` — Each character in `Bob` (length `N`) and `Alice` (length `M`) is appended and deleted at most once.
- **Auxiliary Space:** `O(N + M)` — Stores the normalized output buffers in two `StringBuilder` instances.

---

## 💻 Java Solution

```java
import java.io.*;

class Main {

    private static String process(String s) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch == '#') {
                // Delete the last character if the text is not empty
                if (sb.length() > 0) {
                    sb.deleteCharAt(sb.length() - 1);
                }
            } else {
                sb.append(ch);
            }
        }

        return sb.toString();
    }

    public static void main(String[] args) throws IOException {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
            String bob = br.readLine();
            String alice = br.readLine();

            if (bob == null || alice == null) return;

            bob = bob.trim();
            alice = alice.trim();

            String finalBob = process(bob);
            String finalAlice = process(alice);

            if (finalBob.equals(finalAlice)) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }
}
```
