<h2><a href="https://unstop.com/code/practice/250904">1. Chessboard</a></h2><h3>Easy</h3><hr><p>The standard representation of a chessboard can be imagined as a 2D Cartesian plane, where the x-axis is represented by alphabets (<code>a</code> through <code>h</code>) and the y-axis is represented by numbers (<code>1</code> through <code>8</code>).</p>

<p>Given coordinates in the form of a string <code>s</code> (e.g., <code>"a1"</code>), determine and print whether that cell is <code>White</code> or <code>Black</code>.</p>

<p>&nbsp;</p>
<p><strong class="example">Examples:</strong></p>

<pre>
<strong>Input:</strong> b2
<strong>Output:</strong> Black
<strong>Explanation:</strong> Column <code>'b'</code> maps to 2 and row <code>'2'</code> is 2. Since 2 + 2 = 4 is even, the cell is Black.
</pre>

<pre>
<strong>Input:</strong> a1
<strong>Output:</strong> Black
<strong>Explanation:</strong> Column <code>'a'</code> maps to 1 and row <code>'1'</code> is 1. Since 1 + 1 = 2 is even, the cell is Black.
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>|s| == 2</code></li>
	<li><code>'a' &le; s[0] &le; 'h'</code></li>
	<li><code>'1' &le; s[1] &le; '8'</code></li>
</ul>

<p>&nbsp;</p>
<p><strong>Expected Complexities:</strong></p>

<ul>
	<li><strong>Time Complexity:</strong> <code>O(1)</code></li>
	<li><strong>Auxiliary Space:</strong> <code>O(1)</code></li>
</ul>
