package com.src.smartlearn.model;

import android.graphics.Path;
import androidx.appcompat.app.AppCompatActivity;

public class Questions {
    //Instance Fields
    private int id;

    private final String Prompt;

    private final String questionType;

    private final String Explanation;
    private String correctAnswer;

    private String wrongAnswer;

    private String OptionA;
    private String OptionB;
    private String topic;   //Without this keyword just need to rename it so doesn't match the constructor variable
    private String OptionC;
    private String OptionD;
    private int countQuestions;
    private int difficulty;



    //Constructor
    public Questions(int id, String topic,String questionType,String Prompt, String correctAnswer,
                     String optionA, String optionB, String optionC, String optionD,
                     int difficulty, String Explanation){
        this.id = id;
        this.topic = topic;
        this.questionType = questionType;
        this.Prompt = Prompt;
        this.correctAnswer = correctAnswer;
        //this.wrongAnswer = wrongAnswer;
        this.OptionA = optionA;
        this.OptionB = optionB;
        this.OptionC = optionC;
        this.OptionD = optionD;
        this.difficulty = difficulty;
        this.Explanation = Explanation;
    }

    public int getId(){
        return id;
    }
    public String getCorrectAnswer(){
        return correctAnswer;
    }
    public String getWrongAnswer(){
        return wrongAnswer;
    }
    public String getOptionA(){
        return OptionA;
    }
    public String getOptionB(){
        return OptionB;
    }
    public String getOptionC(){
        return OptionC;
    }
    public String getOptionD(){
        return OptionD;
    }
    public int getDifficulty(){
        return difficulty;
    }

    public String getTopic(){
        return topic;
    }
    public String getQuestionType(){
        return questionType;
    }
    public String getPrompt(){
        return Prompt;
    }
    public String getExplanation(){
        return Explanation;
    }
    public boolean isChoiceBasedOn(){
        return "MULTIPLE_CHOICE".equals(questionType) || "MATCHING".equals(questionType);
    }
    public int setDifficulty(int difficulty){
        this.difficulty = difficulty;
        return difficulty;
    }
}
