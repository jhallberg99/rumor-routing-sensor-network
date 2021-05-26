import static org.junit.jupiter.api.Assertions.*;

import org.junit.Assert;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;

public class NetworkTest {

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
            network = new Network(reader, 15);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Test
    void stepTest() {

        for (int i = 0; i < 4; i++) {
            assertEquals(network.getTimeStep(), i);
            network.simulate(1000);
        }
    }
    @Test
    void distanceTest() {

        double dist = network.getDistance(new Position(0,0), new Position(10,10));
        assertTrue(dist < 15);
    }
}
