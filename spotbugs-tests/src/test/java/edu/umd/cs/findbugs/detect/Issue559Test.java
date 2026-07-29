package edu.umd.cs.findbugs.detect;

import org.junit.jupiter.api.Test;

import edu.umd.cs.findbugs.AbstractIntegrationTest;

class Issue559Test extends AbstractIntegrationTest {

    @Test
    void reportsIncrementingBoxedIntegers() {
        performAnalysis("ghIssues/Issue559.class");

        assertBugTypeCount("BX_UNBOXING_IMMEDIATELY_REBOXED", 3);
        assertBugInMethod("BX_UNBOXING_IMMEDIATELY_REBOXED", "Issue559", "postIncrement");
        assertBugInMethod("BX_UNBOXING_IMMEDIATELY_REBOXED", "Issue559", "preIncrement");
        assertBugInMethod("BX_UNBOXING_IMMEDIATELY_REBOXED", "Issue559", "incrementLocal");
        assertNoBugInMethod("BX_UNBOXING_IMMEDIATELY_REBOXED", "Issue559", "addWithoutReboxing");
    }
}
