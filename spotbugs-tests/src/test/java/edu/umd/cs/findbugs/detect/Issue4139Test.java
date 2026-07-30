package edu.umd.cs.findbugs.detect;

import org.junit.jupiter.api.Test;

import edu.umd.cs.findbugs.AbstractIntegrationTest;

class Issue4139Test extends AbstractIntegrationTest {

    @Test
    void reportsEquivalentUninitializedReads() {
        performAnalysis("ghIssues/Issue4139.class");

        assertBugTypeCount("UR_UNINIT_READ", 2);
        assertBugAtField("UR_UNINIT_READ", "Issue4139", "compound");
        assertBugAtField("UR_UNINIT_READ", "Issue4139", "explicit");
        assertNoBugAtField("UR_UNINIT_READ", "Issue4139", "initialized");
    }
}
