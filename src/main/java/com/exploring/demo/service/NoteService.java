package com.exploring.demo.service;

import com.exploring.demo.models.Note;

import java.util.List;

public interface NoteService {
    Note createNoteForUser(String username, String content);

    Note updateNoteForUser(Long noteId, String content, String username);

    void deleteNoteForUser(Long userId, String username);

    List<Note> getNotesForUser(String username);
}
