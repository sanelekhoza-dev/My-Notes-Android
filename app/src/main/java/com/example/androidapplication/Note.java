package com.example.androidapplication;

import androidx.annotation.NonNull;

// Note.java
public class Note {
    private String content;

    public Note(String content) {
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    @NonNull
    @Override
    public String toString() {
        return content; // This will be displayed in the ListView
    }

    public void setContent(String content) {
        this.content = content;
    }
}