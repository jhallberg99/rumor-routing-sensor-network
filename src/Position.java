import java.util.Objects;

/**
 * Class for position
 */

public class Position {

    int x;
    int y;

    /**
     * Constructor for position.
     *
     * @param x int, sets given x
     * @param y int, sets given y
     */
    public Position(int x, int y)  {

        this.x = x;
        this.y = y;
    }

    /**
     * Gets the x-coordinate
     *
     * @return int, current x
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the y-coordinate
     *
     * @return int, current y
     */
    public int getY() {
        return y;
    }

    /**
     * Returns the Position to north
     *
     * @return Position, Pos to north
     */
    public Position getPosToNorth() {

        return new Position(x, y - 10);
    }

    /**
     * Returns the Position to south
     *
     * @return Position, Pos to south
     */
    public Position getPosToSouth() {

        return new Position(x, y + 10);
    }

    /**
     * Returns the Position to east
     *
     * @return Position, Pos to east
     */
    public Position getPosToEast() {

        return new Position(x + 10, y);
    }

    /**
     * Returns the Position to west
     *
     * @return Position, Pos to west
     */
    public Position getPosToWest() {

        return new Position(x - 10, y);
    }

    /**
     * Returns the Position to north-east
     *
     * @return Position, Pos to north-east
     */
    public Position getPosToNorthEast() {

        return new Position(x + 10, y - 10);
    }

    /**
     * Returns the Position to north-west
     *
     * @return Position, Pos to north-west
     */
    public Position getPosToNorthWest() {

        return new Position(x - 10, y - 10);
    }

    /**
     * Returns the Position to south-east
     *
     * @return Position, Pos to south-east
     */
    public Position getPosToSouthEast() {

        return new Position(x + 10, y + 10);
    }

    /**
     * Returns the Position to south-west
     *
     * @return Position, Pos to south-west
     */
    public Position getPosToSouthWest() {

        return new Position(x + 10, y - 10);
    }

    /**
     * Checks if one position is equal to another position
     *
     * @param o Object, position to be checked
     * @return boolean, true if they are equal otherwise false
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Position position = (Position) o;
        return x == position.x &&
                y == position.y;
    }
    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }
}
