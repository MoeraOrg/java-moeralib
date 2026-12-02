package org.moera.lib.node;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.InputStream;

import com.fasterxml.jackson.core.JsonProcessingException;
import org.junit.jupiter.api.Test;
import org.moera.lib.http.Response;
import org.moera.lib.node.exception.MoeraNodeCallException;
import org.moera.lib.node.exception.MoeraNodeException;

class NodeApiClientTest {

    @Test
    void reportsMalformedResponseAsCallError() {
        var node = new MoeraNode((url, method, headers, body, file, type) -> new TextResponse("{"), "example.org");

        var error = assertThrows(MoeraNodeCallException.class, () -> node.getPosting("post", true));
        assertInstanceOf(JsonProcessingException.class, error.getCause());
    }

    @Test
    void preservesPathAndQueryEncoding() throws MoeraNodeException {
        var node = new MoeraNode((url, method, headers, body, file, type) -> {
            assertEquals("https://example.org/moera/api/media/private/a+b%2B/info?grant=a%20b%2B", url);
            return new TextResponse("{}");
        }, "example.org");

        node.getPrivateMediaInfo("a b+", "a b+");
    }

    private record TextResponse(String body) implements Response {

        @Override
        public int code() {
            return 200;
        }

        @Override
        public InputStream bodyStream() {
            throw new UnsupportedOperationException();
        }

        @Override
        public String contentType() {
            return "application/json";
        }

        @Override
        public long contentLength() {
            return -1;
        }

        @Override
        public void close() {
        }

    }

}
