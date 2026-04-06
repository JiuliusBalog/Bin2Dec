package Bin2Dec;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of digits: ");
        int num = input.nextInt();
        input.nextLine();
        boolean valid = false;
        String binary = "";

        while(valid == false){
            System.out.print("Enter a binary number: ");
            binary = input.nextLine();

            if(binary.length() != num){
                System.out.println("Enter a binary number which contains " + num + " digits.");
            } else {
                valid = true;
            }
        }

        int decimal = operation(binary);

        System.out.println(decimal);
    }
    public static int operation(String binary){
        int decimal = 0;
        int digInt;
        int expoent = binary.length() - 1;

        for (int i = 0; i < binary.length(); i++) {
            char digit = binary.charAt(i);
            digInt = digit - '0';
            decimal = (int)(digInt * Math.pow(2,expoent)) + decimal;
            expoent--;
        }

        return decimal;
    }
}
