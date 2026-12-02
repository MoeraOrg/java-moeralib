package org.moera.lib.jsonrpc;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Duration;
import java.time.Instant;
import java.util.Date;
import java.util.Map;
import java.util.Optional;

import com.fasterxml.jackson.core.type.TypeReference;
import org.junit.jupiter.api.Test;

class JsonRpcClientTest {

    @Test
    void preservesTextDatesAndOptionalValuesOnTheWire() {
        var client = new JsonRpcClient(request -> {
            var params = request.getParams();
            assertTrue(params.get(0).isTextual());
            assertEquals(Instant.EPOCH, Instant.parse(params.get(0).textValue()));
            assertEquals("1970-01-01T00:00:00Z", params.get(1).textValue());
            assertEquals("PT1S", params.get(2).textValue());
            assertEquals("present", params.get(3).textValue());
            assertTrue(params.get(4).isNull());
            return new JsonRpcResultResponse(request.getId(), params.get(1));
        });

        var result = client.fetch(new TypeReference<Optional<Instant>>() {}, "echo",
                new Date(0), Instant.EPOCH, Duration.ofSeconds(1), Optional.of("present"), Optional.empty());
        assertEquals(Optional.of(Instant.EPOCH), result);
    }

    @Test
    void usesEnumWireNamesForMapKeysAndValues() {
        var client = new JsonRpcClient(request -> {
            var params = request.getParams().get("entries");
            assertEquals("custom-name", params.path("custom-name").textValue());
            return new JsonRpcResultResponse(request.getId(), params);
        });

        var entries = Map.of(WireName.CUSTOM, WireName.CUSTOM);
        assertEquals(entries, client.fetch(new TypeReference<Map<WireName, WireName>>() {}, "echo",
                Map.of("entries", entries)));
    }

    private enum WireName {
        CUSTOM;

        @Override
        public String toString() {
            return "custom-name";
        }
    }

}
