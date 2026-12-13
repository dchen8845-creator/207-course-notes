/**
 * Exercise (Chapter 5: Java Gotchas and Subtleties) — shadowing, array copying,
 * and autoboxing.
 *
 * Each method below has a subtle bug of the kind described in this chapter. Fix
 * all three so the tests pass. Edit only this file.
 *
 * Relevant reading: 5.1 Shadowing, 5.2 Array Copy, 5.3 Autoboxing.
 */
public class Gotchas {

  private String name = "";

  /**
   * Returns this object's name.
   *
   * @return the current name
   */
  public String getName() {
    return name;
  }

  /**
   * Sets this object's name (Chapter 5.1: shadowing). The parameter {@code name}
   * shadows the field {@code name}, so writing {@code name = name} just assigns
   * the parameter to itself and leaves the field unchanged.
   *
   * @param name the new name
   */
  public void setName(String name) {
    this.name = name;
  }

  public static int[][] deepCopy(int[][] grid) {
    int[][] copy = new int[grid.length][];
    for (int i = 0; i < grid.length; i++) {
      copy[i] = grid[i].clone();
    }
    return copy;
  }

  public static boolean sameValue(Integer a, Integer b) {
    return a.equals(b);
  }
}
