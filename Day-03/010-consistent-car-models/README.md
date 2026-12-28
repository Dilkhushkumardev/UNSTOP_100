<!-- markdownlint-disable MD013 MD033 MD041 -->
<h2><a href="https://unstop.com/code/challenge-assessment/250500?moduleId=407">10. Consistent Car Models</a></h2><h3>Easy</h3><hr><p>Imagine you have a list of allowed car components (e.g., engine, wheels) given as a string with each component as a character. You are also given a collection of car models given as an array of strings with components of the ith car denoted as characters of the ith string.</p>

<p>A car model is consistent if all its components exist in the allowed list.</p>

<p>Your task is to count how many car models in the collection meet this criterion, ensuring they are built from allowed components</p>

<p>&nbsp;</p>
<p><strong>Input Format:</strong></p>

<p>In the first line, a string "components" denoting the allowed components is given to you.</p>
<p>In the second line, an integer "n" denoting the number of car models is given to you.</p>
<p>In the third line, the elements of the array "models" denoting the components of the n car models is given to you.</p>

<p>&nbsp;</p>
<p><strong>Output Format:</strong></p>

<p>Count of consistent cars is displayed to you.</p>

<p>&nbsp;</p>
<p><strong class="example">Examples:</strong></p>

<pre>
<strong>Input:</strong>
emta
6
etmb e et eam mtb akm
<strong>Output:</strong> 3
<strong>Explanation:</strong> The car models that are consistent are: e, et, eam
</pre>

<pre>
<strong>Input:</strong>
tam
5
maaat mttt mmaaa maka mbta
<strong>Output:</strong> 3
<strong>Explanation:</strong> The car models that are consistent are: "maaat", "mttt", "mmaaa" because it contains only the components that are allowed.
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
  <li><code>1 &le; n &le; 10<sup>4</sup></code></li>
  <li><code>1 &le; components.length &le; 26</code></li>
  <li><code>1 &le; models[i].length &le; 100</code></li>
  <li>The characters in the components are distinct.</li>
</ul>

<p>&nbsp;</p>
<p><strong>Topics:</strong> <code>Hash Table</code>, <code>Ordered Set</code>, <code>Bit Manipulation</code>, <code>String</code>, <code>Array</code></p>
<p><strong>Companies:</strong> Cisco, Square, Accolite, Nagarro</p>

<p>&nbsp;</p>
<p><strong>Expected Complexities:</strong></p>

<ul>
  <li><strong>Time Complexity:</strong> <code>O(c + n * L)</code> (where <code>c</code> is <code>components.length()</code> and <code>L</code> is the max length of <code>models[i]</code>)</li>
  <li><strong>Auxiliary Space:</strong> <code>O(1)</code></li>
</ul>
