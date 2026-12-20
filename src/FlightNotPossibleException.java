public final class FlightNotPossibleException extends Exception {
    private static final long serialVersionUID = 1L;
    public FlightNotPossibleException(String reason) { super(reason); }
    @Override public String getMessage() { return "Вылет отложен: " + super.getMessage(); }
}
