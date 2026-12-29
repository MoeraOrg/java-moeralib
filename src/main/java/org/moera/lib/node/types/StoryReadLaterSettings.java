package org.moera.lib.node.types;

// This file is generated

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class StoryReadLaterSettings extends Structure implements Cloneable {

    private boolean enableReminders;

    /**
     * Retrieves whether the story is eligible for regular reminders in <code>news</code> according to the node's
     * reminder schedule. Enabled by default for stories in <code>read-later</code>
     * .
     *
     * @return the value
     */
    public boolean isEnableReminders() {
        return enableReminders;
    }

    /**
     * Sets whether the story is eligible for regular reminders in <code>news</code> according to the node's reminder
     * schedule. Enabled by default for stories in <code>read-later</code>
     * .
     *
     * @param enableReminders the value to be set
     */
    public void setEnableReminders(boolean enableReminders) {
        this.enableReminders = enableReminders;
    }

    /**
     * Creates and returns a copy of this {@code StoryReadLaterSettings} object.
     *
     * @return a clone of this instance
     */
    @Override
    public StoryReadLaterSettings clone() {
        try {
            return (StoryReadLaterSettings) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new IllegalArgumentException("Must implement Cloneable", e);
        }
    }

}
