import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.Files;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
       String fileName = "meuarquivo.txt";
       String content = "Emanuele Coêlho";

       writeToFile(fileName, content);

       String conteudoLido = readFromFile(fileName);
       System.out.println("Content read from the file: " + conteudoLido);
        
    }
    public static void writeToFile(String fileName, String content){
            try {
                Path path = Paths.get(fileName);
                Files.write(path, content.getBytes());
                System.out.println("File created and text written successfully!");
                
            } catch (IOException e) {
                System.out.println("Error writing to file " + e.getMessage());
            }
    }
    public static String readFromFile(String fileName){
        try {
            Path path = Paths.get(fileName);
            byte[] bytes = Files.readAllBytes(path);
            return new String(bytes);

        } catch (IOException e) {
            System.out.println("Error reading file " + e.getMessage());
            return "";
        }
    }
}
