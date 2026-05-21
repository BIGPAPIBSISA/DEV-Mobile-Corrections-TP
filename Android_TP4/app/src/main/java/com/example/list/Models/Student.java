package com.example.list.Models;

import java.io.Serializable;
import java.util.List;

public class Student implements Serializable {
    private  String nom ;
    private List<Note> notes;

    public Student(String nom, List<Note> notes) {
        this.nom = nom;
        this.notes = notes;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public List<Note> getNotes() {
        return notes;
    }

    public void setNotes(List<Note> notes) {
        this.notes = notes;
    }
}
