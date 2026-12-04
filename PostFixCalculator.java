import java.util.Scanner;
/**
 * This class takes in a postfix expression and evalutes it.
 *
 * @author Nicholas Corsaro
 * @version 12/2/2026
 */
public class PostFixCalculator
{
    public static void main(String[] args){
        Stack s = new Stack();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a postfix expression or done to end: ");
        String input = sc.nextLine().trim();
        while(!input.equalsIgnoreCase("done")){
            Scanner line = new Scanner(input);
            while(line.hasNext()){
                if(line.hasNextDouble()){
                    s.push(line.nextDouble());
                }
                else{
                    String oper = line.next();
                    Double num2 = (Double) s.pop();
                    Double num1 = (Double) s.pop();
                    Double result = 0.0;
                    if(oper.equals("+")){
                        result = num1 + num2;
                    }
                    else if(oper.equals("-")){
                        result = num1 - num2;
                    }
                    else if(oper.equals("*")){
                        result = num1 * num2;
                    }
                    else if(oper.equals("/")){
                        result = num1 / num2;
                    }
                    s.push(result);
                }
            }
            if(!s.isEmpty()){
                System.out.println("The expression  " + input + " evaluates to " + s.pop());
            }
            System.out.println("Press Enter to continue");
            sc.nextLine();
            sc.nextLine();
            System.out.print('\u000c');
            System.out.print("Enter a postfix expression or done to end: ");
            input = sc.nextLine().trim();
        }
    }
}