package org.moera.lib.node.types.body;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

class LinkPreviewTest {

    @Test
    void retainsPostingOwnerWhenBodyIsReencoded() throws JsonProcessingException {
        String encoded = """
                {"text":"Before","linkPreviews":[{
                    "url":"https://moera.page/@alice/~/post/post-1",
                    "description":"Heading",
                    "ownerName":"alice_0",
                    "ownerFullName":"Alice",
                    "ownerSourceUri":"https://alice.example/profile",
                    "ownerGender":"female",
                    "ownerAvatar":{"mediaId":"avatar-id","path":"avatar-hash","shape":"circle"}
                }]}
                """;
        Body body = new Body(encoded);
        body.setText("After");

        ObjectMapper mapper = new ObjectMapper();
        assertEquals(
                mapper.readTree(encoded).get("linkPreviews"),
                mapper.readTree(body.getEncoded()).get("linkPreviews")
        );
    }

}
