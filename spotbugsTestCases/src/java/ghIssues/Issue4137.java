package ghIssues;

public class Issue4137 extends Thread {
    private int value;
    private int innerOnlyValue;

    public int getValue() {
        return value;
    }

    public class UnsafeIncrement {
        public void increment() {
            value = value + 2;
        }

        public void incrementInnerOnlyValue() {
            innerOnlyValue = innerOnlyValue + 2;
        }
    }

    public class SynchronizedIncrement {
        public void increment() {
            synchronized (Issue4137.this) {
                value = value + 2;
            }
        }
    }
}

class Issue4137NonThreadedHost {
    private int value;

    public int getValue() {
        return value;
    }

    public class Increment {
        public void increment() {
            value = value + 2;
        }
    }
}
