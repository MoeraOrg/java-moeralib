package org.moera.lib.naming;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Collections;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.moera.lib.jsonrpc.JsonRpcResultResponse;

class MoeraNamingTest {

    @Test
    void acceptsAdditionalFieldsInNamingResults() {
        var naming = new MoeraNaming(request -> new JsonRpcResultResponse(request.getId(), Map.of(
                "name", "alice", "generation", 1, "nodeUri", "https://alice.example", "extraField", true
        )));

        assertEquals("https://alice.example", naming.getCurrent("alice", 1).getNodeUri());
    }

    @Test
    void rejectsExplicitNullGenerationInNamingResults() {
        var naming = new MoeraNaming(request -> new JsonRpcResultResponse(
                request.getId(), Collections.singletonMap("generation", null)
        ));

        assertThrows(IllegalArgumentException.class, () -> naming.getCurrent("alice", 1));
    }

}
