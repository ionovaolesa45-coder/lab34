import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class Aircraft {
    private final String model;
    private double fuel;
    private final double maxLoad;
    private final boolean operational;
    private Base location;
    private Base destination;
    private final List<Cargo> cargo = new ArrayList<>();
    private final List<ExpeditionMember> crew = new ArrayList<>();

    public Aircraft(String model, Base base, double maxLoad, boolean operational) {
        this.model = Objects.requireNonNull(model);
        location = Objects.requireNonNull(base);
        if (!Double.isFinite(maxLoad) || maxLoad <= 0) throw new IllegalArgumentException("Грузоподъёмность");
        this.maxLoad = maxLoad;
        this.operational = operational;
    }
    public Base location() { return location; }
    public boolean operational() { return operational; }
    public double loadWeight() {
        double total = 0;
        for (Cargo item : cargo) total += item.weight();
        return total;
    }
    public void load(Cargo item) {
        Objects.requireNonNull(item);
        if (destination != null) throw new IllegalStateException("Самолёт в воздухе");
        if (loadWeight() + item.weight() > maxLoad) throw new IllegalArgumentException("Превышен лимит груза");
        cargo.add(item);
    }
    public void refuel(double amount) {
        if (destination != null) throw new IllegalStateException("Самолёт в воздухе");
        if (!Double.isFinite(amount) || amount <= 0 || !Double.isFinite(fuel + amount)) {
            throw new IllegalArgumentException("Некорректный объём заправки");
        }
        fuel += amount;
    }
    public void board(ExpeditionMember member) {
        if (destination != null || !location.equals(member.location())) throw new IllegalStateException("Посадка невозможна");
        if (!crew.contains(member)) crew.add(member);
    }
    public boolean hasOnBoard(ExpeditionMember member) { return crew.contains(member); }
    public void flyTo(Base target, Weather weather) throws FlightNotPossibleException {
        if (destination != null || location.equals(target)) throw new FlightNotPossibleException("неверный маршрут");
        if (!operational) throw new FlightNotPossibleException("самолёт неисправен");
        if (!weather.isSafeForFlight()) throw new FlightNotPossibleException("погода — " + weather);
        double required = location.coordinates().distanceTo(target.coordinates()) * 0.8;
        if (fuel < required) throw new FlightNotPossibleException("мало топлива");
        fuel -= required;
        destination = target;
        System.out.printf("%s взлетел. Экипаж: %s. Остаток топлива: %.1f л.%n", model, crew, fuel);
    }
    public void land() {
        if (destination == null) throw new IllegalStateException("Самолёт уже на земле");
        location = destination;
        destination = null;
        for (ExpeditionMember member : crew) member.travelTo(location);
        System.out.println(model + " доставил " + crew + " на базу «" + location + "».");
        crew.clear();
    }
    @Override public boolean equals(Object obj) {
        return obj instanceof Aircraft other && model.equals(other.model);
    }
    @Override public int hashCode() { return model.hashCode(); }
    @Override public String toString() { return model; }
}
