import java.util.*;

public class MacroPass {
    static class MNTEntry{
        int index;
        String name;
        int mdtIndex;
        MNTEntry(int index, String name, int mdtIndex){
            this.index = index;
            this.name = name;
            this.mdtIndex = mdtIndex;
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        List<MNTEntry> MNT = new ArrayList<>();
        List<String> MDT = new ArrayList<>();
        Map<String, Integer> ALA = new HashMap<>();

        int mntIndex = 1;
        int mdtIndex = 1;

        System.out.println("Enter number of lines : ");
        int n = sc.nextInt();
        sc.nextLine();

        boolean isMacro = false;
        String macroName = "";
        System.out.println("Enter the code : ");
        for(int i=0;i<n;i++){
            String line = sc.nextLine().trim();
            if(line.equalsIgnoreCase("MACRO")){
                isMacro = true;
                continue;
            }
            if(isMacro){
                String[] parts = line.split("\\s+|,");
                macroName = parts[0];
                ALA.clear();
                int pos = 1;
                for(int j=1;j<parts.length;j++){
                    ALA.put(parts[j], pos++);
                }
                MNT.add(new MNTEntry(mntIndex, macroName, mdtIndex));
                while(true){
                    String bodyLine = sc.nextLine().trim();
                    if(bodyLine.equalsIgnoreCase("MEND")){
                        isMacro = false;
                        break;
                    }
                    for(String key : ALA.keySet()){
                        bodyLine = bodyLine.replace(key, "#"+ALA.get(key));
                    }
                    MDT.add(mdtIndex++ + " " + bodyLine);
                }
            }
        }
        // Print MNT
        System.out.println("\nMNT (Macro Name Table):");
        System.out.println("Index\tName\tMDT_Index");
        for (MNTEntry e : MNT) {
            System.out.println(e.index + "\t" + e.name + "\t" + e.mdtIndex);
        }

        // Print MDT
        System.out.println("\nMDT (Macro Definition Table):");
        for (String s : MDT) {
            System.out.println(s);
        }
        sc.close();
    }    
}
