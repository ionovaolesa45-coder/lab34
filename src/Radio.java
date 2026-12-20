import java.util.Objects;

public final class Radio implements Communicable {
    private final String callSign;
    private final boolean operational;
    private final double range;
    private Radio peer;
    private String lastMessage;
    public Radio(String callSign, boolean operational, double range) {
        this.callSign = Objects.requireNonNull(callSign);
        this.operational = operational;
        this.range = range;
    }
    public boolean tuneTo(Radio other, double distance) {
        peer = null;
        if (!operational || !other.operational || distance > Math.min(range, other.range)) {
            System.out.println(callSign + " вызывает " + other + ". Ответа нет.");
            return false;
        }
        peer = other;
        return true;
    }
    public void transmit(String message) { sendMessage(message); }
    @Override public void sendMessage(String message) {
        if (peer == null) throw new IllegalStateException("Нет связи");
        peer.receiveMessage(callSign + ": " + message);
    }
    @Override public void receiveMessage(String message) {
        lastMessage = message;
        System.out.println(callSign + " принимает сообщение — " + lastMessage);
    }
    @Override public boolean equals(Object obj) {
        return obj instanceof Radio other && callSign.equals(other.callSign);
    }
    @Override public int hashCode() { return callSign.hashCode(); }
    @Override public String toString() { return callSign; }
}
