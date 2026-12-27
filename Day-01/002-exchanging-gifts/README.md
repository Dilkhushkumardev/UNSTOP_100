<!-- markdownlint-disable MD013 MD033 MD041 -->
<h2><a href="https://unstop.com/code/challenge-assessment/250196?moduleId=372">2. Exchanging Gifts</a></h2><h3>Easy</h3><hr><p>The royal family exchanges gifts at Christmas, where the youngest member receives gifts from everyone but doesn't give any gifts. Given the data for all the exchanged gifts among the family members, you need to identify the youngest member, who is the one receiving gifts from everyone but not giving any.</p>

<p><strong>Note:</strong> A family member does not give more than one gift to the same member.</p>

<p>&nbsp;</p>
<p><strong>Input Format:</strong></p>

<p>The first line of the input contains two integers <code>n</code> and <code>m</code> denoting the number of family members and the number of gifts that were exchanged.</p>
<p>The next <code>m</code> lines contain two integers each. In the <code>i<sup>th</sup></code> line, two integers <code>a<sub>i</sub></code>, <code>b<sub>i</sub></code> represent that a gift was given by <code>a<sub>i</sub></code> to <code>b<sub>i</sub></code>.</p>

<p>&nbsp;</p>
<p><strong>Output Format:</strong></p>

<p>Print a single integer, the number that represents the youngest member of the family.</p>
<p>If no such member is found, print “-1” instead.</p>

<p>&nbsp;</p>
<p><strong class="example">Examples:</strong></p>

<pre>
<strong>Input:</strong>
2 1
1 2
<strong>Output:</strong> 2
<strong>Explanation:</strong> Family member 1 gave a gift to family member 2. Now, we can see that 2 did not give any gift to anyone but received a gift from all other members (member 1). Hence, 2 is the youngest member.
</pre>

<pre>
<strong>Input:</strong>
3 2
1 3
2 3
<strong>Output:</strong> 3
<strong>Explanation:</strong> We can see that 3 received gifts from 1 and 2 but did not give any gifts to anyone. Therefore, 3 must be the youngest member.
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
  <li><code>1 &le; n &le; 10<sup>4</sup></code></li>
  <li><code>0 &le; m &le; 10<sup>5</sup></code></li>
  <li><code>1 &le; a<sub>i</sub>, b<sub>i</sub> &le; n</code></li>
</ul>

<p>&nbsp;</p>
<p><strong>Topics:</strong> <code>Hash Table</code>, <code>Graph</code>, <code>Hashing</code>, <code>Array</code></p>
<p><strong>Companies:</strong> Amazon, jp morgan</p>

<p>&nbsp;</p>
<p><strong>Expected Complexities:</strong></p>

<ul>
  <li><strong>Time Complexity:</strong> <code>O(n + m)</code></li>
  <li><strong>Auxiliary Space:</strong> <code>O(n)</code></li>
</ul>
