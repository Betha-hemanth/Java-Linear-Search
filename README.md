# 🔎 Java Linear Search

A collection of Java programs to learn and practice **Linear Search** and its different variations.

This repository contains Java implementations of Linear Search problems, including searching for elements in arrays, searching within a specific range, finding minimum and maximum values, and understanding how linear searching works.

---

## 📚 Table of Contents

- [What is Linear Search?](#-what-is-linear-search)
- [How Linear Search Works](#-how-linear-search-works)
- [Basic Logic](#-basic-logic)
- [Time and Space Complexity](#-time-and-space-complexity)
- [Linear Search Variations](#-linear-search-variations)
- [Example](#-example)
- [Linear Search vs Binary Search](#-linear-search-vs-binary-search)
- [Advantages and Disadvantages](#-advantages-and-disadvantages)
- [Technologies Used](#-technologies-used)
- [Learning Goals](#-learning-goals)
- [Learning Progress](#-learning-progress)
- [Future Topics](#-future-topics)
- [Author](#-author)

---

## 🧠 What is Linear Search?

Linear Search is a simple searching algorithm that checks each element of a collection one by one until the required element is found.

Unlike Binary Search, Linear Search **does not require the array to be sorted**.

### Example

Consider the array:

```text
[10, 25, 30, 45, 50]
```

Suppose we want to search for `45`.

Linear Search checks the elements one by one:

```text
10 → 25 → 30 → 45
              ↑
            Found
```

The target `45` is found at index `3`.

---

## ⚙️ How Linear Search Works

Linear Search follows these steps:

1. Start from the first element.
2. Compare the current element with the target.
3. If the element matches the target, return its index.
4. If it does not match, move to the next element.
5. Continue until the target is found.
6. If the end of the array is reached, return `-1`.

### Basic Process

```text
Start
  ↓
Check first element
  ↓
Is it the target?
  ├── Yes → Return index
  └── No
        ↓
   Move to next element
        ↓
   Repeat the process
        ↓
End of array?
  ├── Yes → Return -1
  └── No → Continue searching
```

---

## 💻 Basic Logic

```java
static int linearSearch(int[] arr, int target) {

    for (int i = 0; i < arr.length; i++) {

        if (arr[i] == target) {
            return i;
        }
    }

    return -1;
}
```

The method returns the index of the target if it is found.

If the target does not exist in the array, it returns `-1`.

---

## 📊 Time and Space Complexity

| Case | Time Complexity |
|---|---|
| Best Case | `O(1)` |
| Average Case | `O(n)` |
| Worst Case | `O(n)` |

### Space Complexity

For an iterative Linear Search implementation:

`O(1)`

Linear Search may need to check every element in the worst case.

---

## 🔎 Linear Search Variations

Linear Search can be used for more than simply finding an element.

### 1️⃣ Search for an Element

The basic Linear Search checks whether a target exists in an array.

Example:

```text
Array  = [4, 8, 12, 16, 20]
Target = 12
```

Search:

```text
4 → 8 → 12
         ↑
       Found
```

Result:

```text
Index = 2
```

---

### 2️⃣ Search Within a Specific Range

Sometimes we only want to search between two indexes.

For example:

```text
Array = [10, 20, 30, 40, 50, 60]
```

Suppose the search range is:

```text
Start = 1
End   = 4
```

The algorithm searches only:

```text
[20, 30, 40, 50]
```

This is useful when the problem specifies a particular range.

---

### 3️⃣ Find the Minimum Element

Linear Search can also be used to find the smallest element in an array.

Example:

```text
Array = [8, 3, 10, 2, 6]
```

The minimum element is:

```text
2
```

The algorithm checks every element and keeps track of the smallest value found so far.

---

### 4️⃣ Find the Maximum Element

Linear Search can also find the largest element.

Example:

```text
Array = [8, 3, 10, 2, 6]
```

The maximum element is:

```text
10
```

The algorithm checks each element and updates the maximum value when a larger element is found.

---

### 5️⃣ Search for a Character

Linear Search can also be used with strings or character arrays.

Example:

```text
String = "HEMANTH"
Target = 'N'
```

The characters are checked one by one until `N` is found.

---

## 🧮 Example

Consider:

```text
Array = [5, 12, 7, 20, 9]
Target = 20
```

Linear Search checks:

```text
5
↓
12
↓
7
↓
20
↓
Found
```

The target is found at index:

```text
3
```

---

## ❌ When the Element is Not Found

Consider:

```text
Array = [5, 12, 7, 20, 9]
Target = 15
```

Linear Search checks every element:

```text
5 → 12 → 7 → 20 → 9
```

The target does not exist.

Therefore:

```text
Result = -1
```

---

## ⚖️ Linear Search vs Binary Search

| Feature | Linear Search | Binary Search |
|---|---|---|
| Array requirement | Any array | Sorted array |
| Best Case | `O(1)` | `O(1)` |
| Average Case | `O(n)` | `O(log n)` |
| Worst Case | `O(n)` | `O(log n)` |
| Approach | Check one by one | Divide the search space |
| Implementation | Simple | More complex |
| Works on unsorted data | Yes | No |

### Which One Should You Use?

Use **Linear Search** when:

- The array is small.
- The data is unsorted.
- You need a simple implementation.
- Sorting the data is not worth the extra work.

Use **Binary Search** when:

- The data is sorted.
- The dataset is large.
- You need faster searching.

---

## ✅ Advantages of Linear Search

- Simple to understand.
- Easy to implement.
- Works with unsorted arrays.
- Does not require additional data structures.
- Works well for small datasets.

---

## ⚠️ Disadvantages of Linear Search

- Slow for large datasets.
- May need to check every element.
- Worst-case time complexity is `O(n)`.
- Less efficient than Binary Search for large sorted arrays.

---

## 🔄 Linear Search Process

```text
Unsorted Array
      ↓
Start from First Element
      ↓
Compare With Target
      ↓
Target Found?
   ↙       ↘
 Yes        No
  ↓          ↓
Return      Move to
Index       Next Element
              ↓
          Repeat Search
              ↓
        End of Array?
          ↙       ↘
        Yes        No
         ↓          ↓
      Return -1   Continue
```

---

## 💡 Basic Java Example

```java
public class LinearSearch {

    static int search(int[] arr, int target) {

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == target) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50};
        int target = 30;

        int result = search(arr, target);

        System.out.println(result);
    }
}
```

### Output

```text
2
```

---

## 🛠️ Technologies Used

- ☕ Java
- 💻 IntelliJ IDEA
- 🔧 Git
- 🐙 GitHub

---

## 🎯 Learning Goals

This repository helps me practice:

- Understanding Linear Search
- Writing Linear Search from scratch
- Working with arrays
- Using loops
- Searching for elements
- Searching within a range
- Finding minimum and maximum values
- Understanding indexes
- Understanding time complexity
- Comparing Linear Search and Binary Search
- Improving problem-solving skills in Java

---

## 📈 Learning Progress

```text
Understanding Arrays
        ↓
Basic Linear Search
        ↓
Search for an Element
        ↓
Search in a Range
        ↓
Find Minimum
        ↓
Find Maximum
        ↓
Compare Linear Search and Binary Search
        ↓
Advanced Searching Algorithms
```

---

## 🚀 Future Topics

More Data Structures and Algorithms will be added as I continue learning Java.

Planned topics include:

- Binary Search
- Sorting Algorithms
- Recursion
- Strings
- Linked Lists
- Stacks
- Queues
- Trees
- Heaps
- Hashing
- Graphs
- Dynamic Programming

---

## 👨‍💻 Author

**Betha Hemanth**

This repository is part of my journey to learn **Java and Data Structures & Algorithms**.

---

⭐ If you find this repository useful, feel free to explore the code and follow my learning journey.
