package com.src.smartlearn.appactivities;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import com.src.smartlearn.R;

import static android.content.Intent.getIntent;

//For Exercise give result based on answers
public class ResultActivity extends AppCompatActivity{

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        String Mode = getIntent().getStringExtra("mode");
        String Topic = getIntent().getStringExtra("topic");

        int Answered = getIntent().getIntExtra("allAnswer", 0);
        int Correct = getIntent().getIntExtra("correct", 0);
        int Wrong = getIntent().getIntExtra("wrong", 0);
        int Score = getIntent().getIntExtra("score", 0);

        TextView Title = findViewById(R.id.resultTitle);
        TextView topic = findViewById(R.id.topic);
        TextView correctAnswers = findViewById(R.id.correctAnswers);
        Button BtnBack = findViewById(R.id.backMainBtn);
        TextView wrongAnswers = findViewById(R.id.wrongAnswers);
        TextView allQuestions = findViewById(R.id.allQuestions);
        TextView score = findViewById(R.id.score);


        Title.setText("Result: " + (Mode != null ? Mode : "Practice"));
        topic.setText("Topic: " + (Topic != null ? Topic : "Nothing"));
        allQuestions.setText("All Questions: " + Answered);
        correctAnswers.setText("Correct: " + Correct);
        wrongAnswers.setText("Wrong: " + Wrong);
        score.setText("Score: " + Score + "%");

        BtnBack.setOnClickListener(v -> {
            Intent intent = new Intent(ResultActivity.this,MainActivity.class);
            //intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
            //finish();
        });

    }
}
