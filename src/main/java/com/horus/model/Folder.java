package com.horus.model;

/**
 * Represents a simple folder.
 */
public interface Folder {

    /**
     * Retrieves the name of this folder.
     *
     * @return the name of the folder
     */
    String name();

    /**
     * Retrieves the size category of the folder (e.g., SMALL, MEDIUM, LARGE).
     *
     * @return folder size category
     */
    String size();
}
