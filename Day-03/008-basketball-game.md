<!-- markdownlint-disable MD013 MD033 MD041 -->
<h2><a href="https://unstop.com/code/challenge-assessment/250404?moduleId=407">8. Basketball Game</a></h2><h3>Easy</h3><hr><p>In a peculiar basketball game, where World Cup is happening, Aniket is tasked with keeping the scores of the match. The game unfolds in rounds, and with each rounds there is a system like the matches played previously will be highlighted in future scores too i.e where the scores of previous rounds can influence those in the future.</p>

<p>Aniket starts each game with an null record.</p>

<p>He is provided with a list of operations, represented by strings, denoted as 'ops'.</p>

<p>Each operation, 'ops[i]', can be one of the following:</p>

<ul>
  <li>An integer 'x', indicating the recording of a new score 'x'.</li>
  <li>A '+', which means recording a score that is the sum of the previous two scores (it is ensured that there are always at least two previous scores available).</li>
  <li>A 'D', signifying recording a score that is double the previous score (it is ensured that there is always a previous score available).</li>
  <li>A 'C', indicating the invalidation of the previous score, removing it from the record (it is ensured that there is always a previous score to remove).</li>
</ul>

<p>Aniket's task is to process these operations and calculate the sum of all the scores and keep record of it for the final judgement.</p>

<p>&nbsp;</p>
<p><strong>Input Format:</strong></p>

<p>The first line contains a single integer n representing number of operations.</p>
<p>From the Second line take input a vector of a string(the operations to perform) of size n.</p>

<p>&nbsp;</p>
<p><strong>Output Format:</strong></p>

<p>Print&nbsp; the sum of all the scores remaining in the record after processing all operations</p>

<p>&nbsp;</p>
<p><strong class="example">Examples:</strong></p>

<pre>
<strong>Input:</strong>
8
1 2 + C D 8 D +
<strong>Output:</strong> 55
<strong>Explanation:</strong>
- Aniket records 1: [1]
- Aniket records 2: [1, 2]
- Aniket records the sum of the last two scores (1 + 2): [1, 2, 3]
- Aniket invalidates the previous score: [1, 2]
- Aniket records double the previous score (2 * 2): [1, 2, 4]
- Aniket records 8: [1, 2, 4, 8]
- Aniket records double the previous score (8 * 2): [1, 2, 4, 8, 16]
- Aniket records the sum of the last two scores (8 + 16): [1, 2, 4, 8, 16, 24]
Total score: 1 + 2 + 4 + 8 + 16 + 24 = 55
</pre>

<pre>
<strong>Input:</strong>
7
3 4 + D C D +
<strong>Output:</strong> 49
<strong>Explanation:</strong>
- Aniket records 3: [3]
- Aniket records 4: [3, 4]
- Aniket records the sum of the last two scores (3 + 4): [3, 4, 7]
- Aniket records double the previous score (7 * 2): [3, 4, 7, 14]
- Aniket invalidates the previous score: [3, 4, 7]
- Aniket records double the previous score (7 * 2): [3, 4, 7, 14]
- Aniket records the sum of the last two scores (7 + 14): [3, 4, 7, 14, 21]
Total score: 3 + 4 + 7 + 14 + 21 = 49
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
  <li><code>1 &le; ops.length &le; 10^3</code></li>
  <li><code>ops[i]</code> is <code>"C"</code>, <code>"D"</code>, <code>"+"</code>, or a string representing an integer in the range <code>[-3 * 10^4, 3 * 10^4]</code>.</li>
  <li>For operation <code>"+"</code>, there will always be at least two previous scores on the record.</li>
  <li>For operations <code>"C"</code> and <code>"D"</code>, there will always be at least one previous score on the record.</li>
</ul>

<p>&nbsp;</p>
<p><strong>Topics:</strong> <code>Array</code>, <code>Stack</code></p>
<p><strong>Companies:</strong> Facebook, Amazon, Microsoft, Qualcomm, Walmart</p>

<p>&nbsp;</p>
<p><strong>Expected Complexities:</strong></p>

<ul>
  <li><strong>Time Complexity:</strong> <code>O(n)</code></li>
  <li><strong>Auxiliary Space:</strong> <code>O(n)</code></li>
</ul>
