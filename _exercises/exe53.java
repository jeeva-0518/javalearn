package _exercises;
import java.io.BufferedReader;
import java.io.FileReader;

public class exe53 {
    public static void main(String[] args) {
        try {
            FileReader reader = new FileReader("C:\\Users\\Admin\\javalearn\\javalearn\\_exercises\\output.txt");
            BufferedReader br=new BufferedReader(reader);
            String line=br.readLine();
            while(line!=null){
                System.out.println(line);
                line=br.readLine();
            }
            br.close();
            System.out.println("Successfully read from the file.");
            
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
    
}
