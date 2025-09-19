package com.example.recyclerview;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

public class AddMenu extends AppCompatActivity implements AdapterView.OnItemSelectedListener {
    Spinner spinner;
    Button saveButton;
    Button cancelButton;

    EditText studentName;

    EditText program;
    String[] yearLevels;

    String yearLevel;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_menu);

        yearLevels = getResources().getStringArray(R.array.year_lvl);
        studentName = findViewById(R.id.editTextText);
        program = findViewById(R.id.editTextText2);


        spinner = findViewById(R.id.spinner);
        saveButton = findViewById(R.id.button);
        cancelButton = findViewById(R.id.button2);

        saveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String nameInput = studentName.getText().toString().trim();
                String programInput = program.getText().toString().trim();
                String yearInput = spinner.getSelectedItem().toString();

                if (nameInput.isEmpty() || programInput.isEmpty()) {
                    Toast.makeText(AddMenu.this, "Invalid Input", Toast.LENGTH_SHORT).show();
                    return;
                }

                Intent intent = new Intent();
                intent.putExtra("studentName", nameInput);
                intent.putExtra("program", programInput);
                intent.putExtra("yearLevel", yearInput);

                setResult(RESULT_OK, intent);
                finish();
            }
        });
        cancelButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });


        spinner.setOnItemSelectedListener(this);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }


    @Override
    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
        yearLevel = this.spinner.getItemAtPosition(i).toString();
    }

    @Override
    public void onNothingSelected(AdapterView<?> adapterView) {

    }

}