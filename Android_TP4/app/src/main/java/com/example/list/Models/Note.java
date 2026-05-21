package com.example.list.Models;

import java.io.Serializable;

public class Note implements Serializable {
   private String subject;
    private String mark;

    public Note(String subject, String mark) {
        this.subject = subject;
        this.mark = mark;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getMark() {
        return mark;
    }

    public void setMark(String mark) {
        this.mark = mark;
    }
}
