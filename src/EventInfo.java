/**
 * EventInfo class stores the necessary information regarding the event.
 * @author Jacob Hållberg (ens19jbg), Filip Naudot (ens19fpt), Mattias Hallberg (c19mhg)
 */
public class EventInfo {
    private int eventID;
    private int creationTimeStep;
    private Position position;
    private int distance;
    private SensorNode direction;

    /**
     * Constructor for EventInfo.
     *
     * @param eventID int: EventID number
     * @param creationTimeStep int: time stepped for sensor node to reach event
     * @param position Position: position of Event
     * @param distance int: distance from Event
     * @param direction SensorNode: path to Event
     */
    public EventInfo(int eventID, int creationTimeStep, Position position, int distance, SensorNode direction){
        this.eventID = eventID;
        this.creationTimeStep = creationTimeStep;
        this.position = position;
        this.distance = distance;
        this.direction = direction;
    }

    /**
     * Gets the event ID of the current event.
     *
     * @return int: event ID
     */
    public int getEventID(){
        return eventID;
    }

    /**
     * Gets the time step at which the event was created.
     *
     * @return int: time step of the creation of the event
     */
    public int getCreationTimeStep(){
        return creationTimeStep;
    }

    /**
     * Gets the position for the Event.
     *
     * @return Position: position of event
     */
    public Position getPosition(){
        return position;
    }

    /**
     * Gets the distance from the event.
     *
     * @return int: distance from event
     */
    public int getDistance(){
        return distance;
    }

    /**
     * Gets the direction to the event.
     *
     * @return SensorNode: returns the sensor node in the correct direction
     */
    public SensorNode getDirection(){
        return direction;
    }

    /**
     * Set the distance.
     *
     * @param distance int: the distance to insert
     */
    public void setDistance(int distance) {
        this.distance = distance;
    }

    /**
     * Set direction as the sensor node in that direction.
     *
     * @param direction SensorNode: the sensor node
     */
    public void setDirection(SensorNode direction) {
        this.direction = direction;
    }
}
