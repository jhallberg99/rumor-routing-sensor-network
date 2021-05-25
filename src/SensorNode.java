import java.util.*;

public class SensorNode {
    private Network network;
    private Position position;
    private ArrayList<SensorNode> neighbours= new ArrayList<>();
    private ArrayList<Message> queue = new ArrayList<>();
    private ArrayList<Message> tempQueue = new ArrayList<>();
    private ArrayList<EventInfo> routingTable = new ArrayList<>();
    private boolean isRequestNode;
    private int requestAnswerWaitingTime = -1;
    private int prevRequestedID;
    private boolean secondRequestSent = false;

    public SensorNode(Position position, boolean isRequestNode, Network network) {
        this.position = position;
        this.isRequestNode = isRequestNode;
        this.network = network;
    }

    public void addNeighbours(ArrayList<SensorNode> neighbours){
        this.neighbours = neighbours;
    }

    public void addEvent(int eventID){
        int distance = 0;
        EventInfo eventInfo = new EventInfo(eventID, network.getTimeStep(), position, distance, this);
        routingTable.add(eventInfo);

        Random rand = new Random();
        int number = (rand.nextInt(2));
        if(number == 0){
            tempQueue.add(new Agent(50, this, eventInfo));
        }
    }

    public void update() {
        try {
            boolean moved = false;
            Message message = null;
            try{
                message = queue.remove(0);
            }
            catch (IndexOutOfBoundsException ignored) {
                ; // Pass if queue is empty
            }

            if (message instanceof Agent) {
                synchronizeRoutingTables(message);
            }
            else if (message instanceof Request) {
                if (((Request) message).getAnswerStatus()) {
                    if(((Request) message).visitedNodes.isEmpty()) {
                        printAnswer(((Request) message).getEventInfo());
                        message = null;
                    }
                    else {
                        ((Request) message).getPreviousNode().addMessageToQueue(message);
                        moved = true;
                    }
                } else {
                    moved = sendRequestTowardsEvent(message);
                }
            }
            if (!moved) {
                move(message);
            }
        } catch(NullPointerException ignored) {
            ; // If queue is empty, pass
        }

        fillQueue();

        // Send out a random request every 400th time step
        if(network.getTimeStep() != 0 && network.getTimeStep()%400 == 0 && isRequestNode) {
            sendRequest();
            requestAnswerWaitingTime = 8*45;
            secondRequestSent = false;
        }
        requestAnswerWaitingTime--;
        // Send out second request
        if(requestAnswerWaitingTime == 0 && !secondRequestSent) {
            sendRequest();
            secondRequestSent = true;
        }
    }

    public void addMessageToQueue(Message message){
        tempQueue.add(message);
    }

    private void sendRequest() {
        move(new Request(45, this, network.getEventID()));
    }

    /**
     *
     * @param message the message to move
     */
    private void move(Message message) {
        boolean moved = false;
        Collections.shuffle(neighbours);
        int i = 0;
        while (i < neighbours.size() && !moved) {

            if (!Objects.requireNonNull(message).getVisitedNodes().contains(neighbours.get(i))) {
                message.addVisitedNode(this);
                neighbours.get(i).addMessageToQueue(message);
                moved = true;
            }
            i++;
        }
        if (!moved) {
            message.addVisitedNode(this);
            neighbours.get(0).addMessageToQueue(message);
        }
    }

    /**
     * fillQueue fills the working queue with the temp queue.
     */
    private void fillQueue() {
        while(!tempQueue.isEmpty()) {
            queue.add(tempQueue.remove(0));
        }
    }

    private void synchronizeRoutingTables(Message message) {
        if (message.getLifetime() != 0) {
            message.decrementLifetime();
            ((Agent) message).synchronizeEventInfo(routingTable);
        }
        else {
            message = null;
        }
    }

    private boolean sendRequestTowardsEvent(Message message) {
        for (int i = 0; i < routingTable.size(); i++) {
            if (routingTable.get(i).getEventID() == ((Request) Objects.requireNonNull(message)).getEventID()) {
                if (routingTable.get(i).getDistance() == 0) {
                    ((Request) message).setIsAnswer(true);
                    ((Request) message).setEventInfo(routingTable.get(i));
                    ((Request) message).getPreviousNode().addMessageToQueue(message);
                } else {
                    if (message.getLifetime() != 0) {
                        message.decrementLifetime();
                        routingTable.get(i).getDirection().addMessageToQueue(message);
                    } else {
                        message = null;
                    }
                }
                return true;
            }
        }
        return false;
    }

    private void printAnswer(EventInfo eventInfo) {
        System.out.print("Event info - Position: ("+eventInfo.getPosition().getX()+", "+
                eventInfo.getPosition().getY()+") ");
        System.out.print("Time step: "+eventInfo.getCreationTimeStep());
        System.out.println(" ID: "+eventInfo.getEventID());
    }
}
