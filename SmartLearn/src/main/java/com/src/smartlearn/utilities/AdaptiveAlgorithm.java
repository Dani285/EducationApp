package com.src.smartlearn.utilities;


import androidx.appcompat.app.AppCompatActivity;
import com.src.smartlearn.appactivities.ExerciseActivity;

//Adjust difficulty based on the adaptive algorithm
public class AdaptiveAlgorithm {


    public int adjustDifficulty(int correctAnswers,
                                       int wrongAnswers,
                                       int currentDifficulty)
    {
        if (correctAnswers >= 3 && currentDifficulty < 3) {
            return currentDifficulty + 1;
        }

        if (wrongAnswers >= 2 && currentDifficulty > 1) {
            return currentDifficulty - 1;
        }

        return currentDifficulty;
    }
}
