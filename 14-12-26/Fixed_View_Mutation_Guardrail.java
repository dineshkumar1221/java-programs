import java.util.Arrays;
import java.util.List;
public static void resetShiftRoster(String[] roster, String defaultRole) {
 if (roster == null) {
 throw new IllegalArgumentException("roster must not be null");
 }
 Arrays.fill(roster, defaultRole);
}
public static List<String> fixedRosterView(String[] roster) {
 return Arrays.asList(roster);
}
// Assertions:
String[] roster = {"CASHIER", "SUPERVISOR", "CASHIER"};     
resetShiftRoster(roster, "OPEN");
List<String> view = fixedRosterView(roster);
view.set(1, "MANAGER");
assert roster[1].equals("MANAGER"); // Backed by the same array
boolean addRejected = false;
try {
 view.add("CLEANER");
} catch (UnsupportedOperationException expected) {
 addRejected = true;
}
assert addRejected;
