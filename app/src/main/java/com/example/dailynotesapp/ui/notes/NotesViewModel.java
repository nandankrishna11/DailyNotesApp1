package com.example.dailynotesapp.ui.notes;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;

import com.example.dailynotesapp.data.Note;
import com.example.dailynotesapp.data.NoteRepository;

import java.util.List;

public class NotesViewModel extends AndroidViewModel {

    private final NoteRepository repository;
    private final MutableLiveData<String> searchQuery = new MutableLiveData<>("");
    private final LiveData<List<Note>> filteredNotes;

    public NotesViewModel(@NonNull Application application) {
        super(application);
        repository = new NoteRepository(application);
        
        filteredNotes = Transformations.switchMap(searchQuery, query -> {
            if (query == null || query.isEmpty()) {
                return repository.getAllNotes();
            } else {
                return repository.searchNotes(query);
            }
        });
    }

    public LiveData<List<Note>> getFilteredNotes() {
        return filteredNotes;
    }

    public void setSearchQuery(String query) {
        searchQuery.setValue(query);
    }

    public void insert(Note note) {
        repository.insert(note);
    }

    public void delete(Note note) {
        repository.delete(note);
    }
}
