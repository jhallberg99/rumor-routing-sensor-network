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

    public SensorNode(Position position, boolean isRequestNode) {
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

        Random rand = new Random();
        int number = (rand.nextInt(2));
        if(number == 0){
            tempQueue.add(new Agent(50, this, eventInfo));
        }
    }

    public void update() {
        while(!tempQueue.isEmpty()) {
            queue.add(tempQueue.poll());
        }

        boolean moved = false;
        Message message = queue.poll();
        if(message instanceof Agent) {
            ((Agent) message).synchronizeEventInfo(routingTable);
        }
        else {
            if(((Request) message).getAnswerStatus()){
                ((Request) message).getPreviousNode().addMessageToQueue(message);
                moved = true;
            }
            else {
                for (int i = 0; i < routingTable.size(); i++) {
                    if (routingTable.get(i).getEventID() == ((Request) message).getEventID()) {
                        if (routingTable.get(i).getDistance() == 0) {
                            ((Request) message).setIsAnswer(true);
                            ((Request) message).getPreviousNode().addMessageToQueue(message);
                            moved = true;
                        }
                        else {
                            routingTable.get(i).getDirection().addMessageToQueue(message);
                            moved = true;
                        }
                    }
                }
            }
        }

        if(!moved) {
            Collections.shuffle(neighbours);
            int i = 0;
            while (i < neighbours.size() && !moved) {
                if (!message.getVisitedNodes().contains(neighbours.get(i))) {
                    neighbours.get(i).addMessageToQueue(message);
                    moved = true;
                }
                i++;
            }
            if (!moved) {
                neighbours.get(0).addMessageToQueue(message);
            }
        }
    }

    public void addMessageToQueue(Message message){
        tempQueue.add(message);
    }

    //TODO: Reduce message lifetime.
    //TODO: Send new request after 8 lifetimes.
    //TODO: Create requests each 400th step.
    //TODO: Tests.
}
