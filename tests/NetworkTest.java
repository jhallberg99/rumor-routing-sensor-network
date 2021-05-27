import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;

public class NetworkTest {
    private Network network;

    private String squareNetwork =
            "9\n"+
            "0,0\n"+ "10,0\n"+ "20,0\n"+
            "0,10\n"+ "10,10\n"+ "20,10\n"+
            "0,20\n"+ "10,20\n"+ "20,20\n";

    private String squareNetworkWithDistance10 =
            "9\n"+
            "0,0\n"+ "10,0\n"+ "20,0\n"+
            "0,10\n"+ "10,10\n"+ "20,10\n"+
            "0,20\n"+ "10,20\n"+ "20,20\n";

    private String squareNetworkWithDistance1 =
            "9\n"+
            "0,0\n"+ "1,0\n"+ "2,0\n"+
            "0,1\n"+ "1,1\n"+ "2,1\n"+
            "0,2\n"+ "1,2\n"+ "2,2\n";

    private String nonSquareNetworkWithDistance1 =
            "9\n"+
            "0,0\n"+ "1,0\n"+ "2,0\n"+ "3,0\n"+
            "0,1\n"+ "1,1\n"+ "2,1\n"+
            "0,2\n"+ "1,2\n";

    @BeforeEach
    void createNetwork() {
        Reader reader = new StringReader(squareNetwork);
        try {
            network = new Network(reader, 15);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Test
    void stepTest() {
        network.simulate(0);
        assertEquals(network.getTimeStep(), 0);

        network.simulate(4);
        assertEquals(network.getTimeStep(), 4);

    }
    @Test
    void getDistanceTest() {
        double dist1 = network.getDistance(new Position(0,0), new Position(10,10));
        assertTrue(dist1 == 14.142135623730951);

        double dist2 = network.getDistance(new Position(0,0), new Position(1,1));
        assertTrue(dist2 == 1.4142135623730951);

        double dist3 = network.getDistance(new Position(1,1), new Position(1,1));
        assertTrue(dist3 == 0);
    }

    @Test
    void squareNetworkWithDistance10Test() {
        Reader reader = new StringReader(squareNetworkWithDistance10);
        try {
            network = new Network(reader, 15);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Test
    void squareNetworkWithDistance1Test() {
        Reader reader = new StringReader(squareNetworkWithDistance1);
        try {
            network = new Network(reader, 2);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Test
    void nonSquareNetworkWithDistance1Test() {
        Reader reader = new StringReader(nonSquareNetworkWithDistance1);
        try {
            network = new Network(reader, 2);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
