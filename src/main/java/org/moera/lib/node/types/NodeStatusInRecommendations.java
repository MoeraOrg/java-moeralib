package org.moera.lib.node.types;

// This file is generated

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class NodeStatusInRecommendations extends Structure implements Cloneable {

    private boolean excluded;

    /**
     * Retrieves whether the client has excluded content from the node from recommendations.
     *
     * @return the value
     */
    public boolean isExcluded() {
        return excluded;
    }

    /**
     * Sets whether the client has excluded content from the node from recommendations.
     *
     * @param excluded the value to be set
     */
    public void setExcluded(boolean excluded) {
        this.excluded = excluded;
    }

    /**
     * Creates and returns a copy of this {@code NodeStatusInRecommendations} object.
     *
     * @return a clone of this instance
     */
    @Override
    public NodeStatusInRecommendations clone() {
        try {
            return (NodeStatusInRecommendations) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new IllegalArgumentException("Must implement Cloneable", e);
        }
    }

}
