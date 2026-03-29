package Question2;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class question2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Input: ");
        String standInput = sc.nextLine().trim();
        
        String suspectsLine = sc.nextLine();
        String[] parts = suspectsLine.split("\\s+");

        // Pindahkan ke Queue (Constraint: Must use Queue)
        Queue<String> queue = new LinkedList<>();
        for (String p : parts) {
            if (!p.isEmpty()) queue.add(p);
        }

        Stand detective = null;

        switch (standInput.toLowerCase()) {
            case "jotaro":  detective = new Jotaro(); break;
            case "okuyasu": detective = new Okuyasu(); break;
            case "koichi":  detective = new Koichi(); break;
            case "rohan":   detective = new Rohan(); break;
            case "josuke":  detective = new Josuke(); break;
        }

        if (detective != null) {
            detective.arrest(queue);
        }
        
        sc.close();
    }
}

abstract class Stand {
    protected String name;
    protected Stack<String> arrestedList; 

    public Stand(String name) {
        this.name = name;
        this.arrestedList = new Stack<>();
    }

    public void arrest(Queue<String> suspects) {
        while (!suspects.isEmpty()) {
            String person = suspects.poll();
            // Panggil metode expose milik subclass
            if (this.expose(person)) {
                arrestedList.push(person);
            }
        }
        printResult();
    }

    protected abstract boolean expose(String name);

    private void printResult() {
        if (arrestedList.isEmpty()) {
            System.out.println(name + " exposed no one.");
        } else {
            System.out.println(name + " exposed someone!");
        }
        System.out.println("Arrested: " + arrestedList);
    }
}


class Jotaro extends Stand {
    public Jotaro() { super("Jotaro"); }
    @Override
    protected boolean expose(String s) { return s.length() <= 3; }
}

class Okuyasu extends Stand {
    public Okuyasu() { super("Okuyasu"); }
    @Override
    protected boolean expose(String s) {
        for (int i = 0; i < s.length() - 1; i++) {
            if (Character.toLowerCase(s.charAt(i)) == Character.toLowerCase(s.charAt(i + 1))) return true;
        }
        return false;
    }
}

class Koichi extends Stand {
    public Koichi() { super("Koichi"); }
    @Override
    protected boolean expose(String s) {
        int count = 0;
        for (char c : s.toLowerCase().toCharArray()) {
            if ("aeiou".indexOf(c) != -1) count++;
        }
        return count >= 3;
    }
}

class Rohan extends Stand {
    public Rohan() { super("Rohan"); }
    @Override
    protected boolean expose(String s) {
        String rev = new StringBuilder(s).reverse().toString();
        return s.equalsIgnoreCase(rev) && s.length() > 1;
    }
}

class Josuke extends Stand {
    public Josuke() { super("Josuke"); }
    @Override
    protected boolean expose(String s) { return s.toLowerCase().startsWith("k"); }
}