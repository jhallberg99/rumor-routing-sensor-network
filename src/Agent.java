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
                        this.routingTable.set(j, nodeEventInfo);
                    }
                    else if(nodeEventInfo.getDistance() > agentEventInfo.getDistance()){
                        routingTable.set(i, agentEventInfo);
                    }
                    duplicateFound = true;
                }
            }
            if(!duplicateFound){
                this.routingTable.add(nodeEventInfo);
            }
        }

        for(int i = 0; i < this.routingTable.size(); i++){
            duplicateFound = false;
            EventInfo agentEventInfo = this.routingTable.get(i);
            for(int j = 0; j < routingTable.size(); j++){
                EventInfo nodeEventInfo = routingTable.get(j);
                if(nodeEventInfo.getEventID() == agentEventInfo.getEventID()){
                    duplicateFound = true;
                }
            }
            if(!duplicateFound){
                routingTable.add(agentEventInfo);
            }
        }
    }
}
