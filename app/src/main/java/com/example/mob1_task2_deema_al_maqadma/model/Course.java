package com.example.mob1_task2_deema_al_maqadma.model;

public class Course {
    private final String name;
    private final int count;
    private final int imageResId;

    public Course(String name, int count, int imageResId) {
        this.name = name;
        this.count = count;
        this.imageResId = imageResId;
    }

    public String getName() { return name; }
    public int getCount() { return count; }
    public int getImageResId() { return imageResId; }
}