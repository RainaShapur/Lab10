/**
 * A basic shape that can be moved right (xAdj) and down (yAdj).
 * 
 * @author Raina Shapur
 * @version v1.0
 * @since 2026-12-06
 */
public class BasicShape {
    private int xAdj;
    private int yAdj;

    /** Creates a shape with xAdj and yAdj set to 0. */
    public BasicShape() {
        xAdj = 0;
        yAdj = 0;
    }

    /**
     * Creates a shape with the given adjustments.
     * @param xAdj spaces from the left edge
     * @param yAdj blank lines from the top
     */
    public BasicShape(int xAdj, int yAdj) {
        this.xAdj = xAdj;
        this.yAdj = yAdj;
    }

    /**
     * Sets the left adjustment.
     * @param newXAdj spaces from the left edge
     */
    public void setXAdj(int newXAdj) {
        xAdj = newXAdj;
    }

    /**
     * Gets the left adjustment.
     * @return spaces from the left edge
     */
    public int getXAdj() {
        return xAdj;
    }

    /**
     * Sets the top adjustment.
     * @param newYAdj blank lines from the top
     */
    public void setYAdj(int newYAdj) {
        yAdj = newYAdj;
    }

    /**
     * Gets the top adjustment.
     * @return blank lines from the top
     */
    public int getYAdj() {
        return yAdj;
    }

    /** Prints yAdj blank lines before the shape is drawn. */
    public void drawShapeOn() {
        for (int i = 0; i < yAdj; i++) {
            System.out.println();
        }
    }
}
