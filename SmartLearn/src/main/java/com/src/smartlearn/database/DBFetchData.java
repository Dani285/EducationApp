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

    public static String getLessonText(String topic){
        if(Topics.Vocabulary.equals(topic)){
            return "Mindennapi alapszókincs és egyszerű kifejezések.\n\n" +
                    "Példák:\n" +
                    "apple = alma\n" +
                    "dog = kutya\n" +
                    "Good morning. = Jó reggelt.";
        }
        if(Topics.Present_Simple.equals(topic)){
            return "Present Simple: szokások, napi rutinok, általános igazságok.\n\n" +
                    "Szabály:\n" +
                    "Alany + ige\n" +
                    "3. személyben az ige -s végződést kap.\n\n" +
                    "Példák:\n" +
                    "I work.\n" +
                    "He works.";
        }
        if(Topics.Past_Simple.equals(topic)){
            return "Past Simple: múltban befejezett cselekvések.\n\n" +
                    "Példák:\n" +
                    "I visited my friend yesterday.\n" +
                    "They played football last week.";
        }
        if(Topics.Questions_Negatives.equals(topic)){
            return "Kérdő és tagadó mondatok:\n" +
                    "Present Simple: do / does\n" +
                    "Past Simple: did\n" +
                    "Tagadás: do not / does not / did not\n\n" +
                    "Példák:\n" +
                    "Do you like coffee?\n" +
                    "She does not drink tea.";
        }
        if(Topics.Sentence_Structures.equals(topic)){
            return "Egyszerű mondatszerkezetek:\n" +
                    "Subject + Verb + Object\n\n" +
                    "Példák:\n" +
                    "I read a book.\n" +
                    "He is a teacher.";
        }
        return "";
    }
}
