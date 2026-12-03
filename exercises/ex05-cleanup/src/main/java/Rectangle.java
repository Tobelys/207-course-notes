/**
 * A rectangle with a width and height.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Creates a rectangle.
   *
   * @param width the width
   * @param height the height
   */
  public Rectangle(double width, double height) {
    this.width = width;
    this.height = height;
  }

  /**
   * Returns the area.
   *
   * @return the area
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle.
   *
   * @param factor the scale factor
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Checks if this rectangle is larger than another.
   *
   * @param other the other rectangle
   * @return true if this area is greater than other's area
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}