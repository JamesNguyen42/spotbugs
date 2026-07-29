package edu.umd.cs.findbugs.detect;

import edu.umd.cs.findbugs.AbstractIntegrationTest;
import org.junit.jupiter.api.Test;

class Issue4148Test extends AbstractIntegrationTest {

    private static final String BUG = "OBL_UNSATISFIED_OBLIGATION";
    private static final String CLASS = "ghIssues.Issue4148";

    @Test
    void detectsUnclosedCallableStatements() {
        performAnalysis("ghIssues/Issue4148.class");

        assertBugTypeCount(BUG, 3);
        assertBugInMethod(BUG, CLASS, "leakPreparedCall");
        assertBugInMethod(BUG, CLASS, "leakPreparedCallWithResultSetType");
        assertBugInMethod(BUG, CLASS, "leakPreparedCallWithHoldability");
        assertNoBugInMethod(BUG, CLASS, "closePreparedCall");
    }
}
