
import java.io.*;
import java.util.*;

public class m5q10 {
    public static void main(String[] args) {
        try {
            BufferedReader br = new BufferedReader(
                new FileReader("sample.txt"));

            HashSet<String> uniqueWords = new HashSet<>();
            int wordCount = 0;
            String line;

            while ((line = br.readLine()) != null) {
                String[] words = line.split("\\s+");

                for (String word : words) {
                    if (!word.isEmpty()) {
                        wordCount++;
                        uniqueWords.add(word.toLowerCase());
                    }
                }
            }

            br.close();

            System.out.println("Total Word Count: " + wordCount);
            System.out.println("Unique Words: " + uniqueWords);
            System.out.println("Unique Word Count: " + uniqueWords.size());

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
