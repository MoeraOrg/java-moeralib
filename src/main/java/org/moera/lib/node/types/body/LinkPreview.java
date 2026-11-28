package org.moera.lib.node.types.body;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

import org.moera.lib.node.types.AvatarImage;

/**
 * Represents a preview of a link with various attributes such as site name, URL, title,
 * description, and image hash.
 * <p>
 * The {@code LinkPreview} object maintains a reference to its parent {@code Body}
 * and invokes updates to the parent whenever any of its properties are modified.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class LinkPreview {

    @JsonIgnore
    private Body parent;

    private String siteName;
    private String url;
    private String title;
    private String description;
    private String imageHash;
    private Long publishedAt;
    private String ownerName;
    private String ownerFullName;
    private String ownerSourceUri;
    private String ownerGender;
    private AvatarImage ownerAvatar;

    /**
     * Sets the parent {@code Body} instance for the current {@code LinkPreview}.
     * This allows the {@code LinkPreview} to reference and notify its parent
     * about modifications when its properties are updated.
     *
     * @param parent the {@code Body} instance to set as the parent
     */
    public void setParent(Body parent) {
        this.parent = parent;
    }

    /**
     * Retrieves the name of the site associated with the link preview.
     *
     * @return the site name, or {@code null} if the site name is not set
     */
    public String getSiteName() {
        return siteName;
    }

    /**
     * Sets the name of the site associated with the link preview.
     *
     * @param siteName the name of the site to set
     */
    public void setSiteName(String siteName) {
        this.siteName = siteName;
        modified();
    }

    /**
     * Retrieves the URL associated with the link preview.
     *
     * @return the URL, or {@code null} if the URL is not set
     */
    public String getUrl() {
        return url;
    }

    /**
     * Updates the URL associated with the link preview.
     *
     * @param url the new URL to be set as the link preview's URL
     */
    public void setUrl(String url) {
        this.url = url;
        modified();
    }

    /**
     * Retrieves the title of the link preview.
     *
     * @return the title, or {@code null} if the title is not set
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the title of the link preview.
     *
     * @param title the title to set
     */
    public void setTitle(String title) {
        this.title = title;
        modified();
    }

    /**
     * Retrieves the description associated with the link preview.
     *
     * @return the description as a string, or {@code null} if no description is set
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the description of the link preview.
     *
     * @param description the description to be set
     */
    public void setDescription(String description) {
        this.description = description;
        modified();
    }

    /**
     * Retrieves the hash of the associated image.
     *
     * @return the image hash
     */
    public String getImageHash() {
        return imageHash;
    }

    /**
     * Sets the hash of the image associated with the link preview.
     *
     * @param imageHash the hash of the image to be set
     */
    public void setImageHash(String imageHash) {
        this.imageHash = imageHash;
        modified();
    }

    /**
     * Retrieves timestamp of the page publication time
     *
     * @return the timestamp
     */
    public Long getPublishedAt() {
        return publishedAt;
    }

    /**
     * Sets timestamp of the page publication time
     *
     * @param publishedAt the timestamp to be set
     */
    public void setPublishedAt(Long publishedAt) {
        this.publishedAt = publishedAt;
    }

    /**
     * Returns the node name of the posting's owner, used only when the URL points to a Moera posting.
     *
     * @return the node name of the posting's owner, or {@code null} if not set
     */
    public String getOwnerName() {
        return ownerName;
    }

    /**
     * Sets the node name of the posting's owner, used only when the URL points to a Moera posting.
     *
     * @param ownerName the node name of the posting's owner
     */
    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
        modified();
    }

    /**
     * Returns the full name of the posting's owner, used only when the URL points to a Moera posting.
     *
     * @return the full name of the posting's owner, or {@code null} if not set
     */
    public String getOwnerFullName() {
        return ownerFullName;
    }

    /**
     * Sets the full name of the posting's owner, used only when the URL points to a Moera posting.
     *
     * @param ownerFullName the full name of the posting's owner
     */
    public void setOwnerFullName(String ownerFullName) {
        this.ownerFullName = ownerFullName;
        modified();
    }

    /**
     * Returns the source URI of the posting's owner identity, used only when the URL points to a Moera posting.
     *
     * @return the source URI of the posting's owner identity, or {@code null} if not set
     */
    public String getOwnerSourceUri() {
        return ownerSourceUri;
    }

    /**
     * Sets the source URI of the posting's owner identity, used only when the URL points to a Moera posting.
     *
     * @param ownerSourceUri the source URI of the posting's owner identity
     */
    public void setOwnerSourceUri(String ownerSourceUri) {
        this.ownerSourceUri = ownerSourceUri;
        modified();
    }

    /**
     * Returns the gender of the posting's owner, used only when the URL points to a Moera posting.
     *
     * @return the gender of the posting's owner, or {@code null} if not set
     */
    public String getOwnerGender() {
        return ownerGender;
    }

    /**
     * Sets the gender of the posting's owner, used only when the URL points to a Moera posting.
     *
     * @param ownerGender the gender of the posting's owner
     */
    public void setOwnerGender(String ownerGender) {
        this.ownerGender = ownerGender;
        modified();
    }

    /**
     * Returns the avatar of the posting's owner, used only when the URL points to a Moera posting.
     * The avatar's {@code directPath} and {@code directPathExpiresAt} must not be used: they are volatile,
     * while this preview is part of the {@link Body} signed with the owner's key.
     *
     * @return the avatar of the posting's owner, or {@code null} if not set
     */
    public AvatarImage getOwnerAvatar() {
        return ownerAvatar;
    }

    /**
     * Sets the avatar of the posting's owner, used only when the URL points to a Moera posting.
     * The avatar's {@code directPath} and {@code directPathExpiresAt} must not be used: they are volatile,
     * while this preview is part of the {@link Body} signed with the owner's key.
     *
     * @param ownerAvatar the avatar of the posting's owner
     */
    public void setOwnerAvatar(AvatarImage ownerAvatar) {
        this.ownerAvatar = ownerAvatar;
        modified();
    }

    private void modified() {
        if (parent != null) {
            parent.modified();
        }
    }

}
