/*
 * Contributions to SpotBugs
 * Copyright (C) 2026, James Nguyen
 *
 * This library is free software; you can redistribute it and/or
 * modify it under the terms of the GNU Lesser General Public
 * License as published by the Free Software Foundation; either
 * version 2.1 of the License, or (at your option) any later version.
 *
 * This library is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the GNU
 * Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public
 * License along with this library; if not, write to the Free Software
 * Foundation, Inc., 59 Temple Place, Suite 330, Boston, MA  02111-1307  USA
 */
package edu.umd.cs.findbugs.filter;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.Test;

import edu.umd.cs.findbugs.BugInstance;

class FilterTest {

    @Test
    void rejectsPackageRegexWithoutMarker() {
        assertThrows(FilterException.class, () -> parse("<Package name='some.package.*'/>"));
    }

    @Test
    void acceptsLiteralPackage() throws IOException {
        Filter filter = parse("<Package name='some.package'/>");

        assertTrue(filter.match(bugInClass("some.package.Example")));
        assertFalse(filter.match(bugInClass("some.package.sub.Example")));
    }

    @Test
    void acceptsMarkedPackageRegex() throws IOException {
        Filter filter = parse("<Package name='~some\\.package(\\..*)?'/>");

        assertTrue(filter.match(bugInClass("some.package.Example")));
        assertTrue(filter.match(bugInClass("some.package.sub.Example")));
    }

    private static Filter parse(String matcherXml) throws IOException {
        String filterXml = "<FindBugsFilter>" + matcherXml + "</FindBugsFilter>";
        return new Filter(new ByteArrayInputStream(filterXml.getBytes(StandardCharsets.UTF_8)));
    }

    private static BugInstance bugInClass(String className) {
        BugInstance bug = new BugInstance("NP_NULL_ON_SOME_PATH", 0);
        bug.addClass(className);
        return bug;
    }
}
