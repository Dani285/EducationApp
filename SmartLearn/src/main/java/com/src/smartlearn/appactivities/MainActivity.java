package com.src.smartlearn.appactivities;

import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.content.Intent;
import com.src.smartlearn.R;
import com.src.smartlearn.database.DBFetchData;
import com.src.smartlearn.database.QuestionRepo;


public class MainActivity extends AppCompatActivity {
    
    private static String DEFAULT_TOPIC = DBFetchData.Topics.Vocabulary;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button exerciseBtn =  findViewById(R.id.ExerciseBtn);

        Button topicBtn = findViewById(R.id.TopicBtn);

        Button testBtn = findViewById(R.id.TestBtn);

        Button exitBtn = findViewById(R.id.ExitBtn);

        TextView homeStats = findViewById(R.id.homeStats);

        QuestionRepo repo = new QuestionRepo(this);
        QuestionRepo.StatsSummary summary = repo.getOverallStats();
        homeStats.setText("Sessions: " + summary.sessions + " | Avg score: " + summary.avgScore + "%");

        exerciseBtn.setOnClickListener(v ->{
            Intent intent = new Intent(MainActivity.this, ExerciseActivity.class);
            //intent.putExtra("topic",DEFAULT_TOPIC);
            startActivity(intent);
        });

        topicBtn.setOnClickListener(view ->{
            Intent i = new Intent(MainActivity.this, TopicActivity.class);
            startActivity(i);
        });

        testBtn.setOnClickListener(view -> {
            Intent i = new Intent(MainActivity.this,TestActivity.class);
            startActivity(i);
        });

        exitBtn.setOnClickListener(view ->{
            finishAffinity();
        });
    }
}