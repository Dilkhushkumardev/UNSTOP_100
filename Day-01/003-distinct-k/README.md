<!-- markdownlint-disable MD013 MD033 MD041 -->
<h2><a href="https://unstop.com/code/challenge-assessment/250739?moduleId=372">3. Distinct K</a></h2><h3>Easy</h3><hr><p>You wish to help Ashish, who possesses a collection of <code>N</code> strings, some of which may be duplicated, and has been assigned the task of finding the <code>k<sup>th</sup></code> unique string.</p>

<p>If the number of unique strings is less than <code>k</code>, he needs to display <code>-1</code>. Considering you are Ashish's best friend can you assist him with this challenge?</p>

<p>&nbsp;</p>
<p><strong>Input Format:</strong></p>

<p>The first line contains an integer <code>N</code> denoting the number of strings.</p>
<p>The next <code>N</code> lines contain strings.</p>
<p>The next line contains an integer <code>k</code>.</p>

<p>&nbsp;</p>
<p><strong>Output Format:</strong></p>

<p>The output contains the <code>k<sup>th</sup></code> distinct string. If there are less than <code>k</code> unique string display <code>-1</code>.</p>

<p>&nbsp;</p>
<p><strong class="example">Examples:</strong></p>

<pre>
<strong>Input:</strong>
6
d
b
c
b
c
a
2
<strong>Output:</strong> a
<strong>Explanation:</strong> The only strings in arr that are distinct are "d" and "a." The letter "d" comes first, making it the first separate string.

Because "a" appears second, it is the second distinct string. "a" is returned since k == 2.
</pre>

<pre>
<strong>Input:</strong>
3
dac
ba
a
1
<strong>Output:</strong> dac
<strong>Explanation:</strong> As all the strings are unique we have the strings in the order:
dac, ba, a

Now, as we can see the value of k=1 therefore, the string returned is the 1st unique string = dac.
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
  <li><code>1 &le; N &le; 10<sup>3</sup></code></li>
  <li><code>1 &le; String.length() &le; 10<sup>3</sup></code></li>
</ul>

<p>&nbsp;</p>
<p><strong>Topics:</strong> <code>Array</code>, <code>Counting</code>, <code>Hash Map</code>, <code>Sorting</code>, <code>Strings</code></p>
<p><strong>Companies:</strong> Amazon</p>

<p>&nbsp;</p>
<p><strong>Expected Complexities:</strong></p>

<ul>
  <li><strong>Time Complexity:</strong> <code>O(N * L)</code> (where <code>L</code> is the average string length)</li>
  <li><strong>Auxiliary Space:</strong> <code>O(N * L)</code></li>
</ul>
