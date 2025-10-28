import java.util.Scanner;

public class Reggie {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // SSN: ###-##-####
        String ssn = SafeInput.getRegExString(in, "Enter your SSN (###-##-####)", "^\\d{3}-\\d{2}-\\d{4}$");
        System.out.println("Valid SSN entered: " + ssn);

        // UC Student M number: M12345 or m12345
        String mNumber = SafeInput.getRegExString(in, "Enter your UC M number (M12345)", "^(M|m)\\d{5}$");
        System.out.println("Valid M number entered: " + mNumber);

        // Menu choice: O, o, S, s, V, v, Q, q
        String menuChoice = SafeInput.getRegExString(in, "Enter menu choice [O/S/V/Q]", "^[OoSsVvQq]$");
        System.out.println("Valid menu choice entered: " + menuChoice);
    }
}
