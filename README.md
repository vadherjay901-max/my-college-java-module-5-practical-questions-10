# M5Q10 - Count Words in a Text File Using HashSet

## Aim
To write a Java program to count words in a text file and store unique words in a HashSet.

## Filename
`m5q10.java`

## Concepts Used
- FileReader
- BufferedReader
- HashSet
- String split()
- Exception Handling

## Description
This program reads a text file named `sample.txt` line by line using BufferedReader. It counts the total number of words and stores unique words in a HashSet. Duplicate words are automatically removed.

## How to Run

1. Create a file named `sample.txt`.
2. Write some text inside the file.
3. Save `m5q10.java` in the same folder.
4. Open the terminal in that folder.
5. Compile the program:

```bash
javac m5q10.java
```

6. Run the program:

```bash
java m5q10
```

## Sample Input

```text
Java is easy.
Java is powerful.
I love Java.
```

## Expected Output

```text
Total Word Count: 10
Unique Words: [java, is, easy., powerful., i, love]
Unique Word Count: 6
```

## Conclusion
The program successfully counts the total number of words in a text file and stores unique words using the HashSet collection.
