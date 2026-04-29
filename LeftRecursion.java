import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

class LeftRecursion{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of productions : ");
        int n = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter the productions one by one (Start on a new line) : ");
        HashMap<String, List<String>> map = new HashMap<>();
        for(int i = 0; i < n; i++){
            String production = sc.nextLine();
            // process and store : 
            String[] parts = production.split("->");
            String left = parts[0];
            String right = parts[1];
            String[] rig = right.split("\\|");
            map.put(left, Arrays.asList(rig));
        }
        System.out.println("\nGrammar after removing Left Recursion:\n");
        for(String key : map.keySet()){
            ArrayList<String> alpha = new ArrayList<>();
            ArrayList<String> beta = new ArrayList<>();
            for(String prod : map.get(key)){
                if(prod.startsWith(key)){
                    // if it is left recursive : 
                    alpha.add(prod.substring(key.length()));
                }else{
                    beta.add(prod);
                }
            }
            if(alpha.isEmpty()){
                System.out.print(key + " -> ");
                System.out.println(String.join(" | ", map.get(key)));
            }else{
                String newNt = key + "'";
                // A -> BA'
                System.out.print(key + " -> ");
                List<String> newBeta = new ArrayList<>();

                for(String b : beta){
                    newBeta.add(b + newNt); 
                }
                System.out.println(String.join(" | ", newBeta));
                // A' -> alpha A' | E
                System.out.print(newNt + " -> ");
                List<String> newAlpha = new ArrayList<>();
                for(String a : alpha){
                    newAlpha.add(a+newNt);
                }
                newAlpha.add("E");
                System.out.println(String.join(" | ", newAlpha));

            }
        }
        sc.close();
    }   
}