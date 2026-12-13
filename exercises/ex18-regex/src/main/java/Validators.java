/**
 * Exercise (Chapter 14: Regular Expressions) — writing patterns and matching.
 *
 * Complete each method so it returns true exactly when the input matches the
 * described pattern. Use String's {@code matches(regex)} method, which returns
 * true iff the <em>whole</em> string matches the regular expression. Edit only
 * this file.
 *
 * Relevant reading: 14.6. Regex in Java (and 14.4 for identifier patterns).
 */
public class Validators {

  /**
   * Returns whether {@code input} looks like an email address: one or more
   * "local" characters (letters, digits, or any of {@code . _ % + -}), then an
   * {@code @}, then a domain of letters/digits/{@code . -}, then a {@code .} and
   * a top-level domain of at least two letters.
   *
   * @param input the string to test
   * @return true iff input is a valid email address
   */
  public static boolean isEmail(String input) {
    return input.matches("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}");
  }

  public static boolean isPhoneNumber(String input) {
    return input.matches("\\d{3}-\\d{3}-\\d{4}");
  }

  public static boolean isJavaVariableName(String input) {
    return input.matches("[A-Za-z_$][A-Za-z0-9_$]*");
  }
}
