public final class Researcher extends ExpeditionMember {
    private final boolean available;
    private final Radio radio;
    public Researcher(String name, Base base, boolean available) {
        super(name, base);
        this.available = available;
        radio = new Radio(name, available, 1200);
    }
    public Radio radio() { return radio; }
    @Override public void performDuty() {
        if (available) {
            work(1);
            System.out.println(this + " сверяет маршрут по карте.");
        }
    }
}
