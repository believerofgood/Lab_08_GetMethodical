import java.util.Scanner;
import java.util.regex.Pattern;

public class SafeInput {

    public static String getNonZeroLenString(Scanner pipe, String prompt) {
        String retString = "";
        do {
            System.out.print(prompt + ": ");
            retString = pipe.nextLine();
        } while (retString.length() == 0);
        return retString;
    }

    public static int getInt(Scanner pipe, String prompt) {
        int retInt = 0;
        boolean valid = false;
        do {
            System.out.print(prompt + ": ");
            if (pipe.hasNextInt()) {
                retInt = pipe.nextInt();
                pipe.nextLine(); // clear buffer
                valid = true;
            } else {
                System.out.println("Invalid input. Please enter an integer.");
                pipe.nextLine(); // discard invalid input
            }
        } while (!valid);
        return retInt;
    }

    public static double getDouble(Scanner pipe, String prompt) {
        double retDouble = 0;
        boolean valid = false;
        do {
            System.out.print(prompt + ": ");
            if (pipe.hasNextDouble()) {
                retDouble = pipe.nextDouble();
                pipe.nextLine(); // clear buffer
                valid = true;
            } else {
                System.out.println("Invalid input. Please enter a decimal number.");
                pipe.nextLine(); // discard invalid input
            }
        } while (!valid);
        return retDouble;
    }

    public static int getRangedInt(Scanner pipe, String prompt, int low, int high) {
        int retInt = 0;
        boolean valid = false;
        do {
            System.out.print(prompt + " [" + low + " - " + high + "]: ");
            if (pipe.hasNextInt()) {
                retInt = pipe.nextInt();
                pipe.nextLine();
                if (retInt >= low && retInt <= high) {
                    valid = true;
                } else {
                    System.out.println("Input out of range.");
                }
            } else {
                System.out.println("Invalid input. Please enter an integer.");
                pipe.nextLine();
            }
        } while (!valid);
        return retInt;
    }

    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high) {
        double retDouble = 0;
        boolean valid = false;
        do {
            System.out.print(prompt + " [" + low + " - " + high + "]: ");
            if (pipe.hasNextDouble()) {
                retDouble = pipe.nextDouble();
                pipe.nextLine();
                if (retDouble >= low && retDouble <= high) {
                    valid = true;
                } else {
                    System.out.println("Input out of range.");
                }
            } else {
                System.out.println("Invalid input. Please enter a decimal number.");
                pipe.nextLine();
            }
        } while (!valid);
        return retDouble;
    }

    public static boolean getYNConfirm(Scanner pipe, String prompt) {
        String response = "";
        boolean valid = false;
        do {
            System.out.print(prompt + " [Y/N]: ");
            response = pipe.nextLine().trim().toUpperCase();
            if (response.equals("Y") || response.equals("N")) {
                valid = true;
            } else {
                System.out.println("Invalid input. Please enter Y or N.");
            }
        } while (!valid);
        return response.equals("Y");
    }

    public static String getRegExString(Scanner pipe, String prompt, String regEx) {
        String response = "";
        boolean valid = false;
        do {
            System.out.print(prompt + ": ");
            response = pipe.nextLine();
            if (Pattern.matches(regEx, response)) {
                valid = true;
            } else {
                System.out.println("Input does not match required format.");
            }
        } while (!valid);
        return response;
    }

    public static void prettyHeader(String msg) {
        int width = 60;
        int padding = (width - msg.length() - 6) / 2;
        String border = "*".repeat(width);
        String middle = "***" + " ".repeat(padding) + msg + " ".repeat(width - msg.length() - padding - 6) + "***";
        System.out.println(border);
        System.out.println(middle);
        System.out.println(border);
    }



}
