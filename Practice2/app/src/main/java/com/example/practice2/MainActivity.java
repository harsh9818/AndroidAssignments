package com.example.practice2 ;

import androidx.appcompat.app.AppCompatActivity ;
import android.os.Bundle ;
import android.widget.Button ;
import android.widget.EditText ;
import android.widget.Toast ;

public class MainActivity extends AppCompatActivity {

    EditText etEmail , etPassword ;
    Button btnRegister , btnLogin ;
    DatabaseHelper db ;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState) ;
        setContentView(R.layout.activity_main) ;

        etEmail = findViewById(R.id.etEmail) ;
        etPassword = findViewById(R.id.etPassword) ;
        btnLogin = findViewById(R.id.btnLogin) ;
        btnRegister = findViewById(R.id.btnRegister) ;

        //by using this we pass the current activity to db as a context
        //to access the phone's storage
        db = new DatabaseHelper(this) ;

        btnRegister.setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim() ;
            String password = etPassword.getText().toString().trim() ;

            if(email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this , "Please fill all fields" , Toast.LENGTH_SHORT).show() ;
                return ;
            }

            db.registerUser(email , password) ;
            Toast.makeText(this , "Registered Successfully!" , Toast.LENGTH_SHORT).show() ;
        });

        btnLogin.setOnClickListener(v ->{
            String email = etEmail.getText().toString().trim() ;
            String password = etEmail.getText().toString().trim() ;

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this , "Please fill all fields" , Toast.LENGTH_SHORT).show() ;
                return ;
            }

            boolean isValid = db.loginUser(email , password) ;

            if (isValid) {
                Toast.makeText(this , "Login Successful !" , Toast.LENGTH_SHORT).show() ;
            } else {
                Toast.makeText(this , "Invalid Username or Password" , Toast.LENGTH_SHORT).show() ;
            }
        });
    }
}
