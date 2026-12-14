import java.util.Arrays;
public static int findOrInsertionSlot(
 long[] timestamps,
 int fromIndex,
 int toIndex,
 long targetKey) {
 int result = Arrays.binarySearch(
 timestamps, fromIndex, toIndex, targetKey);
 if (result >= 0) {
 return result; // Matching element found
 }
 return -result - 1; // Insertion point
}
