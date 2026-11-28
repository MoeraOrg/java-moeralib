package org.moera.lib.node.types.notifications;

// This file is generated

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.moera.lib.node.types.SharingType;
import org.moera.lib.node.types.SheriffMark;
import org.moera.lib.node.types.validate.ValidationUtil;
import org.moera.lib.util.LogUtil;

/**
 * A remote node shared a posting owned by the receiving node. A story is identified by its ID; feed name and story
 * moment do not participate in deduplication.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PostingSharedNotification extends Notification {

    private SharingType sharingType;
    private String postingId;
    private String postingRevisionId;
    private String remoteFeedName;
    private String remoteStoryId;
    private Long remoteStoryMoment;
    private String remotePostingId;
    private String remotePostingOwnerName;
    private String remotePostingOwnerFullName;
    private String remotePostingOwnerSourceUri;
    private String remotePostingOwnerGender;
    private String remotePostingHeading;
    private List<String> remotePostingSheriffs;
    private List<SheriffMark> remotePostingSheriffMarks;

    public PostingSharedNotification() {
        super(NotificationType.POSTING_SHARED);
    }

    /**
     * Retrieves type of sharing.
     *
     * @return the value
     */
    public SharingType getSharingType() {
        return sharingType;
    }

    /**
     * Sets type of sharing.
     *
     * @param sharingType the value to be set
     */
    public void setSharingType(SharingType sharingType) {
        this.sharingType = sharingType;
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
     * Retrieves ID of the shared revision on the receiving node.
     *
     * @return the value
     */
    public String getPostingRevisionId() {
        return postingRevisionId;
    }

    /**
     * Sets ID of the shared revision on the receiving node.
     *
     * @param postingRevisionId the value to be set
     */
    public void setPostingRevisionId(String postingRevisionId) {
        this.postingRevisionId = postingRevisionId;
    }

    /**
     * Retrieves sharing feed on the sending node; required together with story ID and moment.
     *
     * @return the value
     */
    public String getRemoteFeedName() {
        return remoteFeedName;
    }

    /**
     * Sets sharing feed on the sending node; required together with story ID and moment.
     *
     * @param remoteFeedName the value to be set
     */
    public void setRemoteFeedName(String remoteFeedName) {
        this.remoteFeedName = remoteFeedName;
    }

    /**
     * Retrieves sharing story ID on the sending node; required together with feed name and moment.
     *
     * @return the value
     */
    public String getRemoteStoryId() {
        return remoteStoryId;
    }

    /**
     * Sets sharing story ID on the sending node; required together with feed name and moment.
     *
     * @param remoteStoryId the value to be set
     */
    public void setRemoteStoryId(String remoteStoryId) {
        this.remoteStoryId = remoteStoryId;
    }

    /**
     * Retrieves sharing story moment on the sending node; required together with feed name and story ID.
     *
     * @return the value
     */
    public Long getRemoteStoryMoment() {
        return remoteStoryMoment;
    }

    /**
     * Sets sharing story moment on the sending node; required together with feed name and story ID.
     *
     * @param remoteStoryMoment the value to be set
     */
    public void setRemoteStoryMoment(Long remoteStoryMoment) {
        this.remoteStoryMoment = remoteStoryMoment;
    }

    /**
     * Retrieves sharing posting ID on the sending node; required unless a complete story reference is provided.
     *
     * @return the value
     */
    public String getRemotePostingId() {
        return remotePostingId;
    }

    /**
     * Sets sharing posting ID on the sending node; required unless a complete story reference is provided.
     *
     * @param remotePostingId the value to be set
     */
    public void setRemotePostingId(String remotePostingId) {
        this.remotePostingId = remotePostingId;
    }

    /**
     * Retrieves name of the referring posting's owner.
     *
     * @return the value
     */
    public String getRemotePostingOwnerName() {
        return remotePostingOwnerName;
    }

    /**
     * Sets name of the referring posting's owner.
     *
     * @param remotePostingOwnerName the value to be set
     */
    public void setRemotePostingOwnerName(String remotePostingOwnerName) {
        this.remotePostingOwnerName = remotePostingOwnerName;
    }

    /**
     * Retrieves full name of the referring posting's owner.
     *
     * @return the value
     */
    public String getRemotePostingOwnerFullName() {
        return remotePostingOwnerFullName;
    }

    /**
     * Sets full name of the referring posting's owner.
     *
     * @param remotePostingOwnerFullName the value to be set
     */
    public void setRemotePostingOwnerFullName(String remotePostingOwnerFullName) {
        this.remotePostingOwnerFullName = remotePostingOwnerFullName;
    }

    /**
     * Retrieves source URI of the referring posting owner's node identity.
     *
     * @return the value
     */
    public String getRemotePostingOwnerSourceUri() {
        return remotePostingOwnerSourceUri;
    }

    /**
     * Sets source URI of the referring posting owner's node identity.
     *
     * @param remotePostingOwnerSourceUri the value to be set
     */
    public void setRemotePostingOwnerSourceUri(String remotePostingOwnerSourceUri) {
        this.remotePostingOwnerSourceUri = remotePostingOwnerSourceUri;
    }

    /**
     * Retrieves gender of the referring posting's owner.
     *
     * @return the value
     */
    public String getRemotePostingOwnerGender() {
        return remotePostingOwnerGender;
    }

    /**
     * Sets gender of the referring posting's owner.
     *
     * @param remotePostingOwnerGender the value to be set
     */
    public void setRemotePostingOwnerGender(String remotePostingOwnerGender) {
        this.remotePostingOwnerGender = remotePostingOwnerGender;
    }

    /**
     * Retrieves heading of the referring posting.
     *
     * @return the value
     */
    public String getRemotePostingHeading() {
        return remotePostingHeading;
    }

    /**
     * Sets heading of the referring posting.
     *
     * @param remotePostingHeading the value to be set
     */
    public void setRemotePostingHeading(String remotePostingHeading) {
        this.remotePostingHeading = remotePostingHeading;
    }

    /**
     * Retrieves list of sheriffs supervising the referring posting.
     *
     * @return the value
     */
    public List<String> getRemotePostingSheriffs() {
        return remotePostingSheriffs;
    }

    /**
     * Sets list of sheriffs supervising the referring posting.
     *
     * @param remotePostingSheriffs the value to be set
     */
    public void setRemotePostingSheriffs(List<String> remotePostingSheriffs) {
        this.remotePostingSheriffs = remotePostingSheriffs;
    }

    /**
     * Retrieves list of sheriff marks on the referring posting.
     *
     * @return the value
     */
    public List<SheriffMark> getRemotePostingSheriffMarks() {
        return remotePostingSheriffMarks;
    }

    /**
     * Sets list of sheriff marks on the referring posting.
     *
     * @param remotePostingSheriffMarks the value to be set
     */
    public void setRemotePostingSheriffMarks(List<SheriffMark> remotePostingSheriffMarks) {
        this.remotePostingSheriffMarks = remotePostingSheriffMarks;
    }

    @Override
    public void validate() {
        super.validate();
        ValidationUtil.notNull(sharingType, "sharing.sharing-type.missing");
        ValidationUtil.notNull(postingId, "sharing.posting-id.missing");
        ValidationUtil.maxSize(postingId, 40, "sharing.posting-id.wrong-size");
        ValidationUtil.maxSize(postingRevisionId, 40, "sharing.posting-revision-id.wrong-size");
        ValidationUtil.maxSize(remoteFeedName, 63, "sharing.feed-name.wrong-size");
        ValidationUtil.maxSize(remoteStoryId, 40, "sharing.story-id.wrong-size");
        ValidationUtil.maxSize(remotePostingId, 40, "sharing.remote-posting-id.wrong-size");
        ValidationUtil.maxSize(remotePostingOwnerName, 135, "sharing.remote-posting-owner-name.wrong-size");
        ValidationUtil.maxSize(remotePostingOwnerFullName, 96, "sharing.remote-posting-owner-full-name.wrong-size");
        ValidationUtil.maxSize(remotePostingOwnerSourceUri, 1024, "sharing.remote-posting-owner-source-uri.wrong-size");
        ValidationUtil.maxSize(remotePostingOwnerGender, 31, "sharing.remote-posting-owner-gender.wrong-size");
        ValidationUtil.maxSize(remotePostingHeading, 255, "sharing.remote-posting-heading.wrong-size");
    }

    @Override
    public void logParameters(List<LogPair> parameters) {
        super.logParameters(parameters);
        parameters.add(LogPair.of("postingId", LogUtil.format(postingId)));
        parameters.add(LogPair.of("remotePostingOwnerName", LogUtil.format(remotePostingOwnerName)));
        parameters.add(LogPair.of("remotePostingHeading", LogUtil.format(remotePostingHeading)));
    }

}
