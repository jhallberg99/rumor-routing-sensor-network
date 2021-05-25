import java.io.BufferedReader;
import java.io.IOException;
import java.util.*;
import java.lang.Math;


public class Network {

    ArrayList<ArrayList<SensorNode>> networkData = new ArrayList<>();
    private int eventCounter = 0;
    private int timeStep = 0;

    public Network(java.io.Reader fileReader) throws IOException {
        BufferedReader reader;

        reader = new BufferedReader(fileReader);
        String line = reader.readLine();
        // Get the network dimension
        int size = (int)Math.sqrt(Integer.parseInt(line));
        ArrayList<Position> requestPositions = assignRequestPositions(size);

        // Read node coordinates from file to the networkData ArrayList
        for (int i = 0; i < size; i++) {
            networkData.add(new ArrayList<>());
            for(int j = 0; j < size; j++) {
                // read next line
                line = reader.readLine();

                Position position = getPosition(line);

                boolean isRequestNode = false;
                if(requestPositions.contains(position)) {
                    isRequestNode = true;
                }
                SensorNode sensorNode = new SensorNode(position, isRequestNode, this);
                networkData.get(i).add(sensorNode);
            }
            //System.out.println();
        }

        // Loop trough all sensor nodes and get their neighbours
        for(int row = 0; row < networkData.size(); row++) {
            for(int col = 0; col < networkData.get(row).size(); col++) {
                // Get neighbours for a specific node
                networkData.get(row).get(col).addNeighbours(getNeighbours(row, col));
            }
        }

        reader.close();
    }

    public void step() {
        for (int i = 0; i < networkData.size(); i++) {
            for (int j = 0; j < networkData.get(i).size(); j++) {


                if(detectEvent()) {
                    eventCounter++;
                    networkData.get(i).get(j).addEvent(eventCounter);
                }
                networkData.get(i).get(j).update();
            }
        }
        timeStep++;
    }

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
     * assignRequestPositions generates 4 random positions
     * @param size
     * @return list of positions
     */
    private ArrayList<Position> assignRequestPositions(int size) {
        ArrayList<Position> requestPositions = new ArrayList<>();
        Random rand = new Random();
        while(requestPositions.size() <= 4) {
            int randomX = (rand.nextInt(size)*10);
            int randomY = (rand.nextInt(size)*10);
            Position position = new Position(randomX, randomY);
            if(!requestPositions.contains(position)) {
                requestPositions.add(position);
            }
        }
        return requestPositions;
    }


    private Position getPosition(String line) {
        String[] arrOfStr = line.split(",", 2);

        int x = Integer.parseInt(arrOfStr[0]);
        int y = Integer.parseInt(arrOfStr[1]);

        return new Position(x, y);
    }

    public int getEventID() {
        if(eventCounter == 0) {
            return 0;
        }
        else {
            Random rand = new Random();
            return (rand.nextInt(eventCounter));
        }
    }


    private ArrayList<SensorNode> getNeighbours(int row, int col) {
        ArrayList<SensorNode> neighbours = new ArrayList<>();

        for(int currentRow = row - 1; currentRow <= row + 1; currentRow++) {
            for(int currentCol = col - 1; currentCol <= col + 1; currentCol++) {
                if(currentRow != row || currentCol != col) {
                    try {
                        neighbours.add(networkData.get(currentRow).get(currentCol));
                    }
                    catch(IndexOutOfBoundsException e) {
                        continue;
                    }
                }
            }
        }
        return neighbours;
    }
    public int getTimeStep() {
        return timeStep;
    }
}
