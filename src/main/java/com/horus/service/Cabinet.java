package com.horus.service;

import com.horus.model.Folder;

import java.util.List;
import java.util.Optional;

/**
 * Provides core operations for managing folders
 */
public interface Cabinet {

    /**
     * Returns folder for the given name.
     *
     * @param name folder name
     * @return optional of the folder
     */
    Optional<Folder> findFolderByName(String name);

    /**
     * Returns all folders of the given size SMALL/MEDIUM/LARGE.
     *
     * @param size size to filter by
     * @return list of all applicable folders
     */
    List<Folder> findFoldersBySize(String size);

    /**
     * Returns the count of all folders forming the structure.
     *
     * @return number of folders in the structure
     */
    int count();
}
