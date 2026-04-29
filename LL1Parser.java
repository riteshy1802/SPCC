import java.util.*;

public class LL1Parser {
    static Map<String, List<String>> grammar = new LinkedHashMap<>();
    static Map<String, Map<String, String>> table = new HashMap<>();
    static Map<String, Set<String>> first = new HashMap<>();
    static Map<String, Set<String>> follow = new HashMap<>();

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        first.put("E", new HashSet<>());
        first.get("E").add("E");

        System.out.println("Enter the number of productions : ");
        int n = sc.nextInt();

        sc.nextLine();

        System.out.println("Enter the grammar productions (Eg : A -> b | c), (E for epsilon)");
        for(int i=0;i<n;i++){
            String input = sc.nextLine();
            String left = input.split("->")[0].trim();
            String[] right = input.split("->")[1].split("\\|");
            List<String> prods = new ArrayList<>();
            for(String s : right){
                prods.add(s.trim());
            }
            grammar.put(left, prods);
        }

        System.out.println("Enter the first of all the prodcutions : ");
        for(String nt : grammar.keySet()){
            System.out.print("FIRST(" + nt + "): ");
            String[] parts = sc.nextLine().trim().split("\\s+");
            first.put(nt, new HashSet<>(Arrays.asList(parts)));
        }

        System.out.println("\n Enter the follow sets : ");
        for (String nt : grammar.keySet()) {
            System.out.print("FOLLOW(" + nt + "): ");
            String[] parts = sc.nextLine().trim().split("\\s+");

            follow.put(nt, new HashSet<>(Arrays.asList(parts)));
        }

        System.out.println("Initializing the table : ");
        for(String nt : grammar.keySet()){
            table.put(nt, new LinkedHashMap<>());
        }
        for(String A : grammar.keySet()){
            for(String prod: grammar.get(A)){
                Set<String> firstAlpha = getFirstofString(prod);
                for(String terminal : firstAlpha){
                    if(!terminal.equals("E")){
                        table.get(A).put(terminal, A+"->"+prod);
                    }
                }
                if(firstAlpha.contains("E")){
                    for(String f : follow.get(A)){
                        table.get(A).put(f, A+"->"+prod);
                    }
                }
            }
        }
        System.out.println("\nLL(1) Parsing Table:\n");
        Set<String> terminals = new LinkedHashSet<>();
        for (Set<String> fset : first.values()) {
            for (String s : fset) {
                if (!s.equals("E")) terminals.add(s);
            }
        }
        terminals.add("$");

        // Header
        System.out.print(String.format("%-10s", ""));
        for (String t : terminals) {
            System.out.print(String.format("%-15s", t));
        }
        System.out.println();

        // Rows
        for (String nt : table.keySet()) {
            System.out.print(String.format("%-10s", nt));
            for (String t : terminals) {
                String val = table.get(nt).getOrDefault(t, "");
                System.out.print(String.format("%-15s", val));
            }
            System.out.println();
        }
        sc.close();
    }
    static Set<String> getFirstofString(String s){
        Set<String> result = new HashSet<>();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(!Character.isUpperCase(ch)){
                result.add(String.valueOf(ch));
                return result;
            }else{
                Set<String> f = first.get(String.valueOf(ch));
                if(f == null){
                    System.out.println("ERROR: FIRST not found for " + ch);
                    continue;
                }
                for(String x : f){
                    if(!x.equals("E")) result.add(x);
                }
                if(!f.contains("E")){
                    return result;
                }
            }
        }
        result.add("E");
        return result;
    }
}