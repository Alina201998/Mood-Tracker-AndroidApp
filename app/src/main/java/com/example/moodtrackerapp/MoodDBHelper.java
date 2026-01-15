package com.example.moodtrackerapp;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.content.ContentValues;
import android.database.Cursor;
import java.util.ArrayList;


public class MoodDBHelper extends SQLiteOpenHelper {

    //database info
    private static final String DATABASE_NAME = "moods.db";                           // final->cannot be modified later
    private static final int DATABASE_VERSION = 1;

    // database tables
    public static final String TABLE_NAME = "mood_table";
    public static final String COL_ID = "id"; //row number
    public static final String COL_DATE = "date";
    public static final String COL_MOOD = "mood";
    public static final String COL_NOTE = "note";


    //constructor
    public MoodDBHelper(Context context) {                                            //Context->the current state of the app
        super(context, DATABASE_NAME, null, DATABASE_VERSION);                //super()->calls the parent(SQLiteOpenHelper) class constructor
    }

    public void onCreate(SQLiteDatabase db) {                                     // onCreate-> create table when app runs for the first time

        String createTable = "CREATE TABLE " + TABLE_NAME + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_DATE + " TEXT, " +
                COL_MOOD + " TEXT, " +
                COL_NOTE + " TEXT)";
        db.execSQL(createTable);                                           //creates a table inside the database file
    }

    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // This just deletes old table and recreates it (fine for school)
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }



    public boolean insertMood(String date, String mood, String note) {
        SQLiteDatabase db = this.getWritableDatabase();                           //write method to add info into DB

        ContentValues cv = new ContentValues();                                 //object

        cv.put(COL_DATE, date);                                                  //put values into object
        cv.put(COL_MOOD, mood);
        cv.put(COL_NOTE, note);

        int result = (int) db.insert(TABLE_NAME, null, cv);

        return result != -1;                                                    // true(1,2,3,..)->success, false(-1)->error
    }


    public ArrayList<Mood> getAllMoods() {
        ArrayList<Mood> moods = new ArrayList<>();                   //create an arrayList

        SQLiteDatabase db = this.getReadableDatabase();           //read  method to read data from DB
        Cursor cursor = db.rawQuery(
                "SELECT * FROM " + TABLE_NAME +
                        " ORDER BY date('20' || substr(date,7,2) || '-' || substr(date,1,2) || '-' || substr(date,4,2)) ASC",
                null);


        //run a query

        while (cursor.moveToNext()) {
            int id = cursor.getInt(0);                                          // column 0→id
            String date = cursor.getString(1);
            String mood = cursor.getString(2);
            String note = cursor.getString(3);

            moods.add(new Mood(id, date, mood, note));
        }

        cursor.close();
        db.close();
        return moods;
    }


    public ArrayList<Mood> getMoodsForLast7Days() {
        ArrayList<Mood> moods = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        String query = "SELECT * FROM " + TABLE_NAME +
                " WHERE date( '20' || substr(date, 7, 2) || '-' || substr(date, 1, 2) || '-' || substr(date, 4, 2) ) " +
                " >= date('now', '-7 days')";

        Cursor cursor = db.rawQuery(query, null);



        while (cursor.moveToNext()) {
            int id = cursor.getInt(0);
            String date = cursor.getString(1);
            String mood = cursor.getString(2);
            String note = cursor.getString(3);

            moods.add(new Mood(id, date, mood, note));
        }

        cursor.close();
        db.close();
        return moods;
    }


    public ArrayList<Mood> getMoodsForCurrentMonth() {
        ArrayList<Mood> moods = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        String query = "SELECT * FROM " + TABLE_NAME +
                " WHERE strftime('%Y-%m', '20' || substr(date, 7, 2) || '-' || substr(date, 1, 2) || '-' || substr(date, 4, 2)) = " +
                "       strftime('%Y-%m', 'now')";

        Cursor cursor = db.rawQuery(query, null);

        while (cursor.moveToNext()) {
            int id = cursor.getInt(0);
            String date = cursor.getString(1);
            String mood = cursor.getString(2);
            String note = cursor.getString(3);

            moods.add(new Mood(id, date, mood, note));
        }

        cursor.close();
        db.close();
        return moods;
    }

    public void deleteMood(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int result = db.delete(TABLE_NAME, "id=?", new String[]{String.valueOf(id)});
        db.close();
    }



}
