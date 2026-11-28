package org.moera.lib.node.types.notifications;

// This file is generated

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.moera.lib.node.types.StoryType;
import org.moera.lib.node.types.validate.ValidationUtil;
import org.moera.lib.util.LogUtil;

/**
 * A new story has been added to a feed the receiver is subscribed to.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class StoryAddedNotification extends SubscriberNotification {

    private String storyId;
    private String feedName;
    private StoryType storyType;
    private String postingId;
    private String remoteNodeName;
    private String remotePostingId;

    public StoryAddedNotification() {
        super(NotificationType.STORY_ADDED);
    }

    /**
     * Retrieves ID of the story on the sending node.
     *
     * @return the value
     */
    public String getStoryId() {
        return storyId;
    }

    /**
     * Sets ID of the story on the sending node.
     *
     * @param storyId the value to be set
     */
    public void setStoryId(String storyId) {
        this.storyId = storyId;
    }

    /**
     * Retrieves name of the feed on the sending node.
     *
     * @return the value
     */
    public String getFeedName() {
        return feedName;
    }

    /**
     * Sets name of the feed on the sending node.
     *
     * @param feedName the value to be set
     */
    public void setFeedName(String feedName) {
        this.feedName = feedName;
    }

    /**
     * Retrieves type of the story.
     *
     * @return the value
     */
    public StoryType getStoryType() {
        return storyType;
    }

    /**
     * Sets type of the story.
     *
     * @param storyType the value to be set
     */
    public void setStoryType(StoryType storyType) {
        this.storyType = storyType;
    }

    /**
     * Retrieves ID of the posting on the sending node, if the story is related to a posting.
     *
     * @return the value
     */
    public String getPostingId() {
        return postingId;
    }

    /**
     * Sets ID of the posting on the sending node, if the story is related to a posting.
     *
     * @param postingId the value to be set
     */
    public void setPostingId(String postingId) {
        this.postingId = postingId;
    }

    /**
     * Retrieves name of the remote node mentioned in the story, if any.
     *
     * @return the value
     */
    public String getRemoteNodeName() {
        return remoteNodeName;
    }

    /**
     * Sets name of the remote node mentioned in the story, if any.
     *
     * @param remoteNodeName the value to be set
     */
    public void setRemoteNodeName(String remoteNodeName) {
        this.remoteNodeName = remoteNodeName;
    }

    /**
     * Retrieves ID of the posting on the remote node mentioned in the story, if any.
     *
     * @return the value
     */
    public String getRemotePostingId() {
        return remotePostingId;
    }

    /**
     * Sets ID of the posting on the remote node mentioned in the story, if any.
     *
     * @param remotePostingId the value to be set
     */
    public void setRemotePostingId(String remotePostingId) {
        this.remotePostingId = remotePostingId;
    }

    @Override
    public void validate() {
        super.validate();
        ValidationUtil.maxSize(storyId, 40, "story.story-id.wrong-size");
        ValidationUtil.maxSize(feedName, 63, "story.feed-name.wrong-size");
        ValidationUtil.maxSize(postingId, 40, "story.posting-id.wrong-size");
        ValidationUtil.maxSize(remoteNodeName, 135, "story.remote-node-name.wrong-size");
        ValidationUtil.maxSize(remotePostingId, 40, "story.remote-posting-id.wrong-size");
    }

    @Override
    public void logParameters(List<LogPair> parameters) {
        super.logParameters(parameters);
        parameters.add(LogPair.of("storyId", LogUtil.format(storyId)));
        parameters.add(LogPair.of("feedName", LogUtil.format(feedName)));
        parameters.add(LogPair.of("storyType", LogUtil.format(storyType.toString())));
        parameters.add(LogPair.of("postingId", LogUtil.format(postingId)));
        parameters.add(LogPair.of("remoteNodeName", LogUtil.format(remoteNodeName)));
        parameters.add(LogPair.of("remotePostingId", LogUtil.format(remotePostingId)));
    }

}
