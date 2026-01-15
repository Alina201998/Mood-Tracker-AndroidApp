package com.example.moodtrackerapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;



public class MainActivity extends AppCompatActivity {

    EditText etDate, etNote;
    ImageView btnHappy, btnGood, btnOk, btnSad, btnAngry;
    Button btnSave;

    String selectedMood = "";                             //placeholder to store selected mood
    MoodDBHelper dbHelper;
    Button  btnNext;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        btnNext = findViewById(R.id.btnNext);

        btnNext.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                Intent intent=new Intent(MainActivity.this, mood_history.class);
                startActivity(intent);
            }
        });


        etDate = findViewById(R.id.etDate);
        etNote = findViewById(R.id.etNote);
        btnHappy = findViewById(R.id.btnHappy);
        btnGood = findViewById(R.id.btnGood);
        btnOk = findViewById(R.id.btnOk);
        btnSad = findViewById(R.id.btnSad);
        btnAngry = findViewById(R.id.btnAngry);
        btnSave = findViewById(R.id.btnSave);


        dbHelper = new MoodDBHelper(this);         //new object

        //btn listeners
        btnHappy.setOnClickListener(v -> selectedMood = "happy");
        btnGood.setOnClickListener(v -> selectedMood = "good");
        btnOk.setOnClickListener(v -> selectedMood = "ok");
        btnSad.setOnClickListener(v -> selectedMood = "sad");
        btnAngry.setOnClickListener(v -> selectedMood = "angry");

        btnSave.setOnClickListener(v -> saveMood());               //once btn clicked -> save to DB

    }

    private void saveMood() {
        String date = etDate.getText().toString();
        String note = etNote.getText().toString();

        // insert directly into database
        boolean inserted = dbHelper.insertMood(date, selectedMood, note);          // call method insertedMood

        if (inserted) {
            Toast.makeText(this, "Mood saved!", Toast.LENGTH_SHORT).show();           //Toast->pop-up message for user
        } else {
            Toast.makeText(this, "Error saving mood", Toast.LENGTH_SHORT).show();
        }
    }
}