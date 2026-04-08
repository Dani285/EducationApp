package com.src.smartlearn.database;

import androidx.appcompat.app.AppCompatActivity;

//Handles Topics and helps DBHelper to FetchData
public class DBFetchData{
    //Instance Fields


    //Constructor
    public DBFetchData(){

    }

    public static class Topics{
        public static final String Vocabulary = "Vocabulary";
        public static final String Present_Simple = "PresentSimple";
        public static final String Past_Simple = "PastSimple";

        public static final String Questions_Negatives = "QuestionsNegatives";

        public static final String Sentence_Structures = "SentenceStructures";

        public static final String Table = "topics ( ";  //final is when we not modify the string
        public static final String ID = "id";

        public static final String Code = "Code";

        public static final String Title = "Title";

        public static final String Description = "Description";

        public Topics() {

        }
    }
    public class Table{
        public static final String CreateTable = "CREATE TABLE ";
        public static final String IdAutoIncrement = " INTEGER PRIMARY KEY AUTOINCREMENT, ";
        public static final String TextUniqueNotNull = " TEXT UNIQUE NOT NULL, ";
        public static final String TextNotNull = " TEXT NOT NULL, ";
        public  static final String TextMsg = " TEXT );";

    }

    public static class QuestionTypes{
        public static final String MCQ = "MULTIPLE_CHOICE";
        public static final String Fill_In = "FILL_IN";
        public static final String Translate_HU_EN = "TRANSLATE_HU_EN";
        public static final String Matching = "MATCHING";
        public QuestionTypes(){

        }
    }

    public static String getTopicDisplayName(String topic){
        if (Topics.Vocabulary.equals(topic)) return "Vocabulary";
        if (Topics.Present_Simple.equals(topic)) return "Present Simple";
        if (Topics.Past_Simple.equals(topic)) return "Past Simple";
        if (Topics.Questions_Negatives.equals(topic)) return "Questions and Negatives";
        if (Topics.Sentence_Structures.equals(topic)) return "Sentence Structures";
        return topic;
    }

    public static String getLessonText(String topic){
        if(Topics.Vocabulary.equals(topic)){
            return "Introduction:\n" +
                    "This topic helps the learner build everyday English vocabulary.\n\n" +
                    "Knowledge section:\n" +
                    "- apple = alma\n" +
                    "- dog = kutya\n" +
                    "- house = ház\n" +
                    "- Good morning. = Jó reggelt.\n\n" +
                    "Examples:\n" +
                    "- I drink water.\n" +
                    "- The dog is in the house.\n" +
                    "- Good morning, teacher.";
        }
        if(Topics.Present_Simple.equals(topic)){
            return "Introduction:\n" +
                    "Present Simple is used for routines, habits, and general truths.\n\n" +
                    "Rule:\n" +
                    "- Subject + verb\n" +
                    "- In 3rd person singular, the verb usually gets -s / -es\n\n" +
                    "Examples:\n" +
                    "- I work every day.\n" +
                    "- He works at school.\n" +
                    "- She studies English.";
        }
        if(Topics.Past_Simple.equals(topic)){
            return "Introduction:\n" +
                    "Past Simple is used for finished actions in the past.\n\n" +
                    "Rule:\n" +
                    "- Regular verbs often end with -ed\n" +
                    "- Some verbs are irregular: go -> went\n\n" +
                    "Examples:\n" +
                    "- I visited my friend yesterday.\n" +
                    "- They played football last week.\n" +
                    "- I went to the cinema.";
        }
        if(Topics.Questions_Negatives.equals(topic)){
            return "Introduction:\n" +
                    "This topic teaches how to make questions and negative sentences.\n\n" +
                    "Rule:\n" +
                    "- Present Simple question: Do/Does + subject + base verb\n" +
                    "- Past Simple question: Did + subject + base verb\n" +
                    "- Negative: do not / does not / did not + base verb\n\n" +
                    "Examples:\n" +
                    "- Do you like coffee?\n" +
                    "- Does she go to school?\n" +
                    "- She does not drink tea.";
        }
        if(Topics.Sentence_Structures.equals(topic)){
            return  "Introduction:\n" +
                    "This topic teaches the basic order of simple English sentences.\n\n" +
                    "Rule:\n" +
                    "- Subject + Verb + Object\n\n" +
                    "Examples:\n" +
                    "- I read a book.\n" +
                    "- She drinks water.\n" +
                    "- He is a teacher.";
        }
        return "";
    }
}
