package org.moera.lib.node.types.notifications;

// This file is generated

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.moera.lib.node.types.validate.ValidationUtil;
import org.moera.lib.util.LogUtil;

/**
 * A republished story changed position on the sending node. The receiver updates the feed and moment of the existing
 * republication matching the original posting, sender, revision, remote story ID, and remote posting ID. Omitted
 * identifiers match absent values. If the sharing has already been removed, the update is ignored.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PostingSharingUpdatedNotification extends Notification {

    private String postingId;
    private String postingRevisionId;
    private String remoteFeedName;
    private String remoteStoryId;
    private Long remoteStoryMoment;
    private String remotePostingId;

    public PostingSharingUpdatedNotification() {
        super(NotificationType.POSTING_SHARING_UPDATED);
    }

    /**
     * Retrieves ID of the original posting on the receiving node.
     *
     * @return the value
     */
    public String getPostingId() {
        return postingId;
    }

    /**
     * Sets ID of the original posting on the receiving node.
     *
     * @param postingId the value to be set
     */
    public void setPostingId(String postingId) {
        this.postingId = postingId;
    }

    /**
     * Retrieves ID of the shared revision, if the republication refers to a specific revision.
     *
     * @return the value
     */
    public String getPostingRevisionId() {
        return postingRevisionId;
    }

    /**
     * Sets ID of the shared revision, if the republication refers to a specific revision.
     *
     * @param postingRevisionId the value to be set
     */
    public void setPostingRevisionId(String postingRevisionId) {
        this.postingRevisionId = postingRevisionId;
    }

    /**
     * Retrieves name of the feed containing the story on the sending node.
     *
     * @return the value
     */
    public String getRemoteFeedName() {
        return remoteFeedName;
    }

    /**
     * Sets name of the feed containing the story on the sending node.
     *
     * @param remoteFeedName the value to be set
     */
    public void setRemoteFeedName(String remoteFeedName) {
        this.remoteFeedName = remoteFeedName;
    }

    /**
     * Retrieves ID of the republishing story on the sending node.
     *
     * @return the value
     */
    public String getRemoteStoryId() {
        return remoteStoryId;
    }

    /**
     * Sets ID of the republishing story on the sending node.
     *
     * @param remoteStoryId the value to be set
     */
    public void setRemoteStoryId(String remoteStoryId) {
        this.remoteStoryId = remoteStoryId;
    }

    /**
     * Retrieves required new moment of the story in the sending node's feed.
     *
     * @return the value
     */
    public Long getRemoteStoryMoment() {
        return remoteStoryMoment;
    }

    /**
     * Sets required new moment of the story in the sending node's feed.
     *
     * @param remoteStoryMoment the value to be set
     */
    public void setRemoteStoryMoment(Long remoteStoryMoment) {
        this.remoteStoryMoment = remoteStoryMoment;
    }

    /**
     * Retrieves ID of the posting on the sending node, if present in the original sharing.
     *
     * @return the value
     */
    public String getRemotePostingId() {
        return remotePostingId;
    }

    /**
     * Sets ID of the posting on the sending node, if present in the original sharing.
     *
     * @param remotePostingId the value to be set
     */
    public void setRemotePostingId(String remotePostingId) {
        this.remotePostingId = remotePostingId;
    }

    @Override
    public void validate() {
        super.validate();
        ValidationUtil.notBlank(postingId, "sharing.posting-id.missing");
        ValidationUtil.maxSize(postingId, 40, "sharing.posting-id.wrong-size");
        ValidationUtil.maxSize(postingRevisionId, 40, "sharing.posting-revision-id.wrong-size");
        ValidationUtil.notBlank(remoteFeedName, "sharing.remote-feed-name.missing");
        ValidationUtil.maxSize(remoteFeedName, 63, "sharing.feed-name.wrong-size");
        ValidationUtil.notBlank(remoteStoryId, "sharing.remote-story-id.missing");
        ValidationUtil.maxSize(remoteStoryId, 40, "sharing.story-id.wrong-size");
        ValidationUtil.notNull(remoteStoryMoment, "sharing.remote-story-moment.missing");
        ValidationUtil.maxSize(remotePostingId, 40, "sharing.remote-posting-id.wrong-size");
    }

    @Override
    public void logParameters(List<LogPair> parameters) {
        super.logParameters(parameters);
        parameters.add(LogPair.of("postingId", LogUtil.format(postingId)));
        parameters.add(LogPair.of("remoteStoryId", LogUtil.format(remoteStoryId)));
    }

}
