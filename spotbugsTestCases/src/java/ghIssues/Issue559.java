package ghIssues;

public class Issue559 {
    private Integer count = 0;

    public void postIncrement() {
        count++;
    }

    public void preIncrement() {
        ++count;
    }

    public Integer incrementLocal(Integer value) {
        value++;
        return value;
    }

    public int addWithoutReboxing(Integer value) {
        return value + 1;
    }
}
