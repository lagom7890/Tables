import java.util.Scanner;
public class tableOfNumbers_manually_integers {
    public static void main(String[] args){
        System.out.println("Please input the rows of the table: ");
        table();
    }
    public static void table(){
        Scanner input = new Scanner(System.in);
        int N = input.nextInt();
        System.out.printf("%-20s%-20s%-20s%s%n", "Decimal", "Binary", "Octal", "Hexadecimal");
        String digits = "0123456789ABCDEFG";
        for (int counter = 1; counter <= N; counter++){
            //Decimal
            int decimalNumber = counter;
            //Binary
            int n2 = counter;
            String binaryNumber = "";
            while (n2 != 0){
                int remainder2 = n2 % 2;

                binaryNumber = digits.charAt(remainder2) + binaryNumber;//倒叙拼接

                n2 = n2 / 2;
            }
            //Octal
            int n8 = counter;
            String octalNumber = "";
            while (n8 != 0){
                int remainder8 = n8 % 8;

                octalNumber = digits.charAt(remainder8) + octalNumber;

                n8 = n8 / 8;
            }
            //Hexadecimal
            int n16 = counter;
            String hexadecimalNumber = "";
            while (n16 != 0){
                int remainder16 = n16 % 16;

                hexadecimalNumber = digits.charAt(remainder16) + hexadecimalNumber;

                n16 = n16 / 16;
            }
            System.out.printf("%-20d%-20s%-20s%s%n", decimalNumber, binaryNumber, octalNumber, hexadecimalNumber);
        }
    }
}

