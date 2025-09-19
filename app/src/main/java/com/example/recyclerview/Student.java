package com.example.recyclerview;

public class Student {
    private int imageId;
    private String name;
    private String yearLevel;

    public Student(int imageId, String name, String yearLevel) {
        this.imageId = imageId;
        this.name = name;
        this.yearLevel = yearLevel;
    }

    public int getImageId() {
        return imageId;
    }

    public void setImageId(int imageId) {
        this.imageId = imageId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getYearLevel() {
        return yearLevel;
    }

    public void setYearLevel(String yearLevel)  {
        this.yearLevel= yearLevel;
    }
}
