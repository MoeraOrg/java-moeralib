package org.moera.lib.node.types;

// This file is generated

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.moera.lib.node.types.validate.ValidationUtil;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class FeedPopulation extends Structure implements Cloneable {

    private List<String> languages;

    /**
     * Retrieves ISO 639-1 language codes for recommended posts.
     *
     * @return the value
     */
    public List<String> getLanguages() {
        return languages;
    }

    /**
     * Sets ISO 639-1 language codes for recommended posts.
     *
     * @param languages the value to be set
     */
    public void setLanguages(List<String> languages) {
        this.languages = languages;
    }

    @Override
    public void validate() {
        super.validate();
        ValidationUtil.notNull(languages, "feed-population.languages.missing");
    }

    /**
     * Creates and returns a copy of this {@code FeedPopulation} object.
     *
     * @return a clone of this instance
     */
    @Override
    public FeedPopulation clone() {
        try {
            return (FeedPopulation) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new IllegalArgumentException("Must implement Cloneable", e);
        }
    }

}
