package Question1;

import java.util.Arrays;
import java.util.Scanner;
import java.util.Stack;

public class question1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Input: ");
        String input = scanner.nextLine();
        String[] words = input.split(" ");

        Stack<String> inputStack = new Stack<>();
        for (int i = words.length - 1; i >= 0; i--) {
            inputStack.push(words[i]);
        }

        String[][] pairStorage = new String[words.length / 2][2];
        int index = 0;
        while (!inputStack.isEmpty()) {
            pairStorage[index][0] = inputStack.pop();
            pairStorage[index][1] = inputStack.pop();
            index++;
        }

        String[] months = {"january", "february", "march", "april", "may", "june", "july", "august", 
                            "september", "october", "november", "december"};

        Stack<String> resultStack = new Stack<>();
        
        for (int i = 0; i < months.length; i++) {
            String targetMonth = months[i];
            
            for (int j = 0; j < pairStorage.length; j++) {
                String w1 = pairStorage[j][0].toLowerCase();
                String w2 = pairStorage[j][1].toLowerCase();
                
                if (w1.equals(targetMonth) || w2.equals(targetMonth)) {
                    resultStack.push(pairStorage[j][0]);
                    resultStack.push(pairStorage[j][1]);
                }
            }
        }

        String[] finalArray = new String[resultStack.size()];
        for (int i = finalArray.length - 1; i >= 0; i--) {
            finalArray[i] = resultStack.pop();
        }

        System.out.println("Output: " + Arrays.toString(finalArray));
        scanner.close();
    }
}