package com.src.smartlearn.utilities;


import androidx.appcompat.app.AppCompatActivity;
import com.src.smartlearn.appactivities.ExerciseActivity;

//Adjust difficulty based on the adaptive algorithm
public class AdaptiveAlgorithm {


    public int adjustDifficulty(int correctAnswers,
                                       int wrongAnswers,
                                       int currentDifficulty,
                                       long responseTimeMs,
                                       boolean wasCorrect) {
        if (wasCorrect) {
            if (correctAnswers >= 3 && responseTimeMs <= 50000 && currentDifficulty < 3) {
                return currentDifficulty + 1;
            }

            if (wrongAnswers >= 2 && responseTimeMs <= 50000 && currentDifficulty > 1) {
                return currentDifficulty - 1;
            }
        }
        return currentDifficulty;
    }
}
