/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ou.quizapp_mssv;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author admin
 */
public class Question implements Cloneable {
    private int id;
    private String content;
    private String hint;
    private String level;
    private String image;
    private List<Choice> choices;

    public Question(int id, String content, String hint, String level,
            String image, List<Choice> choices) {
        this.id = id;
        this.content = content;
        this.hint = hint;
        this.level = level;
        this.image = image;
        this.choices = choices;
    }  

    @Override
    protected Object clone() {
        try {
            Question copy = (Question) super.clone();
            copy.choices = new ArrayList<>(this.choices);
            return copy;
        } catch (CloneNotSupportedException ex) {
            Logger.getLogger(Question.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }   
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getHint() {
        return hint;
    }

    public void setHint(String hint) {
        this.hint = hint;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public List<Choice> getChoices() {
        return choices;
    }

    public void setChoices(List<Choice> choices) {
        this.choices = choices;
    }
    
    
}
