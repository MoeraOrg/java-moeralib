package org.moera.lib.node.types;

// This file is generated

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ReadLaterInfo extends Structure implements Cloneable {

    private String storyId;
    private Long moment;
    private long savedAt;

    /**
     * Retrieves ID of the original story in <code>read-later</code>, omitted if it has been deleted.
     *
     * @return the value
     */
    public String getStoryId() {
        return storyId;
    }

    /**
     * Sets ID of the original story in <code>read-later</code>, omitted if it has been deleted.
     *
     * @param storyId the value to be set
     */
    public void setStoryId(String storyId) {
        this.storyId = storyId;
    }

    /**
     * Retrieves current moment of the original story in <code>read-later</code>, omitted if it has been deleted.
     *
     * @return the value
     */
    public Long getMoment() {
        return moment;
    }

    /**
     * Sets current moment of the original story in <code>read-later</code>, omitted if it has been deleted.
     *
     * @param moment the value to be set
     */
    public void setMoment(Long moment) {
        this.moment = moment;
    }

    /**
     * Retrieves publication timestamp of the original story in <code>read-later</code>.
     *
     * @return the value
     */
    public long getSavedAt() {
        return savedAt;
    }

    /**
     * Sets publication timestamp of the original story in <code>read-later</code>.
     *
     * @param savedAt the value to be set
     */
    public void setSavedAt(long savedAt) {
        this.savedAt = savedAt;
    }

    /**
     * Creates and returns a copy of this {@code ReadLaterInfo} object.
     *
     * @return a clone of this instance
     */
    @Override
    public ReadLaterInfo clone() {
        try {
            return (ReadLaterInfo) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new IllegalArgumentException("Must implement Cloneable", e);
        }
    }

}
