
import java.util.Scanner;

public class NumberConversion {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n================================");
            System.out.println("     NUMBER CONVERSION SYSTEM");
            System.out.println("================================");

            System.out.println("1. Decimal to Binary");
            System.out.println("2. Binary to Decimal");
            System.out.println("3. Decimal to Octal");
            System.out.println("4. Octal to Decimal");
            System.out.println("5. Decimal to Hexadecimal");
            System.out.println("6. Hexadecimal to Decimal");
            System.out.println("7. Binary to Octal");
            System.out.println("8. Binary to Hexadecimal");
            System.out.println("9. Octal to Binary");
            System.out.println("10. Hexadecimal to Binary");
            System.out.println("0. Exit");

            System.out.print("\nEnter your choice: ");
            choice = sc.nextInt();

            try {
                switch (choice) {

                    case 1:
                        System.out.print("Enter Decimal number: ");
                        int decimal1 = sc.nextInt();
                        System.out.println("Binary: " +
                            Integer.toBinaryString(decimal1));
                        break;

                    case 2:
                        System.out.print("Enter Binary number: ");
                        String binary = sc.next();
                        System.out.println("Decimal: " +
                            Integer.parseInt(binary, 2));
                        break;

                    case 3:
                        System.out.print("Enter Decimal number: ");
                        int decimal2 = sc.nextInt();
                        System.out.println("Octal: " +
                            Integer.toOctalString(decimal2));
                        break;

                    case 4:
                        System.out.print("Enter Octal number: ");
                        String octal = sc.next();
                        System.out.println("Decimal: " +
                            Integer.parseInt(octal, 8));
                        break;

                    case 5:
                        System.out.print("Enter Decimal number: ");
                        int decimal3 = sc.nextInt();
                        System.out.println("Hexadecimal: " +
                            Integer.toHexString(decimal3).toUpperCase());
                        break;

                    case 6:
                        System.out.print("Enter Hexadecimal number: ");
                        String hex = sc.next();
                        System.out.println("Decimal: " +
                            Integer.parseInt(hex, 16));
                        break;

                    case 7:
                        System.out.print("Enter Binary number: ");
                        String binary2 = sc.next();

                        int decimal4 = Integer.parseInt(binary2, 2);

                        System.out.println("Octal: " +
                            Integer.toOctalString(decimal4));
                        break;

                    case 8:
                        System.out.print("Enter Binary number: ");
                        String binary3 = sc.next();

                        int decimal5 = Integer.parseInt(binary3, 2);

                        System.out.println("Hexadecimal: " +
                            Integer.toHexString(decimal5).toUpperCase());
                        break;

                    case 9:
                        System.out.print("Enter Octal number: ");
                        String octal2 = sc.next();

                        int decimal6 = Integer.parseInt(octal2, 8);

                        System.out.println("Binary: " +
                            Integer.toBinaryString(decimal6));
                        break;

                    case 10:
                        System.out.print("Enter Hexadecimal number: ");
                        String hex2 = sc.next();

                        int decimal7 = Integer.parseInt(hex2, 16);

                        System.out.println("Binary: " +
                            Integer.toBinaryString(decimal7));
                        break;

                    case 0:
                        System.out.println("Thank you for using the project!");
                        break;

                    default:
                        System.out.println("Invalid choice! Try again.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid number! Please enter a valid value.");
            }

        } while (choice != 0);

        sc.close();
    }
}
