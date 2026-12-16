import java.util.Scanner;

/**
 * Password Toolkit
 * Generates random passwords and rates password strength from 1 to 5.
 */
public class PasswordServices {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to our password services project");

        double lenght;
        int menu;
        String[] pass;
        int userPassStrenght;
        int[] passStrenght;

        // Show the menu until the user enters 0
        do {
            System.out.println("To generate passwords, please enter 1.");
            System.out.println("To check the strength of your password, please enter 2.");
            System.out.println("To generate passwords and check their strengths, please enter 3.");
            System.out.println("To exit the program, please enter 0");

            menu = input.nextInt();

            switch (menu){
                case 0:
                    System.out.println("Message: Program ended");
                    break;

                case 1:
                    System.out.println("Enter the password length");
                    lenght = input.nextDouble();
                    // Length must be a positive whole number
                    if(lenght<=0 || lenght%1 !=0){
                        System.out.println("Length must be a positive whole number.");
                        System.out.println("");
                    }
                    else{
                        pass = generatePasswords(lenght);
                        printPasswords(pass);
                    }
                    break;

                case 2:
                    System.out.println("Enter your password");
                    // Clear the leftover newline before reading the password
                    input.nextLine();
                    String userPass = input.nextLine();
                    userPassStrenght = checkStrength(userPass);
                    printStrength(userPassStrenght);
                    break;

                case 3:
                    System.out.println("Enter the password length");
                    lenght = input.nextDouble();

                    if(lenght<=0 || lenght%1 !=0){
                        System.out.println("Length must be a positive whole number.");
                        System.out.println("");
                    }
                    else{
                        pass = generatePasswords(lenght);
                        passStrenght = new int[pass.length];
                        for (int i = 0; i < pass.length; i++) {
                        passStrenght[i] = checkStrength(pass[i]);
                        }
                        printPasswords(pass, passStrenght);
                    }
                    break;
                default:
                    System.out.println("Error: Invalid entry");
            }
        } while (menu != 0);
    }

    // Builds 3 passwords by picking random characters from the allowed set
    public static String[] generatePasswords(double len){
        String possibleCharacters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"+"abcdefghijklmnopqrstuvwxyz"+"0123456789"+"!@#$%^&*()-_+=<>?/";
        String[] passwords = new String[3];

        for (int i = 0; i < 3; i++) {
            StringBuilder password = new StringBuilder();
            for (int j = 0; j < len; j++) {
                int index = (int) (Math.random() * possibleCharacters.length());
                password.append(possibleCharacters.charAt(index));
            }
            passwords[i] = password.toString();
        }
        return passwords;
    }

    // Overloaded: prints passwords only
    public static void printPasswords(String[] passwords){
        System.out.println("Here are a few options:");
        for (String password : passwords) {
            System.out.println(password);
        }
    }

    // Overloaded: prints each password with its strength
    public static void printPasswords(String[] passwords, int[] scores){
        for (int i = 0; i < passwords.length; i++) {
            System.out.println(passwords[i] + " ");
            printStrength(scores[i]);
        }
    }

    // One point each for: uppercase, lowercase, digit, symbol, length >= 8
    public static int checkStrength(String password) {
    int score = 0;
    boolean hasUppercase = false, hasLowercase = false, hasNumber = false, hasSymbol = false;

    for (char ch : password.toCharArray()){
        if (Character.isUpperCase(ch))
            hasUppercase = true;
        else if (Character.isLowerCase(ch))
            hasLowercase = true;
        else if (Character.isDigit(ch))
            hasNumber = true;
        else if ("!@#$%^&*()-_=<>?/".indexOf(ch) != -1)
            hasSymbol = true;
    }

    if (hasUppercase) score++;
    if (hasLowercase) score++;
    if (hasNumber) score++;
    if (hasSymbol) score++;
    if (password.length() >= 8) score++;

    return score;
    }

    // Turns the score into a message
    public static void printStrength(int score){
        if (score == 1 || score ==2)
            System.out.println("This is a weak password, you should find a new one!");
       else if (score == 3)
            System.out.println("This is a medium password, try making it better");
       else if (score == 4)
            System.out.println("This is a good password, but you can still do better.");
       else if(score ==5)
            System.out.println("This is a very good password!");
    }
}
