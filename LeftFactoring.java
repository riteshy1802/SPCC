import java.util.*;

public class LeftFactoring {
    static Map<String, List<String>> result = new LinkedHashMap<>();
    static int count = 1;

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of productions : ");
        int n = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter the grammar productions : ");
        Map<String, List<String>> grammar = new LinkedHashMap<>();
        for(int i=0;i<n;i++){
            String total_Prod = sc.nextLine();
            String nt = total_Prod.split("->")[0];
            String prods = total_Prod.split("->")[1];
            String[] arrProds = prods.split("\\|");
            grammar.put(nt, new ArrayList<>(Arrays.asList(arrProds)));
        }
        for(String nt : grammar.keySet()){
            factor(nt, grammar.get(nt));
        }
        System.out.println("After Left Factoring");
        for(String key : result.keySet()){
            System.out.println(key + " -> " + String.join(" | ", result.get(key)));
        }
        sc.close(); 
    }
    
    public static void factor(String nt, List<String> prods){
        Map<Character, List<String>> groups = new LinkedHashMap<>();
        for(String p : prods){
            char key = p.charAt(0);
            groups.putIfAbsent(key, new ArrayList<>());
            groups.get(key).add(p);
        }
        List<String> mainList = new ArrayList<>();
        
        for(Character key : groups.keySet()){
            List<String> group = groups.get(key);
            if(group.size()==1){
                mainList.add(group.get(0));
            }else{
                String prefix = getLongestPrefix(group);
                String base = nt.split("'")[0];
                String newNT = base + "'" + (count++);
                List<String> remainingList = new ArrayList<>();
                
                for(String g : group){
                    if(g.startsWith(prefix)){
                        String remaining = g.substring(prefix.length());
                        if(remaining.isEmpty()) remaining = "E";
                        remainingList.add(remaining);
                    }
                }
                mainList.add(prefix+newNT);
                factor(newNT, remainingList);
            }
        }
        result.put(nt, mainList);
    }

    public static String getLongestPrefix(List<String> prods){
        if(prods==null || prods.isEmpty()){
            return "";
        }
        String prefix = prods.get(0);
        for(int i=1;i<prods.size();i++){
            while(!prods.get(i).startsWith(prefix)){
                prefix = prefix.substring(0, prefix.length()-1);
                if(prefix.isEmpty()) return "";
            }
        }
        return prefix;
    }
}