package com.src.smartlearn.model;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.MutableLiveData;


//Adapting the AdaptiveAlgorithm and processing answers based on difficulty
public class QuizViewModel{

    //Intance fields
    public MutableLiveData<Integer> scores = new MutableLiveData<Integer>();
    public MutableLiveData<Integer> currentDiff = new MutableLiveData<Integer>();

    //Contructor to set values
    public QuizViewModel(){

    }

    public void processAnswers(boolean IsCorrect){
        if(IsCorrect){
            scores.setValue(scores.getValue() + 10);
            if(currentDiff.getValue() < 5){
                currentDiff.setValue(currentDiff.getValue() + 1); // Increase diff
            }
        }else{
            if(currentDiff.getValue() > 1){
                currentDiff.setValue(currentDiff.getValue() - 1);  // Decrease diff
            }
        }
    }
}
