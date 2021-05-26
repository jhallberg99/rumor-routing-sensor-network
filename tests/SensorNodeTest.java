import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;

import static org.junit.jupiter.api.Assertions.*;

class SensorNodeTest {

    private Network network;
    private String string =
            "9\n"+
                    "0,0\n"+
                    "10,0\n"+
                    "20,0\n"+
                    "0,10\n"+
                    "10,10\n"+
                    "20,10\n"+
                    "0,20\n"+
                    "10,20\n"+
                    "20,20\n";

    @BeforeEach
    void createNetwork() {

        Reader reader = new StringReader(string);
        try {
            network = new Network(reader, 5);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Test
    void updateTest() {
    }

    @Test
    void addMessageToQueueTest() {
    }
}