package org.moera.lib.node.types;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.cfg.ConstructorDetector;
import tools.jackson.databind.json.JsonMapper;

class PostingJsonCompatibilityTest {

    @Test
    void roundTripsBodyAndPrincipalBetweenJackson2AndJackson3() throws JsonProcessingException {
        var client = new ObjectMapper();
        var server = JsonMapper.builder()
                .constructorDetector(ConstructorDetector.DEFAULT.withRequireAnnotation(true))
                .build();
        String json = """
                {"body":"{ \\"text\\": \\"hello\\" }","operations":{"view":"private"}}
                """;
        var expected = client.readTree(json);

        var fromClient = client.readValue(json, PostingText.class);
        assertEquals(expected, client.readTree(server.writeValueAsString(fromClient)));

        var fromServer = server.readValue(json, PostingText.class);
        assertEquals(expected, client.readTree(client.writeValueAsString(fromServer)));
    }

}
