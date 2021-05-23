public class Request extends Message{
    private int eventID;
    private boolean isAnswer = false;
    private EventInfo eventInfo;

    public Request(int lifetime, SensorNode node, int eventID) {
        super(lifetime, node);
        this.eventID = eventID;
    }

    public int getEventID() {
        return eventID;
    }

    public void setIsAnswer(boolean answer) {
        isAnswer = answer;
    }

    public void setEventInfo(EventInfo eventInfo) {
        this.eventInfo = eventInfo;
    }
}
