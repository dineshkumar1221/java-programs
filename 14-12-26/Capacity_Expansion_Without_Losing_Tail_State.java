public static Event[] growQueue(Event[] current, int newCapacity) {
 if (current == null) {
 throw new IllegalArgumentException("current must not be null");
 if (newCapacity < current.length) {
 throw new IllegalArgumentException(
 "newCapacity must be at least current.length");
 }
 return Arrays.copyOf(current, newCapacity);
}