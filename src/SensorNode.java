import java.util.*;

/**
 * SensorNode class is a node represented as a position in the network that can
 * interact with the messages and the network.
 * @author Jacob Hållberg (ens19jbg), Filip Naudot (ens19fpt), Mattias Hallberg (c19mhg)
 */

public class SensorNode {
    private Network network;
    private Position position;
    private ArrayList<SensorNode> neighbours= new ArrayList<>();
    private ArrayList<Message> queue = new ArrayList<>();
    private ArrayList<Message> tempQueue = new ArrayList<>();
    private ArrayList<EventInfo> routingTable = new ArrayList<>();
    private boolean isRequestNode = false;
    private int requestAnswerWaitingTime = -1;
    private int prevRequestedID;
    private boolean secondRequestSent = false;
    private int agentLifetime = 50;
    private int requestLifetime = 45;

    /**
     * Constructor for SensorNode.
     *
     * @param position Position: position where the SensorNode is to be set
     * @param network Network: the network in which the sensorNode is located
     */
    public SensorNode(Position position, Network network) {
        this.position = position;
        this.network = network;
    }

    /**
     * Adds the a list of neighbours to the node.
     *
     * @param neighbours ArrayList: list of SensorNodes to be added
     */
    public void addNeighbours(ArrayList<SensorNode> neighbours){
        this.neighbours = neighbours;
    }

    /**
     * Adds a new Event info to the routing table and
     * creates an agent 50% of the time.
     *
     * @param eventID int: Event ID to be added
     * @param probability int: Number used as probability
     * percentage eg. 50 for 50%
     */
    public void addEvent(int eventID, int probability){
        int distance = 0;
        EventInfo eventInfo = new EventInfo(eventID, network.getTimeStep(), position, distance, this);
        routingTable.add(eventInfo);

        Random rand = new Random();
        int number = (rand.nextInt(100)) + 1;
        if(number <= probability){
            tempQueue.add(new Agent(agentLifetime, this, eventInfo));
        }
    }

    /**
     * Checks if the message in the queue is either a agent or request message.
     * If it is an agent it synchronizes the message.
     * If it is a request it checks if it has reached the event otherwise it passes it to another node.
     * In the end it creates a request every 400 step if it is considered a request node.
     */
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

            sendRequest(false);
            requestAnswerWaitingTime = 8*requestLifetime;
            secondRequestSent = false;
        }
        requestAnswerWaitingTime--;
        // Send out second request
        if(requestAnswerWaitingTime == 0 && !secondRequestSent) {
            sendRequest(true);
            secondRequestSent = true;
        }
    }

    /**
     * Adds message to the temporary queue.
     *
     * @param message Message: message to be added
     */
    public void addMessageToQueue(Message message) {
        tempQueue.add(message);
    }

    /**
     * Creates and sends a request, if it is the first version of the request it is
     * given a random event ID while the second version is given the ID of the first.
     */
    private void sendRequest(boolean isSecondRequest) {
        if (isSecondRequest) {
            move(new Request(requestLifetime, this, prevRequestedID));
        } else {
            int requestId = network.getEventID();
            move(new Request(requestLifetime, this, requestId));
            prevRequestedID = requestId;
        }
    }

    /**
     * Moves the message to a random node that the message has not yet
     * visited if possible, if not then the message is moved to a random neighbour.
     *
     * @param message Message: the message to move
     */
    private void move(Message message) {
        boolean moved = false;
        int i = 0;
        Collections.shuffle(neighbours);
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
            try {
                neighbours.get(0).addMessageToQueue(message);
            } catch (IndexOutOfBoundsException ignored) {
                ; // Pass if error caught
            }

        }
    }

    /**
     * Fills the working queue with the temp queue.
     */
    private void fillQueue() {

        while(!tempQueue.isEmpty()) {

            queue.add(tempQueue.remove(0));
        }
    }

    /**
     * Synchronizes the routing table for the agent if the life time isn't 0,
     * otherwise we set the message to null.
     *
     * @param message Message: message to synchronize
     */
    private void synchronizeRoutingTables(Message message) {
        if (message.getLifetime() != 0) {
            message.decrementLifetime();
            ((Agent) message).synchronizeEventInfo(routingTable);
        }
        else {
            message = null;
        }
    }

    /**
     * Loops through routing table and checks for the given parameter. If the distance
     * is 0 we assign it as an answer and send it back towards its visited path otherwise we decrement the lifetime and
     * add it to the queue.
     *
     * @param message Message: message to check
     * @return boolean: Returns true if the event was found, otherwise false
     */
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

    /**
     * Prints EventInfo if the answer has been found.
     *
     * @param eventInfo EventInfo: event info to be printed
     */
    private void printAnswer(EventInfo eventInfo) {

        System.out.print("Event info - Position: ("+eventInfo.getPosition().getX()+", "+
                eventInfo.getPosition().getY()+") ");
        System.out.print("Time step: "+eventInfo.getCreationTimeStep());
        System.out.println(" ID: "+eventInfo.getEventID());
    }

    /**
     * Gets the position of the current node.
     *
     * @return Position: current position
     */
    public Position getPosition() {
        return position;
    }

    /**
     * Sets the current node to be a request node.
     */
    public void setIsRequestNode() {
        isRequestNode = true;
    }
}
