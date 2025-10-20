package com.horus.service.impl;

import com.horus.model.Folder;
import com.horus.model.impl.FolderImpl;
import com.horus.model.impl.MultiFolderImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class FileCabinetTest {

    private FileCabinet fileCabinet;

    @BeforeEach
    public void setUp() {
        fileCabinet = new FileCabinet(List.of(
                new FolderImpl("TEST1", "LARGE"),
                new MultiFolderImpl("TEST2", "LARGE", List.of(
                        new FolderImpl("TEST3", "SMALL"),
                        new FolderImpl("TEST4", "SMALL"),
                        new MultiFolderImpl("TEST5", "LARGE", List.of(
                                new FolderImpl("TEST6", "MEDIUM"),
                                new FolderImpl("TEST7", "MEDIUM")
                        ))
                )),
                new FolderImpl("TEST8", "SMALL")
        ));
    }

    @Test
    public void givenValidName_whenFindFolderByName_thenReturnCorrectFolder() {
        Optional<Folder> folderOptional = fileCabinet.findFolderByName("TEST6");

        assertTrue(folderOptional.isPresent());
        assertEquals(folderOptional.get().name(), "TEST6");
    }

    @Test
    public void givenInvalidName_whenFindFolderByName_thenReturnOptionalEmpty() {
        Optional<Folder> folderOptional = fileCabinet.findFolderByName("TEST0");

        assertFalse(folderOptional.isPresent());
    }

    @Test
    public void givenPresentSize_whenFindFoldersBySize_thenReturnValidList() {
        List<Folder> folders = fileCabinet.findFoldersBySize("MEDIUM");

        assertEquals(folders.size(), 2);
        for (Folder folder : folders) {
            assertEquals("MEDIUM", folder.size());
        }
    }

    @Test
    public void givenNotPresentSize_whenFindFoldersBySize_thenReturnEmptyList() {
        List<Folder> folders = fileCabinet.findFoldersBySize("UNKNOWN");

        assertTrue(folders.isEmpty());
    }

    @Test
    public void givenFilledCabinet_whenCount_thenReturnValidFolderCount() {
        int count = fileCabinet.count();

        assertEquals(count, 8);
    }
}
