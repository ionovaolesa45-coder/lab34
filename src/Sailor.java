public final class Sailor extends ExpeditionMember {
    public Sailor(String name, Base base) { super(name, base); }
    public void loadCargo(Aircraft aircraft, Cargo cargo) {
        if (!location().equals(aircraft.location())) throw new IllegalStateException("Матрос на другой базе");
        aircraft.load(cargo);
        work(2);
        System.out.println(this + " принимает на борт груз: " + cargo + ". На борту груза: " + aircraft.loadWeight() + " кг.");
    }
    @Override public void performDuty() {
        work(1);
        System.out.println(this + " готовит крепления для груза.");
    }
}
