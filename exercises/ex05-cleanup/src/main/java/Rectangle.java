/**
 * Exercise — Cleaning up code.
 * The task is to clean up this file such that it passes CheckStyle
 * Relevant reading: Code Style and Documentation
 */

public class Rectangle {
  private double width;
  private double height;

  /**
   * Constructs a Rectangle with a given width and height.
   *
   * @param w the width of this rectangle
   * @param h the height of this rectangle
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Gets the area of the rectangle.
   *
   * @return the area of this rectangle
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle by a given factor.
   *
   * @param factor the value to scale the rectangle by
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Determines whether this Rectangle is larger than another Rectangle in area.
   *
   * @param other another Rectangle object
   * @return whether the first Rectangle is larger in area than the second
   */
  public boolean isLargerThan(Rectangle other) {
    return (area() > other.area());
  }
}
