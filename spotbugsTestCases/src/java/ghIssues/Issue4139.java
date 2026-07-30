package ghIssues;

public class Issue4139 {
    private static final int BIT0 = 1;

    private int compound;
    private int explicit;
    private int initialized;

    public Issue4139(boolean available) {
        compound |= available ? BIT0 : 0;
        explicit = explicit | (available ? BIT0 : 0);
        initialized = BIT0;
        initialized |= available ? BIT0 : 0;
    }
}
