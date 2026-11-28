package org.moera.lib.node.types.body;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import tools.jackson.databind.ObjectMapper;

class LinkPreviewTest {

    @Test
    void retainsPostingOwnerWhenBodyIsReencoded() {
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
