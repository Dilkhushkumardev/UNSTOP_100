<!-- markdownlint-disable MD013 MD033 MD041 -->
<h2><a href="https://unstop.com/code/challenge-assessment/250721?moduleId=407">9. Push the Zeroes</a></h2><h3>Easy</h3><hr><p>You are given an array, containing numbers and zeroes, you need to push all the zeroes to the end of the array. Notice that while pushing the zeroes the relative ordering between the non-zero elements should not change.</p>

<p>Given an array, push the zeroes and print the array.</p>

<p>&nbsp;</p>
<p><strong>Input Format:</strong></p>

<p>The first line of the input contains &lsquo;n&rsquo; the number of elements in the array.</p>
<p>The following line contains n numbers, arr[i], the elements of the array.</p>

<p>&nbsp;</p>
<p><strong>Output Format:</strong></p>

<p>Print the array after pushing the zeroes.</p>

<p>&nbsp;</p>
<p><strong class="example">Examples:</strong></p>

<pre>
<strong>Input:</strong>
4
0 0 0 1
<strong>Output:</strong> 1 0 0 0
<strong>Explanation:</strong> Keeping the order of non zero elements the same and appending the zeroes in the end the resultant array is 1 0 0 0
</pre>

<pre>
<strong>Input:</strong>
5
1 0 2 0 3
<strong>Output:</strong> 1 2 3 0 0
<strong>Explanation:</strong> After appending the zeroes in the end the result array becomes 1 2 3 0 0
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
  <li><code>1 &le; n &le; 10<sup>5</sup></code></li>
  <li><code>-100 &le; arr[i] &le; 100</code></li>
</ul>

<p>&nbsp;</p>
<p><strong>Topics:</strong> <code>Two Pointers</code>, <code>Array</code></p>
<p><strong>Companies:</strong> Infosys</p>

<p>&nbsp;</p>
<p><strong>Expected Complexities:</strong></p>

<ul>
  <li><strong>Time Complexity:</strong> <code>O(n)</code></li>
  <li><strong>Auxiliary Space:</strong> <code>O(1)</code></li>
</ul>
