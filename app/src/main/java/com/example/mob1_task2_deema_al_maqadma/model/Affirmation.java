package com.example.mob1_task2_deema_al_maqadma.model;

public class Affirmation {
    private final String text;
    private final int imageResId;

    public Affirmation(String text, int imageResId) {
        this.text = text;
        this.imageResId = imageResId;
    }

    public String getText() { return text; }
    public int getImageResId() { return imageResId; }
}