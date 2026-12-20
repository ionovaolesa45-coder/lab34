import java.util.Objects;

public abstract class ExpeditionMember {
    private final String name;
    private int fatigue;
    private Base location;
    protected ExpeditionMember(String name, Base location) {
        this.name = Objects.requireNonNull(name);
        this.location = Objects.requireNonNull(location);
    }
    public Base location() { return location; }
    protected void work(int effort) { fatigue += effort; }
    public void rest(int hours) {
        if (hours < 0) throw new IllegalArgumentException("Отрицательное время отдыха");
        int before = fatigue;
        fatigue = Math.max(0, fatigue - hours);
        System.out.printf("%s отдыхает %d ч. Усталость: %d → %d.%n", name, hours, before, fatigue);
    }
    public void travelTo(Base destination) {
        location = Objects.requireNonNull(destination);
        work(2);
    }
    public abstract void performDuty();
    @Override public final boolean equals(Object obj) {
        return obj != null && obj.getClass() == getClass() && name.equals(((ExpeditionMember) obj).name);
    }
    @Override public final int hashCode() { return Objects.hash(getClass(), name); }
    @Override public String toString() { return name; }
}
