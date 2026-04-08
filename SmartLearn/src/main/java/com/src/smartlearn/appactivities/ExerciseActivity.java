package com.src.smartlearn.appactivities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

import com.src.smartlearn.R;
import com.src.smartlearn.database.DBFetchData;
import com.src.smartlearn.database.QuestionRepo;
import com.src.smartlearn.model.Questions;
import com.src.smartlearn.utilities.AdaptiveAlgorithm;
import java.util.HashSet;
import java.util.Set;

public class ExerciseActivity extends AppCompatActivity {

    private QuestionRepo questionRepo;
    private AdaptiveAlgorithm adaptiveAlgorithm;

    private TextView header, counter, question, feedback;
    private RadioGroup radioGroup;
    private RadioButton optionA, optionB, optionC, optionD;
    private Button btnSubmitAnswer, btnNext, btnFinish, backToMain;

    private LinearLayout answerInputLayout;

    private TextView answerInputLabel;

    private EditText answerInput;

    private final Set<Integer> shownQuestionIds = new HashSet<>();

    private ProgressBar progressBar;

    private String topic;
    private Questions currentQuestion;

    private int diff = 1;
    private int correctStreak = 0;
    private int wrongStreak = 0;

    private int allAnswer = 0;
    private int correct = 0;
    private int wrong = 0;

    private boolean locked = false;

