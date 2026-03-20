package com.src.smartlearn.appactivities;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.Toast;
import com.src.smartlearn.R;
import com.src.smartlearn.database.DBFetchData;

//Handle the topics
public class TopicActivity extends AppCompatActivity {

    private RadioGroup Topics;

    public TopicActivity(){

    }

    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_topic);
        //RadioGroup radioTopics =findViewById(R.id.rgTopics);
        Topics = findViewById(R.id.rgTopics);
        Button exerciseBtn = findViewById(R.id.StartExerciseBtn);


        exerciseBtn.setOnClickListener(v -> {
            String topic = getSelectedTopics();
            //if the user not select a topic inform it by toasting msg

            if(topic == null){
                Toast.makeText(this,"Please choose a topic",Toast.LENGTH_LONG).show();
                return;
            }

            Intent i = new Intent(this,ExerciseActivity.class);
            i.putExtra("topic",topic);
            startActivity(i);
        });
    }

    private String getSelectedTopics(){
        int id = Topics.getCheckedRadioButtonId();

        if(id == -1){
            return null;
        }
        else if(id == R.id.rbVocabulary){
            return DBFetchData.Topics.Vocabulary;
        }
        else if(id == R.id.rbPresentSimple){
            return DBFetchData.Topics.Present_Simple;
        }
        else if(id == R.id.rbPastSimple){
            return DBFetchData.Topics.Past_Simple;
        }
        else if(id == R.id.rbQuestionsNegatives){
            return DBFetchData.Topics.Questions_Negatives;
        }
        else if(id == R.id.rbSentenceStructures){
            return DBFetchData.Topics.Sentence_Structures;
        }

        return null;
    }
}
