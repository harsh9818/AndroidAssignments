package com.example.practice9;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;

public class MainActivity extends AppCompatActivity {

    EditText etInput;
    TextView tvOutput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etInput  = findViewById(R.id.etInput);
        tvOutput = findViewById(R.id.tvOutput);
        Button btnSave  = findViewById(R.id.btnSave);
        Button btnLoad  = findViewById(R.id.btnLoad);
        Button btnClear = findViewById(R.id.btnClear);

        btnSave.setOnClickListener(v -> saveData());
        btnLoad.setOnClickListener(v -> loadData());
        btnClear.setOnClickListener(v -> clearData());
    }

    private void saveData() {
        try {
            FileOutputStream fos = openFileOutput("data.txt", MODE_PRIVATE);
            fos.write(etInput.getText().toString().getBytes());
            fos.close();
            Toast.makeText(this, "Saved", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(this, "Save Error", Toast.LENGTH_SHORT).show();
        }
    }

    private void loadData() {
        try {
            FileInputStream fis = openFileInput("data.txt");
            BufferedReader br = new BufferedReader(new InputStreamReader(fis));
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) sb.append(line);
            br.close();
            tvOutput.setText(sb.toString());
        } catch (Exception e) {
            tvOutput.setText("Nothing saved yet");
        }
    }

    private void clearData() {
        etInput.setText("");
        tvOutput.setText("Cleared");
    }
}