import java.util.*;

public class SensorNode {
    Position position;
    ArrayList<SensorNode> neighbours= new ArrayList<>();
    PriorityQueue<Message> queue = new PriorityQueue<>();
    PriorityQueue<Message> tempQueue = new PriorityQueue<>();
    ArrayList<EventInfo> routingTable = new ArrayList<>();
    boolean isRequestNode;
    int timeStep = 0;
    int requestLifetime;

    public SensorNode(Position position, boolean isRequestNode){
        this.position = position;
        this.isRequestNode = isRequestNode;
    }

    public void addNeighbours(ArrayList<SensorNode> neighbours){
        this.neighbours = neighbours;
    }

}
