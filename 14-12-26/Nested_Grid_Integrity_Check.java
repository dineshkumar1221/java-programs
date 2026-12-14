import java.util.Arrays;
public static boolean areSheetsEqual(Object[][] a, Object[][] b) {
 return Arrays.deepEquals(a, b);
}
public static int sheetDigest(Object[][] grid) {
 return Arrays.deepHashCode(grid);
}
// Assertions:
Object[][] first = {
 {"Revenue", 120, 45.5},
 {"Status", new Object[]{"OPEN", 7}}
};
Object[][] second = {
 {"Revenue", 120, 45.5},
 {"Status", new Object[]{"OPEN", 7}}
};
