import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;


public class Main {

    public static void main(String[] args) {
        if(args.length < 1) {
            System.out.println("Wrong usage. Give file as argument.");
            System.exit(1);
        }

        try {
            Reader fileReader = new FileReader(args[0]);
            Network network = new Network(fileReader);
            fileReader.close();
        }
        catch (IOException e){
            System.out.println("File not found.");
        }
    }
}
