import java.util.Scanner;

public class ProteinSynthesis
{
    static boolean valid = true;
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a DNA sequence: ");
        String dna = "";
        try {
           dna = input.nextLine(); 
        } catch (Exception e) {
            // handle exception
            System.out.println("An error occurred while reading input: " + e.getMessage());
        }
        if(verify(dna)){
            System.out.println("Original DNA: " + dna);
        }

        while(true){
            menu();
            int choice = 0;
            try {
                choice = input.nextInt();
            } catch (Exception e) {
                // handle exception
                System.out.println("An error occurred while reading input: " + e.getMessage());
                input.nextLine(); // clear the buffer
                continue; // skip to the next iteration of the loop
            }
            if(choice == 1)
            {
                System.out.println(gcContent(dna));
            }
            else if(choice == 2)
            {
                System.out.print("Enter the index of the base to be substituted: ");
                int index = input.nextInt();
                System.out.print("Enter the new base: ");
                char newBase = input.next().charAt(0);
                System.out.println(substitutionMutation(dna, index, newBase));
            }
            else if(choice == 3)
            {
                System.out.print("Enter the index of the base to be inserted: ");
                int index = input.nextInt();
                System.out.print("Enter the new base: ");
                char newBase = input.next().charAt(0);
                System.out.println(insertionMutation(dna, index, newBase));
            }
            else if(choice == 4)
            {
                System.out.print("Enter the index of the base to be deleted: ");
                int index = input.nextInt();
                System.out.println(deletionMutation(dna, index));
            }
            else if(choice == 5)
            {
                System.out.println(transcribe(dna));
            }
            else if(choice == 6)
            {
                System.out.println(translate(transcribe(dna)));
            }
            else if(choice == 7)
            {
                System.out.println("Exiting...");
                break;
            }
            else
            {
                System.out.println("Invalid choice");
            }
        }
    }

    public static void menu()
    {
        System.out.println("1. Calculate GC Content");
        System.out.println("2. Substitution Mutation");
        System.out.println("3. Insertion Mutation");
        System.out.println("4. Deletion Mutation");
        System.out.println("5. Transcribe DNA to RNA");
        System.out.println("6. Translate RNA to Polypeptide");
        System.out.println("7. Exit");
        System.out.print("Enter your choice: ");
    }
    
    public static boolean verify(String dna)
    {
        //checks if every character in dna is a poper base letter
        for(int i = 0; i < dna.length(); i++)
        {
            if(!(dna.charAt(i) == 'A' || dna.charAt(i) == 'T' || dna.charAt(i) == 'C' || dna.charAt(i) == 'G'))
            {
                System.out.println(dna.charAt(i));
                System.out.println("Not a valid DNA sequence");
                return false;
            }
        }
        return true;
    }
    
    public static String gcContent(String dna)
    {
        //counts the number of G and C bases in dna and divides by the total length of dna to get the gc content
        int count = 0;
        for(int i = 0; i < dna.length(); i++)
        {
            if(dna.charAt(i) == 'G' || dna.charAt(i) == 'C')
            {
                count++;
            }
        }
        double gcContent = (double)(count*100/dna.length());
        return ("GC Content: " + gcContent + "%");
    }

    public static String substitutionMutation(String dna, int index, char newBase)
    {
        //creates a new string mutatedDna and adds the characters of dna to it, but replaces the character at index with newBase
        String mutatedDna = "";
        for(int i = 0; i < dna.length(); i++)
        {
            if(i == index)
            {
                mutatedDna += newBase;
            }else{
                mutatedDna += dna.charAt(i);
            }
        }
        return ("Mutated DNA: " + mutatedDna);
    }

    public static String insertionMutation(String dna, int index, char newBase)
    {
        //creates a new string mutatedDna and adds the characters of dna to it, but adds newBase at index
        String mutatedDna = "";
        for(int i = 0; i < dna.length(); i++)
        {
            if(i == index)
            {
                mutatedDna += newBase;
            }
            mutatedDna += dna.charAt(i);
        }
        return ("Mutated DNA: " + mutatedDna);
    }

    public static String deletionMutation(String dna, int index)
    {
        //creates a new string mutatedDna and adds the characters of dna to it, but skips the character at index
        String mutatedDna = "";
        for(int i = 0; i < dna.length(); i++)
        {
            if(i != index)
            {
                mutatedDna += dna.charAt(i);
            }
        }
        return ("Mutated DNA: " + mutatedDna);
    }
    
    public static String transcribe(String dna)
    {
        //creates a new string rna and added the complimentary base for each character of dna
        String rna = "";
        for(int i = 0; i < dna.length(); i++)
        {
            char base = dna.charAt(i);
            if(base == 'A')
            {
                rna += 'U';
            }
            else if(base == 'T')
            {
                rna += 'A';
            }
            else if(base == 'G')
            {
                rna += 'C';
            }
            else if(base == 'C')
            {
                rna += 'G';
            }
        }
        
        return ("RNA: " + rna);
    }
    
    public static String translate(String rna)
    {
        //how many codons are there? (codon is a group of 3 nucleotides)
        int x = rna.length()/3;
        
        //z represent the reading frame, starts with the first character of rna
        int z = 0;
        
        //
        String aminoAcid = "";
        String polypeptide = "";
        
        for(int i = 0; i < x; i++)
        {
            //sets amino acid to the first 2 characters of each codon
            //Each codon (groups of 3 characters) corresponds to a specific amino acid, 
            //but the first 2 are the most significnat
            //the specific amino acid is added to polypeptide
            //repeats for each group of 3, the remainder are cut off
            
            aminoAcid = rna.substring(z, z + 2);
            
            if(aminoAcid.equals("AU"))
            {
                if(rna.charAt(z + 3) == 'G')
                {
                    polypeptide += "met-";
                }else{
                    polypeptide += "ile-";
                }
            }
            else if(aminoAcid.equals("UU"))
            {
                if(rna.charAt(z + 2) == 'U' || rna.charAt(z + 2) == 'C' )
                {
                    polypeptide += "phe-";
                }else{
                    polypeptide += "leu-";
                }
            }
            else if(aminoAcid.equals("UC"))
            {
                polypeptide += "ser-";
            }
            else if(aminoAcid.equals("CU"))
            {
                polypeptide += "leu-";
            }
            else if(aminoAcid.equals("GU"))
            {
                polypeptide += "val-";
            }
            else if(aminoAcid.equals("CC"))
            {
                polypeptide += "pro-";
            }
            else if(aminoAcid.equals("AC"))
            {
                polypeptide += "thr-";
            }
            else if(aminoAcid.equals("GC"))
            {
                polypeptide += "ala-";
            }
            else if(aminoAcid.equals("CG"))
            {
                polypeptide += "arg-";
            }
            else if(aminoAcid.equals("GG"))
            {
                polypeptide += "gly-";
            }
            else if(aminoAcid.equals("UA"))
            {
                if(rna.charAt(z + 2) == 'U' || rna.charAt(z + 2) == 'C' )
                {
                    polypeptide += "tyr-";
                }else{
                    break;
                }
            }
            else if(aminoAcid.equals("CA"))
            {
                if(rna.charAt(z + 2) == 'U' || rna.charAt(z + 2) == 'C' )
                {
                    polypeptide += "his-";
                }else{
                    polypeptide += "gin-";
                }
            }
            else if(aminoAcid.equals("AA"))
            {
                if(rna.charAt(z + 2) == 'U' || rna.charAt(z + 2) == 'C' )
                {
                    polypeptide += "asn-";
                }else{
                    polypeptide += "lys-";
                }
            }
            else if(aminoAcid.equals("GA"))
            {
                if(rna.charAt(z + 2) == 'U' || rna.charAt(z + 2) == 'C' )
                {
                    polypeptide += "asp-";
                }else{
                    polypeptide += "glu-";
                }
            }
            else if(aminoAcid.equals("AG"))
            {
                if(rna.charAt(z + 2) == 'U' || rna.charAt(z + 2) == 'C' )
                {
                    polypeptide += "ser-";
                }else{
                    polypeptide += "arg-";
                }
            }
            else if(aminoAcid.equals("UA"))
            {
                if(rna.charAt(z + 2) == 'U' || rna.charAt(z + 2) == 'C' )
                {
                    polypeptide += "cys-";
                }
                else if(rna.charAt(z + 3) == 'G' )
                {
                    polypeptide += "trp-";
                }else{
                    break;
                }
            }
            
            //adds 3 to z to shift the reading frome by 3
            z += 3;
        }
        
        //returns the polypeptide string without the last '-'
        polypeptide = polypeptide.substring(0, polypeptide.length()-1);
        return polypeptide;
    }
}
