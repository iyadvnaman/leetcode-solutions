<div align="center">

# 3545. Minimum Deletions for At Most K Distinct Characters

![Difficulty](https://img.shields.io/badge/DIFFICULTY-Easy-00b8a3?style=for-the-badge&labelColor=1a1a2e)  ![Language](https://img.shields.io/badge/LANGUAGE-Java-6c5ce7?style=for-the-badge&labelColor=1a1a2e)  ![Solutions](https://img.shields.io/badge/SOLUTIONS-2-6c5ce7?style=for-the-badge&labelColor=1a1a2e)  ![Date](https://img.shields.io/badge/DATE-2026--12--23-605d5d?style=for-the-badge&labelColor=1a1a2e)

[![View on LeetCode](https://img.shields.io/badge/View%20on-LeetCode-ffa116?style=flat-square&logo=leetcode&logoColor=ffa116)](https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters/)

</div>

---

<div align="center">

<picture>
  <source media="(prefers-color-scheme: dark)" srcset="panel-dark.svg">
  <source media="(prefers-color-scheme: light)" srcset="panel-light.svg">
  <img alt="Topics: Hash Table, String, Greedy, Sorting, Counting — best runtime 5 ms (Beats 42%), best memory 43.2 MB (Beats 91%)" src="panel-dark.svg">
</picture>

</div>

### HOW IT WENT

| | |
|:--|:--|
| **Attempts** | 2 before accepted |
| **Time to solve** | 35 min |
| **Verdicts** | ✅ Accepted → ✅ Accepted |

---

### NOTES

_No notes yet._

---

### SOLUTIONS (2)

| # | File | Language | Date |
|:-:|------|:--------:|:----:|
| 1 | [sol1.java](./sol1.java) | `Java` | 2026-12-23 |
| 2 | [sol2.java](./sol2.java) | `Java` | 2026-12-23 ← **latest** |

---

### PROBLEM DESCRIPTION

You are given a string `s` consisting of lowercase English letters, and an integer `k`.

Your task is to delete some (possibly none) of the characters in the string so that the number of **distinct** characters in the resulting string is **at most** `k`.

Return the **minimum** number of deletions required to achieve this.

 

**Example 1:**

**Input:** s = "abc", k = 2

**Output:** 1

**Explanation:**

	- `s` has three distinct characters: `'a'`, `'b'` and `'c'`, each with a frequency of 1.

	- Since we can have at most `k = 2` distinct characters, remove all occurrences of any one character from the string.

	- For example, removing all occurrences of `'c'` results in at most `k` distinct characters. Thus, the answer is 1.

**Example 2:**

**Input:** s = "aabb", k = 2

**Output:** 0

**Explanation:**

	- `s` has two distinct characters (`'a'` and `'b'`) with frequencies of 2 and 2, respectively.

	- Since we can have at most `k = 2` distinct characters, no deletions are required. Thus, the answer is 0.

**Example 3:**

**Input:** s = "yyyzz", k = 1

**Output:** 2

**Explanation:**

	- `s` has two distinct characters (`'y'` and `'z'`) with frequencies of 3 and 2, respectively.

	- Since we can have at most `k = 1` distinct character, remove all occurrences of any one character from the string.

	- Removing all `'z'` results in at most `k` distinct characters. Thus, the answer is 2.

 

**Constraints:**

	- `1 <= s.length <= 16`

	- `1 <= k <= 16`

	- `s` consists only of lowercase English letters.

---

<div align="center">

<sub>Auto-synced by <strong>LeetSync</strong> · Built by <a href="https://deveshsamant.in/">Devesh Samant</a></sub>

</div>
