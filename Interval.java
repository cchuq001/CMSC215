public class Interval<T extends Comparable<T>> {
    private final T start;
    private final T end;

    public Interval(T start, T end) {
        this.start = start;
        this.end = end;
    }

    public boolean within(T value) {
        return start.compareTo(value) <= 0 && end.compareTo(value) >= 0;
    }

    public boolean subinterval(Interval<T> other) {
        return this.start.compareTo(other.start) >= 0 && this.end.compareTo(other.end) <= 0;
    }

    public boolean overlaps(Interval<T> other) {
        return this.end.compareTo(other.start) >= 0 && this.start.compareTo(other.end) <= 0;
    }

    @Override
    public String toString() {
        return "(" + start + " - " + end + ")";
    }
}