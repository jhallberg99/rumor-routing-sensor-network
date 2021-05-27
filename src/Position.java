import java.util.Objects;

/**
 * Position class containing an x and y coordinate.
 * @author Jacob Hållberg (ens19jbg), Filip Naudot (ens19fpt), Mattias Hallberg (c19mhg)
 */

public class Position {
    int x;
    int y;

    /**
     * Constructor for position.
     *
     * @param x int: sets given x
     * @param y int: sets given y
     */
    public Position(int x, int y)  {

        this.x = x;
        this.y = y;
    }

    /**
     * Gets the x-coordinate.
     *
     * @return int: x-coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the y-coordinate.
     *
     * @return int: y-coordinate
     */
    public int getY() {
        return y;
    }

    /**
     * Checks if one position is equal to another position.
     *
     * @param o Object: position to be checked
     * @return boolean: true if they are equal otherwise false
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Position position = (Position) o;
        return x == position.x &&
                y == position.y;
    }

    /**
     * Returns an integer which is always the same for equivalent Positions.
     * @return int: hash-value of the Position
     */
    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }
}
