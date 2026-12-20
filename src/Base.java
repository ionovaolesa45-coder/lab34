import java.util.Objects;

public record Base(String name, Coordinates coordinates) {
    public Base {
        Objects.requireNonNull(name);
        Objects.requireNonNull(coordinates);
    }
    @Override public String toString() { return name; }
}
