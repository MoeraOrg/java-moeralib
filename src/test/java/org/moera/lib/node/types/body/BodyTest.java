package org.moera.lib.node.types.body;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class BodyTest {

    @Test
    void preservesSignedBytesAndOrdersPropertiesWhenReencoding() {
        String received = """
                { "text": "old", "subject": "title", "linkPreviews": [{"url":"https://example.org","title":"link"}] }
                """;
        var body = new Body(received);
        assertEquals(received, body.getEncoded());

        body.setText("new");
        assertEquals("""
                {"linkPreviews":[{"title":"link","url":"https://example.org"}],"subject":"title","text":"new"}\
                """, body.getEncoded());
    }

    @Test
    void rejectsTrailingJsonInEncodedBody() {
        assertThrows(BodyMappingException.class, () -> new Body("{} {}"));
    }

}
