public class Time {
    private int hour;
    private int minute;
    private int second;

    public Time(int hour, int minute, int second) {
        if (hour >= 0 && hour < 24 && minute >= 0 && minute < 60 && second >= 0 && second < 60) {
            this.hour = hour;
            this.minute = minute;
            this.second = second;
        } else {
            this.hour = 0;
            this.minute = 0;
            this.second = 0;
        }
    }

    public String toUniversal() {
        return String.format("%02d:%02d:%02d", hour, minute, second);
    }

    public String toStandard() {
        int standardHour = ((hour == 0 || hour == 12) ? 12 : hour % 12);
        String suffix = (hour < 12) ? "AM" : "PM";
        return String.format("%02d:%02d:%02d %s", standardHour, minute, second, suffix);
    }

    public void add(Time t) {
        this.second += t.second;
        this.minute += t.minute;
        this.hour += t.hour;

        if (this.second >= 60) {
            this.second -= 60;
            this.minute++;
        }
        if (this.minute >= 60) {
            this.minute -= 60;
            this.hour++;
        }
        if (this.hour >= 24) {
            this.hour %= 24;
        }
    }

    public static void main(String[] args) {
        Time t = new Time(23, 5, 6);
        System.out.println(t.toUniversal());
        System.out.println(t.toStandard());
        Time t2 = new Time(4, 24, 33);
        t.add(t2);
        System.out.println(t.toUniversal());
    }
}
