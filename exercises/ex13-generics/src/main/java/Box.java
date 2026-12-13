/**
 * Exercise (Chapter 6: Generics) — a custom generic class and a bounded method.
 *
 * {@code Box<T>} is a generic class: {@code T} is a type parameter that is
 * filled in when you create a box, e.g. {@code new Box<String>()}. Complete the
 * instance methods so a box can store and return a value of its type, and
 * complete the bounded generic method {@link #max}. Edit only this file.
 *
 * Relevant reading: 6.1 Custom Generic Classes, 6.2 bounded type parameters.
 */
public class Box<T> {

  private T item;

  /**
   * Stores {@code item} in this box.
   *
   * @param item the value to store
   */
  public void set(T item) {
    this.item = item;
  }

  public T get() {
    return item;
  }

  public boolean isEmpty() {
    return item == null;
  }

  public static <T extends Comparable<T>> T max(T a, T b) {
    if (a.compareTo(b) >= 0) {
      return a;
    }
    return b;
  }
}
