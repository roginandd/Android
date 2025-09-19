package com.example.recyclerview;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class StudentHolder extends RecyclerView.ViewHolder {
    private ImageView image;
    private TextView name;
    private TextView yearLevel;


    public TextView getYearLevel() {
        return yearLevel;
    }

    public void setYearLevel(TextView yearLevel) {
        this.yearLevel = yearLevel;
    }

    public TextView getName() {
        return name;
    }

    public void setName(TextView name) {
        this.name = name;
    }

    public ImageView getImage() {
        return image;
    }

    public void setImage(ImageView image) {
        this.image = image;
    }

    public StudentHolder(@NonNull View itemView) {
        super(itemView);
        image = itemView.findViewById(R.id.imageId);
        name = itemView.findViewById(R.id.textNameId);
        yearLevel = itemView.findViewById(R.id.description);
    }
}
