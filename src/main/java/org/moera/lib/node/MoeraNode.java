package org.moera.lib.node;

// This file is generated

import java.nio.file.Path;
import java.util.Collections;

import com.fasterxml.jackson.core.type.TypeReference;
import org.moera.lib.http.HttpTransport;
import org.moera.lib.http.QueryParam;
import org.moera.lib.node.exception.MoeraNodeException;
import org.moera.lib.node.types.*;

/**
 * {@code MoeraNode} is a client for interfacing with Moera nodes using the Moera Node API.
 */
public class MoeraNode extends NodeApiClient {

    /**
     * Constructs a new MoeraNode object.
     *
     * @param transport HTTP transport
     */
    public MoeraNode(HttpTransport transport) {
        super(transport);
    }

    /**
     * Constructs a new MoeraNode object with the specified node URL.
     *
     * @param transport HTTP transport
     * @param nodeUrl node URL
     */
    public MoeraNode(HttpTransport transport, String nodeUrl) {
        super(transport, nodeUrl);
    }

    /**
     * Get the list of all reactions performed by the node, filtered by some criteria.
     *
     * @param filter filter
     * @return ActivityReactionInfo[]
     */
    public ActivityReactionInfo[] searchActivityReactions(ActivityReactionFilter filter) throws MoeraNodeException {
        var location = "/activity/reactions/search";
        var returnTypeRef = new TypeReference<ActivityReactionInfo[]>() {};
        return call(location, null, "POST", filter, returnTypeRef);
    }

    /**
     * Get a list of previously executed search queries, optionally filtered by the given <code>prefix</code> and
     * limited by the given <code>limit</code>. The node may decide to return fewer queries than the given
     * <code>limit</code>. The queries are always sorted by creation timestamp, descending.
     *
     * @param prefix find queries with the specified prefix (case-insensitive)
     * @param limit maximum number of queries returned
     * @return SearchHistoryInfo[]
     */
    public SearchHistoryInfo[] getSearchHistory(String prefix, Integer limit) throws MoeraNodeException {
        var location = "/activity/search";
        var params = new QueryParam[] {
            QueryParam.of("prefix", prefix),
            QueryParam.of("limit", limit)
        };
        var returnTypeRef = new TypeReference<SearchHistoryInfo[]>() {};
        return call(location, params, "GET", null, returnTypeRef);
    }

    /**
     * Save a search query in the registry.
     *
     * @param historyText historyText
     * @return SearchHistoryInfo
     */
    public SearchHistoryInfo saveToSearchHistory(SearchHistoryText historyText) throws MoeraNodeException {
        var location = "/activity/search";
        var returnTypeRef = new TypeReference<SearchHistoryInfo>() {};
        return call(location, null, "POST", historyText, returnTypeRef);
    }

