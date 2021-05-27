import java.util.Stack;

/**
 * Message class stores lifetime and visited nodes.
 * @author Jacob Hållberg (ens19jbg), Filip Naudot (ens19fpt), Mattias Hallberg (c19mhg)
 */
public class Message {
    protected int lifetime;
    protected Stack<SensorNode> visitedNodes = new Stack<>();

    /**
     * Constructor for message.
     *
     * @param lifetime int: sets how long the message should live
     * @param node SensorNode: sensor node which the message starts in
     */
    public Message(int lifetime, SensorNode node){
        this.lifetime = lifetime;
        visitedNodes.push(node);
    }

    /**
     * Returns a stack of all the nodes that has been visited by the message.
     *
     * @return Stack: stack of visited nodes
     */
    public Stack<SensorNode> getVisitedNodes() {
        return visitedNodes;
    }

    /**
     * Gets the current lifetime of the message.
     *
     * @return int: current lifetime
     */
    public int getLifetime() {
        return lifetime;
    }

    /**
     * Decrements the lifetime of the message.
     */
    public void decrementLifetime() {
        lifetime--;
    }

    /**
     * Adds visited nodes to stack.
     *
     * @param sensorNode SensorNode: the sensor node to add
     */
    public void addVisitedNode(SensorNode sensorNode) {
        visitedNodes.push(sensorNode);
    }
}
