import java.util.*;
class Record{
    String name;
    String type;
    int size;
    Record(String name, String type, int size){
        this.name = name;
        this.type = type;
        this.size = size;
    }
}

// Handles:
//     - int a, b = 10;
//     - float x = 5.5, y;
//     - Ignores initialization values

public class Symbol {
    public static int getSize(String type){
        switch(type){
            case "int": return 4;
            case "float": return 4;
            case "char": return 1;
            case "double": return 8;
            default: return 0; 
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of lines : ");
        int n = sc.nextInt();
        sc.nextLine();
        List<Record> table = new ArrayList<>();
        System.out.println("Enter code:");
        for(int i=0;i<n;i++){
            String line = sc.nextLine().trim();
            line = line.replace(";", "");
            String[] parts = line.split("\\s+", 2); // limit only to two parts;
            if(parts.length<2) continue; // if the user gives only "int" instead of "int a=10" then it should skip it
            String type = parts[0];
            String variablePart = parts[1];
            String[] variables = variablePart.split(",");
            for(String v : variables){
                v = v.trim();
                if(v.contains("=")){
                    v = v.split("=")[0].trim();
                }
                if(v.isEmpty()){
                    // ignore it :
                    continue;
                }
                int size = getSize(type);
                Record rec = new Record(v, type, size);
                table.add(rec);
            }
        }
        System.out.println("The symbol table is : ");
        System.out.printf("%-15s %-10s %-5s\n", "Variable", "Type", "Size");
        for(Record rec : table){
            System.out.printf("%-15s %-10s %-5d\n", rec.name, rec.type, rec.size);
        }
        sc.close();
    }
}
