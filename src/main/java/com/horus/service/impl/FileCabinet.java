package com.horus.service.impl;

import com.horus.model.Folder;
import com.horus.model.MultiFolder;
import com.horus.service.Cabinet;

import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

/**
 * Implementation of file cabinet
 */
public class FileCabinet implements Cabinet {

    private final List<Folder> folders;

    public FileCabinet(List<Folder> folders) {
        this.folders = folders;
    }

    @Override
    public Optional<Folder> findFolderByName(String name) {
        return folders.stream()
                .flatMap(FileCabinet::flattenFolders)
                .filter(f -> name.equals(f.name()))
                .findAny();
    }

    @Override
    public List<Folder> findFoldersBySize(String size) {
        return folders.stream()
                .flatMap(FileCabinet::flattenFolders)
                .filter(f -> size.equals(f.size()))
                .toList();
    }

    @Override
    public int count() {
        long size = folders.stream()
                .flatMap(FileCabinet::flattenFolders)
                .count();

        if (size > Integer.MAX_VALUE) {
            throw new ArithmeticException("The Cabinet is VAST. Volume exceeds 32-bit registration limits.");
        }

        return (int) size;
    }

    private static Stream<Folder> flattenFolders(Folder folder) {
        if (folder instanceof MultiFolder multiFolder) {
            return Stream.concat(
                    Stream.of(multiFolder),
                    multiFolder.getFolders().stream()
                            .flatMap(FileCabinet::flattenFolders)
            );
        }
        return Stream.of(folder);
    }
}
