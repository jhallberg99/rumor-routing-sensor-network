import java.util.ArrayList;

public class Agent extends Message {
    private ArrayList<EventInfo> routingTable = new ArrayList<>();

    public Agent(int lifetime, SensorNode node, EventInfo eventInfo) {
        super(lifetime, node);
        routingTable.add(eventInfo);
    }

    public void synchronizeEventInfo(ArrayList<EventInfo> routingTable) {
        boolean duplicateFound;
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
            if(!duplicateFound){
                this.routingTable.add(cloneEventInfo(nodeEventInfo));
            }
        }

        for(int i = 0; i < this.routingTable.size(); i++){
            duplicateFound = false;
            EventInfo agentEventInfo = this.routingTable.get(i);
            for(int j = 0; j < routingTable.size() && !duplicateFound; j++){
                EventInfo nodeEventInfo = routingTable.get(j);
                if(nodeEventInfo.getEventID() == agentEventInfo.getEventID()){
                    duplicateFound = true;
                }
            }
            if(!duplicateFound){
                routingTable.add(cloneEventInfo(agentEventInfo));
            }
        }
        updateRoutingTable();
    }

    private void updateRoutingTable() {
        for(int i = 0; i < routingTable.size(); i++){
            routingTable.get(i).setDistance(routingTable.get(i).getDistance() + 1);
            routingTable.get(i).setDirection(this.visitedNodes.peek());
        }
    }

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
