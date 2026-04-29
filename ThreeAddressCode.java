import java.util.*;
public class ThreeAddressCode {
    static int tempCount = 1;
    static int precedence(char ch){
        if(ch=='+' || ch=='-') return 1;
        if(ch=='*' || ch=='/') return 2;
        return 0;
    }
    public static String infixToPostfix(String ex){
        StringBuilder sb = new StringBuilder();
        Stack<Character> stack = new Stack<>();
        for(int i=0;i<ex.length();i++){
            char ch = ex.charAt(i);
            if(Character.isLetterOrDigit(ch)){
                sb.append(ch);
            }else if(ch=='('){
                stack.push('(');
            }else if(ch==')'){
                // pop until you get '('
                while(!stack.isEmpty() && stack.peek()!='('){
                    sb.append(stack.pop());
                }
                stack.pop();
            }else{
                while(!stack.isEmpty() && precedence(stack.peek())>=precedence(ch)){
                    sb.append(stack.pop());
                }
                stack.push(ch);
            }
        }
        while (!stack.isEmpty()) {
            sb.append(stack.pop());
        }
        return sb.toString();

    }
    public static void generateTAC(String postfix){
        Stack<String> stack = new Stack<>();
        for(int i=0;i<postfix.length();i++){
            char ch = postfix.charAt(i);
            if(Character.isLetterOrDigit(ch)){
                stack.push(ch + "");
            }else{
                // when it is an operator : 
                String op2 = stack.pop();
                String op1 = stack.pop();
                String temp  = "t" + tempCount++;
                System.out.println(temp + " = " +op1 + " " + ch + " " + op2);
                stack.push(temp);
            }
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the expression : ");
        String expression = sc.nextLine();
        String postfix = infixToPostfix(expression);
        System.out.println("The postfix expression is  : " + postfix);
        System.out.println("Three address code : ");
        generateTAC(postfix);
        sc.close();
    }
}
