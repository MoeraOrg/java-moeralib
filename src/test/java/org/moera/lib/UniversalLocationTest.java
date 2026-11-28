package org.moera.lib;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class UniversalLocationTest {

    @Test
    void redirectsWithoutChangingEncodedQueryValues() {
        String query = "text=C%2B%2B%20https%3A%2F%2Fexample.org%2F%3Fx%3D1%26y%3D2&type=text";
        assertEquals(
            "https://moera.page/@/node.example/compose?" + query + "#part%2Fone",
            UniversalLocation.redirectTo(null, "https://node.example/moera/compose?" + query + "#part%2Fone")
        );
    }

}
