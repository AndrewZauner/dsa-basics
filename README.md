# Data Structures and Algorithms — Teaching Materials

A collection of Java programs used to teach the basics of data structures and algorithms. The code is organized by topic into folders.

---

## Folder structure

```
DSA Intro/
├── module-info.java
├── README.md
│
├── basics/                    # Intro & simple OOP
│   ├── Counter.java
│   ├── CounterDemo.java
│   ├── CounterDemoTwoFiles.java
│   ├── HelloBuddy.java
│   ├── HelloUniverse.java
│   ├── ShowParameters.java
│   ├── Universe.java
│   ├── ArithmeticFormulaChecker.java
│   ├── MultipleChecker.java
│   └── PracticeMethods.java
│
├── ooexamples/                # Object-oriented examples
│   ├── CreditCard.java
│   ├── CreditCardWithPaymentValidation.java
│   ├── PredatoryCreditCard.java
│   ├── GameEntry.java
│   ├── Scoreboard.java
│   ├── GameCounter.java
│   ├── StudentRecord.java
│   └── StudentRecordDemo.java
│
├── recursion/                 # Recursion
│   ├── Factorial.java
│   ├── Fibonacci.java
│   ├── RecursiveMax.java
│   ├── IsPalindrome.java
│   ├── Divider.java
│   ├── Hanoi.java
│   └── TowerOfHanoi.java
│
├── progressions/              # Number sequences
│   ├── Progression.java
│   ├── AbstractProgression.java
│   ├── ArithmeticProgression.java
│   ├── GeometricProgression.java
│   ├── FibonacciProgression.java
│   ├── DifferenceProgression.java
│   └── TestProgression.java
│
├── arrays/                    # Arrays & analysis
│   ├── ArraySum.java
│   ├── ArrayReverse.java
│   ├── FindMax.java
│   ├── PrefixAverage.java
│   ├── GenericArrayReverse.java
│   ├── HashFunctionDemo.java
│   ├── MeasureTime.java
│   ├── ArrayDistinctChecker.java
│   └── MergeSortedArraysNoDuplicates.java
│
├── stacksqueues/              # Stacks & queues
│   ├── Stack.java
│   ├── ArrayStack.java
│   ├── ArrayListStack.java
│   ├── Queue.java
│   ├── ArrayQueue.java
│   ├── LinkedQueue.java
│   ├── MyQueue.java
│   ├── CircularQueue.java
│   ├── LinkedCircularQueue.java
│   ├── MatchDelimiters.java
│   └── ReverseWithStack.java
│
├── linkedlists/               # Linked lists & positional list
│   ├── Position.java
│   ├── PositionalList.java
│   ├── LinkedPositionalList.java
│   ├── SinglyLinkedList.java
│   ├── SinglyLinkedListInt.java
│   ├── CircularlyLinkedList.java
│   └── Josephus.java
│
├── trees/                     # Trees
│   ├── Tree.java
│   ├── AbstractTree.java
│   ├── BinaryTree.java
│   ├── AbstractBinaryTree.java
│   ├── LinkedBinaryTree.java
│   ├── DocumentOutlineTree.java
│   ├── ExpressionTree.java
│   └── TreeDrawing.java
│
├── mapspriorityqueues/        # Maps & priority queues
│   ├── Map.java
│   ├── AbstractMap.java
│   ├── SortedMap.java
│   ├── AbstractSortedMap.java
│   ├── UnsortedTableMap.java
│   ├── SortedTableMap.java
│   ├── Entry.java
│   ├── DefaultComparator.java
│   ├── PriorityQueue.java
│   ├── AbstractPriorityQueue.java
│   ├── UnsortedPriorityQueue.java
│   ├── SortedPriorityQueue.java
│   ├── HeapPriorityQueue.java
│   ├── PQSort.java
│   └── MyComparator.java
│
├── sortingsearching/          # Sorting & searching
│   ├── BinarySearch.java
│   ├── InsertionSort.java
│   └── MySort.java
│
├── sets/                      # Sets & uniqueness
│   ├── Uniqueness.java
│   ├── DisjointSet.java
│   └── ThreeWayDisjointness.java
│
├── stringsutils/              # Strings & utilities
│   ├── VowelCounter.java
│   ├── InnerProduct.java
│   ├── Harmonic.java
│   └── Pair.java
│
└── puzzles/                   # Puzzles & games
    ├── SummationPuzzle.java
    └── SudokuGame.java
```

---

## Package names

Each folder corresponds to one Java package:

| Folder | Package |
|--------|---------|
| `basics/` | `basics` |
| `ooexamples/` | `ooexamples` |
| `recursion/` | `recursion` |
| `progressions/` | `progressions` |
| `arrays/` | `arrays` |
| `stacksqueues/` | `stacksqueues` |
| `linkedlists/` | `linkedlists` |
| `trees/` | `trees` |
| `mapspriorityqueues/` | `mapspriorityqueues` |
| `sortingsearching/` | `sortingsearching` |
| `sets/` | `sets` |
| `stringsutils/` | `stringsutils` |
| `puzzles/` | `puzzles` |

---

## Compiling and running

From the project root:

```bash
# Compile all
javac basics/*.java ooexamples/*.java recursion/*.java progressions/*.java \
      arrays/*.java stacksqueues/*.java linkedlists/*.java trees/*.java \
      mapspriorityqueues/*.java sortingsearching/*.java sets/*.java \
      stringsutils/*.java puzzles/*.java
```

Run a class by package + class name, for example:

```bash
java basics.HelloUniverse
java recursion.Factorial
java trees.ExpressionTree
```

**Note:** Some types in `trees/` use `linkedlists.Position`, and some in `mapspriorityqueues/` and `sortingsearching/` use `linkedlists.*`. Compile `linkedlists/` before `trees/`, `mapspriorityqueues/`, and `sortingsearching/`.

---

## Topic summary

- **basics** — Hello-world, Counter, method overloading, arithmetic formula checker, multiple checker, practice methods (isMultiple, areDistinct, makePayment)
- **ooexamples** — CreditCard, CreditCardWithPaymentValidation, PredatoryCreditCard, Scoreboard, GameEntry, StudentRecord
- **recursion** — Factorial, Fibonacci, palindrome, Tower of Hanoi
- **progressions** — Arithmetic, geometric, Fibonacci sequences
- **arrays** — Sum, reverse, prefix average, hash demo, array distinct checker, merge sorted arrays (no duplicates)
- **stacksqueues** — Stack/queue interfaces and implementations
- **linkedlists** — Singly/circular lists, positional list, Josephus
- **trees** — General and binary trees, document/expression trees
- **mapspriorityqueues** — Maps, priority queues, heap, PQ sort
- **sortingsearching** — Binary search, insertion sort
- **sets** — Uniqueness, disjoint set
- **stringsutils** — Vowel count, inner product, Pair
- **puzzles** — Summation puzzle, Sudoku

---

## Contact

andrew-zauner@yahoo.com
