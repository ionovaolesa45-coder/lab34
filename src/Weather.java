import java.util.Objects;
import java.util.Random;

public final class Weather {
    private WeatherCondition condition;
    private final Random random;
    public Weather(WeatherCondition condition, Random random) {
        this.condition = Objects.requireNonNull(condition);
        this.random = Objects.requireNonNull(random);
    }
    public void changeCondition() {
        WeatherCondition[] options = WeatherCondition.values();
        condition = options[random.nextInt(options.length)];
    }
    public boolean isSafeForFlight() { return condition == WeatherCondition.CLEAR; }
    @Override public String toString() {
        return switch (condition) {
            case CLEAR -> "ясно";
            case SNOW -> "снег";
            case STORM -> "буря";
        };
    }
}
