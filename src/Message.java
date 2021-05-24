import java.util.Stack;

public class Message {
    protected int lifetime;
    protected Stack<SensorNode> visitedNodes = new Stack<>();

    public Message(int lifetime, SensorNode node){
        this.lifetime = lifetime;
        visitedNodes.push(node);
    }

    public Stack<SensorNode> getVisitedNodes() {
        return visitedNodes;
    }

    public int getLifetime() {
        return lifetime;
    }

    public void decrementLifetime() {
        lifetime--;
    }
}
