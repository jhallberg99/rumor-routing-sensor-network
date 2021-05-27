import java.util.ArrayList;

/**
 * Agent class extends Message. Moves around through different nodes
 * spreading information of events.
 * @author Jacob Hållberg (ens19jbg), Filip Naudot (ens19fpt), Mattias Hallberg (c19mhg)
 */
public class Agent extends Message {
    private ArrayList<EventInfo> routingTable = new ArrayList<>();

    /**
     * Constructor for Agent.
     *
     * @param lifetime int: lifetime of the agent
     * @param node SensorNode: node at which the agent was created
     * @param eventInfo EventInfo: the first event info to be added
     *                  to the agent routing table
     */
    public Agent(int lifetime, SensorNode node, EventInfo eventInfo) {
        super(lifetime, node);
        routingTable.add(eventInfo);
    }

    /**
     * Synchronizes the routing tables of the agent and the current sensor node
     * to contain all the current updated event information.
     *
     * @param routingTable ArrayList: list of EventInfo to be synchronized
     */
    public void synchronizeEventInfo(ArrayList<EventInfo> routingTable) {
        boolean duplicateFound;
        // For each event in the sensor node routing table, look for duplicates
        // in the agent routing table.
        for(int i = 0; i < routingTable.size(); i++){
            duplicateFound = false;
            EventInfo nodeEventInfo = routingTable.get(i);
            for(int j = 0; j < this.routingTable.size(); j++){
                EventInfo agentEventInfo = this.routingTable.get(j);
                if(nodeEventInfo.getEventID() == agentEventInfo.getEventID()){
                    if(nodeEventInfo.getDistance() < agentEventInfo.getDistance()){
                        this.routingTable.set(j, cloneEventInfo(nodeEventInfo));
                    }
                    else if(nodeEventInfo.getDistance() > agentEventInfo.getDistance()){
                        routingTable.set(i, cloneEventInfo(agentEventInfo));
                    }
                    duplicateFound = true;
                }
            }
            //Add the event if the agent routing table does not contain the it.
            if(!duplicateFound){
                this.routingTable.add(cloneEventInfo(nodeEventInfo));
            }
        }

        // For each event in the agent routing table, look for duplicates
        // in the sensor node routing table.
        for(int i = 0; i < this.routingTable.size(); i++){
            duplicateFound = false;
            EventInfo agentEventInfo = this.routingTable.get(i);
            for(int j = 0; j < routingTable.size() && !duplicateFound; j++){
                EventInfo nodeEventInfo = routingTable.get(j);
                if(nodeEventInfo.getEventID() == agentEventInfo.getEventID()){
                    duplicateFound = true;
                }
            }
            //Add the event if the sensor node routing table does not contain the it.
            if(!duplicateFound){
                routingTable.add(cloneEventInfo(agentEventInfo));
            }
        }
        updateRoutingTable();
    }

    /**
     * Adds one step to the distance and changes the direction to the current sensor node
     * in each event info of the agent routing table.
     */
    private void updateRoutingTable() {
        for(int i = 0; i < routingTable.size(); i++){
            routingTable.get(i).setDistance(routingTable.get(i).getDistance() + 1);
            routingTable.get(i).setDirection(this.visitedNodes.peek());
        }
    }

    /**
     * Creates and returns a clone of an event info.
     *
     * @param originalEventInfo the event info to be cloned
     * @return EventInfo: the clone of the event info
     */
    private EventInfo cloneEventInfo(EventInfo originalEventInfo) {
        EventInfo newEventInfo = new EventInfo(
                originalEventInfo.getEventID(),
                originalEventInfo.getCreationTimeStep(),
                originalEventInfo.getPosition(),
                originalEventInfo.getDistance(),
                originalEventInfo.getDirection());
        return newEventInfo;
    }
}
