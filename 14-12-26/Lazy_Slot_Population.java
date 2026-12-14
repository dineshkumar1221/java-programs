import java.util.Arrays;
public static void initWorkerIds(String[] workerIds, String prefix) {
 if (workerIds == null) {
 throw new IllegalArgumentException("workerIds must not be null");
 }
 if (prefix == null) {
 throw new IllegalArgumentException("prefix must not be null");
 }
 if (workerIds.length >= 10_000) {
 Arrays.parallelSetAll(workerIds,
 i -> String.format("%s-%03d", prefix, i));
 } else {
 Arrays.setAll(workerIds,
 i -> String.format("%s-%03d", prefix, i));
 }
}