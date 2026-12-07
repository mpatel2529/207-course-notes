public class Rectangle {
    /**
     * The width value
     */
    private double width;
    /**
     * The height value
     */
    private double height;

    /**
     * The constructor of the class
     * @param w the width
     * @param h the height
     */
    public Rectangle(final double w, final double h) {
        this.width = w;
        this.height = h;
    }

    /**
     * Calculates the area
     * @return the double value
     */
    public double area() {
        return this.width * this.height;
    }

    /**
     * scales the rectangle
     * @param factor the value to scale by
     */
    public void scale(final double factor) {
      this.width = width * factor;
      this.height = height * factor;
    }

    /**
     * Returns whether larger than the other
     * @param other Rectangle to compare with
     * @return boolean value
     */
    public boolean isLargerThan(final Rectangle other) {
        return area() > other.area();
    }
}
