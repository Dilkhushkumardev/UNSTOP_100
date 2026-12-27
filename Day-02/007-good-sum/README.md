<!-- markdownlint-disable MD013 MD033 MD041 -->
<h2><a href="https://unstop.com/code/challenge-assessment/302515?moduleId=406">7. Good Sum</a></h2><h3>Medium</h3><hr><p>You are given an array <code>A</code> of size <code>N</code>.</p>

<p>Process the array from left to right. Whenever you encounter a negative element <code>A[i] = X</code>:</p>

<ul>
  <li>Consider the elements immediately before <code>X</code> in the <strong>current modified array</strong>.</li>
  <li>Remove the minimum number of consecutive elements (moving left from <code>X</code>) whose sum is greater than or equal to <code>|X|</code>.</li>
  <li>If the sum of all elements before <code>X</code> is still less than <code>|X|</code>, remove all elements before <code>X</code>.</li>
  <li>After the removals, replace <code>X</code> with its absolute value <code>|X|</code>.</li>
</ul>

<p>Continue processing the remaining elements using the updated array after each operation.</p>

<p>Return the sum of all elements present in the array after all operations have been completed.</p>

<p><strong>Note:</strong></p>

<ul>
  <li>Perform an operation only when the current element is negative.</li>
  <li>For every negative element, use the latest modified version of the array.</li>
  <li>The elements removed must be consecutive and immediately precede the negative element.</li>
</ul>

<p>&nbsp;</p>
<p><strong>Input Format:</strong></p>

<p>The first line contains an integer <strong>N.</strong></p>
<p>The second line contains N elements - the array elements.</p>

<p>&nbsp;</p>
<p><strong>Output Format:</strong></p>

<p>The output should return the final sum after performing the mentioned operation.</p>

<p>&nbsp;</p>
<p><strong class="example">Examples:</strong></p>

<pre>
<strong>Input:</strong>
5
4 2 2 3 -6
<strong>Output:</strong> 10
<strong>Explanation:</strong>
The negative element is -6.
Starting from the element immediately before -6:
3 &rarr; cumulative sum = 3
2 &rarr; cumulative sum = 5
2 &rarr; cumulative sum = 7 (&ge; 6)
The minimum consecutive elements required are {2, 2, 3}. Remove them and convert -6 to 6.
Modified array: [4, 6]
Final sum: 4 + 6 = 10
</pre>

<pre>
<strong>Input:</strong>
7
2 -1 3 4 -4 2 3
<strong>Output:</strong> 13
<strong>Explanation:</strong>
Step 1: Process -1
The element immediately before -1 is 2.
Since 2 &ge; 1, remove 2 and convert -1 to 1.
Modified array: [1, 3, 4, -4, 2, 3]

Step 2: Process -4
The element immediately before -4 is 4.
Since 4 &ge; 4, remove 4 and convert -4 to 4.
Modified array: [1, 3, 4, 2, 3]

Final sum: 1 + 3 + 4 + 2 + 3 = 13
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
  <li><code>1 &le; N &le; 10<sup>5</sup></code></li>
  <li><code>-10<sup>4</sup> &le; A[i] &le; 10<sup>4</sup></code> for all <code>(0 &le; i &lt; N)</code></li>
</ul>

<p>&nbsp;</p>
<p><strong>Topics:</strong> <code>Stack</code>, <code>Array</code></p>
<p><strong>Companies:</strong> Phonepay, Accenture</p>

<p>&nbsp;</p>
<p><strong>Expected Complexities:</strong></p>

<ul>
  <li><strong>Time Complexity:</strong> <code>O(N)</code></li>
  <li><strong>Auxiliary Space:</strong> <code>O(N)</code></li>
</ul>
