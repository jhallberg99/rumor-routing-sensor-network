import java.util.*;

public class SensorNode {
    private Position position;
    private ArrayList<SensorNode> neighbours= new ArrayList<>();
    private PriorityQueue<Message> queue = new PriorityQueue<>();
    private PriorityQueue<Message> tempQueue = new PriorityQueue<>();
    private ArrayList<EventInfo> routingTable = new ArrayList<>();
    private boolean isRequestNode;
    private int timeStep = 0;
    private int requestLifetime;

    public SensorNode(Position position, boolean isRequestNode){
        this.position = position;
        this.isRequestNode = isRequestNode;
    }

    public void addNeighbours(ArrayList<SensorNode> neighbours){
        this.neighbours = neighbours;
    }

    public void addEvent(int eventID){
        int distance = 0;
        EventInfo eventInfo = new EventInfo(eventID, timeStep, position, distance, this);
        routingTable.add(eventInfo);
    }

    public void update(){
    }

    public void sendRequest(int eventID){
    }

    //TODO: implement update
    //TODO: implement sendRequest
}
