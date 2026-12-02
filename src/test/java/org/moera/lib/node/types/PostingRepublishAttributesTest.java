package org.moera.lib.node.types;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.moera.lib.node.types.principal.Principal;

class PostingRepublishAttributesTest {

    @Test
    void serializesPostingViewOverride() throws JsonProcessingException {
        PostingRepublishAttributes attributes = new PostingRepublishAttributes();
        attributes.setPostingView(Principal.PRIVATE);

        assertEquals("{\"postingView\":\"private\"}", new ObjectMapper().writeValueAsString(attributes));
    }

}
