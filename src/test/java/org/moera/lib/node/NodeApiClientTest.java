package org.moera.lib.node;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.core.JsonProcessingException;
import org.junit.jupiter.api.Test;
import org.moera.lib.http.Header;
import org.moera.lib.http.Response;
import org.moera.lib.node.exception.MoeraNodeCallException;
import org.moera.lib.node.exception.MoeraNodeException;
import org.moera.lib.node.types.CommentSourceText;
import org.moera.lib.node.types.CommentText;
import org.moera.lib.node.types.PostingSourceText;
import org.moera.lib.node.types.PostingText;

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

    @Test
    void createMethodsSendOnlyTheSuppliedIdempotencyKey() throws MoeraNodeException {
        var requests = new ArrayList<List<String>>();
        var node = new MoeraNode((url, method, headers, body, file, type) -> {
            assertFalse(url.contains("?"));
            assertFalse(body.contains("idempotencyKey"));
            assertEquals(1, headers.stream().filter(Header.of("Authorization", "Bearer token:token")::equals).count());
            requests.add(headers.stream()
                    .filter(h -> h.name().equals("Idempotency-Key"))
                    .map(Header::value)
                    .toList());
            return new TextResponse("{}");
        }, "example.org");
        node.token("token");
        node.authAdmin();

        node.createPosting(new PostingText(), "Post-1");
        node.createComment("post", new CommentText(), "Reply-1");
        node.createRemotePosting("peer_0", new PostingSourceText(), "Post-2");
        node.createRemoteComment("peer_0", "post", new CommentSourceText(), "Reply-2");
        node.createPosting(new PostingText(), null);
        node.createComment("post", new CommentText(), null);
        node.createRemotePosting("peer_0", new PostingSourceText(), null);
        node.createRemoteComment("peer_0", "post", new CommentSourceText(), null);
        node.updatePosting("post", new PostingText());

        assertEquals(List.of(
                List.of("Post-1"), List.of("Reply-1"), List.of("Post-2"), List.of("Reply-2"),
                List.of(), List.of(), List.of(), List.of(), List.of()
        ), requests);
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
