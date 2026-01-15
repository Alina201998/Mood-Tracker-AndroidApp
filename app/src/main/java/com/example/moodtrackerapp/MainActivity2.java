package com.example.moodtrackerapp;

import android.os.Bundle;
import android.widget.TextView;
import java.util.ArrayList;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {
    TextView txtHappyWeek, txtGoodWeek, txtOkWeek, txtSadWeek, txtAngryWeek;
    TextView txtHappyMonth, txtGoodMonth, txtOkMonth, txtSadMonth, txtAngryMonth;

    MoodDBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // connect UI elements
        txtHappyWeek = findViewById(R.id.txtHappyWeek);
        txtGoodWeek = findViewById(R.id.txtGoodWeek);
        txtOkWeek = findViewById(R.id.txtOkWeek);
        txtSadWeek = findViewById(R.id.txtSadWeek);
        txtAngryWeek = findViewById(R.id.txtAngryWeek);

        dbHelper = new MoodDBHelper(this);

        calculateStats();
    }

    private void calculateStats() {

        // week moods
        ArrayList<Mood> weekList = dbHelper.getMoodsForLast7Days();
        int happyW = 0, goodW = 0, okW = 0, sadW = 0, angryW = 0;

        for (int i = 0; i < weekList.size(); i++) {

            Mood m = weekList.get(i);   // get mood at index i

            if (m.getMood().equals("happy")) {
                happyW++;
            }
            else if (m.getMood().equals("good")) {
                goodW++;
            }
            else if (m.getMood().equals("ok")) {
                okW++;
            }
            else if (m.getMood().equals("sad")) {
                sadW++;
            }
            else if (m.getMood().equals("angry")) {
                angryW++;
            }
        }


       //month moods
        ArrayList<Mood> monthList = dbHelper.getMoodsForCurrentMonth();
        int happyM = 0, goodM = 0, okM = 0, sadM = 0, angryM = 0;

        for (int i = 0; i < monthList.size(); i++) {

            Mood m = monthList.get(i);  // get mood at index i

            if (m.getMood().equals("happy")) {
                happyM++;
            }
            else if (m.getMood().equals("good")) {
                goodM++;
            }
            else if (m.getMood().equals("ok")) {
                okM++;
            }
            else if (m.getMood().equals("sad")) {
                sadM++;
            }
            else if (m.getMood().equals("angry")) {
                angryM++;
            }
        }

        TextView txtHappyCircle = findViewById(R.id.txtHappyCircle);
        txtHappyCircle.setText(String.valueOf(happyM));



        txtHappyWeek.setText("Happy: " + happyW);
        txtGoodWeek.setText("Good: " + goodW);
        txtOkWeek.setText("OK: " + okW);
        txtSadWeek.setText("Sad: " + sadW);
        txtAngryWeek.setText("Angry: " + angryW);

    }


}