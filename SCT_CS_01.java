import java.util.*;
public class SCT_CS_01 
{
    public static void main(String args[]) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Caesar Cipher Program (Task 01)");
        System.out.println("Enter the message (plaintext or ciphertext):");
        String message = sc.nextLine();
        System.out.println("Enter a number");
        int number = sc.nextInt();
        sc.nextLine();

        if (number > 0)
        {
            int finalnumber = number % 26;
            System.out.println("Do you want to (E)ncrypt or (D)ecrypt?");
            String operation = sc.nextLine().toUpperCase();

            if (operation.equals("D")) 
            {
                finalnumber = 26 - finalnumber;
                System.out.println("DECRYPTION RESULT");
            } 
            else if (operation.equals("E")) 
            {
                System.out.println("ENCRYPTION RESULT");
            } 
            else 
            {
                System.out.println("Invalid operation selected. Exiting the program.");
                System.exit(0);
            }

            StringBuilder result = new StringBuilder();

            for (int i = 0; i < message.length(); i++) 
            {
                char character = message.charAt(i);
                if (Character.isLetter(character)) 
                {
                    char base = Character.isUpperCase(character) ? 'A' : 'a';
                    char processedChar = (char) ((((character - base) + finalnumber) % 26) + base);
                    result.append(processedChar);
                } 
                else
                {
                    result.append(character);
                }
            }

            if (operation.equals("E") || operation.equals("D")) 
            {
                System.out.println("Result: " + result.toString());
            }
        }

        else
        {
            System.out.println("Invalid input. Exiting the program");
        }
    }
}