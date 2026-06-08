package entities;

import java.util.ArrayList;
import java.util.Scanner;

public class es01 {
    public static ArrayList<Integer> myArray = new ArrayList<>();
    public static final Scanner SCANNER = new Scanner(System.in);

    public static void setNumber() {
        System.out.println("Insert the number 0 - 10");
        int myNumber = SCANNER.nextInt();
        myArray.add(myNumber);
        showArray();
        System.out.println(String.format("%d was added succesfully", myNumber));
    }

    public static void addArray() {
        System.out.println("Insert 1 to show the elements   " +
                "Insert 2 to push a number in array,    " +
                "Insert q to exit to the program    ");
        int option = SCANNER.nextInt();
        switch (option) {
            case 1 -> showArray();
            case 2 -> setNumber();
            default -> System.out.println("Option non valid ");

        }
    }

    public static void showArray() {
        for (Integer myList : myArray) {
            System.out.println(myList);

        }
    }

    public static void run() {
        System.out.println("Insert 1 to show the elements   " +
                "Insert 2 to push a number in array," +
                "Insert q to exit to the program   ");
        String option = SCANNER.next();
        if (option.equalsIgnoreCase("q"))
            return;
        switch (option) {
            case "1" -> showArray();
            case "2" -> addArray();
            default -> System.out.println("Invalid number");

        }
    }
}