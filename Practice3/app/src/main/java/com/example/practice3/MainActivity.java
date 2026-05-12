package com.example.practice3; // change to your package name

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    // Declare all UI variables at the top
    EditText etName;
    Spinner spinnerSubject;
    RadioGroup rgGender;
    CheckBox cbSSC, cbHSC, cbGrad;
    Button btnSave, btnShow;
    TextView tvResult;

    // These variables store the saved data
    // They are empty until Save is tapped
    String savedName = "";
    String savedSubject = "";
    String savedGender = "";
    String savedQual = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Connect all variables to their XML elements
        etName         = findViewById(R.id.etName);
        spinnerSubject = findViewById(R.id.spinnerSubject);
        rgGender       = findViewById(R.id.rgGender);
        cbSSC          = findViewById(R.id.cbSSC);
        cbHSC          = findViewById(R.id.cbHSC);
        cbGrad         = findViewById(R.id.cbGrad);
        btnSave        = findViewById(R.id.btnSave);
        btnShow        = findViewById(R.id.btnShow);
        tvResult       = findViewById(R.id.tvResult);

        // Fill the Spinner with subject options
        // ArrayAdapter connects a list of strings to the Spinner
        String[] subjects = {"Android", "DBMS", "CN", "OS", "AI"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item, // built-in layout for each item
                subjects
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        // setDropDownViewResource = how items look when dropdown opens
        spinnerSubject.setAdapter(adapter);

        // SAVE button — reads all inputs and stores them in variables
        btnSave.setOnClickListener(v -> {

            // Read name from EditText
            savedName = etName.getText().toString().trim();

            // Read selected subject from Spinner
            savedSubject = spinnerSubject.getSelectedItem().toString();

            // Read selected gender from RadioGroup
            int selectedId = rgGender.getCheckedRadioButtonId();
            // getCheckedRadioButtonId() returns the id of whichever radio is selected
            if (selectedId == -1) {
                // -1 means nothing is selected
                savedGender = "Not selected";
            } else {
                RadioButton rb = findViewById(selectedId);
                savedGender = rb.getText().toString();
            }

            // Read checkboxes — build a string of checked ones
            savedQual = "";
            if (cbSSC.isChecked())  savedQual += "SSC  ";
            if (cbHSC.isChecked())  savedQual += "HSC  ";
            if (cbGrad.isChecked()) savedQual += "Graduation";
            if (savedQual.isEmpty()) savedQual = "None";

            // Validate — make sure name is not empty
            if (savedName.isEmpty()) {
                Toast.makeText(this, "Please enter your name", Toast.LENGTH_SHORT).show();
                return;
            }

            Toast.makeText(this, "Data Saved!", Toast.LENGTH_SHORT).show();
        });

        // SHOW button — displays the saved data in tvResult
        btnShow.setOnClickListener(v -> {

            if (savedName.isEmpty()) {
                // If Save was never tapped, nothing to show
                Toast.makeText(this, "Please save data first!", Toast.LENGTH_SHORT).show();
                return;
            }

            // Build the result string and show it in the TextView
            String result =
                    "Name        : " + savedName    + "\n" +
                            "Subject     : " + savedSubject + "\n" +
                            "Gender      : " + savedGender  + "\n" +
                            "Qualification: " + savedQual;

            tvResult.setText(result);
            // setText() puts the string into the TextView on screen
        });
    }
}