
import java.util.Arrays;

class Array8 {

    public static Event[] growQueue(Event[] current, int newCapacity) {

        if (newCapacity < current.length) {
            throw new IllegalArgumentException("New capacity is too small");
        }

        return Arrays.copyOf(current, newCapacity);
    }

    static class Event {
        String name;

        Event(String name) {
            this.name = name;
        }

        public String toString() {
            return name;
        }
    }

    public static void main(String[] args) {

        Event[] current = {
            new Event("Event1"),
            new Event("Event2")
        };

        Event[] result = growQueue(current, 4);

        System.out.println(Arrays.toString(result));
    }
}
