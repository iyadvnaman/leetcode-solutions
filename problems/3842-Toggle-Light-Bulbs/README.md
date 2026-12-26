<div align="center">

# 3842. Toggle Light Bulbs

![Difficulty](https://img.shields.io/badge/DIFFICULTY-Easy-00b8a3?style=for-the-badge&labelColor=1a1a2e)  ![Language](https://img.shields.io/badge/LANGUAGE-Java-6c5ce7?style=for-the-badge&labelColor=1a1a2e)  ![Solutions](https://img.shields.io/badge/SOLUTIONS-2-6c5ce7?style=for-the-badge&labelColor=1a1a2e)  ![Date](https://img.shields.io/badge/DATE-2026--12--26-605d5d?style=for-the-badge&labelColor=1a1a2e)

[![View on LeetCode](https://img.shields.io/badge/View%20on-LeetCode-ffa116?style=flat-square&logo=leetcode&logoColor=ffa116)](https://leetcode.com/problems/toggle-light-bulbs/)

</div>

---

<div align="center">

<picture>
  <source media="(prefers-color-scheme: dark)" srcset="panel-dark.svg">
  <source media="(prefers-color-scheme: light)" srcset="panel-light.svg">
  <img alt="Topics: Array, Hash Table, Sorting, Simulation — best runtime 7 ms (Beats 44%), best memory 46.3 MB (Beats 54%)" src="panel-dark.svg">
</picture>

</div>

### HOW IT WENT

| | |
|:--|:--|
| **Attempts** | 2 before accepted |
| **Time to solve** | 21 min |
| **Verdicts** | ✅ Accepted → ✅ Accepted |

---

### NOTES

_No notes yet._

---

### SOLUTIONS (2)

| # | File | Language | Date |
|:-:|------|:--------:|:----:|
| 1 | [sol1.java](./sol1.java) | `Java` | 2026-12-26 |
| 2 | [sol2.java](./sol2.java) | `Java` | 2026-12-26 ← **latest** |

---

### PROBLEM DESCRIPTION

You are given an array `bulbs` of integers between 1 and 100.

There are 100 light bulbs numbered from 1 to 100. All of them are switched off initially.

For each element `bulbs[i]` in the array `bulbs`:

	- If the `bulbs[i]^th` light bulb is currently off, switch it on.

	- Otherwise, switch it off.

Return the list of integers denoting the light bulbs that are on in the end, **sorted** in **ascending** order. If no bulb is on, return an empty list.

 

**Example 1:**

**Input:** bulbs = [10,30,20,10]

**Output:** [20,30]

**Explanation:**

	- The `bulbs[0] = 10^th` light bulb is currently off. We switch it on.

	- The `bulbs[1] = 30^th` light bulb is currently off. We switch it on.

	- The `bulbs[2] = 20^th` light bulb is currently off. We switch it on.

	- The `bulbs[3] = 10^th` light bulb is currently on. We switch it off.

	- In the end, the 20^th and the 30^th light bulbs are on.

**Example 2:**

**Input:** bulbs = [100,100]

**Output:** []

**Explanation:**

	- The `bulbs[0] = 100^th` light bulb is currently off. We switch it on.

	- The `bulbs[1] = 100^th` light bulb is currently on. We switch it off.

	- In the end, no light bulb is on.

 

**Constraints:**

	- `1 <= bulbs.length <= 100`

	- `1 <= bulbs[i] <= 100`

---

<div align="center">

<sub>Auto-synced by <strong>LeetSync</strong> · Built by <a href="https://deveshsamant.in/">Devesh Samant</a></sub>

</div>