    /**
     * Delete a search query from the registry.
     *
     * @param query the query to be deleted
     * @return Result
     */
    public Result deleteFromSearchHistory(String query) throws MoeraNodeException {
        var location = "/activity/search";
        var params = new QueryParam[] {
            QueryParam.of("query", query)
        };
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, params, "DELETE", null, returnTypeRef);
    }

    /**
     * Get a slice of the list of all orders sent by the sheriff, delimited by the <code>before</code> or
     * <code>after</code> moment and the given <code>limit</code>. If neither <code>before</code> nor
     * <code>after</code> are provided, the latest orders are returned. The node may decide to return fewer orders than
     * the given <code>limit</code>. The orders are always sorted by moment, descending.
     *
     * @param after filter orders posted strongly after this moment
     * @param before filter orders posted at or before this moment
     * @param limit maximum number of orders returned
     * @return SheriffOrdersSliceInfo
     */
    public SheriffOrdersSliceInfo getRemoteSheriffOrdersSlice(
        Long after, Long before, Integer limit
    ) throws MoeraNodeException {
        var location = "/activity/sheriff/orders";
        var params = new QueryParam[] {
            QueryParam.of("after", after),
            QueryParam.of("before", before),
            QueryParam.of("limit", limit)
        };
        var returnTypeRef = new TypeReference<SheriffOrdersSliceInfo>() {};
        return call(location, params, "GET", null, returnTypeRef);
    }

    /**
     * Get the status of the asynchronous operation that performs verification of a remote posting signature.
     *
     * @param id asynchronous operation ID
     * @return RemotePostingVerificationInfo
     */
    public RemotePostingVerificationInfo getRemotePostingVerificationStatus(String id) throws MoeraNodeException {
        var location = String.format("/async-operations/remote-posting-verification/%s", ue(id));
        var returnTypeRef = new TypeReference<RemotePostingVerificationInfo>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

    /**
     * Get the status of the asynchronous operation that performs verification of the signature of a reaction to a
     * remote posting.
     *
     * @param id asynchronous operation ID
     * @return RemoteReactionVerificationInfo
     */
    public RemoteReactionVerificationInfo getRemoteReactionVerificationStatus(String id) throws MoeraNodeException {
        var location = String.format("/async-operations/remote-reaction-verification/%s", ue(id));
        var returnTypeRef = new TypeReference<RemoteReactionVerificationInfo>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

    /**
     * Get the list of avatars in the ascending order of their ordinals.
     *
     * @return AvatarInfo[]
     */
    public AvatarInfo[] getAvatars() throws MoeraNodeException {
        var location = "/avatars";
        var returnTypeRef = new TypeReference<AvatarInfo[]>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

    /**
     * Create a new avatar from a public media file that exists on the node. A new public media file is created for the
     * avatar. If the avatar's ordinal is not provided in the input, the avatar is assigned an ordinal that is greater
     * than ordinals of all existing avatars.
     *
     * @param avatar avatar
     * @return AvatarInfo
     */
    public AvatarInfo createAvatar(AvatarAttributes avatar) throws MoeraNodeException {
        var location = "/avatars";
        var returnTypeRef = new TypeReference<AvatarInfo>() {};
        return call(location, null, "POST", avatar, returnTypeRef);
    }

    /**
     * Get an individual avatar.
     *
     * @param id avatar ID
     * @return AvatarInfo
     */
    public AvatarInfo getAvatar(String id) throws MoeraNodeException {
        var location = String.format("/avatars/%s", ue(id));
        var returnTypeRef = new TypeReference<AvatarInfo>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

    /**
     * Delete an avatar.
     *
     * @param id avatar ID
     * @return Result
     */
    public Result deleteAvatar(String id) throws MoeraNodeException {
        var location = String.format("/avatars/%s", ue(id));
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, null, "DELETE", null, returnTypeRef);
    }

    /**
     * Reorder avatars. Every avatar mentioned in the input is assigned an ordinal in ascending order as they appear in
     * the input. Ordinals of avatars not mentioned in the input are not touched.
     *
     * @param order order
     * @return AvatarOrdinal[]
     */
    public AvatarOrdinal[] reorderAvatars(AvatarsOrdered order) throws MoeraNodeException {
        var location = "/avatars/reorder";
        var returnTypeRef = new TypeReference<AvatarOrdinal[]>() {};
        return call(location, null, "POST", order, returnTypeRef);
    }

    /**
     * Blocks creation of instants of the given story type, related to the given entry, optionally unblocking at the
     * given time in the future.
     *
     * @param instant instant
     * @return BlockedInstantInfo
     */
    public BlockedInstantInfo blockInstant(BlockedInstantAttributes instant) throws MoeraNodeException {
        var location = "/blocked-instants";
        var returnTypeRef = new TypeReference<BlockedInstantInfo>() {};
        return call(location, null, "POST", instant, returnTypeRef);
    }

    /**
     * Get details about the given blocked instant.
     *
     * @param id ID of the blocked instant
     * @return BlockedInstantInfo
     */
    public BlockedInstantInfo getBlockedInstant(String id) throws MoeraNodeException {
        var location = String.format("/blocked-instants/%s", ue(id));
        var returnTypeRef = new TypeReference<BlockedInstantInfo>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

    /**
     * Unblock the given instant.
     *
     * @param id ID of the blocked instant
     * @return Result
     */
    public Result unblockInstant(String id) throws MoeraNodeException {
        var location = String.format("/blocked-instants/%s", ue(id));
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, null, "DELETE", null, returnTypeRef);
    }

    /**
     * Search blocked instants by the given criteria.
     *
     * @param filter filter
     * @return BlockedInstantInfo[]
     */
    public BlockedInstantInfo[] searchBlockedInstants(BlockedInstantFilter filter) throws MoeraNodeException {
        var location = "/blocked-instants/search";
        var returnTypeRef = new TypeReference<BlockedInstantInfo[]>() {};
        return call(location, null, "POST", filter, returnTypeRef);
    }

    /**
     * Blocks the given node from performing the given operations, in a particular posting or globally, optionally
     * unblocking at the given time in the future.
     *
     * @param user user
     * @return BlockedUserInfo
     */
    public BlockedUserInfo blockUser(BlockedUserAttributes user) throws MoeraNodeException {
        var location = "/people/blocked-users";
        var returnTypeRef = new TypeReference<BlockedUserInfo>() {};
        return call(location, null, "POST", user, returnTypeRef);
    }

    /**
     * Get details about the given blocked user.
     *
     * @param id ID of the blocked user
     * @return BlockedUserInfo
     */
    public BlockedUserInfo getBlockedUser(String id) throws MoeraNodeException {
        var location = String.format("/people/blocked-users/%s", ue(id));
        var returnTypeRef = new TypeReference<BlockedUserInfo>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

    /**
     * Unblock the given user.
     *
     * @param id ID of the blocked user
     * @return Result
     */
    public Result unblockUser(String id) throws MoeraNodeException {
        var location = String.format("/people/blocked-users/%s", ue(id));
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, null, "DELETE", null, returnTypeRef);
    }

    /**
     * Search blocked users by the given criteria.
     *
     * @param filter filter
     * @return BlockedUserInfo[]
     */
    public BlockedUserInfo[] searchBlockedUsers(BlockedUserFilter filter) throws MoeraNodeException {
        var location = "/people/blocked-users/search";
        var returnTypeRef = new TypeReference<BlockedUserInfo[]>() {};
        return call(location, null, "POST", filter, returnTypeRef);
    }

    /**
     * Get checksums of the information about the blocked users. This request may be used to quickly detect the changes
     * in the blocked users list to update the cache on the client side.
     *
     * @return BlockedUsersChecksums
     */
    public BlockedUsersChecksums getBlockedUsersChecksums() throws MoeraNodeException {
        var location = "/people/blocked-users/checksums";
        var returnTypeRef = new TypeReference<BlockedUsersChecksums>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

    /**
     * Get details about the given node that blocked this node.
     *
     * @param id ID of the blocked-by user
     * @return BlockedByUserInfo
     */
    public BlockedByUserInfo getBlockedByUser(String id) throws MoeraNodeException {
        var location = String.format("/people/blocked-by-users/%s", ue(id));
        var returnTypeRef = new TypeReference<BlockedByUserInfo>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

    /**
     * Search nodes that blocked this node, by the given criteria.
     *
     * @param filter filter
     * @return BlockedByUserInfo[]
     */
    public BlockedByUserInfo[] searchBlockedByUsers(BlockedByUserFilter filter) throws MoeraNodeException {
        var location = "/people/blocked-by-users/search";
        var returnTypeRef = new TypeReference<BlockedByUserInfo[]>() {};
        return call(location, null, "POST", filter, returnTypeRef);
    }

    /**
     * Create a set of cartes with the given attributes. Cartes in the sequence correspond to successive periods of
     * time.
     *
     * @param attributes attributes
     * @return CarteSet
     */
    public CarteSet createCartes(CarteAttributes attributes) throws MoeraNodeException {
        var location = "/cartes";
        var returnTypeRef = new TypeReference<CarteSet>() {};
        return call(location, null, "POST", attributes, returnTypeRef);
    }

    /**
     * Verify if the given carte may be used for authentication on this node. Additionally, if <code>clientName</code>
     * is provided, it is compared to the carte owner's name.
     *
     * @param clientCarte clientCarte
     * @return CarteVerificationInfo
     */
    public CarteVerificationInfo verifyCarte(ClientCarte clientCarte) throws MoeraNodeException {
        var location = "/cartes/verify";
        var returnTypeRef = new TypeReference<CarteVerificationInfo>() {};
        return call(location, null, "POST", clientCarte, returnTypeRef);
    }

    /**
     * Get a slice of the list of comments, delimited by <code>before</code> or <code>after</code> moments (but not
     * both) and the given <code>limit</code>. If neither <code>before</code> nor <code>after</code> are provided, the
     * latest comments are returned. The node may decide to return fewer comments than the given <code>limit</code>.
     * The stories are always sorted by moment, ascending.
     *
     * @param postingId ID of the posting
     * @param after filter comments posted strongly after this moment
     * @param before filter comments posted at or before this moment
     * @param limit maximum number of comments returned
     * @return CommentsSliceInfo
     */
    public CommentsSliceInfo getCommentsSlice(
        String postingId, Long after, Long before, Integer limit
    ) throws MoeraNodeException {
        var location = String.format("/postings/%s/comments", ue(postingId));
        var params = new QueryParam[] {
            QueryParam.of("after", after),
            QueryParam.of("before", before),
            QueryParam.of("limit", limit)
        };
        var returnTypeRef = new TypeReference<CommentsSliceInfo>() {};
        return call(location, params, "GET", null, returnTypeRef);
    }

    /**
     * Create a comment from the given text and add it to the given posting. The comment owner must authenticate in
     * some way. If the comment is not signed, it will be kept for a limited period of time and then erased. If
     * authenticated as admin, the node signs the comment. With an optional <code>Idempotency-Key</code> header, a
     * repeat by the same author in this collection returns the current resource (HTTP 200) without applying the new
     * body.
     *
     * @param postingId ID of the posting
     * @param comment comment
     * @param idempotencyKey key to reuse on retries, or {@code null} to omit the header
     * @return CommentCreated
     */
    public CommentCreated createComment(
        String postingId, CommentText comment, String idempotencyKey
    ) throws MoeraNodeException {
        var location = String.format("/postings/%s/comments", ue(postingId));
        var returnTypeRef = new TypeReference<CommentCreated>() {};
        return call(location, null, "POST", comment, returnTypeRef, idempotencyKey);
    }

    /**
     * Get an individual comment.
     *
     * @param postingId ID of the posting
     * @param commentId ID of the comment
     * @param withSource include source text of the comment
     * @return CommentInfo
     */
    public CommentInfo getComment(
        String postingId, String commentId, boolean withSource
    ) throws MoeraNodeException {
        var include = commaSeparatedFlags(QueryParam.of("source", withSource));
        var location = String.format("/postings/%s/comments/%s", ue(postingId), ue(commentId));
        var params = new QueryParam[] {
            QueryParam.of("include", include)
        };
        var returnTypeRef = new TypeReference<CommentInfo>() {};
        return call(location, params, "GET", null, returnTypeRef);
    }

    /**
     * Update operation overrides for all comments in the posting.
     *
     * @param postingId ID of the posting
     * @param attributes attributes
     * @return Result
     */
    public Result updateAllComments(String postingId, CommentMassAttributes attributes) throws MoeraNodeException {
        var location = String.format("/postings/%s/comments", ue(postingId));
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, null, "PUT", attributes, returnTypeRef);
    }

    /**
     * Update the comment, creating a new revision of it. The text is processed just like in the <code>POST</code>
     * request.
     *
     * @param postingId ID of the posting
     * @param commentId ID of the comment
     * @param comment comment
     * @return CommentInfo
     */
    public CommentInfo updateComment(
        String postingId, String commentId, CommentText comment
    ) throws MoeraNodeException {
        var location = String.format("/postings/%s/comments/%s", ue(postingId), ue(commentId));
        var returnTypeRef = new TypeReference<CommentInfo>() {};
        return call(location, null, "PUT", comment, returnTypeRef);
    }

    /**
     * Delete the comment. The comment may not be purged from the database immediately, but preserved for some period
     * of time to give a chance to restore it.
     *
     * @param postingId ID of the posting
     * @param commentId ID of the comment
     * @return CommentTotalInfo
     */
    public CommentTotalInfo deleteComment(String postingId, String commentId) throws MoeraNodeException {
        var location = String.format("/postings/%s/comments/%s", ue(postingId), ue(commentId));
        var returnTypeRef = new TypeReference<CommentTotalInfo>() {};
        return call(location, null, "DELETE", null, returnTypeRef);
    }

    /**
     * Get all postings linked to media attached to the given comment.
     *
     * @param postingId ID of the posting
     * @param commentId ID of the comment
     * @return PostingInfo[]
     */
    public PostingInfo[] getPostingsAttachedToComment(
        String postingId, String commentId
    ) throws MoeraNodeException {
        var location = String.format("/postings/%s/comments/%s/attached", ue(postingId), ue(commentId));
        var returnTypeRef = new TypeReference<PostingInfo[]>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

    /**
     * Get all revisions of the comment.
     *
     * @param postingId ID of the posting
     * @param commentId ID of the comment
     * @return CommentRevisionInfo[]
     */
    public CommentRevisionInfo[] getCommentRevisions(String postingId, String commentId) throws MoeraNodeException {
        var location = String.format("/postings/%s/comments/%s/revisions", ue(postingId), ue(commentId));
        var returnTypeRef = new TypeReference<CommentRevisionInfo[]>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

    /**
     * Get an individual revision of the comment.
     *
     * @param postingId ID of the posting
     * @param commentId ID of the comment
     * @param id ID of the revision
     * @return CommentRevisionInfo
     */
    public CommentRevisionInfo getCommentRevision(
        String postingId, String commentId, String id
    ) throws MoeraNodeException {
        var location = String.format("/postings/%s/comments/%s/revisions/%s", ue(postingId), ue(commentId), ue(id));
        var returnTypeRef = new TypeReference<CommentRevisionInfo>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

    /**
     * Add a reaction to the given comment. The reaction owner must authenticate in some way. Only one reaction is
     * allowed from each owner to a particular comment. If a reaction from the same owner to this comment already
     * exists, it is overwritten. If the reaction is not signed, the reaction will be kept for a limited period of time
     * and then erased (the previous reaction of the same owner will be restored, if any).
     *
     * @param postingId ID of the posting
     * @param commentId ID of the comment
     * @param reaction reaction
     * @return ReactionCreated
     */
    public ReactionCreated createCommentReaction(
        String postingId, String commentId, ReactionDescription reaction
    ) throws MoeraNodeException {
        var location = String.format("/postings/%s/comments/%s/reactions", ue(postingId), ue(commentId));
        var returnTypeRef = new TypeReference<ReactionCreated>() {};
        return call(location, null, "POST", reaction, returnTypeRef);
    }

    /**
     * Update the reaction's operations or set operations' overrides.
     *
     * @param postingId ID of the posting
     * @param commentId ID of the comment
     * @param ownerName reaction owner node name
     * @param reaction reaction
     * @return ReactionInfo
     */
    public ReactionInfo updateCommentReaction(
        String postingId, String commentId, String ownerName, ReactionOverride reaction
    ) throws MoeraNodeException {
        var location = String.format(
            "/postings/%s/comments/%s/reactions/%s", ue(postingId), ue(commentId), ue(ownerName)
        );
        var returnTypeRef = new TypeReference<ReactionInfo>() {};
        return call(location, null, "PUT", reaction, returnTypeRef);
    }

    /**
     * Get a slice of the list of reactions to the given comment, optionally filtered by reaction type, delimited by
     * <code>before</code> moment and the given <code>limit</code>. If <code>before</code> is not provided, the latest
     * reactions are returned. The node may decide to return fewer reactions than the given <code>limit</code>. The
     * reactions are always sorted by moment, descending.
     *
     * @param postingId ID of the posting
     * @param commentId ID of the comment
     * @param negative <code>true</code>, to filter negative reactions, <code>false</code>, to filter positive ones
     * @param emoji filter by reaction code, usually interpreted by clients as emoji code point
     * @param before filter reactions created at or before this moment
     * @param limit maximum number of reactions returned
     * @return ReactionsSliceInfo
     */
    public ReactionsSliceInfo getCommentReactionsSlice(
        String postingId, String commentId, Boolean negative, Integer emoji, Long before, Integer limit
    ) throws MoeraNodeException {
        var location = String.format("/postings/%s/comments/%s/reactions", ue(postingId), ue(commentId));
        var params = new QueryParam[] {
            QueryParam.of("negative", negative),
            QueryParam.of("emoji", emoji),
            QueryParam.of("before", before),
            QueryParam.of("limit", limit)
        };
        var returnTypeRef = new TypeReference<ReactionsSliceInfo>() {};
        return call(location, params, "GET", null, returnTypeRef);
    }

    /**
     * Get the detailed information about the reaction of the given owner to the given comment. If no reaction with
     * such an owner exists, an empty structure with just <code>commentId</code> is returned.
     *
     * @param postingId ID of the posting
     * @param commentId ID of the comment
     * @param ownerName reaction owner node name
     * @return ReactionInfo
     */
    public ReactionInfo getCommentReaction(
        String postingId, String commentId, String ownerName
    ) throws MoeraNodeException {
        var location = String.format(
            "/postings/%s/comments/%s/reactions/%s", ue(postingId), ue(commentId), ue(ownerName)
        );
        var returnTypeRef = new TypeReference<ReactionInfo>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

    /**
     * Delete all reactions to the given comment.
     *
     * @param postingId ID of the posting
     * @param commentId ID of the comment
     * @return Result
     */
    public Result deleteAllCommentReactions(String postingId, String commentId) throws MoeraNodeException {
        var location = String.format("/postings/%s/comments/%s/reactions", ue(postingId), ue(commentId));
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, null, "DELETE", null, returnTypeRef);
    }

    /**
     * Delete the reaction of the given owner to the given comment.
     *
     * @param postingId ID of the posting
     * @param commentId ID of the comment
     * @param ownerName reaction owner node name
     * @return ReactionTotalsInfo
     */
    public ReactionTotalsInfo deleteCommentReaction(
        String postingId, String commentId, String ownerName
    ) throws MoeraNodeException {
        var location = String.format(
            "/postings/%s/comments/%s/reactions/%s", ue(postingId), ue(commentId), ue(ownerName)
        );
        var returnTypeRef = new TypeReference<ReactionTotalsInfo>() {};
        return call(location, null, "DELETE", null, returnTypeRef);
    }

    /**
     * Get a summary of reactions to the comment given.
     *
     * @param postingId ID of the posting
     * @param commentId ID of the comment
     * @return ReactionTotalsInfo
     */
    public ReactionTotalsInfo getCommentReactionTotals(
        String postingId, String commentId
    ) throws MoeraNodeException {
        var location = String.format("/postings/%s/comments/%s/reaction-totals", ue(postingId), ue(commentId));
        var returnTypeRef = new TypeReference<ReactionTotalsInfo>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

    /**
     * Search for contacts matching the search <code>query</code>. Every space-delimited word in the query must match
     * case-insensitively a beginning of the contact's node name or a beginning of any space-delimited word in the
     * contact's full name. The order of words is not significant. <br><br> The node may decide to return fewer
     * contacts than the given <code>limit</code>. <br><br> The contacts are sorted by <i>social distance</i> from the
     * node, which depends on their subscription and friendship status and the number of recent reactions and comments.
     *
     * @param query the search query
     * @param limit maximum number of contacts returned
     * @return ContactInfo[]
     */
    public ContactInfo[] getContacts(String query, Integer limit) throws MoeraNodeException {
        var location = "/people/contacts";
        var params = new QueryParam[] {
            QueryParam.of("query", query),
            QueryParam.of("limit", limit)
        };
        var returnTypeRef = new TypeReference<ContactInfo[]>() {};
        return call(location, params, "GET", null, returnTypeRef);
    }

    /**
     * Fetch the detailed information, including relationships, about the contacts matching the filter.
     *
     * @param filter filter
     * @return ContactWithRelationships[]
     */
    public ContactWithRelationships[] fetchContacts(ContactFilter filter) throws MoeraNodeException {
        var location = "/people/contacts/fetch";
        var returnTypeRef = new TypeReference<ContactWithRelationships[]>() {};
        return call(location, null, "POST", filter, returnTypeRef);
    }

    /**
     * Check whether the credentials are initialized already.
     *
     * @return CredentialsCreated
     */
    public CredentialsCreated checkCredentials() throws MoeraNodeException {
        var location = "/credentials";
        var returnTypeRef = new TypeReference<CredentialsCreated>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

    /**
     * Initialize credentials if they are not set yet. Note that this operation can be executed without authentication,
     * so this should be done as soon as possible after the node installation. Sign in is not allowed until the
     * credentials are set.
     *
     * @param credentials credentials
     * @return Result
     */
    public Result createCredentials(Credentials credentials) throws MoeraNodeException {
        var location = "/credentials";
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, null, "POST", credentials, returnTypeRef);
    }

    /**
     * Update credentials. Either old password or credentials reset token should be set in the input for the operation
     * to succeed. Credentials reset token is not related to the authentication token and usually is sent to the user
     * by E-mail.
     *
     * @param credentials credentials
     * @return Result
     */
    public Result updateCredentials(CredentialsChange credentials) throws MoeraNodeException {
        var location = "/credentials";
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, null, "PUT", credentials, returnTypeRef);
    }

    /**
     * Delete credentials.
     *
     * @return Result
     */
    public Result deleteCredentials() throws MoeraNodeException {
        var location = "/credentials";
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, null, "DELETE", null, returnTypeRef);
    }

    /**
     * The node generates credentials reset token that is sent to the node admin by E-mail or using any other way that
     * is defined for recovery of credentials. This token then may be used to change the credentials without knowing
     * the password.
     *
     * @return EmailHint
     */
    public EmailHint resetCredentials() throws MoeraNodeException {
        var location = "/credentials/reset";
        var returnTypeRef = new TypeReference<EmailHint>() {};
        return call(location, null, "POST", Collections.emptyMap(), returnTypeRef);
    }

    /**
     * Verify the credentials reset token. If the token is valid, it may be used later to change the credentials
     * without knowing the password.
     *
     * @param resetToken resetToken
     * @return VerificationInfo
     */
    public VerificationInfo verifyCredentialsResetToken(
        CredentialsResetToken resetToken
    ) throws MoeraNodeException {
        var location = "/credentials/reset/verify";
        var returnTypeRef = new TypeReference<VerificationInfo>() {};
        return call(location, null, "POST", resetToken, returnTypeRef);
    }

    /**
     * Get the list of deleted postings, page by page. The node may decide to use a smaller page size than the given
     * <code>limit</code>. The postings are always sorted by the deletion timestamp, descending.
     *
     * @param page page number, 0 by default
     * @param limit page size (maximum number of postings returned), the default is defined by the node
     * @return PostingInfo[]
     */
    public PostingInfo[] getDeletedPostings(Integer page, Integer limit) throws MoeraNodeException {
        var location = "/deleted-postings";
        var params = new QueryParam[] {
            QueryParam.of("page", page),
            QueryParam.of("limit", limit)
        };
        var returnTypeRef = new TypeReference<PostingInfo[]>() {};
        return call(location, params, "GET", null, returnTypeRef);
    }

    /**
     * Get an individual deleted posting.
     *
     * @param id ID of the posting
     * @return PostingInfo
     */
    public PostingInfo getDeletedPosting(String id) throws MoeraNodeException {
        var location = String.format("/deleted-postings/%s", ue(id));
        var returnTypeRef = new TypeReference<PostingInfo>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

    /**
     * Restore a posting. A new revision is created with the same content as in the latest revision.
     *
     * @param id ID of the posting
     * @return PostingInfo
     */
    public PostingInfo restoreDeletedPosting(String id) throws MoeraNodeException {
        var location = String.format("/deleted-postings/%s/restore", ue(id));
        var returnTypeRef = new TypeReference<PostingInfo>() {};
        return call(location, null, "POST", Collections.emptyMap(), returnTypeRef);
    }

    /**
     * Get all revisions of the deleted posting, but not more than <code>limit</code>. The node may decide to return
     * fewer revisions than the given <code>limit</code>.
     *
     * @param postingId ID of the posting
     * @param limit maximum number of revisions returned
     * @return PostingRevisionInfo[]
     */
    public PostingRevisionInfo[] getDeletePostingRevisions(
        String postingId, Integer limit
    ) throws MoeraNodeException {
        var location = String.format("/deleted-postings/%s/revisions", ue(postingId));
        var params = new QueryParam[] {
            QueryParam.of("limit", limit)
        };
        var returnTypeRef = new TypeReference<PostingRevisionInfo[]>() {};
        return call(location, params, "GET", null, returnTypeRef);
    }

    /**
     * Get an individual revision of the deleted posting.
     *
     * @param postingId ID of the posting
     * @param id ID of the revision
     * @return PostingRevisionInfo
     */
    public PostingRevisionInfo getDeletedPostingRevision(String postingId, String id) throws MoeraNodeException {
        var location = String.format("/deleted-postings/%s/revisions/%s", ue(postingId), ue(id));
        var returnTypeRef = new TypeReference<PostingRevisionInfo>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

    /**
     * Restore a posting at a particular revision. A new revision is created with the same content as in the given
     * revision.
     *
     * @param postingId ID of the posting
     * @param id ID of the revision
     * @return PostingRevisionInfo
     */
    public PostingRevisionInfo restoreDeletedPostingRevision(
        String postingId, String id
    ) throws MoeraNodeException {
        var location = String.format("/postings/%s/revisions/%s/restore", ue(postingId), ue(id));
        var returnTypeRef = new TypeReference<PostingRevisionInfo>() {};
        return call(location, null, "POST", Collections.emptyMap(), returnTypeRef);
    }

    /**
     * Get the list of registered domains.
     *
     * @return DomainInfo[]
     */
    public DomainInfo[] getDomains() throws MoeraNodeException {
        var location = "/domains";
        var returnTypeRef = new TypeReference<DomainInfo[]>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

    /**
     * Get information about the domain with the given hostname. If domain registration for this server is public, this
     * request does not require authentication.
     *
     * @param name domain name
     * @return DomainInfo
     */
    public DomainInfo getDomain(String name) throws MoeraNodeException {
        var location = String.format("/domains/%s", ue(name));
        var returnTypeRef = new TypeReference<DomainInfo>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

    /**
     * Create a new domain with the given hostname. If <code>nodeId</code> is not passed, it is generated
     * automatically. If domain registration for this server is public, this request does not require authentication.
     *
     * @param domain domain
     * @return DomainInfo
     */
    public DomainInfo createDomain(DomainAttributes domain) throws MoeraNodeException {
        var location = "/domains";
        var returnTypeRef = new TypeReference<DomainInfo>() {};
        return call(location, null, "POST", domain, returnTypeRef);
    }

    /**
     * Update the domain with the given hostname. If the new hostname is not passed, the old hostname is preserved.
     * (Note that you cannot pass a new name for the default hostname, because it cannot be renamed and
     * <code>_default_</code> is not a valid hostname. Skip this field if you want to update the default hostname.) If
     * <code>nodeId</code> is not passed, it is generated automatically.
     *
     * @param name domain's hostname
     * @param domain domain
     * @return DomainInfo
     */
    public DomainInfo updateDomain(String name, DomainAttributes domain) throws MoeraNodeException {
        var location = String.format("/domains/%s", ue(name));
        var returnTypeRef = new TypeReference<DomainInfo>() {};
        return call(location, null, "PUT", domain, returnTypeRef);
    }

    /**
     * Delete the domain with the given hostname. This operation deletes the domain record only, the user's data
     * related to the domain is preserved.
     *
     * @param name domain name
     * @return Result
     */
    public Result deleteDomain(String name) throws MoeraNodeException {
        var location = String.format("/domains/%s", ue(name));
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, null, "DELETE", null, returnTypeRef);
    }

    /**
     * Get an available domain name recommended for the given node name. The domain name is usually chosen to be close
     * to the node name in English transcription. If domain registration for this server is not public, this request is
     * not accessible.
     *
     * @param nodeName node name
     * @return DomainAvailable
     */
    public DomainAvailable isDomainAvailable(String nodeName) throws MoeraNodeException {
        var location = "/domains/available";
        var params = new QueryParam[] {
            QueryParam.of("nodeName", nodeName)
        };
        var returnTypeRef = new TypeReference<DomainAvailable>() {};
        return call(location, params, "GET", null, returnTypeRef);
    }

    /**
     * Get the list of drafts, page by page, filtered by the given criteria. The node may decide to use a smaller page
     * size than the given <code>limit</code>. The drafts are always sorted by the creation timestamp, descending.
     *
     * @param draftType type of the drafts
     * @param nodeName name of the node the drafts are related to
     * @param postingId ID of the posting, mandatory for all types, except <code>new-posting</code>
     * @param commentId ID of the comment, mandatory for <code>comment-update</code> type
     * @param page page number, 0 by default
     * @param limit page size (maximum number of postings returned), the default is defined by the node
     * @return DraftInfo[]
     */
    public DraftInfo[] getDrafts(
        DraftType draftType, String nodeName, String postingId, String commentId, Integer page, Integer limit
    ) throws MoeraNodeException {
        var location = "/drafts";
        var params = new QueryParam[] {
            QueryParam.of("draftType", draftType),
            QueryParam.of("nodeName", nodeName),
            QueryParam.of("postingId", postingId),
            QueryParam.of("commentId", commentId),
            QueryParam.of("page", page),
            QueryParam.of("limit", limit)
        };
        var returnTypeRef = new TypeReference<DraftInfo[]>() {};
        return call(location, params, "GET", null, returnTypeRef);
    }

    /**
     * Create a new draft from the text given.
     *
     * @param draft draft
     * @return DraftInfo
     */
    public DraftInfo createDraft(DraftText draft) throws MoeraNodeException {
        var location = "/drafts";
        var returnTypeRef = new TypeReference<DraftInfo>() {};
        return call(location, null, "POST", draft, returnTypeRef);
    }

    /**
     * Get an individual draft.
     *
     * @param id ID of the draft
     * @return DraftInfo
     */
    public DraftInfo getDraft(String id) throws MoeraNodeException {
        var location = String.format("/drafts/%s", ue(id));
        var returnTypeRef = new TypeReference<DraftInfo>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

    /**
     * Update the draft.
     *
     * @param id ID of the draft
     * @param draft draft
     * @return DraftInfo
     */
    public DraftInfo updateDraft(String id, DraftText draft) throws MoeraNodeException {
        var location = String.format("/drafts/%s", ue(id));
        var returnTypeRef = new TypeReference<DraftInfo>() {};
        return call(location, null, "PUT", draft, returnTypeRef);
    }

    /**
     * Delete the draft.
     *
     * @param id ID of the draft
     * @return Result
     */
    public Result deleteDraft(String id) throws MoeraNodeException {
        var location = String.format("/drafts/%s", ue(id));
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, null, "DELETE", null, returnTypeRef);
    }

    /**
     * Get information about features supported by the node.
     *
     * @return Features
     */
    public Features getFeatures() throws MoeraNodeException {
        var location = "/features";
        var returnTypeRef = new TypeReference<Features>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

    /**
     * Get general information about all feeds accessible by client.
     *
     * @return FeedInfo[]
     */
    public FeedInfo[] getFeeds() throws MoeraNodeException {
        var location = "/feeds";
        var returnTypeRef = new TypeReference<FeedInfo[]>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

    /**
     * Populate News and Explore feeds with recommendations in the given languages. Ignore unsupported languages and
     * use English by default.
     *
     * @param population population
     * @return Result
     */
    public Result populateFeeds(FeedPopulation population) throws MoeraNodeException {
        var location = "/feeds/populate";
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, null, "POST", population, returnTypeRef);
    }

    /**
     * Get general information about the feed.
     *
     * @param feedName name of the feed
     * @return FeedInfo
     */
    public FeedInfo getFeedGeneral(String feedName) throws MoeraNodeException {
        var location = String.format("/feeds/%s", ue(feedName));
        var returnTypeRef = new TypeReference<FeedInfo>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

    /**
     * Get information about the total number and number of non-read and non-viewed stories in the feed.
     *
     * @param feedName name of the feed
     * @return FeedStatus
     */
    public FeedStatus getFeedStatus(String feedName) throws MoeraNodeException {
        var location = String.format("/feeds/%s/status", ue(feedName));
        var returnTypeRef = new TypeReference<FeedStatus>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

    /**
     * Update information about non-read and non-viewed stories in the feed.
     *
     * @param feedName name of the feed
     * @param change change
     * @return FeedStatus
     */
    public FeedStatus updateFeedStatus(String feedName, FeedStatusChange change) throws MoeraNodeException {
        var location = String.format("/feeds/%s/status", ue(feedName));
        var returnTypeRef = new TypeReference<FeedStatus>() {};
        return call(location, null, "PUT", change, returnTypeRef);
    }

    /**
     * Get a slice of the feed, delimited by <code>before</code> or <code>after</code> moments (but not both) and the
     * given <code>limit</code>. If neither <code>before</code> nor <code>after</code> are provided, the latest stories
     * are returned. The node may decide to return fewer stories than the given <code>limit</code>. The stories are
     * always sorted by moment, descending.
     *
     * @param feedName name of the feed
     * @param after filter stories posted strongly after this moment
     * @param before filter stories posted at or before this moment
     * @param limit maximum number of stories returned
     * @return FeedSliceInfo
     */
    public FeedSliceInfo getFeedSlice(
        String feedName, Long after, Long before, Integer limit
    ) throws MoeraNodeException {
        var location = String.format("/feeds/%s/stories", ue(feedName));
        var params = new QueryParam[] {
            QueryParam.of("after", after),
            QueryParam.of("before", before),
            QueryParam.of("limit", limit)
        };
        var returnTypeRef = new TypeReference<FeedSliceInfo>() {};
        return call(location, params, "GET", null, returnTypeRef);
    }

    /**
     * Delete all stories from the feed with optional filtering. Postings are retained for periodic cleanup, which
     * deletes postings without remaining references. Removing a posting's last reference requires the same permissions
     * as deleting that posting directly, in addition to the <code>update-feeds</code> admin scope. These permissions
     * are also checked when <code>postingid</code> or both <code>receiver</code> and <code>receiverid</code> identify
     * an already unreferenced posting. If these permissions are missing, the entire operation fails and no stories are
     * deleted.
     *
     * @param feedName name of the feed
     * @param type delete only the stories of the given type
     * @param receiver delete only the stories about postings located at the given node
     * @param receiverid delete only the stories about the posting with the given ID at the receiver node
     * @param postingid delete only the stories about the posting with the given local ID
     * @param recommended delete only the stories about recommended postings
     * @param unrestricted allow deletion without <code>receiver</code>, <code>receiverid</code>, or
     * <code>postingid</code> when <code>type</code> is absent or <code>posting-added</code> and
     * <code>recommended</code> is absent or false; defaults to false; this parameter is designed to prevent unintended
     * catastrophic deletions
     * @return Result
     */
    public Result deleteFeedStories(
        String feedName, StoryType type, String receiver, String receiverid, String postingid, Boolean recommended,
        Boolean unrestricted
    ) throws MoeraNodeException {
        var location = String.format("/feeds/%s/stories", ue(feedName));
        var params = new QueryParam[] {
            QueryParam.of("type", type),
            QueryParam.of("receiver", receiver),
            QueryParam.of("receiverid", receiverid),
            QueryParam.of("postingid", postingid),
            QueryParam.of("recommended", recommended),
            QueryParam.of("unrestricted", unrestricted)
        };
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, params, "DELETE", null, returnTypeRef);
    }

    /**
     * Get the list of all groups of friends that exist on the node.
     *
     * @return FriendGroupInfo[]
     */
    public FriendGroupInfo[] getFriendGroups() throws MoeraNodeException {
        var location = "/people/friends/groups";
        var returnTypeRef = new TypeReference<FriendGroupInfo[]>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

    /**
     * Get the information about the group of friends.
     *
     * @param id ID of the group of friends
     * @return FriendGroupInfo
     */
    public FriendGroupInfo getFriendGroup(String id) throws MoeraNodeException {
        var location = String.format("/people/friends/groups/%s", ue(id));
        var returnTypeRef = new TypeReference<FriendGroupInfo>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

    /**
     * Create a group of friends.
     *
     * @param friendGroup friendGroup
     * @return FriendGroupInfo
     */
    public FriendGroupInfo createFriendGroup(FriendGroupDescription friendGroup) throws MoeraNodeException {
        var location = "/people/friends/groups";
        var returnTypeRef = new TypeReference<FriendGroupInfo>() {};
        return call(location, null, "POST", friendGroup, returnTypeRef);
    }

    /**
     * Update the details of the group of friends.
     *
     * @param id ID of the group of friends
     * @param friendGroup friendGroup
     * @return FriendGroupInfo
     */
    public FriendGroupInfo updateFriendGroup(
        String id, FriendGroupDescription friendGroup
    ) throws MoeraNodeException {
        var location = String.format("/people/friends/groups/%s", ue(id));
        var returnTypeRef = new TypeReference<FriendGroupInfo>() {};
        return call(location, null, "PUT", friendGroup, returnTypeRef);
    }

    /**
     * Delete the group of friends.
     *
     * @param id ID of the group of friends
     * @return Result
     */
    public Result deleteFriendGroup(String id) throws MoeraNodeException {
        var location = String.format("/people/friends/groups/%s", ue(id));
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, null, "DELETE", null, returnTypeRef);
    }

    /**
     * Get the list of all friends of the node or friends belonging to a particular group.
     *
     * @param groupId ID of a group of friends
     * @return FriendInfo[]
     */
    public FriendInfo[] getFriends(String groupId) throws MoeraNodeException {
        var location = "/people/friends";
        var params = new QueryParam[] {
            QueryParam.of("groupId", groupId)
        };
        var returnTypeRef = new TypeReference<FriendInfo[]>() {};
        return call(location, params, "GET", null, returnTypeRef);
    }

    /**
     * Get the friendship information for the node given.
     *
     * @param name name of the node
     * @return FriendInfo
     */
    public FriendInfo getFriend(String name) throws MoeraNodeException {
        var location = String.format("/people/friends/%s", ue(name));
        var returnTypeRef = new TypeReference<FriendInfo>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

    /**
     * Update the friendship status of the nodes passed in the input. If some node passed in the input is not a member
     * of some of the groups of friends listed for it, the node is added to them. If it is a member of some groups of
     * friends that are not listed for it, the node is removed from them.
     *
     * @param friends friends
     * @return FriendInfo[]
     */
    public FriendInfo[] updateFriends(FriendDescription[] friends) throws MoeraNodeException {
        var location = "/people/friends";
        var returnTypeRef = new TypeReference<FriendInfo[]>() {};
        return call(location, null, "PUT", friends, returnTypeRef);
    }

    /**
     * Get the list of all nodes that added this node to their friends.
     *
     * @return FriendOfInfo[]
     */
    public FriendOfInfo[] getFriendOfs() throws MoeraNodeException {
        var location = "/people/friend-ofs";
        var returnTypeRef = new TypeReference<FriendOfInfo[]>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

    /**
     * Get the information for the node given, whether it has added this node to its friends.
     *
     * @param name name of the node
     * @return FriendOfInfo
     */
    public FriendOfInfo getFriendOf(String name) throws MoeraNodeException {
        var location = String.format("/people/friend-ofs/%s", ue(name));
        var returnTypeRef = new TypeReference<FriendOfInfo>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

    /**
     * Get the list of all nodes having administrative permissions on this node.
     *
     * @return GrantInfo[]
     */
    public GrantInfo[] getAllGrants() throws MoeraNodeException {
        var location = "/grants";
        var returnTypeRef = new TypeReference<GrantInfo[]>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

    /**
     * Get information about the administrative permissions granted to the node.
     *
     * @param nodeName name of the node
     * @return GrantInfo
     */
    public GrantInfo getGrant(String nodeName) throws MoeraNodeException {
        var location = String.format("/grants/%s", ue(nodeName));
        var returnTypeRef = new TypeReference<GrantInfo>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

    /**
     * Grant a set of administrative permissions to the node or revoke them.
     *
     * @param nodeName name of the node
     * @param change change
     * @return GrantInfo
     */
    public GrantInfo grantOrRevoke(String nodeName, GrantChange change) throws MoeraNodeException {
        var location = String.format("/grants/%s", ue(nodeName));
        var returnTypeRef = new TypeReference<GrantInfo>() {};
        return call(location, null, "PUT", change, returnTypeRef);
    }

    /**
     * Revoke all administrative permissions granted to the node.
     *
     * @param nodeName name of the node
     * @return Result
     */
    public Result revokeAll(String nodeName) throws MoeraNodeException {
        var location = String.format("/grants/%s", ue(nodeName));
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, null, "DELETE", null, returnTypeRef);
    }

    /**
     * Parse the page located at the URL and return the title, the description and the picture that may be used to
     * build a preview of the page.
     *
     * @param url url
     * @return LinkPreviewInfo
     */
    public LinkPreviewInfo createLinkPreview(String url) throws MoeraNodeException {
        var location = "/link-preview";
        var params = new QueryParam[] {
            QueryParam.of("url", url)
        };
        var returnTypeRef = new TypeReference<LinkPreviewInfo>() {};
        return call(location, params, "GET", null, returnTypeRef);
    }

    /**
     * Upload a new private media file. The content of the file is passed in the request body. Alternatively, the file
     * can be uploaded using <a href="#Media%20upload%20object">Media upload API</a> and its ID passed in the `upload`
     * query parameter. The second alternative is to pass the URL of the media in the `url` query parameter, the media
     * will be downloaded to the node.
     *
     * @param upload ID of the media upload to be used instead of the request body
     * @param url URL of the media to be used instead of the request body
     * @param downsize `true` to scale the uploaded image down to the size recommended by the node or asynchronously
     * compress an uploaded video to the recommended playback format and size, if possible; the default is `false`
     * @param body optional body
     * @param contentType optional content-type of ``body``
     * @return PrivateMediaFileInfo
     */
    public PrivateMediaFileInfo uploadPrivateMedia(
        String upload, String url, Boolean downsize, Path body, String contentType
    ) throws MoeraNodeException {
        var location = "/media/private";
        var params = new QueryParam[] {
            QueryParam.of("upload", upload),
            QueryParam.of("url", url),
            QueryParam.of("downsize", downsize)
        };
        var returnTypeRef = new TypeReference<PrivateMediaFileInfo>() {};
        return call(location, params, "POST", body, contentType, returnTypeRef);
    }

    /**
     * Get media file content (returned in the response body).
     *
     * @param id media file ID
     * @param width preferred width of the media in pixels; if present, the node will try to return the smallest in
     * size, but the best in quality variant of the media, according to the width provided
     * @param download if <code>true</code>, the node will add <code>Content-Disposition: attachment</code> header to
     * the output
     * @param grant media grant allowing access to the media file
     * @param ignoremalware if <code>true</code>, the node will ignore malware detection and return the media file;
     * only admin may use this option
     * @param responseConsumer consumer of the data received
     */
    public void getPrivateMedia(
        String id, Integer width, Boolean download, String grant, Boolean ignoremalware,
        ResponseConsumer responseConsumer
    ) throws MoeraNodeException {
        var location = String.format("/media/private/%s/data", ue(id));
        var params = new QueryParam[] {
            QueryParam.of("width", width),
            QueryParam.of("download", download),
            QueryParam.of("grant", grant),
            QueryParam.of("ignoremalware", ignoremalware)
        };
        call(location, params, "GET", null, responseConsumer);
    }

    /**
     * Get media file details.
     *
     * @param id media file ID
     * @param grant media grant allowing access to the media file
     * @return PrivateMediaFileInfo
     */
    public PrivateMediaFileInfo getPrivateMediaInfo(String id, String grant) throws MoeraNodeException {
        var location = String.format("/media/private/%s/info", ue(id));
        var params = new QueryParam[] {
            QueryParam.of("grant", grant)
        };
        var returnTypeRef = new TypeReference<PrivateMediaFileInfo>() {};
        return call(location, params, "GET", null, returnTypeRef);
    }

    /**
     * Update media file details.
     *
     * @param id media file ID
     * @param attributes attributes
     * @return PrivateMediaFileInfo
     */
    public PrivateMediaFileInfo updatePrivateMediaInfo(
        String id, PrivateMediaFileAttributes attributes
    ) throws MoeraNodeException {
        var location = String.format("/media/private/%s/info", ue(id));
        var returnTypeRef = new TypeReference<PrivateMediaFileInfo>() {};
        return call(location, null, "PUT", attributes, returnTypeRef);
    }

    /**
     * Upload a new media file. The content of the file is passed in the request body
     *
     * @param body body
     * @param contentType content-type of ``body``
     * @return PublicMediaFileInfo
     */
    public PublicMediaFileInfo uploadPublicMedia(Path body, String contentType) throws MoeraNodeException {
        var location = "/media/public";
        var returnTypeRef = new TypeReference<PublicMediaFileInfo>() {};
        return call(location, null, "POST", body, contentType, returnTypeRef);
    }

    /**
     * Get media file content (returned in the response body).
     *
     * @param id media file ID
     * @param width preferred width of the media in pixels; if present, the node will try to return the smallest in
     * size, but the best in quality variant of the media, according to the width provided
     * @param download if <code>true</code>, the node will add <code>Content-Disposition: attachment</code> header to
     * the output
     * @param responseConsumer consumer of the data received
     */
    public void getPublicMedia(
        String id, Integer width, Boolean download, ResponseConsumer responseConsumer
    ) throws MoeraNodeException {
        var location = String.format("/media/public/%s/data", ue(id));
        var params = new QueryParam[] {
            QueryParam.of("width", width),
            QueryParam.of("download", download)
        };
        call(location, params, "GET", null, responseConsumer);
    }

    /**
     * Get media file details.
     *
     * @param id media file ID
     * @return PublicMediaFileInfo
     */
    public PublicMediaFileInfo getPublicMediaInfo(String id) throws MoeraNodeException {
        var location = String.format("/media/public/%s/info", ue(id));
        var returnTypeRef = new TypeReference<PublicMediaFileInfo>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

    /**
     * Create a lease for a media file stored on the node.
     *
     * @param attributes attributes
     * @return MediaLeaseInfo
     */
    public MediaLeaseInfo createMediaLease(MediaLeaseAttributes attributes) throws MoeraNodeException {
        var location = "/media/leases";
        var returnTypeRef = new TypeReference<MediaLeaseInfo>() {};
        return call(location, null, "POST", attributes, returnTypeRef);
    }

    /**
     * Delete the lease.
     *
     * @param id ID of the lease
     * @return Result
     */
    public Result deleteMediaLease(String id) throws MoeraNodeException {
        var location = String.format("/media/leases/%s", ue(id));
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, null, "DELETE", null, returnTypeRef);
    }

    /**
     * Create a new chunked upload of a private media source file.
     *
     * @param attributes attributes
     * @return MediaUploadInfo
     */
    public MediaUploadInfo createMediaUpload(MediaUploadAttributes attributes) throws MoeraNodeException {
        var location = "/media/upload";
        var returnTypeRef = new TypeReference<MediaUploadInfo>() {};
        return call(location, null, "POST", attributes, returnTypeRef);
    }

    /**
     * Get chunked upload details.
     *
     * @param id upload ID
     * @return MediaUploadInfo
     */
    public MediaUploadInfo getMediaUpload(String id) throws MoeraNodeException {
        var location = String.format("/media/upload/%s", ue(id));
        var returnTypeRef = new TypeReference<MediaUploadInfo>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

    /**
     * Upload one chunk of a private media source file.
     *
     * @param id upload ID
     * @param chunk zero-based chunk number
     * @param body body
     * @param contentType content-type of ``body``
     * @return MediaUploadInfo
     */
    public MediaUploadInfo uploadMediaChunk(
        String id, int chunk, Path body, String contentType
    ) throws MoeraNodeException {
        var location = String.format("/media/upload/%s/%s", ue(id), ue(chunk));
        var returnTypeRef = new TypeReference<MediaUploadInfo>() {};
        return call(location, null, "PUT", body, contentType, returnTypeRef);
    }

    /**
     * Delete a chunked media upload and the corresponding source file.
     *
     * @param id upload ID
     * @return Result
     */
    public Result deleteMediaUpload(String id) throws MoeraNodeException {
        var location = String.format("/media/upload/%s", ue(id));
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, null, "DELETE", null, returnTypeRef);
    }

    /**
     * Get the name of the node. Admin user receives the current status of the latest operation with the node name.
     *
     * @return NodeNameInfo
     */
    public NodeNameInfo getNodeName() throws MoeraNodeException {
        var location = "/node-name";
        var returnTypeRef = new TypeReference<NodeNameInfo>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

    /**
     * Register a new name for the node. The corresponding signing key is generated automatically and stored at the
     * node. The updating key is generated and returned in the encoded form and in the form of mnemonic (a sequence of
     * English words). The words need to be written down and stored securely to be able to perform further operations
     * with the name.
     *
     * @param nameToRegister nameToRegister
     * @return RegisteredNameSecret
     */
    public RegisteredNameSecret createNodeName(NameToRegister nameToRegister) throws MoeraNodeException {
        var location = "/node-name";
        var returnTypeRef = new TypeReference<RegisteredNameSecret>() {};
        return call(location, null, "POST", nameToRegister, returnTypeRef);
    }

    /**
     * Update the name of the node. May be used to assign an already-registered name to the node (the corresponding
     * signing key is generated automatically and stored at the node), or to prolong the name. The secret or mnemonic
     * of the updating key must be provided for this operation.
     *
     * @param secret secret
     * @return Result
     */
    public Result updateNodeName(RegisteredNameSecret secret) throws MoeraNodeException {
        var location = "/node-name";
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, null, "PUT", secret, returnTypeRef);
    }

    /**
     * Delete all the information related to the node name (including the signing key) from the node. The name record
     * on the naming server is not touched.
     *
     * @return Result
     */
    public Result deleteNodeName() throws MoeraNodeException {
        var location = "/node-name";
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, null, "DELETE", null, returnTypeRef);
    }

    /**
     * Get the updating key mnemonic stored on the node.
     *
     * @return KeyMnemonic
     */
    public KeyMnemonic getStoredMnemonic() throws MoeraNodeException {
        var location = "/node-name/mnemonic";
        var returnTypeRef = new TypeReference<KeyMnemonic>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

    /**
     * Store the updating key mnemonic on the node.
     *
     * @param mnemonic mnemonic
     * @return Result
     */
    public Result storeMnemonic(KeyMnemonic mnemonic) throws MoeraNodeException {
        var location = "/node-name/mnemonic";
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, null, "POST", mnemonic, returnTypeRef);
    }

    /**
     * Delete the updating key mnemonic stored on the node.
     *
     * @return Result
     */
    public Result deleteStoredMnemonic() throws MoeraNodeException {
        var location = "/node-name/mnemonic";
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, null, "DELETE", null, returnTypeRef);
    }

    /**
     * Accept a notification packet from another node. Notification packets older than 10 minutes are ignored. The
     * sending node should update the packet timestamp and the signature and send the packet again. This mechanism
     * prevents attackers from recording and resending old signed packets.
     *
     * @param packet packet
     * @return Result
     */
    public Result sendNotification(NotificationPacket packet) throws MoeraNodeException {
        var location = "/notifications";
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, null, "POST", packet, returnTypeRef);
    }

    /**
     * Get general information about other nodes.
     *
     * @return PeopleGeneralInfo
     */
    public PeopleGeneralInfo getPeopleGeneral() throws MoeraNodeException {
        var location = "/people";
        var returnTypeRef = new TypeReference<PeopleGeneralInfo>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

    /**
     * Create a new posting from the text given and publish it in the given feeds (if any). The heading and the preview
     * of the posting are created automatically, if needed. The posting owner must authenticate in some way. If the
     * posting is not signed, it will be kept for a limited period of time and then erased. If authenticated as admin,
     * the node signs the posting. With an optional <code>Idempotency-Key</code> header, a repeat by the same author in
     * this collection returns the current resource (HTTP 200) without applying the new body.
     *
     * @param posting posting
     * @param idempotencyKey key to reuse on retries, or {@code null} to omit the header
     * @return PostingInfo
     */
    public PostingInfo createPosting(PostingText posting, String idempotencyKey) throws MoeraNodeException {
        var location = "/postings";
        var returnTypeRef = new TypeReference<PostingInfo>() {};
        return call(location, null, "POST", posting, returnTypeRef, idempotencyKey);
    }

    /**
     * Get all postings coming from the given external source.
     *
     * @param external URI of the external source of the posting
     * @return PostingInfo[]
     */
    public PostingInfo[] getPostingsByExternalSource(String external) throws MoeraNodeException {
        var location = "/postings";
        var params = new QueryParam[] {
            QueryParam.of("external", external)
        };
        var returnTypeRef = new TypeReference<PostingInfo[]>() {};
        return call(location, params, "GET", null, returnTypeRef);
    }

    /**
     * Update the posting, creating a new revision of it. The text is processed just like in the <code>POST</code>
     * request. If the posting is not original (a cached copy of a remote posting), only its permissions can be
     * changed; all other fields are ignored and no new revision is created.
     *
     * @param id ID of the posting
     * @param posting posting
     * @return PostingInfo
     */
    public PostingInfo updatePosting(String id, PostingText posting) throws MoeraNodeException {
        var location = String.format("/postings/%s", ue(id));
        var returnTypeRef = new TypeReference<PostingInfo>() {};
        return call(location, null, "PUT", posting, returnTypeRef);
    }

    /**
     * Get an individual posting.
     *
     * @param id ID of the posting
     * @param withSource include source text of the posting
     * @return PostingInfo
     */
    public PostingInfo getPosting(String id, boolean withSource) throws MoeraNodeException {
        var include = commaSeparatedFlags(QueryParam.of("source", withSource));
        var location = String.format("/postings/%s", ue(id));
        var params = new QueryParam[] {
            QueryParam.of("include", include)
        };
        var returnTypeRef = new TypeReference<PostingInfo>() {};
        return call(location, params, "GET", null, returnTypeRef);
    }

    /**
     * Delete the posting. The posting may not be purged from the database immediately, but preserved for some period
     * of time to give a chance to restore it.
     *
     * @param id ID of the posting
     * @return Result
     */
    public Result deletePosting(String id) throws MoeraNodeException {
        var location = String.format("/postings/%s", ue(id));
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, null, "DELETE", null, returnTypeRef);
    }

    /**
     * Update the posting visibility if requested and publish it in the specified feeds.
     *
     * @param id ID of the posting
     * @param attributes attributes
     * @return Result
     */
    public Result republishPosting(String id, PostingRepublishAttributes attributes) throws MoeraNodeException {
        var location = String.format("/postings/%s/republish", ue(id));
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, null, "POST", attributes, returnTypeRef);
    }

    /**
     * Get all postings linked to media attached to the given posting.
     *
     * @param id ID of the posting
     * @return PostingInfo[]
     */
    public PostingInfo[] getPostingsAttachedToPosting(String id) throws MoeraNodeException {
        var location = String.format("/postings/%s/attached", ue(id));
        var returnTypeRef = new TypeReference<PostingInfo[]>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

    /**
     * Get all revisions of the posting, but not more than <code>limit</code>. The node may decide to return fewer
     * revisions than the given <code>limit</code>.
     *
     * @param postingId ID of the posting
     * @param limit maximum number of revisions returned
     * @return PostingRevisionInfo[]
     */
    public PostingRevisionInfo[] getPostingRevisions(String postingId, Integer limit) throws MoeraNodeException {
        var location = String.format("/postings/%s/revisions", ue(postingId));
        var params = new QueryParam[] {
            QueryParam.of("limit", limit)
        };
        var returnTypeRef = new TypeReference<PostingRevisionInfo[]>() {};
        return call(location, params, "GET", null, returnTypeRef);
    }

    /**
     * Get an individual revision of the posting.
     *
     * @param postingId ID of the posting
     * @param id ID of the revision
     * @return PostingRevisionInfo
     */
    public PostingRevisionInfo getPostingRevision(String postingId, String id) throws MoeraNodeException {
        var location = String.format("/postings/%s/revisions/%s", ue(postingId), ue(id));
        var returnTypeRef = new TypeReference<PostingRevisionInfo>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

    /**
     * Restore a revision of the posting. A new revision is created with the same content as in the given revision.
     *
     * @param postingId ID of the posting
     * @param id ID of the revision
     * @return PostingRevisionInfo
     */
    public PostingRevisionInfo restorePostingRevision(String postingId, String id) throws MoeraNodeException {
        var location = String.format("/postings/%s/revisions/%s/restore", ue(postingId), ue(id));
        var returnTypeRef = new TypeReference<PostingRevisionInfo>() {};
        return call(location, null, "POST", Collections.emptyMap(), returnTypeRef);
    }

    /**
     * Add a reaction to the given posting. The reaction owner must authenticate in some way. Only one reaction is
     * allowed from each owner to a particular posting. If a reaction from the same owner to this posting already
     * exists, it is overwritten. If the reaction is not signed, the reaction will be kept for a limited period of time
     * and then erased (the previous reaction of the same owner will be restored, if any).
     *
     * @param postingId ID of the posting
     * @param reaction reaction
     * @return ReactionCreated
     */
    public ReactionCreated createPostingReaction(
        String postingId, ReactionDescription reaction
    ) throws MoeraNodeException {
        var location = String.format("/postings/%s/reactions", ue(postingId));
        var returnTypeRef = new TypeReference<ReactionCreated>() {};
        return call(location, null, "POST", reaction, returnTypeRef);
    }

    /**
     * Get a slice of the list of reactions to the given posting, optionally filtered by reaction type, delimited by
     * <code>before</code> moment and the given <code>limit</code>. If <code>before</code> is not provided, the latest
     * reactions are returned. The node may decide to return fewer reactions than the given <code>limit</code>. The
     * reactions are always sorted by moment, descending.
     *
     * @param postingId ID of the posting
     * @param negative <code>true</code>, to filter negative reactions, <code>false</code>, to filter positive ones
     * @param emoji filter by reaction code, usually interpreted by clients as emoji code point
     * @param before filter reactions created at or before this moment
     * @param limit maximum number of reactions returned
     * @return ReactionsSliceInfo
     */
    public ReactionsSliceInfo getPostingReactionsSlice(
        String postingId, Boolean negative, Integer emoji, Long before, Integer limit
    ) throws MoeraNodeException {
        var location = String.format("/postings/%s/reactions", ue(postingId));
        var params = new QueryParam[] {
            QueryParam.of("negative", negative),
            QueryParam.of("emoji", emoji),
            QueryParam.of("before", before),
            QueryParam.of("limit", limit)
        };
        var returnTypeRef = new TypeReference<ReactionsSliceInfo>() {};
        return call(location, params, "GET", null, returnTypeRef);
    }

    /**
     * Update the reaction's operations or set operations' overrides.
     *
     * @param postingId ID of the posting
     * @param ownerName reaction owner node name
     * @param reaction reaction
     * @return ReactionInfo
     */
    public ReactionInfo updatePostingReaction(
        String postingId, String ownerName, ReactionOverride reaction
    ) throws MoeraNodeException {
        var location = String.format("/postings/%s/reactions/%s", ue(postingId), ue(ownerName));
        var returnTypeRef = new TypeReference<ReactionInfo>() {};
        return call(location, null, "PUT", reaction, returnTypeRef);
    }

    /**
     * Get the detailed information about the reaction of the given owner to the given posting. If no reaction with
     * such an owner exists, an empty structure with just <code>postingId</code> is returned.
     *
     * @param postingId ID of the posting
     * @param ownerName reaction owner node name
     * @return ReactionInfo
     */
    public ReactionInfo getPostingReaction(String postingId, String ownerName) throws MoeraNodeException {
        var location = String.format("/postings/%s/reactions/%s", ue(postingId), ue(ownerName));
        var returnTypeRef = new TypeReference<ReactionInfo>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

    /**
     * Delete all reactions to the given posting.
     *
     * @param postingId ID of the posting
     * @return Result
     */
    public Result deleteAllPostingReactions(String postingId) throws MoeraNodeException {
        var location = String.format("/postings/%s/reactions", ue(postingId));
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, null, "DELETE", null, returnTypeRef);
    }

    /**
     * Delete the reaction of the given owner to the given posting.
     *
     * @param postingId ID of the posting
     * @param ownerName reaction owner node name
     * @return ReactionTotalsInfo
     */
    public ReactionTotalsInfo deletePostingReaction(String postingId, String ownerName) throws MoeraNodeException {
        var location = String.format("/postings/%s/reactions/%s", ue(postingId), ue(ownerName));
        var returnTypeRef = new TypeReference<ReactionTotalsInfo>() {};
        return call(location, null, "DELETE", null, returnTypeRef);
    }

    /**
     * Search reactions by criteria provided. Both reaction owner and at least one posting ID should be provided to
     * search, otherwise an empty list is returned.
     *
     * @param filter filter
     * @return ReactionInfo[]
     */
    public ReactionInfo[] searchPostingReactions(ReactionsFilter filter) throws MoeraNodeException {
        var location = "/postings/reactions/search";
        var returnTypeRef = new TypeReference<ReactionInfo[]>() {};
        return call(location, null, "POST", filter, returnTypeRef);
    }

    /**
     * Get a summary of reactions to the posting given.
     *
     * @param postingId ID of the posting
     * @return ReactionTotalsInfo
     */
    public ReactionTotalsInfo getPostingReactionTotals(String postingId) throws MoeraNodeException {
        var location = String.format("/postings/%s/reaction-totals", ue(postingId));
        var returnTypeRef = new TypeReference<ReactionTotalsInfo>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

    /**
     * Search summaries of reactions by criteria provided. At least one posting ID should be provided to search,
     * otherwise an empty list is returned.
     *
     * @param filter filter
     * @return ReactionTotalsInfo[]
     */
    public ReactionTotalsInfo[] searchPostingReactionTotals(ReactionTotalsFilter filter) throws MoeraNodeException {
        var location = "/postings/reaction-totals/search";
        var returnTypeRef = new TypeReference<ReactionTotalsInfo[]>() {};
        return call(location, null, "POST", filter, returnTypeRef);
    }

    /**
     * Get a slice of the sharings of the posting, delimited by the <code>before</code> moment and the given
     * <code>limit</code>. If <code>before</code> is not provided, the latest sharings are returned. The node may
     * decide to return fewer sharings than the given <code>limit</code>. The sharings are always sorted by moment,
     * descending. The list is empty when viewing sharings is not permitted. The total is zero when viewing the sharing
     * counter is not permitted.
     *
     * @param postingId ID of the posting
     * @param before filter sharings created at or before this moment
     * @param limit maximum number of sharings returned
     * @return SharingsSliceInfo
     */
    public SharingsSliceInfo getPostingSharings(
        String postingId, Long before, Integer limit
    ) throws MoeraNodeException {
        var location = String.format("/postings/%s/sharings", ue(postingId));
        var params = new QueryParam[] {
            QueryParam.of("before", before),
            QueryParam.of("limit", limit)
        };
        var returnTypeRef = new TypeReference<SharingsSliceInfo>() {};
        return call(location, params, "GET", null, returnTypeRef);
    }

    /**
     * Get the profile.
     *
     * @param withSource include source text of the bio
     * @return ProfileInfo
     */
    public ProfileInfo getProfile(boolean withSource) throws MoeraNodeException {
        var include = commaSeparatedFlags(QueryParam.of("source", withSource));
        var location = "/profile";
        var params = new QueryParam[] {
            QueryParam.of("include", include)
        };
        var returnTypeRef = new TypeReference<ProfileInfo>() {};
        return call(location, params, "GET", null, returnTypeRef);
    }

    /**
     * To update a profile attribute, include the field with its new value. For a partial update, include only the
     * fields to be changed; omitted fields remain unchanged. To delete an attribute, include the field with an empty
     * value, which resets it to its default.
     *
     * @param profile profile
     * @return ProfileInfo
     */
    public ProfileInfo updateProfile(ProfileAttributes profile) throws MoeraNodeException {
        var location = "/profile";
        var returnTypeRef = new TypeReference<ProfileInfo>() {};
        return call(location, null, "PUT", profile, returnTypeRef);
    }

    /**
     * Repeat verification process (resend the confirmation mail) for the current e-mail address set in the profile.
     *
     * @return Result
     */
    public Result verifyEmail() throws MoeraNodeException {
        var location = "/profile/email/verify";
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, null, "POST", Collections.emptyMap(), returnTypeRef);
    }

    /**
     * Get the current status of the request to delete the node.
     *
     * @return DeleteNodeStatus
     */
    public DeleteNodeStatus getDeleteNodeRequestStatus() throws MoeraNodeException {
        var location = "/provider/delete-node";
        var returnTypeRef = new TypeReference<DeleteNodeStatus>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

    /**
     * Send a request to the provider to delete the node.
     *
     * @param deleteNodeText deleteNodeText
     * @return DeleteNodeStatus
     */
    public DeleteNodeStatus sendDeleteNodeRequest(DeleteNodeText deleteNodeText) throws MoeraNodeException {
        var location = "/provider/delete-node";
        var returnTypeRef = new TypeReference<DeleteNodeStatus>() {};
        return call(location, null, "POST", deleteNodeText, returnTypeRef);
    }

    /**
     * Cancel the request to delete the node.
     *
     * @return DeleteNodeStatus
     */
    public DeleteNodeStatus cancelDeleteNodeRequest() throws MoeraNodeException {
        var location = "/provider/delete-node";
        var returnTypeRef = new TypeReference<DeleteNodeStatus>() {};
        return call(location, null, "DELETE", null, returnTypeRef);
    }

    /**
     * Register a client at the push relay server to receive messages from this node. The operation is synchronous.
     *
     * @param attributes attributes
     * @return Result
     */
    public Result registerAtPushRelay(PushRelayClientAttributes attributes) throws MoeraNodeException {
        var location = "/push-relay";
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, null, "POST", attributes, returnTypeRef);
    }

    /**
     * Find postings known to the recommendation service and may be of interest to the client. If the client is
     * authenticated, the service may tune the recommendations for them. <br><br> The service may decide to return
     * fewer recommendations than the given <code>limit</code>.
     *
     * @param feed name of the feed to get recommendations for ("news" by default); recommendations for every feed are
     * tracked separately
     * @param sheriff filter out entries prohibited by the given sheriff
     * @param limit maximum number of recommendations returned
     * @param languages comma-separated list of ISO 639-1 language codes, for example <code>ru,en</code>. If the list
     * is non-empty, return only postings in these languages and postings whose language is unknown.
     * @return RecommendedPostingInfo[]
     */
    public RecommendedPostingInfo[] getRecommendedPostings(
        String feed, String sheriff, Integer limit, String languages
    ) throws MoeraNodeException {
        var location = "/recommendations/postings";
        var params = new QueryParam[] {
            QueryParam.of("feed", feed),
            QueryParam.of("sheriff", sheriff),
            QueryParam.of("limit", limit),
            QueryParam.of("languages", languages)
        };
        var returnTypeRef = new TypeReference<RecommendedPostingInfo[]>() {};
        return call(location, params, "GET", null, returnTypeRef);
    }

    /**
     * Find postings known to the recommendation service and may be of interest to the client to read them. If the
     * client is authenticated, the service may tune the recommendations for them. <br><br> The service may decide to
     * return fewer recommendations than the given <code>limit</code>.
     *
     * @param sheriff filter out entries prohibited by the given sheriff
     * @param limit maximum number of recommendations returned
     * @param languages comma-separated list of ISO 639-1 language codes, for example <code>ru,en</code>. If the list
     * is non-empty, return only postings in these languages and postings whose language is unknown.
     * @return RecommendedPostingInfo[]
     */
    public RecommendedPostingInfo[] getRecommendedPostingsForReading(
        String sheriff, Integer limit, String languages
    ) throws MoeraNodeException {
        var location = "/recommendations/postings/reading";
        var params = new QueryParam[] {
            QueryParam.of("sheriff", sheriff),
            QueryParam.of("limit", limit),
            QueryParam.of("languages", languages)
        };
        var returnTypeRef = new TypeReference<RecommendedPostingInfo[]>() {};
        return call(location, params, "GET", null, returnTypeRef);
    }

    /**
     * Find postings known to the recommendation service and may be of interest to the client to take part in the
     * discussion. If the client is authenticated, the service may tune the recommendations for them. <br><br> The
     * service may decide to return fewer recommendations than the given <code>limit</code>.
     *
     * @param sheriff filter out entries prohibited by the given sheriff
     * @param limit maximum number of recommendations returned
     * @param languages comma-separated list of ISO 639-1 language codes, for example <code>ru,en</code>. If the list
     * is non-empty, return only postings in these languages and postings whose language is unknown.
     * @return RecommendedPostingInfo[]
     */
    public RecommendedPostingInfo[] getRecommendedPostingsForCommenting(
        String sheriff, Integer limit, String languages
    ) throws MoeraNodeException {
        var location = "/recommendations/postings/commenting";
        var params = new QueryParam[] {
            QueryParam.of("sheriff", sheriff),
            QueryParam.of("limit", limit),
            QueryParam.of("languages", languages)
        };
        var returnTypeRef = new TypeReference<RecommendedPostingInfo[]>() {};
        return call(location, params, "GET", null, returnTypeRef);
    }

    /**
     * Inform the recommendation service that the recommended posting was accepted by the client.
     *
     * @param nodeName name of the remote node
     * @param postingId ID of the posting on the remote node
     * @param feed name of the feed the recommendation is accepted to ("news" by default); recommendations for every
     * feed are tracked separately
     * @return Result
     */
    public Result acceptRecommendedPosting(
        String nodeName, String postingId, String feed
    ) throws MoeraNodeException {
        var location = String.format("/recommendations/postings/accepted/%s/%s", ue(nodeName), ue(postingId));
        var params = new QueryParam[] {
            QueryParam.of("feed", feed)
        };
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, params, "POST", Collections.emptyMap(), returnTypeRef);
    }

    /**
     * Inform the recommendation service that the recommended posting was rejected by the client.
     *
     * @param nodeName name of the remote node
     * @param postingId ID of the posting on the remote node
     * @param feed name of the feed the recommendation is rejected for ("news" by default); recommendations for every
     * feed are tracked separately
     * @return Result
     */
    public Result rejectRecommendedPosting(
        String nodeName, String postingId, String feed
    ) throws MoeraNodeException {
        var location = String.format("/recommendations/postings/rejected/%s/%s", ue(nodeName), ue(postingId));
        var params = new QueryParam[] {
            QueryParam.of("feed", feed)
        };
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, params, "POST", Collections.emptyMap(), returnTypeRef);
    }

    /**
     * Find the most active nodes known to the recommendation service. <br><br> The service may decide to return fewer
     * recommendations than the given <code>limit</code>.
     *
     * @param sheriff filter out nodes prohibited by the given sheriff
     * @param limit maximum number of recommendations returned
     * @return RecommendedNodeInfo[]
     */
    public RecommendedNodeInfo[] getRecommendedNodesByActivity(
        String sheriff, Integer limit
    ) throws MoeraNodeException {
        var location = "/recommendations/nodes/active";
        var params = new QueryParam[] {
            QueryParam.of("sheriff", sheriff),
            QueryParam.of("limit", limit)
        };
        var returnTypeRef = new TypeReference<RecommendedNodeInfo[]>() {};
        return call(location, params, "GET", null, returnTypeRef);
    }

    /**
     * Check whether the client has excluded content from the given node from recommendations.
     *
     * @param nodeName name of the remote node
     * @return NodeStatusInRecommendations
     */
    public NodeStatusInRecommendations getNodeStatusInRecommendations(String nodeName) throws MoeraNodeException {
        var location = String.format("/recommendations/nodes/excluded/%s", ue(nodeName));
        var returnTypeRef = new TypeReference<NodeStatusInRecommendations>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

    /**
     * Ask the recommendation service to exclude all content from the given node from future recommendations.
     *
     * @param nodeName name of the remote node
     * @return Result
     */
    public Result excludeNodeFromRecommendations(String nodeName) throws MoeraNodeException {
        var location = String.format("/recommendations/nodes/excluded/%s", ue(nodeName));
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, null, "POST", Collections.emptyMap(), returnTypeRef);
    }

    /**
     * Allow the recommendation service to include the content from the given node to future recommendations.
     *
     * @param nodeName name of the remote node
     * @return Result
     */
    public Result allowNodeInRecommendations(String nodeName) throws MoeraNodeException {
        var location = String.format("/recommendations/nodes/excluded/%s", ue(nodeName));
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, null, "DELETE", null, returnTypeRef);
    }

    /**
     * Send a request to the remote node.
     *
     * @param nodeName name of the remote node
     * @param details details
     * @return Result
     */
    public Result askRemoteNode(String nodeName, AskDescription details) throws MoeraNodeException {
        var location = String.format("/nodes/%s/ask", ue(nodeName));
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, null, "POST", details, returnTypeRef);
    }

    /**
     * Add a comment to the posting on the remote node and register it in the registry at the local node. An optional
     * <code>Idempotency-Key</code> header deduplicates pending requests for this destination. The job forwards the
     * same key to the remote node on every create attempt.
     *
     * @param nodeName name of the remote node
     * @param postingId ID of the posting on the remote node
     * @param comment comment
     * @param idempotencyKey key to reuse on retries, or {@code null} to omit the header
     * @return Result
     */
    public Result createRemoteComment(
        String nodeName, String postingId, CommentSourceText comment, String idempotencyKey
    ) throws MoeraNodeException {
        var location = String.format("/nodes/%s/postings/%s/comments", ue(nodeName), ue(postingId));
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, null, "POST", comment, returnTypeRef, idempotencyKey);
    }

    /**
     * Update a comment to the posting on the remote node.
     *
     * @param nodeName name of the remote node
     * @param postingId ID of the posting on the remote node
     * @param commentId ID of the comment on the remote node
     * @param comment comment
     * @return Result
     */
    public Result updateRemoteComment(
        String nodeName, String postingId, String commentId, CommentSourceText comment
    ) throws MoeraNodeException {
        var location = String.format(
            "/nodes/%s/postings/%s/comments/%s", ue(nodeName), ue(postingId), ue(commentId)
        );
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, null, "PUT", comment, returnTypeRef);
    }

    /**
     * Delete a comment from the registry of all comments at the local node.
     *
     * @param nodeName name of the remote node
     * @param postingId ID of the posting on the remote node
     * @param commentId ID of the comment on the remote node
     * @return Result
     */
    public Result deleteRemoteComment(
        String nodeName, String postingId, String commentId
    ) throws MoeraNodeException {
        var location = String.format(
            "/nodes/%s/postings/%s/comments/%s", ue(nodeName), ue(postingId), ue(commentId)
        );
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, null, "DELETE", null, returnTypeRef);
    }

    /**
     * Verify the signature of the given comment to the posting on the remote node.
     *
     * @param nodeName name of the remote node
     * @param postingId ID of the posting on the remote node
     * @param commentId ID of the comment on the remote node
     * @return AsyncOperationCreated
     */
    public AsyncOperationCreated verifyRemoteComment(
        String nodeName, String postingId, String commentId
    ) throws MoeraNodeException {
        var location = String.format(
            "/nodes/%s/postings/%s/comments/%s/verify", ue(nodeName), ue(postingId), ue(commentId)
        );
        var returnTypeRef = new TypeReference<AsyncOperationCreated>() {};
        return call(location, null, "POST", Collections.emptyMap(), returnTypeRef);
    }

    /**
     * Add a reaction to the comment on the remote node and register it in the registry at the local node.
     *
     * @param nodeName name of the remote node
     * @param postingId ID of the posting on the remote node
     * @param commentId ID of the comment on the remote node
     * @param reaction reaction
     * @return Result
     */
    public Result createRemoteCommentReaction(
        String nodeName, String postingId, String commentId, ReactionAttributes reaction
    ) throws MoeraNodeException {
        var location = String.format(
            "/nodes/%s/postings/%s/comments/%s/reactions", ue(nodeName), ue(postingId), ue(commentId)
        );
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, null, "POST", reaction, returnTypeRef);
    }

    /**
     * Delete a reaction from the registry of all reactions at the local node.
     *
     * @param nodeName name of the remote node
     * @param postingId ID of the posting on the remote node
     * @param commentId ID of the comment on the remote node
     * @return Result
     */
    public Result deleteRemoteCommentReaction(
        String nodeName, String postingId, String commentId
    ) throws MoeraNodeException {
        var location = String.format(
            "/nodes/%s/postings/%s/comments/%s/reactions", ue(nodeName), ue(postingId), ue(commentId)
        );
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, null, "DELETE", null, returnTypeRef);
    }

    /**
     * Verify the signature of the reaction of the given owner to the comment on the remote node.
     *
     * @param nodeName name of the remote node
     * @param postingId ID of the posting on the remote node
     * @param commentId ID of the comment on the remote node
     * @param ownerName reaction owner node name
     * @return AsyncOperationCreated
     */
    public AsyncOperationCreated verifyRemoteCommentReaction(
        String nodeName, String postingId, String commentId, String ownerName
    ) throws MoeraNodeException {
        var location = String.format(
            "/nodes/%s/postings/%s/comments/%s/reactions/%s/verify", ue(nodeName), ue(postingId), ue(commentId),
            ue(ownerName)
        );
        var returnTypeRef = new TypeReference<AsyncOperationCreated>() {};
        return call(location, null, "POST", Collections.emptyMap(), returnTypeRef);
    }

    /**
     * Download the private media file from the remote node and store it at the home node.
     *
     * @param nodeName name of the remote node
     * @param id id of the media file
     * @param attributes attributes
     * @return PrivateMediaFileInfo
     */
    public PrivateMediaFileInfo downloadRemoteMedia(
        String nodeName, String id, MediaDownloadAttributes attributes
    ) throws MoeraNodeException {
        var location = String.format("/nodes/%s/media/private/%s/download", ue(nodeName), ue(id));
        var returnTypeRef = new TypeReference<PrivateMediaFileInfo>() {};
        return call(location, null, "POST", attributes, returnTypeRef);
    }

    /**
     * Add a posting to the remote node and register it in the registry at the local node. An optional
     * <code>Idempotency-Key</code> header deduplicates pending requests for this destination. The job forwards the
     * same key to the remote node on every create attempt.
     *
     * @param nodeName name of the remote node
     * @param posting posting
     * @param idempotencyKey key to reuse on retries, or {@code null} to omit the header
     * @return Result
     */
    public Result createRemotePosting(
        String nodeName, PostingSourceText posting, String idempotencyKey
    ) throws MoeraNodeException {
        var location = String.format("/nodes/%s/postings", ue(nodeName));
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, null, "POST", posting, returnTypeRef, idempotencyKey);
    }

    /**
     * Update a posting on the remote node.
     *
     * @param nodeName name of the remote node
     * @param postingId ID of the posting on the remote node
     * @param posting posting
     * @return Result
     */
    public Result updateRemotePosting(
        String nodeName, String postingId, PostingSourceText posting
    ) throws MoeraNodeException {
        var location = String.format("/nodes/%s/postings/%s", ue(nodeName), ue(postingId));
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, null, "PUT", posting, returnTypeRef);
    }

    /**
     * Delete a posting from the registry of all remote postings at the local node.
     *
     * @param nodeName name of the remote node
     * @param postingId ID of the posting on the remote node
     * @return Result
     */
    public Result deleteRemotePosting(String nodeName, String postingId) throws MoeraNodeException {
        var location = String.format("/nodes/%s/postings/%s", ue(nodeName), ue(postingId));
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, null, "DELETE", null, returnTypeRef);
    }

    /**
     * Get the local cached copy of a remote posting without contacting the remote node. The returned posting ID
     * identifies the local copy.
     *
     * @param nodeName name of the remote node
     * @param id ID of the posting on the remote node
     * @return PostingInfo
     */
    public PostingInfo getCachedRemotePosting(String nodeName, String id) throws MoeraNodeException {
        var location = String.format("/nodes/%s/postings/%s/cached", ue(nodeName), ue(id));
        var returnTypeRef = new TypeReference<PostingInfo>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

    /**
     * Download the posting from the remote node and publish it in the specified feeds.
     *
     * @param nodeName name of the remote node
     * @param id ID of the posting on the remote node
     * @param attributes attributes
     * @return Result
     */
    public Result republishRemotePosting(
        String nodeName, String id, RemotePostingRepublishAttributes attributes
    ) throws MoeraNodeException {
        var location = String.format("/nodes/%s/postings/%s/republish", ue(nodeName), ue(id));
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, null, "POST", attributes, returnTypeRef);
    }

    /**
     * Verify the signature of the given posting.
     *
     * @param nodeName name of the remote node
     * @param id ID of the posting on the remote node
     * @return AsyncOperationCreated
     */
    public AsyncOperationCreated verifyRemotePosting(String nodeName, String id) throws MoeraNodeException {
        var location = String.format("/nodes/%s/postings/%s/verify", ue(nodeName), ue(id));
        var returnTypeRef = new TypeReference<AsyncOperationCreated>() {};
        return call(location, null, "POST", Collections.emptyMap(), returnTypeRef);
    }

    /**
     * Verify the signature of the given revision of a posting.
     *
     * @param nodeName name of the remote node
     * @param id ID of the posting on the remote node
     * @param revisionId ID of the posting revision
     * @return AsyncOperationCreated
     */
    public AsyncOperationCreated verifyRemotePostingRevision(
        String nodeName, String id, String revisionId
    ) throws MoeraNodeException {
        var location = String.format(
            "/nodes/%s/postings/%s/revisions/%s/verify", ue(nodeName), ue(id), ue(revisionId)
        );
        var returnTypeRef = new TypeReference<AsyncOperationCreated>() {};
        return call(location, null, "POST", Collections.emptyMap(), returnTypeRef);
    }

    /**
     * Add a reaction to the posting on the remote node and register it in the registry at the local node.
     *
     * @param nodeName name of the remote node
     * @param postingId ID of the posting on the remote node
     * @param reaction reaction
     * @return Result
     */
    public Result createRemotePostingReaction(
        String nodeName, String postingId, ReactionAttributes reaction
    ) throws MoeraNodeException {
        var location = String.format("/nodes/%s/postings/%s/reactions", ue(nodeName), ue(postingId));
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, null, "POST", reaction, returnTypeRef);
    }

    /**
     * Delete a reaction from the registry of all reactions at the local node.
     *
     * @param nodeName name of the remote node
     * @param postingId ID of the posting on the remote node
     * @return Result
     */
    public Result deleteRemotePostingReaction(String nodeName, String postingId) throws MoeraNodeException {
        var location = String.format("/nodes/%s/postings/%s/reactions", ue(nodeName), ue(postingId));
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, null, "DELETE", null, returnTypeRef);
    }

    /**
     * Verify the signature of the reaction of the given owner to the posting on the remote node.
     *
     * @param nodeName name of the remote node
     * @param postingId ID of the posting on the remote node
     * @param ownerName reaction owner node name
     * @return AsyncOperationCreated
     */
    public AsyncOperationCreated verifyRemotePostingReaction(
        String nodeName, String postingId, String ownerName
    ) throws MoeraNodeException {
        var location = String.format(
            "/nodes/%s/postings/%s/reactions/%s/verify", ue(nodeName), ue(postingId), ue(ownerName)
        );
        var returnTypeRef = new TypeReference<AsyncOperationCreated>() {};
        return call(location, null, "POST", Collections.emptyMap(), returnTypeRef);
    }

    /**
     * Sign and send the order to the remote node and store it in the registry at the local node.
     *
     * @param nodeName name of the remote node
     * @param sheriffOrder sheriffOrder
     * @return Result
     */
    public Result createRemoteSheriffOrder(
        String nodeName, SheriffOrderAttributes sheriffOrder
    ) throws MoeraNodeException {
        var location = String.format("/nodes/%s/sheriff/orders", ue(nodeName));
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, null, "POST", sheriffOrder, returnTypeRef);
    }

    /**
     * Get the details of the given sheriff's order
     *
     * @param nodeName name of the remote node
     * @param id ID of the order
     * @return SheriffOrderInfo
     */
    public SheriffOrderInfo getRemoteSheriffOrder(String nodeName, String id) throws MoeraNodeException {
        var location = String.format("/nodes/%s/sheriff/orders/%s", ue(nodeName), ue(id));
        var returnTypeRef = new TypeReference<SheriffOrderInfo>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

    /**
     * Search for Moera nodes matching the search <code>query</code>. Every space-delimited word in the query must
     * match case-insensitively a beginning of the node's name or a beginning of any non-letter-delimited word in the
     * node's full name. The order of words is not significant. <br><br> The search engine may decide to return fewer
     * nodes than the given <code>limit</code>. <br><br> The returned nodes are sorted by their relevance. The exact
     * definition of this term is left to the search engine's implementation.
     *
     * @param filter filter
     * @return SearchNodePageInfo
     */
    public SearchNodePageInfo searchNodes(SearchNodeFilter filter) throws MoeraNodeException {
        var location = "/search/nodes";
        var returnTypeRef = new TypeReference<SearchNodePageInfo>() {};
        return call(location, null, "POST", filter, returnTypeRef);
    }

    /**
     * Search for Moera nodes matching the search <code>query</code> and return a short list of "smart suggestions" for
     * the user. Every space-delimited word in the query must match case-insensitively a beginning of the node's name
     * or a beginning of any non-letter-delimited word in the node's full name. The order of words is not significant.
     * <br><br> The search engine may decide to return fewer nodes than the given <code>limit</code>. <br><br> The
     * returned nodes are sorted by their relevance. The exact definition of this term is left to the search engine's
     * implementation.
     *
     * @param query the search query
     * @param sheriff filter out entries prohibited by the given sheriff
     * @param limit maximum number of nodes returned
     * @return SearchNodeInfo[]
     */
    public SearchNodeInfo[] searchNodeSuggestions(
        String query, String sheriff, Integer limit
    ) throws MoeraNodeException {
        var location = "/search/nodes/suggestions";
        var params = new QueryParam[] {
            QueryParam.of("query", query),
            QueryParam.of("sheriff", sheriff),
            QueryParam.of("limit", limit)
        };
        var returnTypeRef = new TypeReference<SearchNodeInfo[]>() {};
        return call(location, params, "GET", null, returnTypeRef);
    }

    /**
     * Search for postings and comments containing the specified hashtag(s) and optionally filtered by other criteria.
     * <br><br> The search engine may decide to return fewer nodes than the given <code>limit</code>. <br><br> The
     * returned entries are sorted by moment in descending order.
     *
     * @param filter filter
     * @return SearchHashtagSliceInfo
     */
    public SearchHashtagSliceInfo searchEntriesByHashtag(SearchHashtagFilter filter) throws MoeraNodeException {
        var location = "/search/entries/by-hashtag";
        var returnTypeRef = new TypeReference<SearchHashtagSliceInfo>() {};
        return call(location, null, "POST", filter, returnTypeRef);
    }

    /**
     * Search for postings and comments containing the specified words or text fragment, and optionally filtered by
     * other criteria. <br><br> The search engine may decide to return fewer nodes than the given <code>limit</code>.
     * <br><br> The returned entries are sorted by their relevance. The exact definition of this term is left to the
     * search engine's implementation.
     *
     * @param filter filter
     * @return SearchTextPageInfo
     */
    public SearchTextPageInfo searchEntriesByText(SearchTextFilter filter) throws MoeraNodeException {
        var location = "/search/entries/by-text";
        var returnTypeRef = new TypeReference<SearchTextPageInfo>() {};
        return call(location, null, "POST", filter, returnTypeRef);
    }

    /**
     * Update the given settings. If the input contains node settings, they are validated and the first validation
     * error is returned, if any. The update is always performed as a whole - if there is an error saving any one of
     * the settings in the input, none of them are updated. <br><br> If one of the settings to be updated is
     * privileged, <i>root secret</i> authentication is required. If one of the settings to be updated is
     * non-privileged, <i>admin</i> authentication is required.
     *
     * @param settings settings
     * @return Result
     */
    public Result updateSettings(SettingInfo[] settings) throws MoeraNodeException {
        var location = "/settings";
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, null, "PUT", settings, returnTypeRef);
    }

    /**
     * Get all client settings, sorted by name.
     *
     * @param prefix filter settings whose names start with the given prefix, case-sensitive (<code>client.</code>
     * prefix must be included)
     * @return SettingInfo[]
     */
    public SettingInfo[] getClientSettings(String prefix) throws MoeraNodeException {
        var location = "/settings/client";
        var params = new QueryParam[] {
            QueryParam.of("prefix", prefix)
        };
        var returnTypeRef = new TypeReference<SettingInfo[]>() {};
        return call(location, params, "GET", null, returnTypeRef);
    }

    /**
     * Get all node settings, sorted by name. If a setting has not changed its value from the default, it is omitted.
     *
     * @param prefix filter settings whose names start with the given prefix, case-sensitive
     * @return SettingInfo[]
     */
    public SettingInfo[] getNodeSettings(String prefix) throws MoeraNodeException {
        var location = "/settings/node";
        var params = new QueryParam[] {
            QueryParam.of("prefix", prefix)
        };
        var returnTypeRef = new TypeReference<SettingInfo[]>() {};
        return call(location, params, "GET", null, returnTypeRef);
    }

    /**
     * Get all node settings metadata, sorted by name.
     *
     * @param prefix filter settings whose names start with the given prefix, case-sensitive
     * @return SettingMetaInfo[]
     */
    public SettingMetaInfo[] getNodeSettingsMetadata(String prefix) throws MoeraNodeException {
        var location = "/settings/node/metadata";
        var params = new QueryParam[] {
            QueryParam.of("prefix", prefix)
        };
        var returnTypeRef = new TypeReference<SettingMetaInfo[]>() {};
        return call(location, params, "GET", null, returnTypeRef);
    }

    /**
     * Update node settings metadata, overriding built-in defaults.
     *
     * @param metadata metadata
     * @return Result
     */
    public Result updateNodeSettingsMetadata(SettingMetaAttributes[] metadata) throws MoeraNodeException {
        var location = "/settings/node/metadata";
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, null, "PUT", metadata, returnTypeRef);
    }

    /**
     * Get a slice of the list of groups of complaints, optionally filtered by status, delimited by the
     * <code>before</code> or <code>after</code> moment and the given <code>limit</code>. If neither
     * <code>before</code> nor <code>after</code> are provided, the latest groups are returned. The node may decide to
     * return fewer groups than the given <code>limit</code>. The groups are always sorted by moment, descending.
     *
     * @param after filter groups created strongly after this moment
     * @param before filter groups created at or before this moment
     * @param limit maximum number of groups returned
     * @param status filter groups by status
     * @return SheriffComplaintGroupsSliceInfo
     */
    public SheriffComplaintGroupsSliceInfo getSheriffComplaintGroupsSlice(
        Long after, Long before, Integer limit, SheriffComplaintStatus status
    ) throws MoeraNodeException {
        var location = "/sheriff/complaints/groups";
        var params = new QueryParam[] {
            QueryParam.of("after", after),
            QueryParam.of("before", before),
            QueryParam.of("limit", limit),
            QueryParam.of("status", status)
        };
        var returnTypeRef = new TypeReference<SheriffComplaintGroupsSliceInfo>() {};
        return call(location, params, "GET", null, returnTypeRef);
    }

    /**
     * Get details of the given group of complaints.
     *
     * @param id ID of the group of complaints
     * @return SheriffComplaintGroupInfo
     */
    public SheriffComplaintGroupInfo getSheriffComplaintGroup(String id) throws MoeraNodeException {
        var location = String.format("/sheriff/complaints/groups/%s", ue(id));
        var returnTypeRef = new TypeReference<SheriffComplaintGroupInfo>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

    /**
     * Get complaints included in the given group of complaints.
     *
     * @param id ID of the group of complaints
     * @return SheriffComplaintInfo[]
     */
    public SheriffComplaintInfo[] getSheriffComplaintsByGroup(String id) throws MoeraNodeException {
        var location = String.format("/sheriff/complaints/groups/%s/complaints", ue(id));
        var returnTypeRef = new TypeReference<SheriffComplaintInfo[]>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

    /**
     * Make a decision on the given group of complaints.
     *
     * @param id ID of the group of complaints
     * @param decision decision
     * @return SheriffComplaintGroupInfo
     */
    public SheriffComplaintGroupInfo updateSheriffComplaintGroup(
        String id, SheriffComplaintDecisionText decision
    ) throws MoeraNodeException {
        var location = String.format("/sheriff/complaints/groups/%s", ue(id));
        var returnTypeRef = new TypeReference<SheriffComplaintGroupInfo>() {};
        return call(location, null, "PUT", decision, returnTypeRef);
    }

    /**
     * Send a complaint to the sheriff.
     *
     * @param complaint complaint
     * @return SheriffComplaintInfo
     */
    public SheriffComplaintInfo createSheriffComplaint(SheriffComplaintText complaint) throws MoeraNodeException {
        var location = "/sheriff/complaints";
        var returnTypeRef = new TypeReference<SheriffComplaintInfo>() {};
        return call(location, null, "POST", complaint, returnTypeRef);
    }

    /**
     * Receive and execute the sheriff's order.
     *
     * @param sheriffOrder sheriffOrder
     * @return Result
     */
    public Result createSheriffOrder(SheriffOrderDetails sheriffOrder) throws MoeraNodeException {
        var location = "/sheriff/orders";
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, null, "POST", sheriffOrder, returnTypeRef);
    }

    /**
     * Get all stories coming from the given external source.
     *
     * @param external URI of the external source of the story
     * @return StoryInfo[]
     */
    public StoryInfo[] getStoriesByExternalSource(String external) throws MoeraNodeException {
        var location = "/stories";
        var params = new QueryParam[] {
            QueryParam.of("external", external)
        };
        var returnTypeRef = new TypeReference<StoryInfo[]>() {};
        return call(location, params, "GET", null, returnTypeRef);
    }

    /**
     * Delete all stories stored on the node, including stories without a feed, with optional filtering. Postings are
     * retained for periodic cleanup, which deletes postings without remaining references. Removing a posting's last
     * reference requires the same permissions as deleting that posting directly, in addition to the
     * <code>update-feeds</code> admin scope. These permissions are also checked when <code>postingid</code> or both
     * <code>receiver</code> and <code>receiverid</code> identify an already unreferenced posting. If these permissions
     * are missing, the entire operation fails and no stories are deleted.
     *
     * @param type delete only the stories of the given type
     * @param receiver delete only the stories about postings located at the given node
     * @param receiverid delete only the stories about the posting with the given ID at the receiver node
     * @param postingid delete only the stories about the posting with the given local ID
     * @param recommended delete only the stories about recommended postings
     * @param unrestricted allow deletion without <code>receiver</code>, <code>receiverid</code>, or
     * <code>postingid</code> when <code>type</code> is absent or <code>posting-added</code> and
     * <code>recommended</code> is absent or false; defaults to false; this parameter is designed to prevent unintended
     * catastrophic deletions
     * @return Result
     */
    public Result deleteStories(
        StoryType type, String receiver, String receiverid, String postingid, Boolean recommended, Boolean unrestricted
    ) throws MoeraNodeException {
        var location = "/stories";
        var params = new QueryParam[] {
            QueryParam.of("type", type),
            QueryParam.of("receiver", receiver),
            QueryParam.of("receiverid", receiverid),
            QueryParam.of("postingid", postingid),
            QueryParam.of("recommended", recommended),
            QueryParam.of("unrestricted", unrestricted)
        };
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, params, "DELETE", null, returnTypeRef);
    }

    /**
     * Get an individual story.
     *
     * @param id ID of the story
     * @return StoryInfo
     */
    public StoryInfo getStory(String id) throws MoeraNodeException {
        var location = String.format("/stories/%s", ue(id));
        var returnTypeRef = new TypeReference<StoryInfo>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

    /**
     * Update the story.
     *
     * @param id ID of the story
     * @param story story
     * @return StoryInfo
     */
    public StoryInfo updateStory(String id, StoryAttributes story) throws MoeraNodeException {
        var location = String.format("/stories/%s", ue(id));
        var returnTypeRef = new TypeReference<StoryInfo>() {};
        return call(location, null, "PUT", story, returnTypeRef);
    }

    /**
     * Delete the story. The posting is retained for periodic cleanup, which deletes postings without remaining
     * references. Removing a posting's last reference requires the same permissions as deleting that posting directly,
     * in addition to the <code>update-feeds</code> admin scope. If these permissions are missing, the operation fails
     * and the story is not deleted.
     *
     * @param id ID of the story
     * @return Result
     */
    public Result deleteStory(String id) throws MoeraNodeException {
        var location = String.format("/stories/%s", ue(id));
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, null, "DELETE", null, returnTypeRef);
    }

    /**
     * Get the reminder preference for a story. For stories outside the <code>read-later</code> feed,
     * <code>enableReminders</code> is always <code>false</code>.
     *
     * @param id ID of the story
     * @return StoryReadLaterSettings
     */
    public StoryReadLaterSettings getStoryReadLaterSettings(String id) throws MoeraNodeException {
        var location = String.format("/stories/%s/read-later", ue(id));
        var returnTypeRef = new TypeReference<StoryReadLaterSettings>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

    /**
     * Update the reminder preference for a story in the <code>read-later</code> feed. For stories in other feeds, the
     * request succeeds without making changes. Disabling regular reminders does not suppress the final reminder before
     * automatic removal.
     *
     * @param id ID of the story
     * @param settings settings
     * @return Result
     */
    public Result updateStoryReadLaterSettings(
        String id, StoryReadLaterSettings settings
    ) throws MoeraNodeException {
        var location = String.format("/stories/%s/read-later", ue(id));
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, null, "PUT", settings, returnTypeRef);
    }

    /**
     * Get the list of all subscribers, optionally filtered by some criteria.
     *
     * @param nodeName filter by subscribed node name
     * @param type filter by subscription type
     * @param feedName filter by name of the feed subscribed to
     * @param entryId filter by ID of the entry subscribed to
     * @return SubscriberInfo[]
     */
    public SubscriberInfo[] getSubscribers(
        String nodeName, SubscriptionType type, String feedName, String entryId
    ) throws MoeraNodeException {
        var location = "/people/subscribers";
        var params = new QueryParam[] {
            QueryParam.of("nodeName", nodeName),
            QueryParam.of("type", type),
            QueryParam.of("feedName", feedName),
            QueryParam.of("entryId", entryId)
        };
        var returnTypeRef = new TypeReference<SubscriberInfo[]>() {};
        return call(location, params, "GET", null, returnTypeRef);
    }

    /**
     * Subscribe to a particular group of notifications.
     *
     * @param subscriber subscriber
     * @return SubscriberInfo
     */
    public SubscriberInfo createSubscriber(SubscriberDescription subscriber) throws MoeraNodeException {
        var location = "/people/subscribers";
        var returnTypeRef = new TypeReference<SubscriberInfo>() {};
        return call(location, null, "POST", subscriber, returnTypeRef);
    }

    /**
     * Get an individual subscriber.
     *
     * @param id ID of the subscriber
     * @return SubscriberInfo
     */
    public SubscriberInfo getSubscriber(String id) throws MoeraNodeException {
        var location = String.format("/people/subscribers/%s", ue(id));
        var returnTypeRef = new TypeReference<SubscriberInfo>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

    /**
     * Update the subscriber's operations or set operations' overrides.
     *
     * @param id ID of the subscriber
     * @param subscriber subscriber
     * @return SubscriberInfo
     */
    public SubscriberInfo updateSubscriber(String id, SubscriberOverride subscriber) throws MoeraNodeException {
        var location = String.format("/people/subscribers/%s", ue(id));
        var returnTypeRef = new TypeReference<SubscriberInfo>() {};
        return call(location, null, "PUT", subscriber, returnTypeRef);
    }

    /**
     * Delete the subscriber and return the updated information about the node that was subscribed.
     *
     * @param id ID of the subscriber
     * @return ContactInfo
     */
    public ContactInfo deleteSubscriber(String id) throws MoeraNodeException {
        var location = String.format("/people/subscribers/%s", ue(id));
        var returnTypeRef = new TypeReference<ContactInfo>() {};
        return call(location, null, "DELETE", null, returnTypeRef);
    }

    /**
     * Get the list of all subscriptions, optionally filtered by some criteria.
     *
     * @param nodeName filter by node name
     * @param type filter by subscription type
     * @return SubscriptionInfo[]
     */
    public SubscriptionInfo[] getSubscriptions(String nodeName, SubscriptionType type) throws MoeraNodeException {
        var location = "/people/subscriptions";
        var params = new QueryParam[] {
            QueryParam.of("nodeName", nodeName),
            QueryParam.of("type", type)
        };
        var returnTypeRef = new TypeReference<SubscriptionInfo[]>() {};
        return call(location, params, "GET", null, returnTypeRef);
    }

    /**
     * Register a subscription to notifications from a particular node.
     *
     * @param subscription subscription
     * @return SubscriptionInfo
     */
    public SubscriptionInfo createSubscription(SubscriptionDescription subscription) throws MoeraNodeException {
        var location = "/people/subscriptions";
        var returnTypeRef = new TypeReference<SubscriptionInfo>() {};
        return call(location, null, "POST", subscription, returnTypeRef);
    }

    /**
     * Update the subscription's operations or set operations' overrides.
     *
     * @param id ID of the subscription
     * @param subscription subscription
     * @return SubscriptionInfo
     */
    public SubscriptionInfo updateSubscription(
        String id, SubscriptionOverride subscription
    ) throws MoeraNodeException {
        var location = String.format("/people/subscriptions/%s", ue(id));
        var returnTypeRef = new TypeReference<SubscriptionInfo>() {};
        return call(location, null, "PUT", subscription, returnTypeRef);
    }

    /**
     * Delete the subscription and return the updated information about the node that was subscribed to.
     *
     * @param id ID of the subscription
     * @return ContactInfo
     */
    public ContactInfo deleteSubscription(String id) throws MoeraNodeException {
        var location = String.format("/people/subscriptions/%s", ue(id));
        var returnTypeRef = new TypeReference<ContactInfo>() {};
        return call(location, null, "DELETE", null, returnTypeRef);
    }

    /**
     * Search for subscriptions by the given criteria.
     *
     * @param filter filter
     * @return SubscriptionInfo[]
     */
    public SubscriptionInfo[] searchSubscriptions(SubscriptionFilter filter) throws MoeraNodeException {
        var location = "/people/subscriptions/search";
        var returnTypeRef = new TypeReference<SubscriptionInfo[]>() {};
        return call(location, null, "POST", filter, returnTypeRef);
    }

    /**
     * Get the list of all existing tokens.
     *
     * @return TokenInfo[]
     */
    public TokenInfo[] getTokens() throws MoeraNodeException {
        var location = "/tokens";
        var returnTypeRef = new TypeReference<TokenInfo[]>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

    /**
     * Sign in and create a token.
     *
     * @param token token
     * @return TokenInfo
     */
    public TokenInfo createToken(TokenAttributes token) throws MoeraNodeException {
        var location = "/tokens";
        var returnTypeRef = new TypeReference<TokenInfo>() {};
        return call(location, null, "POST", token, returnTypeRef);
    }

    /**
     * Get information about the token.
     *
     * @param id ID of the token
     * @return TokenInfo
     */
    public TokenInfo getTokenInfo(String id) throws MoeraNodeException {
        var location = String.format("/tokens/%s", ue(id));
        var returnTypeRef = new TypeReference<TokenInfo>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

    /**
     * Update the name or permissions of the token. It is not possible to grant token additional permissions with this
     * request, but the granted permissions can be revoked.
     *
     * @param id ID of the token
     * @param update update
     * @return TokenInfo
     */
    public TokenInfo updateToken(String id, TokenUpdate update) throws MoeraNodeException {
        var location = String.format("/tokens/%s", ue(id));
        var returnTypeRef = new TypeReference<TokenInfo>() {};
        return call(location, null, "PUT", update, returnTypeRef);
    }

    /**
     * Delete the token.
     *
     * @param id ID of the token
     * @return Result
     */
    public Result deleteToken(String id) throws MoeraNodeException {
        var location = String.format("/tokens/%s", ue(id));
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, null, "DELETE", null, returnTypeRef);
    }

    /**
     * Get the general information about the user list given.
     *
     * @param name the name of the list
     * @return UserListInfo
     */
    public UserListInfo getUserListGeneral(String name) throws MoeraNodeException {
        var location = String.format("/user-lists/%s", ue(name));
        var returnTypeRef = new TypeReference<UserListInfo>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

    /**
     * Get a slice of the user list, delimited by the <code>before</code> or <code>after</code> moment and the given
     * <code>limit</code>. If neither <code>before</code> nor <code>after</code> are provided, the latest items are
     * returned. The node may decide to return fewer items than the given <code>limit</code>. The items are always
     * sorted by moment, descending.
     *
     * @param name the name of the list
     * @param after filter items created strongly after this moment
     * @param before filter items created at or before this moment
     * @param limit maximum number of items returned
     * @return UserListSliceInfo
     */
    public UserListSliceInfo getUserListSlice(
        String name, Long after, Long before, Integer limit
    ) throws MoeraNodeException {
        var location = String.format("/user-lists/%s/items", ue(name));
        var params = new QueryParam[] {
            QueryParam.of("after", after),
            QueryParam.of("before", before),
            QueryParam.of("limit", limit)
        };
        var returnTypeRef = new TypeReference<UserListSliceInfo>() {};
        return call(location, params, "GET", null, returnTypeRef);
    }

    /**
     * Get the information from the user list about the node given.
     *
     * @param name the name of the list
     * @param nodeName the node name to get information about
     * @return UserListItemInfo
     */
    public UserListItemInfo getUserListItem(String name, String nodeName) throws MoeraNodeException {
        var location = String.format("/user-lists/%s/items/%s", ue(name), ue(nodeName));
        var returnTypeRef = new TypeReference<UserListItemInfo>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

    /**
     * Add a node to the user list.
     *
     * @param name the name of the list
     * @param item item
     * @return UserListItemInfo
     */
    public UserListItemInfo createUserListItem(String name, UserListItemAttributes item) throws MoeraNodeException {
        var location = String.format("/user-lists/%s/items", ue(name));
        var returnTypeRef = new TypeReference<UserListItemInfo>() {};
        return call(location, null, "POST", item, returnTypeRef);
    }

    /**
     * Delete a node from the user list
     *
     * @param name the name of the list
     * @param nodeName the node name to delete
     * @return Result
     */
    public Result deleteUserListItem(String name, String nodeName) throws MoeraNodeException {
        var location = String.format("/user-lists/%s/items/%s", ue(name), ue(nodeName));
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, null, "DELETE", null, returnTypeRef);
    }

    /**
     * Search for visited nodes matching the search <code>query</code>. Every space-delimited word in the query must
     * match case-insensitively a beginning of the node's name or a beginning of any space-delimited word in the node's
     * full name. The order of words is not significant. <br><br> The node may decide to return fewer nodes than the
     * given <code>limit</code>. <br><br> The nodes are sorted by <i>social distance</i> from the node.
     *
     * @param query the search query
     * @param limit maximum number of nodes returned
     * @return SearchNodeInfo[]
     */
    public SearchNodeInfo[] getVisitedNodes(String query, Integer limit) throws MoeraNodeException {
        var location = "/people/visited";
        var params = new QueryParam[] {
            QueryParam.of("query", query),
            QueryParam.of("limit", limit)
        };
        var returnTypeRef = new TypeReference<SearchNodeInfo[]>() {};
        return call(location, params, "GET", null, returnTypeRef);
    }

    /**
     * Record a visit to the node.
     *
     * @param node node
     * @return Result
     */
    public Result recordVisitedNode(VisitedNodeAttributes node) throws MoeraNodeException {
        var location = "/people/visited";
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, null, "POST", node, returnTypeRef);
    }

    /**
     * Delete all visits to the node.
     *
     * @param nodeName name of the visited node
     * @return Result
     */
    public Result deleteVisitedNode(String nodeName) throws MoeraNodeException {
        var location = String.format("/people/visited/%s", ue(nodeName));
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, null, "DELETE", null, returnTypeRef);
    }

    /**
     * Record a visit to a posting, comment or media.
     *
     * @param visit visit
     * @return Result
     */
    public Result recordVisit(VisitDetails visit) throws MoeraNodeException {
        var location = "/visits";
        var returnTypeRef = new TypeReference<Result>() {};
        return call(location, null, "POST", visit, returnTypeRef);
    }

    /**
     * Get brief information about the node.
     *
     * @return WhoAmI
     */
    public WhoAmI whoAmI() throws MoeraNodeException {
        var location = "/whoami";
        var returnTypeRef = new TypeReference<WhoAmI>() {};
        return call(location, null, "GET", null, returnTypeRef);
    }

}
