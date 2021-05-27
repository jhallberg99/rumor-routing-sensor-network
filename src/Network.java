import java.io.BufferedReader;
import java.io.IOException;
import java.util.*;
import java.lang.Math;

/**
 * Network class builds network of sensor nodes.
 * @author Jacob Hållberg (ens19jbg), Filip Naudot (ens19fpt), Mattias Hallberg (c19mhg)
 */
public class Network {
    ArrayList<SensorNode> networkData = new ArrayList<>();
    private int eventCounter = 0;
    private int timeStep = 0;
    private int neighbourDistance;
    private int probabilityOfAgent = 50;

    /**
     * Network constructor creates nodes and assigns them neighbours.
     *
     * @param fileReader java.io.Reader: reads the node coordinates
     * @param neighbourDistance int: distance between neighbours
     * @throws IOException if input file is incorrect
     */
    public Network(java.io.Reader fileReader, int neighbourDistance) throws IOException {

        this.neighbourDistance = neighbourDistance;

        BufferedReader reader = new BufferedReader(fileReader);
        String line = reader.readLine();
        int numberOfNodes = Integer.parseInt(line);

        // Read node coordinates from the file to the networkData ArrayList
        for (int i = 0; i < numberOfNodes; i++) {

            line = reader.readLine();
            Position position = getPosition(line);
            SensorNode sensorNode = new SensorNode(position, this);
            networkData.add(sensorNode);
        }
        reader.close();

        // Loop trough all sensor nodes and get their neighbours
        for (int i = 0; i < networkData.size(); i++) {

            networkData.get(i).addNeighbours(getNeighbours(networkData.get(i)));
        }

        setRequestNodes();
    }

    /**
     * Simulates a time step for all nodes in the network.
     *
     * @param totalTimeSteps int: total time steps to simulate
     */
    public void simulate(int totalTimeSteps) {
        for(int i = 0; i < totalTimeSteps; i++) {
            for (int j = 0; j < networkData.size(); j++) {
                if (detectEvent()) {
                    eventCounter++;
                    networkData.get(j).addEvent(eventCounter, probabilityOfAgent);
                }
                networkData.get(j).update();
            }
            timeStep++;
        }
    }

    /**
     * Determines if an even should be detected with a probability of 0.01%.
     *
     * @return boolean: true if the randomized number between 0 and 99 999 is equal to
     * a pre-selected number, false otherwise
     */
    private boolean detectEvent() {
        boolean event = false;
        Random rand = new Random();
        int number = (rand.nextInt(10000));

        if(number == 420) {
            event = true;
        }
        return event;
    }

    /**
     * Generates 4 random positions within the network.
     */
    private void setRequestNodes() {

        Collections.shuffle(networkData);

        for (int i = 0; i < 4; i++) {

            networkData.get(i).setIsRequestNode();
        }
    }

    /**
     * Parse a string and retrieve x and y coordinates.
     *
     * @param line String: string to inspect
     * @return Position: parsed position from text file
     */
    private Position getPosition(String line) {
        String[] arrOfStr = line.split(",", 2);

        int x = Integer.parseInt(arrOfStr[0]);
        int y = Integer.parseInt(arrOfStr[1]);

        return new Position(x, y);
    }

    /**
     * Picks a random ID from existing event IDs.
     *
     * @return int: A random event ID
     */
    public int getEventID() {
        if(eventCounter == 0) {
            return 0;
        }
        else {
            Random rand = new Random();
            return (rand.nextInt(eventCounter));
        }
    }

    /**
     * Gets the surrounding neighbours in a radius within the neighbourDistance.
     *
     * @param sensorNode SensorNode: the sensorNode to inspect
     * @return ArrayList: list of neighbor sensorNodes to the given node
     */
    public ArrayList<SensorNode> getNeighbours(SensorNode sensorNode) {

        ArrayList<SensorNode> neighbours = new ArrayList<>();

        for (int i = 0; i < networkData.size(); i++) {

            double distance = getDistance(networkData.get(i).getPosition(), sensorNode.getPosition());

            if (distance <= neighbourDistance && networkData.get(i) != sensorNode) {

                neighbours.add(networkData.get(i));
            }
        }

        return neighbours;
    }

    /**
     * Calculates the distance between 2 positions using pythagoras theorem.
     *
     * @param positionPoint Position: one of the positions to check
     * @param positionNode Position: the other position to check
     * @return double: the distance between the positions.
     */
    public double getDistance(Position positionPoint, Position positionNode) {

        return Math.sqrt(Math.pow(positionPoint.getX() - positionNode.getX(), 2)
               + Math.pow(positionPoint.getY() - positionNode.getY(), 2));
    }

    /**
     * Returns the current time step.
     *
     * @return int: the time step
     */
    public int getTimeStep() {
        return timeStep;
    }
}
