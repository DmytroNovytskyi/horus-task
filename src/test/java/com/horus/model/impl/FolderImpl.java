package com.horus.model.impl;

import com.horus.model.Folder;

import java.util.Objects;

public class FolderImpl implements Folder {

    private final String name;
    private final String size;

    public FolderImpl(String name, String size) {
        this.name = name;
        this.size = size;
    }

    @Override
    public String name() {
        return name;
    }

    @Override
    public String size() {
        return size;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof FolderImpl folder)) return false;
        return Objects.equals(name, folder.name) && Objects.equals(size, folder.size);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, size);
    }

    @Override
    public String toString() {
        return "{name=" + name + ", size=" + size + "}";
    }
}
