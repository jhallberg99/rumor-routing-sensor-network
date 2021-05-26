import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;

/**
 * Main class runs simulation
 */
public class Main {

    /**
     * Starts the entire program
     *
     * @param args String[]: text file to be read
     */
    public static void main(String[] args) {
        if(args.length < 1) {
            System.out.println("Wrong usage. Give file as argument.");
            System.exit(1);
        }

        try {
            Reader fileReader = new FileReader(args[0]);
            Network network = new Network(fileReader, 15);
            fileReader.close();

            for(int i = 0; i < 10000; i++) {
                network.step();
                // System.out.println(i);
            }
        }
        catch (IOException e) {
            System.out.println("File not found.");
        }
    }
}
