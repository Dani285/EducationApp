package com.src.smartlearn.appactivities;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.content.Intent;
import com.src.smartlearn.R;
import com.src.smartlearn.database.DBFetchData;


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