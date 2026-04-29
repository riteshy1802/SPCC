import java.util.*;
public class First {
    public static Map<String, Set<String>> first = new LinkedHashMap<>();
    public static Map<String, List<String>> grammar = new LinkedHashMap<>();
    public static Set<String> findFirst(String symbol){
        if(first.containsKey(symbol)){
            return first.get(symbol);
        }
        Set<String> result = new HashSet<>();
        if(!Character.isUpperCase(symbol.charAt(0))){
            result.add(symbol);
            return result;
        }
        for(String production : grammar.get(symbol)){
            // jab voh ek pura hi E hoga tab, since uspe iteration hoga hi nai!
            if(production.equals("E")){
                result.add("E");
            }else{
                for(int i = 0; i<production.length();i++){
                    String current = String.valueOf(production.charAt(i));
                    Set<String> tempFirst = findFirst(current);
                    for(String s : tempFirst){
                        if(!s.equals("E")){
                            result.add(s);
                        }
                    }
                    if(!tempFirst.contains("E")){
                        break;
                    }
                    // this will be executed only when all produce an epsilon;
                    if(i==production.length()-1){
                        result.add("E");
                    }
                    // if above is not executed means that the tempFirst contains an epsilon and hence we shifted to the next Non terminal!
                }
            }
        }
        first.put(symbol, result);
        return result;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of productions : ");
        int n = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter the grammar productions : ");
        for(int i = 0;i<n;i++){
            String production = sc.nextLine();
            String nt = production.split("->")[0].trim();
            String right = production.split("->")[1].trim();
            String[] prods = right.split("\\|");
            grammar.put(nt, new ArrayList<>(Arrays.asList(prods)));
        }
        // process every non terminal and recursively find the first : 
        for(String nt : grammar.keySet()){
            Set<String> first = findFirst(nt);
            System.out.println("FIRST( " + nt + ") = " + first);
        }
        sc.close();
    }
}
