import java.util.Objects;

public record Cargo(String name, double weight) {
    public Cargo {
        Objects.requireNonNull(name);
        if (!Double.isFinite(weight) || weight <= 0) {
            throw new IllegalArgumentException("Масса груза должна быть положительной");
        }
    }
    @Override public String toString() { return name + " (" + weight + " кг)"; }
}
