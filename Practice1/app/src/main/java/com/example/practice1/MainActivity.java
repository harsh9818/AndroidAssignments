package com.example.practice1;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.Toast ;
import android.widget.LinearLayout ;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        LinearLayout cardSubjects = findViewById(R.id.cardSubjects) ;
        LinearLayout cardTimeTable = findViewById(R.id.cardTimeTable) ;
        LinearLayout cardAttendance = findViewById(R.id.cardAttendance) ;
        LinearLayout cardResults = findViewById(R.id.cardResults) ;
        LinearLayout cardNotice = findViewById(R.id.cardNotice) ;
        LinearLayout cardProfile = findViewById(R.id.cardProfile) ;
        LinearLayout cardContact = findViewById(R.id.cardContact) ;

        cardSubjects.setOnClickListener(v ->
                Toast.makeText(this , "Subjects clicked" , Toast.LENGTH_SHORT).show()) ;

        cardTimeTable.setOnClickListener(v ->
                Toast.makeText(this , "Time Table CLicked" , Toast.LENGTH_SHORT).show()) ;

        cardAttendance.setOnClickListener(v ->
                Toast.makeText(this , "Attendance clicked" , Toast.LENGTH_SHORT).show()) ;

        cardResults.setOnClickListener(v ->
                Toast.makeText(this , "Results clicked" , Toast.LENGTH_SHORT).show()) ;

        cardNotice.setOnClickListener(v ->
                Toast.makeText(this , "Notice Board clicked !" , Toast.LENGTH_SHORT).show()) ;

        cardProfile.setOnClickListener(v ->
                Toast.makeText(this , "Profile clicked !" , Toast.LENGTH_SHORT).show()) ;

        cardContact.setOnClickListener(v ->
                Toast.makeText(this , "Contacts clicked !" , Toast.LENGTH_SHORT).show());

    }
}