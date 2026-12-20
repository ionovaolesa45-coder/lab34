public final class Pilot extends ExpeditionMember {
    private boolean ready;
    private final Weather weather;
    public Pilot(String name, Base base, Weather weather) {
        super(name, base);
        this.weather = weather;
    }
    public void prepareAircraft(Aircraft aircraft) {
        ready = aircraft.operational() && location().equals(aircraft.location());
        work(1);
        System.out.println(this + " проверил самолёт. Готовность экипажа: " + (ready ? "да" : "нет") + ".");
    }
    public void fly(Aircraft aircraft, Base destination) throws FlightNotPossibleException {
        if (!ready || !aircraft.hasOnBoard(this)) throw new FlightNotPossibleException("пилот не готов");
        aircraft.flyTo(destination, weather);
        ready = false;
    }
    @Override public void performDuty() {
        work(1);
        System.out.println(this + " проверяет полётную карту.");
    }
}
