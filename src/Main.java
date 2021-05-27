import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;

/**
 * Main class runs simulation
 * @author Jacob Hållberg (ens19jbg), Filip Naudot (ens19fpt), Mattias Hallberg (c19mhg)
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

            network.simulate(10000);
        }
        catch (IOException e) {
            System.out.println("File not found.");
        }
    }
}
