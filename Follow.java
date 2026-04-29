import java.util.*;
public class Follow {
    static HashMap<String, List<String>> grammar = new LinkedHashMap<>();
    static HashMap<String, Set<String>> first = new HashMap<>();
    static HashMap<String, Set<String>> follow = new HashMap<>();

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of productions : ");
        int n = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter the productions (A -> aB|b) : ");
        for(int i=0;i<n;i++){
            String input = sc.nextLine();
            String left = input.split("->")[0].trim();
            String right = input.split("->")[1].trim();
            String[] rightArr = right.split("\\|");
            List<String> cleaned = new ArrayList<>();
            for(String r : rightArr){
                cleaned.add(r.trim());
            }
            grammar.put(left, cleaned);
        }
        System.out.println("Enter the First sets (Example: A a b E)): ");
        for(String nt : grammar.keySet()){
            System.out.println("Provide the First for the Non terminal " + nt + " : ");
            String line = sc.nextLine();
            String[] parts = line.split(" ");
            first.put(nt, new HashSet<>());
            for(int i=0;i<parts.length;i++){
                first.get(nt).add(parts[i]);
            }
        }
        for(String nt : grammar.keySet()){
            follow.put(nt, new HashSet<>());
        }
        String start = grammar.keySet().iterator().next();
        follow.get(start).add("$");
        // since the start always gets a $;
        boolean changed;
        do{
            changed = false;
            for(String A : grammar.keySet()){
                for(String prod : grammar.get(A)){
                    for(int i=0;i<prod.length();i++){
                        char ch = prod.charAt(i);
                        if(Character.isUpperCase(ch)){
                            String B = String.valueOf(ch);
                            if(B.equals("E")){
                                continue; // cause we dont want epsilon to be treated as a non terminal
                            }
                            follow.putIfAbsent(B, new HashSet<>());
                            // Case 1: B is not last
                            if(i+1<prod.length()){
                                boolean allEpsilon  = true;
                                for(int j=i+1;j<prod.length();j++){
                                    char next = prod.charAt(j);
                                    if(Character.isLowerCase(next)){
                                        // terminal
                                        if(follow.get(B).add(String.valueOf(next))){
                                            changed=true;
                                        }
                                        allEpsilon = false;
                                        break;
                                    }else{
                                        // non-terminal
                                        Set<String> firstNext = first.get(String.valueOf(next));
                                        for(String f : firstNext){
                                            if(!f.equals("E")){
                                                if(follow.get(B).add(f)){
                                                    changed = true;// adding to a hash set actually tells us whether or 
                                                    // not we were able to add like the duplicate didnt exists
                                                    // and hence we can know if there was a change!
                                                }
                                            }
                                        }
                                        if(!firstNext.contains("E")){
                                            allEpsilon = false;
                                            break;
                                        }
                                    }
                                }
                                if(allEpsilon){
                                    for(String f : follow.get(A)){
                                        if(follow.get(B).add(f)){
                                            changed=true;
                                        }
                                    }
                                }
                            }else{
                                for(String f : follow.get(A)){
                                    if(follow.get(B).add(f)){
                                        changed=true;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }while(changed);
        System.out.println("\n Follow Sets");
        for(String nt : follow.keySet()){
            System.out.println("FOLLOW(" + nt + ") = " + follow.get(nt));
        }
        sc.close();
    }
}