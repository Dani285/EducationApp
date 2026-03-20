package com.src.smartlearn.appactivities;

import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;

import com.src.smartlearn.R;
import com.src.smartlearn.model.Questions;
import com.src.smartlearn.database.QuestionRepo;
import java.util.List;
import java.util.Locale;


//15 random questions, topics, time limit, and result evaluation
public class TestActivity extends AppCompatActivity {


    private static final int testQuestions = 15;
    private static final long Timer_MS = 15*60*1000L;  //15min

    private TextView timerText;

    private TextView counterText;

    private TextView questionText;

    private RadioGroup options;

    private RadioButton option_A,option_B,option_C,option_D;

    private QuestionRepo questionRepo;

    private List<Questions> questions;  //for storing questions we create a list of Questions

    private CountDownTimer timer; //for Timer we create a new CountDownTimer object

    private int currentIndx = 0;  //Index
    private int correctCount = 0;

    private int wrongCount = 0;

    private LinearLayout testInputLayout;

    private TextView testAnswerInputLabel;

    private EditText testAnswerInput;

    private Button submitBtn,finishBtn,backBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_test);

        timerText = findViewById(R.id.timerText);
        counterText = findViewById(R.id.counterText);
        questionText = findViewById(R.id.testQuestionText);

        options = findViewById(R.id.userOptions);
        option_A = findViewById(R.id.optionA);
        option_B = findViewById(R.id.optionB);
        option_C = findViewById(R.id.optionC);
        option_D = findViewById(R.id.optionD);


        testInputLayout = findViewById(R.id.testAnswerInputLayout);
        testAnswerInputLabel = findViewById(R.id.testAnswerInputLabel);
        testAnswerInput = findViewById(R.id.testAInput);

        submitBtn = findViewById(R.id.btnSubmit);
        finishBtn = findViewById(R.id.btnFinish);
        backBtn = findViewById(R.id.backBtn);

        questionRepo = new QuestionRepo(this);
        questions = questionRepo.getRandomTestQuestions(testQuestions);

        if(questions == null || questions.isEmpty()){
            Toast.makeText(this,"No test questions found in the context",Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        backBtn.setOnClickListener(view -> {
            Intent i = new Intent(TestActivity.this,MainActivity.class);
            startActivity(i);
        });

        finishBtn.setOnClickListener(view->{
            finishTest();
        });
        submitBtn.setOnClickListener(view->{
            submitAnswer();
        });

        LoadQuestions();
        startTimer();
    }

    private void startTimer(){
        timer = new CountDownTimer(Timer_MS,1000){
            @Override
            public void onTick(long millisUntilFinished){
                long minutes = millisUntilFinished / 60000;
                long seconds = (millisUntilFinished % 60000) / 1000;
                timerText.setText(String.format(Locale.getDefault(),"Time: %02d:%02d",minutes,seconds));
            }
            @Override
            public void onFinish(){
                Toast.makeText(TestActivity.this,"Time is over!", Toast.LENGTH_LONG).show();
                timerText.setText("Time is over!");
                finishTest();
            }
        }.start();
    }

    private void LoadQuestions(){
        if(currentIndx >= questions.size()) {
            finishTest();
            return;
        }

        Questions q = questions.get(currentIndx);

        counterText.setText("Question: " + (currentIndx + 1) + "/" + questions.size());
        questionText.setText(q.getPrompt());

        options.clearCheck();
        testAnswerInput.setText("");

        if(q.isChoiceBasedOn()){
            options.setVisibility(View.VISIBLE);
            testInputLayout.setVisibility(View.GONE);

            option_A.setText(q.getOptionA());
            option_B.setText(q.getOptionB());
            option_C.setText(q.getOptionC());
            option_D.setText(q.getOptionD());
        }else{
            options.setVisibility(View.GONE);
            testInputLayout.setVisibility(View.VISIBLE);

            if("TRANSLATE_HU_EN".equals(q.getQuestionType())){
                testAnswerInputLabel.setText("Translate to English: ");
            }else{
                testAnswerInputLabel.setText("Type the answer here: ");
            }
        }
    }
    private void submitAnswer(){
        if(currentIndx >= questions.size()){
            finishTest();
            return;
        }

        Questions q = questions.get(currentIndx);

        String userAnswer;

        if(q.isChoiceBasedOn()){
            int selectedID = options.getCheckedRadioButtonId();
            if(selectedID == -1){
                Toast.makeText(this,"Select an aswer first!",Toast.LENGTH_LONG).show();
                return;
            }
            RadioButton selectedBtn = findViewById(selectedID);
            userAnswer = selectedBtn.getText().toString();
        }else{
            userAnswer = testAnswerInput.getText().toString().trim();
            if(userAnswer.isEmpty()){
                Toast.makeText(this,"Type an answer first please!",Toast.LENGTH_LONG).show();
                return;
            }
        }

        boolean isCorrectAnswer = questionRepo.isAnswerCorrect(q,userAnswer);

        if(isCorrectAnswer){
            correctCount++;
        }else{
            wrongCount++;
        }

        questionRepo.saveAnswers(q.getId(),q.getTopic(),q.getQuestionType(),q.getDifficulty(),userAnswer,isCorrectAnswer,"Test");

        currentIndx++;
        LoadQuestions();
    }
    private void finishTest(){
        if(timer != null){
            timer.cancel();
        }

        int Answered = correctCount + wrongCount;
        int score = (Answered == 0) ? 0 : (correctCount * 100) / Answered;
        /*int score;
        if(Answered == 0) {
            return;
        }else{
            score = (correctCount*100) / Answered;
        }*/
        questionRepo.saveResults("Test","Mixed Topics",Answered,correctCount,wrongCount);

        Intent intent = new Intent(this, ResultActivity.class);
        intent.putExtra("mode","Test");
        intent.putExtra("topic","Mixed Topics");
        intent.putExtra("allAnswer",Answered);
        intent.putExtra("correct",correctCount);
        intent.putExtra("wrong",wrongCount);
        intent.putExtra("score",score);
        startActivity(intent);
        //finish();
    }
}
