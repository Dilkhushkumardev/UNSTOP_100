<!-- markdownlint-disable MD013 MD033 MD041 -->
<h2><a href="https://unstop.com/code/challenge-assessment/250431?moduleId=406">6. City Biker</a></h2><h3>Easy</h3><hr><p>Once upon a time, a city biker embarked on an exciting road trip. This journey was laid out across a sequence of <code>n+1</code> points, each with varying altitudes. The biker's adventure commenced at point 0, where the altitude was a humble 0 meters above sea level.</p>

<p>During his expedition, he encountered different terrains. For every segment between points <code>i</code> and <code>i+1</code>, where <code>0 &le; i &lt; n</code>, the biker faced varying challenges in altitude. Each segment was represented by an integer array called <code>gain</code> of length <code>n</code>, where <code>gain[i]</code> denoted the net gain in altitude between points <code>i</code> and <code>i+1</code>.</p>

<p>The biker's goal was to find the highest altitude he reached during his journey. This altitude was determined by the net gain in altitude at each point along the way. It could be a thrilling peak or a serene valley, depending on the varying gains between consecutive points.</p>

<p>&nbsp;</p>
<p><strong>Input Format:</strong></p>

<ul>
  <li>The first line of the input contains an integer <code>n</code> - the number of elements.</li>
  <li>The next line contains <code>n</code> space-separated integers.</li>
</ul>

<p>&nbsp;</p>
<p><strong>Output Format:</strong></p>

<p>City Biker needs to return the <strong>highest altitude</strong> of a point.</p>

<p>&nbsp;</p>
<p><strong class="example">Examples:</strong></p>

<pre>
<strong>Input:</strong>
5
-5 5 1 5 -3
<strong>Output:</strong> 6
<strong>Explanation:</strong>
The biker's altitude gains were as follows:

From point 0 to 1: -5 (net loss, altitude at point 1: 0+(-5)=-5)
From point 1 to 2: +5 (net gain, altitude at point 2: (-5)+5=0)
From point 2 to 3: +1 (net gain, altitude at point 3: 0+1=1)
From point 3 to 4: +5 (net gain, altitude at point 4: 1+5=6)
From point 0 to 1: -3 (net loss, altitude at point 5: 6+(-3)=3)

The biker's highest altitude was 6 meters, achieved at point 4.
</pre>

<pre>
<strong>Input:</strong>
4
0 0 0 0 0
<strong>Output:</strong> 0
<strong>Explanation:</strong>
In this case, the biker experienced no net gain or loss in altitude between any consecutive points. His altitude remained at 0 meters throughout the journey.

These test cases capture the diverse altitudes the biker encountered during his road trip, showcasing the highest point he reached along the way.
</pre>

<pre>
<strong>Input:</strong>
4
1 -3 5 7
<strong>Output:</strong> 10
<strong>Explanation:</strong>
The biker's altitude gains were as follows:

From point 0 to 1: +1 (net gain, altitude at point 1: 0+1=1)
From point 1 to 2: -3 (net loss, altitude at point 2: 1&minus;3=&minus;2)
From point 2 to 3: +5 (net gain, altitude at point 3: (&minus;2)+5=3)
From point 3 to 4: +7 (net gain, altitude at point 4: 3+7=10)

The biker's highest altitude was 10 meters, achieved at the end of his journey.
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
  <li><code>n == gain.length</code></li>
  <li><code>1 &le; n &le; 100</code></li>
  <li><code>-100 &le; gain[i] &le; 100</code></li>
</ul>

<p>&nbsp;</p>
<p><strong>Topics:</strong> <code>Prefix Sum</code>, <code>Array</code>, <code>Math</code></p>
<p><strong>Companies:</strong> Apple, Goldman Sachs, Xome, Arcesium</p>

<p>&nbsp;</p>
<p><strong>Expected Complexities:</strong></p>

<ul>
  <li><strong>Time Complexity:</strong> <code>O(n)</code></li>
  <li><strong>Auxiliary Space:</strong> <code>O(1)</code></li>
</ul>
