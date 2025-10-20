package com.horus.model.impl;

import com.horus.model.Folder;
import com.horus.model.MultiFolder;

import java.util.List;
import java.util.Objects;

public class MultiFolderImpl implements MultiFolder {

    private final String name;
    private final String size;
    private final List<Folder> folders;

    public MultiFolderImpl(String name, String size, List<Folder> folders) {
        this.name = name;
        this.size = size;
        this.folders = folders;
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
    public List<Folder> getFolders() {
        return folders;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof MultiFolderImpl that)) return false;
        return Objects.equals(name, that.name)
                && Objects.equals(size, that.size)
                && Objects.equals(folders, that.folders);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, size, folders);
    }

    @Override
    public String toString() {
        return "{name=" + name + ", size=" + size + ", folders=" + folders + "}";
    }
}
