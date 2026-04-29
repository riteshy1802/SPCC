import java.util.HashMap;
import java.util.Scanner;

class Optimization{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of operations : ");
        int n = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter the operations : ");
        HashMap<String, String> map = new HashMap<>();
        for(int i=0;i<n;i++){
            String operation = sc.nextLine();
            operation = operation.replaceAll(" ", "");
            String leftSide = operation.split("=")[0];
            String rightSide = operation.split("=")[1];
            String normalizedRightSide = normalize(rightSide);
            if(map.containsKey(normalizedRightSide)){
                System.out.println("Alreadt in map!");
                System.out.println(leftSide + " = " + map.get(normalizedRightSide));
            }else{
                map.put(normalizedRightSide, leftSide);
                System.out.println(leftSide + " = " + rightSide.replaceAll(" ", ""));
            }
        }
        sc.close();
    }
    public static String normalize(String right){
        right = right.replaceAll(" ", "");
        String operator = "";
        String op1 = "";
        String op2 = "";
        if(right.contains("+")){
            operator = "+";
        }else if(right.contains("*")){
            operator = "*";
        }else if(right.contains("/")){
            operator = "/";
        }else{
            operator = "-";
        }
        String[] parts = right.split("\\"+operator);
        op1 = parts[0];
        op2 = parts[1];
        if(operator.equals("+") || operator.equals("*")){
            if(op1.compareTo(op2)>0){
                String temp = op1;
                op1 = op2;
                op2 = temp;
            }
        }
        return op1 + operator + op2;
    }
}

// // Online Java Compiler
// // Use this editor to write, compile and run your Java code online
// import java.util.*;
// class Main {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter the number of expressions : ");
//         int n = sc.nextInt();
//         sc.nextLine();
//         HashMap<String, String> map = new LinkedHashMap<>();
//         System.out.println("Enter the Expressions : ");
//         for(int i=0;i<n;i++){
//             String line = sc.nextLine().trim();
//             line = line.replaceAll(" ", "");
//             String leftSide = line.split("=")[0];
//             String rightSide = line.split("=")[1];
//             String normalizedRightSide = normalize(rightSide);
//             if(map.containsKey(normalizedRightSide)){
//                 System.out.println("Already in map!");
//             }else{
//                 map.put(normalizedRightSide, leftSide);
//                 System.out.println("Putting in map!");
//             }
//         }
//         System.out.println("Contents in the map (Optimized) : ");
//         for(String key : map.keySet()){
//             System.out.println(map.get(key) + " = " + key );
//         }
//     }
//     static String normalize(String right){
//         right = right.replaceAll(" ", "");
//         String op = "";
//         String op1 = "";
//         String op2 = "";
        
//         if(right.contains("+")) op = "+";
//         else if(right.contains("-")) op = "-";
//         else if(right.contains("/")) op = "/";
//         else if(right.contains("*")) op = "*";
//         String[] parts = right.split("\\"+op);
//         op1 = parts[0];
//         op2 = parts[1];
//         if(op.equals("+") || op.equals("*")){
//             if(op1.compareTo(op2)>0){
//                 String temp = op1;
//                 op1 = op2;
//                 op2 = temp;
//             }
//         }
//         return op1 + op + op2;
//     }
// }