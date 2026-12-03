import java.util.Scanner;
/**
 * Converts an input number into binary using a stack and the division method
 *
 * @author Nicholas Corsaro
 * @version 11/30/2026
 */
public class ConvertToBinary
{
    public static void main(String[] args){
        Stack s = new Stack();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer in [0, 2147483647] or done to end: ");
        String input = sc.next();
        while(!input.equals("done")){
            int num = Integer.parseInt(input);
            while(num > 0){
                int r = num % 2;
                s.push(r);
                num = num / 2;
            }
            System.out.println("The equivalent binary number is: " + s.toString());
            System.out.println("Press Enter to continue");
            sc.nextLine();
            sc.nextLine();
            System.out.print('\u000c');
            System.out.print("Enter an integer in [0, 2147483647] or done to end: ");
            input = sc.next();
            s.clear();
        }
        
        
        
    }
}