import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String s = scan.nextLine();
        // Write your code here.
         String[] tokens = s.split("[^A-Za-z]+");
       List<String> words = new ArrayList<>();
        for (String token : tokens) {
            if (!token.isEmpty()) {
                words.add(token);
            }
        }
        System.out.println(words.size());
        for (String word : words) {
            System.out.println(word);
        }
    }
}

