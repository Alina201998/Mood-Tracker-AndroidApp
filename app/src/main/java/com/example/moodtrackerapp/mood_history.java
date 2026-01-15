package com.example.moodtrackerapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;




public class mood_history extends AppCompatActivity {

    RecyclerView recyclerView;
    Button btnStats;

    MoodDBHelper dbHelper;
    ArrayList<Mood> moodList;

    MoodAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_mood_history);



        recyclerView = findViewById(R.id.recyclerView);
        btnStats = findViewById(R.id.btnStats);
        dbHelper = new MoodDBHelper(this);
        moodList = dbHelper.getAllMoods();                  // get all saved moods from the database
        adapter = new MoodAdapter(mood_history.this, moodList);


        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);






        btnStats.setOnClickListener(new View.OnClickListener() {

            public void onClick(View view) {
                Intent intent=new Intent(mood_history.this, MainActivity2.class);
                startActivity(intent);
            }
        });
    }
}