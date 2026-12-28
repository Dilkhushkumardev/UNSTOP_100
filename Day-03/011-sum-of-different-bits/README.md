<!-- markdownlint-disable MD013 MD033 MD041 -->
<h2><a href="https://unstop.com/code/challenge-assessment/250546?moduleId=407">11. Sum of Different Bits</a></h2><h3>Easy</h3><hr><p>You are given two binary strings <code>a</code> and <code>b</code>, where the length of string <code>a</code> is less than or equal to the length of string <code>b</code>. Your task is to find the total number of differing bits when string <code>a</code> is compared with every possible substring of <code>b</code> that is of the same length as <code>a</code>. A bit is considered different if the corresponding bits in the same positions of <code>a</code> and the substring of <code>b</code> are not equal.</p>

<p>&nbsp;</p>
<p><strong>Input Format:</strong></p>

<p>The first line of input consists of string a.</p>
<p>The second line of input consists of string b.</p>

<p>&nbsp;</p>
<p><strong>Output Format:</strong></p>

<p>Print a single line of output consisting of the total sum after comparing the bits.</p>

<p>&nbsp;</p>
<p><strong class="example">Examples:</strong></p>

<pre>
<strong>Input:</strong>
01
00111
<strong>Output:</strong> 3
<strong>Explanation:</strong>
The substrings of b of length 2 (length of a) are: '00', '01', '11', '11'

Comparing a = 01 with each substring:
01 vs 00 has 1 differing bits.
01 vs 01 has 0 differing bit.
01 vs 11 has 1 differing bit.
01 vs 11 has 1 differing bit.
Total differing bits = 1 + 0 + 1 + 1 = 3
</pre>

<pre>
<strong>Input:</strong>
101
11001
<strong>Output:</strong> 4
<strong>Explanation:</strong>
The substrings of b of length 3 (length of a) are: 110, 100, and 001.
Comparing a = 101 with each substring:
101 vs 110 has 2 differing bits.
101 vs 100 has 1 differing bit.
101 vs 001 has 1 differing bit.
Total differing bits = 2 + 1 + 1 = 4.
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
  <li><code>1 &le; a.length &le; b.length &le; 2 * 10<sup>5</sup></code></li>
</ul>

<p>&nbsp;</p>
<p><strong>Topics:</strong> <code>String</code>, <code>Prefix Sum</code>, <code>Sliding Window</code>, <code>Strings</code></p>
<p><strong>Companies:</strong> Google</p>

<p>&nbsp;</p>
<p><strong>Expected Complexities:</strong></p>

<ul>
  <li><strong>Time Complexity:</strong> <code>O(n + m)</code></li>
  <li><strong>Auxiliary Space:</strong> <code>O(m)</code></li>
</ul>
