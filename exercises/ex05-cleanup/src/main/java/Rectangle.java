/**
 * Represents a geometric rectangle with a width and height.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Creates a Rectangle with the specified dimensions.
   *
   * @param w the width of the Rectangle
   * @param h the height of the Rectangle
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Calculates the area of the Rectangle.
   *
   * @return width*height of Rectangle
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle dimensions by a given factor.
   *
   * @param factor the multiplier to scale width and height by
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Checks if this rectangle has a larger area than another rectangle.
   *
   * @param other the rectangle to compare against
   * @return true if this rectangle's area is larger; false otherwise
   */
  public boolean isLargerThan(Rectangle other) {
    return (area() > other.area());
  }
}
