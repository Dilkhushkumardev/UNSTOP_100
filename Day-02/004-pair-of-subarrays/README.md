<!-- markdownlint-disable MD013 MD033 MD041 -->
<h2><a href="https://unstop.com/code/challenge-assessment/305915?moduleId=406">4. Pair of Subarrays</a></h2><h3>Easy</h3><hr><p>You are given an array <code>A</code> of size <code>N</code>.</p>

<p>Your task is to <strong>count the number of unique pairs of non-overlapping subarrays</strong> such that both subarrays have the <strong>same sum</strong>.</p>

<p>Each subarray is defined by a pair of indices <code>[L, R]</code> (1-based indexing), where <code>1 &le; L &le; R &le; N</code>.</p>

<p>Two subarrays <strong>must not overlap</strong>, meaning they <strong>should not share any common index</strong>.</p>

<p>Also, the pair <code>([L1, R1], [L2, R2])</code> is considered <strong>the same as</strong> <code>([L2, R2], [L1, R1])</code>, so count each valid pair <strong>only once</strong>.</p>

<p>&nbsp;</p>
<p><strong>Input Format:</strong></p>

<p>The first line of input contains an integer <strong>N</strong>, representing the array size.</p>
<p>The second line of input contain <strong>N</strong> space-separated integers,representing the elements of array A.</p>

<p>&nbsp;</p>
<p><strong>Output Format:</strong></p>

<p>Display a single integer representing the required number of pairs.</p>

<p>&nbsp;</p>
<p><strong class="example">Examples:</strong></p>

<pre>
<strong>Input:</strong>
4
1 -1 2 -2
<strong>Output:</strong> 2
<strong>Explanation:</strong>
The array is [1, -1, 2, -2].
There are two pairs of subarrays with equal sums that do not overlap:
Subarray from index 1 to 2: [1, -1] with sum 1 - 1 = 0
Subarray from index 3 to 4: [2, -2] with sum 2 - 2 = 0
Subarray from index 1 to 1: [1] with sum 1
Subarray from index 2 to 3: [-1, 2] with sum -1 + 2 = 1
Therefore, the output is 2.
</pre>

<pre>
<strong>Input:</strong>
3
1 2 3
<strong>Output:</strong> 1
<strong>Explanation:</strong>
The array is [1, 2, 3].
There is only one pair of subarrays with equal sums that do not overlap:
Subarray from index 1 to 2: [1, 2] with sum 1 + 2 = 3
Subarray from index 3 to 3: [3] with sum 3
Therefore, the output is 1.
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
  <li><code>1 &le; <strong>N</strong> &le; 2000</code></li>
  <li><code>-10^9 &le; <strong>A[i]</strong> &le; 10^9</code></li>
</ul>

<p>&nbsp;</p>
<p><strong>Topics:</strong> <code>Hashing</code>, <code>Hash Map</code>, <code>Brute Force</code></p>

<p>&nbsp;</p>
<p><strong>Expected Complexities:</strong></p>

<ul>
  <li><strong>Time Complexity:</strong> <code>O(N^2)</code></li>
  <li><strong>Auxiliary Space:</strong> <code>O(N^2)</code></li>
</ul>
