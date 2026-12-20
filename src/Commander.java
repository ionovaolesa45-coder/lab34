public final class Commander extends ExpeditionMember {
    private int anxiety;
    private boolean rescueOrdered;
    private final Radio radio;
    public Commander(String name, Base base, Radio radio) {
        super(name, base);
        this.radio = radio;
    }
    public void assessSituation() {
        anxiety++;
        System.out.println(this + ": Лейк молчит. Тревога возросла до " + anxiety + ".");
    }
    public void organizeRescue() {
        if (anxiety > 0) {
            rescueOrdered = true;
            System.out.println(this + " собирает поисковую группу.");
        }
    }
    public boolean rescueOrdered() { return rescueOrdered; }
    public void call(Radio station, double distance, String message) {
        if (radio.tuneTo(station, distance)) radio.transmit(message);
    }
    @Override public void performDuty() {
        work(1);
        System.out.println(this + " распределяет обязанности.");
    }
}
