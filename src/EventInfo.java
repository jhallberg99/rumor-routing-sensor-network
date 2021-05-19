public class EventInfo {
    private int eventID;
    private int timeStep;
    private Position position;
    private int distance;
    private SensorNode direction;

    public EventInfo(int eventID, int timeStep, Position position, int distance, SensorNode direction){
        this.eventID = eventID;
        this.timeStep = timeStep;
        this.position = position;
        this.distance = distance;
        this.direction = direction;
    }

    public int getEventID(){
        return eventID;
    }

    public int getTimeStep(){
        return timeStep;
    }

    public Position getPosition(){
        return position;
    }

    public int getDistance(){
        return distance;
    }

    public SensorNode getDirection(){
        return direction;
    }
}
