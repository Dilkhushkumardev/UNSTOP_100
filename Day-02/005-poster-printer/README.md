<!-- markdownlint-disable MD013 MD033 MD041 -->
<h2><a href="https://unstop.com/code/challenge-assessment/301659?moduleId=406">5. Poster Printer</a></h2><h3>Easy</h3><hr><p>A printing press in <strong>DiceCity</strong> uses a special machine to print colors on blank sheets of paper. The machine operates on pairs of neighboring sheets and can print in one of two color combinations:</p>

<ul>
  <li><code>"BR"</code>: Sets two neighboring sheets to blue (B) and red (R).</li>
  <li><code>"RB"</code>: Sets two neighboring sheets to red (R) and blue (B).</li>
</ul>

<p>Each operation overwrites the colors of the chosen adjacent pair, regardless of their current colors.</p>

<p>&nbsp;</p>
<p><strong>Input Format:</strong></p>

<p>The first line of the input contains a single integer <code>T</code> denoting the number of test cases.</p>
<p>The first line of each test case contains an integer <code>N</code> denoting the length of the sequence that is to be printed.</p>
<p>The second line of each test case contains a string <code>s</code> denoting the sequence of colors that is to be printed on the sheets. It is guaranteed that the length of <code>s</code> is <code>N</code> and that <code>s</code> only consists of the characters <code>W</code>, <code>R</code>, and <code>B</code>.</p>

<p>&nbsp;</p>
<p><strong>Output Format:</strong></p>

<p>For each test case, output a single line containing <code>"YES"</code> if the target sequence can be printed, or <code>"NO"</code> if it cannot be.</p>

<p>&nbsp;</p>
<p><strong class="example">Examples:</strong></p>

<pre>
<strong>Input:</strong>
2
3
RBR
1
B
<strong>Output:</strong>
YES
NO
<strong>Explanation:</strong>
Testcase 1: The sequence "RBR" can be achieved as follows:
Print "RB" on sheets 1 and 2 &rarr; Result: RBW
Print "BR" on sheets 2 and 3 &rarr; Result: RBR

Testcase 2: It is impossible to achieve a single "B" starting from all white sheets using the machine as it requires at least one "R" for the machine to print "B".
</pre>

<pre>
<strong>Input:</strong>
2
5
BRBBW
3
BRB
<strong>Output:</strong>
YES
YES
<strong>Explanation:</strong>
Testcase 1: Starting with all sheets as 'W', the sequence "BRBBW" can be achieved by printing the machine in the following steps:
Print "BR" on sheets 1 and 2 &rarr; Result: BRWWW
Print "RB" on sheets 3 and 4 &rarr; Result: BRRBW
Print "RB" on sheets 2 and 3 &rarr; Result: BRBBW

Testcase 2: The sequence "BRB" can be achieved by printing the machine as follows:
Print "BR" on sheets 1 and 2 &rarr; Result: BRW
Print "RB" on sheets 2 and 3 &rarr; Result: BRB
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
  <li><code>1 &le; T &le; 10<sup>4</sup></code></li>
  <li><code>1 &le; N &le; 10<sup>5</sup></code></li>
</ul>

<p>&nbsp;</p>
<p><strong>Topics:</strong> <code>Frequency</code>, <code>Counting</code>, <code>Strings</code></p>

<p>&nbsp;</p>
<p><strong>Expected Complexities:</strong></p>

<ul>
  <li><strong>Time Complexity:</strong> <code>O(N)</code></li>
  <li><strong>Auxiliary Space:</strong> <code>O(1)</code></li>
</ul>
