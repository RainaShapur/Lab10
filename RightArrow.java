/**
 * An arrow that points right.
 * 
 * @author Raina Shapur
 * @version v1.0
 * @since 2026-12-06
 */

public class RightArrow extends BasicShape {
    private int tail;
    private int width;

    /** Creates a default arrow (xAdj 0, yAdj 0, tail 5, width 5). */
    public RightArrow() {
        this(0, 0, 5, 5);
    }

    /**
     * Creates a right arrow.
     * @param xAdj spaces from the left edge
     * @param yAdj blank lines from the top
     * @param tail length of the tail
     * @param width height of the arrow head
     */
    public RightArrow(int xAdj, int yAdj, int tail, int width) {
        super(xAdj, yAdj);
        setArrowDim(tail, width);
    }

    /**
     * Sets the tail and width. An even width is made odd.
     * @param tail length of the tail
     * @param width height of the arrow head
     */
    public void setArrowDim(int tail, int width) {
        this.tail = tail;
        if (width % 2 == 0) {
            width++;
        }
        this.width = width;
    }

    /** Draws the arrow. */
    public void drawShape() {
        int middle = width / 2;
        for (int row = 0; row < width; row++) {
            // d = how far this row is from the top or bottom
            int d = row;
            if (row > middle) {
                d = width - 1 - row;
            }
            drawSpaces(getXAdj());
            if (row == middle) {
                drawTail();
            } else {
                drawSpaces(tail);
            }
            System.out.print("*");
            if (d > 0) {
                drawSpaces(d - 1);
                System.out.print("*");
            }
            System.out.println();
        }
    }

    /**
     * Prints a number of spaces.
     * @param count how many spaces to print
     */
    private void drawSpaces(int count) {
        for (int i = 0; i < count; i++) {
            System.out.print(" ");
        }
    }

    /** Prints the tail of the arrow. */
    private void drawTail() {
        for (int i = 0; i < tail; i++) {
            System.out.print("*");
        }
    }
}
