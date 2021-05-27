/**
 * Request class extends Message. Moves around through different nodes
 * searching for a specific event.
 * @author Jacob Hållberg (ens19jbg), Filip Naudot (ens19fpt), Mattias Hallberg (c19mhg)
 */
public class Request extends Message {
    private int eventID;
    private boolean isAnswer = false;
    private EventInfo eventInfo;

    /**
     * Constructor for Request.
     *
     * @param lifetime int: lifetime for request to be set
     * @param node SensorNode: node to send request from
     * @param eventID int: EventID to be requested
     */
    public Request(int lifetime, SensorNode node, int eventID) {
        super(lifetime, node);
        this.eventID = eventID;
    }

    /**
     * Gets the EventID to be requested.
     *
     * @return int: ID for event
     */
    public int getEventID() {
        return eventID;
    }

    /**
     * Sets isAnswer to the given parameter.
     *
     * @param answer: boolean, set the answer
     */
    public void setIsAnswer(boolean answer) {
        isAnswer = answer;
    }

    /**
     * Gets the current answer status.
     *
     * @return boolean: gets the answer status
     */
    public boolean getAnswerStatus(){
        return isAnswer;
    }

    /**
     * Sets the EventInfo.
     *
     * @param eventInfo EventInfo: event info to be set
     */
    public void setEventInfo(EventInfo eventInfo) {
        this.eventInfo = eventInfo;
    }

    /**
     * Returns the previous visited node.
     *
     * @return SensorNode: previous visited node
     */
    public SensorNode getPreviousNode() {
        return visitedNodes.pop();
    }

    /**
     * Returns the eventInfo.
     *
     * @return EventInfo: the event info saved in the request
     */
    public EventInfo getEventInfo() {
        return eventInfo;
    }
}
