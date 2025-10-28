import java.util.Scanner;  // Only once, at the top

public class DevTest {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // Test getNonZeroLenString
        String name = SafeInput.getNonZeroLenString(in, "Enter your name");
        System.out.println("You entered: " + name);

        // Test getInt
        int userInt = SafeInput.getInt(in, "Please enter any integer");
        System.out.println("You entered: " + userInt);

         //getDouble
        double userDouble = SafeInput.getDouble(in, "Please enter any double value");
        System.out.println("You entered: " + userDouble);

        //getRangedInt
        int rangedInt = SafeInput.getRangedInt(in, "Enter an integer", 10, 20);
        System.out.println("You entered: " + rangedInt);

        double rangedDouble = SafeInput.getRangedDouble(in, "Enter a price", 1, 10);
        System.out.println("You entered: $" + rangedDouble);

        boolean confirmed = SafeInput.getYNConfirm(in, "Do you want to continue");
        System.out.println("User confirmed: " + confirmed);

        String phone = SafeInput.getRegExString(in, "Enter your phone number (###-###-####)", "\\d{3}-\\d{3}-\\d{4}");
        System.out.println("Valid phone number entered: " + phone);


    }
}





