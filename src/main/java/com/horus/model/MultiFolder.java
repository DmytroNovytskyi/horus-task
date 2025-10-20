package com.horus.model;

import java.util.List;

/**
 * Represents a specialized type of Folder that contains other Folders.
 */
public interface MultiFolder extends Folder {

    /**
     * Retrieves the list of folders within this MultiFolder.
     *
     * @return A list of nested Folder objects.
     */
    List<Folder> getFolders();
}
