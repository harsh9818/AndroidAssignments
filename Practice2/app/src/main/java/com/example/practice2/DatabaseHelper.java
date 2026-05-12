package com.example.practice2 ;

import android.content.ContentValues ;
//Used to store key-value pair format before inserting into DB

import android.content.Context ;
//Gives access to app env

import android.database.Cursor ;
//Holds the result returned from a database query

import android.database.sqlite.SQLiteDatabase ;
//Represents the actual SQLite database object

import android.database.sqlite.SQLiteOpenHelper ;
//Helper class provided by the android to manage SQLite databases

//DatabaseHelper class inherits SQLiteOpenHelper class
public class DatabaseHelper extends SQLiteOpenHelper {

    //Constructor
    DatabaseHelper(Context context) {
        super(context , "CollegeDB" , null , 1) ;
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        //execSQL() executes raw SQL queries
        db.execSQL(
                "CREATE TABLE users" +
                        "(id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        "email TEXT, " +
                        "password TEXT)"
        );
    }

    //Runs when database version changes
    @Override
    public void onUpgrade(SQLiteDatabase db , int oldVersion , int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS users") ;
        onCreate(db) ; //delete the old table and create a new table
    }

    public void registerUser(String email , String password) {
        //Open database in WRITE mode
        SQLiteDatabase db = this.getWritableDatabase() ;

        //ContentValues stores data in key-value pairs
        ContentValues values = new ContentValues() ;

        values.put("email",email) ;
        values.put("password",password) ;

        //Insert values into users table
        db.insert("users",null , values) ;
        db.close() ;

    }

    //Function to check Login credentials
    public boolean loginUser(String email , String password) {
        //Open database in read mode to check whether the entry is not present here
        SQLiteDatabase db = this.getReadableDatabase() ;

        //rawQuery executes SQL query
        Cursor cursor = db.rawQuery(
                "SELECT * FROM users WHERE email=? AND password=?",
                new String[]{email , password}
        );

        boolean found = cursor.getCount() > 0 ;
        cursor.close() ;
        db.close() ;
        return found ;
    }
}