    private long questionStartTime = 0L;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_exercise);

        adaptiveAlgorithm = new AdaptiveAlgorithm();
        questionRepo = new QuestionRepo(this);

        topic = getIntent().getStringExtra("topic");
        if (topic == null) {
            topic = DBFetchData.Topics.Vocabulary;
        }

        header = findViewById(R.id.Header);
        counter = findViewById(R.id.Difficulty);
        question = findViewById(R.id.Question);
        feedback = findViewById(R.id.feedback);

        radioGroup = findViewById(R.id.radioGroup);
        optionA = findViewById(R.id.optionA);
        optionB = findViewById(R.id.optionB);
        optionC = findViewById(R.id.optionC);
        optionD = findViewById(R.id.optionD);


        answerInputLayout = findViewById(R.id.answerInputLayout);
        answerInputLabel = findViewById(R.id.answerInputLabel);
        answerInput = findViewById(R.id.userInput);

        btnSubmitAnswer = findViewById(R.id.btnSubmit);
        btnNext = findViewById(R.id.btnNext);
        btnFinish = findViewById(R.id.btnFinish);
        backToMain = findViewById(R.id.back);

        btnSubmitAnswer.setOnClickListener(v -> submitAnswer());
        btnNext.setOnClickListener(v -> loadQuestion());
        btnFinish.setOnClickListener(v -> finishExercise());
        backToMain.setOnClickListener(v -> {
            Intent intent = new Intent(ExerciseActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        });

        loadQuestion();
    }

    private void loadQuestion() {
        currentQuestion = questionRepo.getRandomQuestionByTopicAndDifficulty(topic, diff, shownQuestionIds);

        if (currentQuestion == null) {
            Toast.makeText(this, "There are no questions for: " + topic, Toast.LENGTH_LONG).show();
            finishExercise();
            return;
        }

        shownQuestionIds.add(currentQuestion.getId());


        header.setText("Topic: " + topic + " | Difficulty: " + diff);
        counter.setText("Answered: " + allAnswer);
        question.setText(currentQuestion.getPrompt());

        optionA.setText(currentQuestion.getOptionA());
        optionB.setText(currentQuestion.getOptionB());
        optionC.setText(currentQuestion.getOptionC());
        optionD.setText(currentQuestion.getOptionD());
        //lastQuestionId = currentQuestion.getId();

        //header.setText("Topic: " + topic + " | Difficulty: " + diff);
        //counter.setText("Answered: " + allAnswer);

        radioGroup.clearCheck();
        feedback.setVisibility(View.GONE);

        if (answerInput != null) {
            answerInput.setText("");
        }

        configureUIForQuestions(currentQuestion);

        locked = false;
        btnSubmitAnswer.setEnabled(true);
        btnNext.setEnabled(false);

        //progressBar.setMax(10);
        //progressBar.setProgress(Math.min(allAnswer,10));

        questionStartTime = System.currentTimeMillis();
    }
    private void configureUIForQuestions(Questions q){
        radioGroup.clearCheck();
        answerInput.setText("");

        if(q.isChoiceBasedOn()){
            radioGroup.setVisibility(View.VISIBLE);
            answerInputLayout.setVisibility(View.GONE);

            optionA.setText(q.getOptionA());
            optionB.setText(q.getOptionB());
            optionC.setText(q.getOptionC());
            optionD.setText(q.getOptionD());
        }else{
            radioGroup.setVisibility(View.GONE);
            answerInputLayout.setVisibility(View.VISIBLE);

            if(DBFetchData.QuestionTypes.Translate_HU_EN.equals(q.getQuestionType())){
                answerInputLabel.setText("Translate to English: ");
            }else{
                answerInputLabel.setText("Type the answer here ...");
            }
        }
    }

    public String Explanation(Questions questions){
        return questions.getExplanation() == null ? "Nothing" : questions.getExplanation();
    }
    private void submitAnswer() {
        if (currentQuestion == null || locked) return;
        String userAnswer;
        if(currentQuestion.isChoiceBasedOn()) {
            int selected = radioGroup.getCheckedRadioButtonId();
            if (selected == -1) {
                Toast.makeText(this, "Select an answer", Toast.LENGTH_LONG).show();
                return;
            }
            RadioButton selectedBtn = findViewById(selected);
            userAnswer = selectedBtn.getText().toString();
        }else{
            userAnswer = answerInput.getText().toString().trim();
            if(userAnswer.isEmpty()){
                Toast.makeText(this,"Type your answer please",Toast.LENGTH_LONG).show();
                return;
            }
        }

        long responseTime = System.currentTimeMillis() - questionStartTime;
        boolean isCorrect = questionRepo.isAnswerCorrect(currentQuestion,userAnswer);
        //boolean isCorrect = userAnswer.equalsIgnoreCase(currentQuestion.getCorrectAnswer());

        allAnswer++;

        if (isCorrect) {
            correct++;
            correctStreak++;
            wrongStreak = 0;
            feedback.setBackgroundResource(R.drawable.bg_feedbackcorrect);
            feedback.setTextColor(getResources().getColor(R.color.correctans));
            feedback.setText("Correct! The correct answer is: " + currentQuestion.getCorrectAnswer() + "\nExplanation: " + Explanation(currentQuestion));
        } else {
            wrong++;
            wrongStreak++;
            correctStreak = 0;
            feedback.setBackgroundResource(R.drawable.bg_feedbackwrong);
            feedback.setTextColor(getResources().getColor(R.color.wrongans));
            feedback.setText("Wrong! The correct answer is: " + currentQuestion.getCorrectAnswer()+ "\nExplanation: " + Explanation(currentQuestion));
        }

        diff = adaptiveAlgorithm.adjustDifficulty(correctStreak, wrongStreak, diff,responseTime,isCorrect);
        int answeredDiff = diff;
        questionRepo.saveAnswers(
                currentQuestion.getId(),
                currentQuestion.getTopic(),
                currentQuestion.getQuestionType(),
                answeredDiff,
                userAnswer,
                isCorrect,
                "Exercise"
        );

        counter.setText("Answered: " + allAnswer);
        feedback.setVisibility(View.VISIBLE);

        locked = true;
        btnSubmitAnswer.setEnabled(false);
        btnNext.setEnabled(true);
    }

    private void finishExercise() {
        if (allAnswer == 0) {
            Toast.makeText(this, "Answer at least one question first.", Toast.LENGTH_SHORT).show();
            return;
        }
        int score = (correct * 100) / allAnswer;

        questionRepo.saveResults("Exercise", topic, allAnswer, correct, wrong);

        Intent intent = new Intent(ExerciseActivity.this, ResultActivity.class);
        intent.putExtra("mode", "Exercise");
        intent.putExtra("topic", topic);
        intent.putExtra("allAnswer", allAnswer);
        intent.putExtra("correct", correct);
        intent.putExtra("wrong", wrong);
        intent.putExtra("score", score);
        startActivity(intent);
        //finish();
    }
}
