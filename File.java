import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
public class File {
    public static void main(String[] args) {
        
        try{
            FileWriter writer=new FileWriter("Student.txt");
            writer.write("preetishkumar\n");
            writer.write("welcome to learn java\n");
            writer.close();
            FileReader reader=new FileReader("Student.txt");
            int ch;
            while((ch=reader.read())!=-1)
            {
                 System.out.print((char)ch);
                }
                reader.close();
        }
        catch(IOException e)
        {
            System.out.println("File error");
        }
        finally
        {
            System.out.println("program executed");
        }
    }
    
}
