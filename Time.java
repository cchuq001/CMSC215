public class Time implements Comparable<Time> {
    private final int hour;
    private final int minute;
    private final String period;

    public Time(int hour, int minute, String period) throws InvalidTime {
        validate(hour, minute, period);
        this.hour = hour;
        this.minute = minute;
        this.period = period.toUpperCase();
    }

    public Time(String input) throws InvalidTime {
        input = input.trim();
        String[] parts = input.split(":");
        if (parts.length != 2) {
            throw new InvalidTime("Enter time as HH:MM AM/PM");
        }
        int h = Integer.parseInt(parts[0].trim());
        String[] minAndPeriod = parts[1].trim().split(" ");
        if (minAndPeriod.length != 2) {
            throw new InvalidTime("Enter time as HH:MM AM/PM");
        }
        int m = Integer.parseInt(minAndPeriod[0].trim());
        String p = minAndPeriod[1].trim();
        validate(h, m, p);
        this.hour = h;
        this.minute = m;
        this.period = p.toUpperCase();
    }

    private void validate(int h, int m, String p) throws InvalidTime {
        if (h < 1 || h > 12) throw new InvalidTime("Hour must be 1-12");
        if (m < 0 || m > 59) throw new InvalidTime("Minute must be 0-59");
        if (!p.equalsIgnoreCase("AM") && !p.equalsIgnoreCase("PM")) {
            throw new InvalidTime("Specify AM or PM");
        }
    }

    @Override
    public int compareTo(Time other) {
        int this24 = to24();
        int other24 = other.to24();
        if (this24 != other24) return this24 - other24;
        return this.minute - other.minute;
    }

    private int to24() {
        int h = hour;
        if (period.equals("AM") && hour == 12) h = 0;
        if (period.equals("PM") && hour != 12) h = hour + 12;
        return h;
    }

    @Override
    public String toString() {
        return String.format("%d:%02d %s", hour, minute, period);
    }
}