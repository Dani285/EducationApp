package com.src.smartlearn.database;

import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteDatabase;
import android.content.Context;
import com.src.smartlearn.database.DBFetchData;

public class DBHelper extends SQLiteOpenHelper {
    public static final String DB_Name = "smartlearn.db" ; //SQLite Database
    public static final int Database_version = 14;


    // Initialize the constructor
    public DBHelper(Context context) {
        super(context, DB_Name, null, Database_version);
    }
    private void insertData(SQLiteDatabase db,String topic, String questionType,String Prompt, String correctAnswer, String optionA,String optionB,String optionC,String optionD,int difficulty,String explanation){

        db.execSQL("INSERT INTO questions " +
                        "(topic, questionType, prompt, correctAnswer, optionA, optionB, optionC, optionD, difficulty, explanation) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)",
                new Object[]{
                        topic, questionType, Prompt, correctAnswer,
                        optionA, optionB, optionC, optionD,
                        difficulty, explanation
                });
    }

    private void insertQuestions(SQLiteDatabase db){

        insertData(db,DBFetchData.Topics.Vocabulary,DBFetchData.QuestionTypes.MCQ,
                "What is the English word for alma?", "apple",
                "apple", "dog", "house", "table", 1,
                "The correct translation of alma is apple.");
        insertData(db,DBFetchData.Topics.Vocabulary,DBFetchData.QuestionTypes.MCQ,
                "What is the English word for kutya?", "dog",
                "book", "dog", "window", "chair", 1,
                "The correct translation of kutya is dog.");
        insertData(db,DBFetchData.Topics.Vocabulary,DBFetchData.QuestionTypes.Fill_In,
                "I drink a glass of ___.", "water",
                null, null, null, null, 1,
                "A common everyday word is water.");
        insertData(db,DBFetchData.Topics.Vocabulary,DBFetchData.QuestionTypes.Translate_HU_EN,
                "Jó reggelt.", "Good morning.",
                null, null, null, null, 2,
                "Good morning. This is the correct greeting.");
        insertData(db,DBFetchData.Topics.Vocabulary,DBFetchData.QuestionTypes.Matching,
                "Match the word book? ->", "könyv",
                "asztal", "kutya", "könyv", "víz", 2,
                "Book means könyv in Hungarian.");
        insertData(db, DBFetchData.Topics.Vocabulary, DBFetchData.QuestionTypes.Translate_HU_EN,
                "Én vizet iszom.", "I drink water.",
                null, null, null, null, 2,
                "Simple present sentence with basic vocabulary.");
        // Present Simple
        insertData(db, DBFetchData.Topics.Present_Simple, DBFetchData.QuestionTypes.MCQ,
                "She ___ to school every day.", "goes",
                "go", "goes", "going", "gone", 1,
                "Third person singular takes -s.");

        insertData(db, DBFetchData.Topics.Present_Simple, DBFetchData.QuestionTypes.MCQ,
                "He ___ English every day.", "studies",
                "study", "studies", "studying", "studied", 1,
                "He/She/It uses the -s form.");

        insertData(db, DBFetchData.Topics.Present_Simple, DBFetchData.QuestionTypes.Fill_In,
                "My brother (play) football on Saturdays.", "plays",
                null, null, null, null, 2,
                "Third person singular: play -> plays.");

        insertData(db, DBFetchData.Topics.Present_Simple, DBFetchData.QuestionTypes.Translate_HU_EN,
                "Én minden nap angolt tanulok.", "I study English every day.",
                null, null, null, null, 2,
                "Present Simple is used for routines.");

        insertData(db, DBFetchData.Topics.Present_Simple, DBFetchData.QuestionTypes.Matching,
                "every day -> ?", "Present Simple",
                "Past Simple", "Negative sentence", "Present Simple", "Question form", 2,
                "every day is a Present Simple clue.");

        insertData(db, DBFetchData.Topics.Present_Simple, DBFetchData.QuestionTypes.MCQ,
                "Which sentence is correct?", "She likes tea.",
                "She like tea.", "She likes tea.", "She liking tea.", "She liked tea.", 3,
                "The correct form is likes.");

        // Past Simple
        insertData(db, DBFetchData.Topics.Past_Simple, DBFetchData.QuestionTypes.MCQ,
                "They ___ football yesterday.", "played",
                "play", "plays", "played", "playing", 1,
                "Yesterday usually signals Past Simple.");

        insertData(db, DBFetchData.Topics.Past_Simple, DBFetchData.QuestionTypes.MCQ,
                "I ___ to the cinema last week.", "went",
                "go", "went", "gone", "going", 2,
                "The past of go is went.");

        insertData(db, DBFetchData.Topics.Past_Simple, DBFetchData.QuestionTypes.Fill_In,
                "We (visit) our grandmother last Sunday.", "visited",
                null, null, null, null, 2,
                "Regular verb: visit -> visited.");

        insertData(db, DBFetchData.Topics.Past_Simple, DBFetchData.QuestionTypes.Translate_HU_EN,
                "Múlt héten moziba mentem.", "I went to the cinema last week.",
                null, null, null, null, 2,
                "Past action with last week.");

        insertData(db, DBFetchData.Topics.Past_Simple, DBFetchData.QuestionTypes.Matching,
                "yesterday -> ?", "Past Simple",
                "Present Simple", "Past Simple", "Future", "Matching", 1,
                "yesterday is a Past Simple clue.");

        insertData(db, DBFetchData.Topics.Past_Simple, DBFetchData.QuestionTypes.MCQ,
                "Which sentence is correct?", "They did not go to school yesterday.",
                "They do not went to school yesterday.",
                "They did not go to school yesterday.",
                "They not went school yesterday.",
                "They did not gone yesterday.", 3,
                "Use did not + base form.");

        // Questions and Negatives
        insertData(db, DBFetchData.Topics.Questions_Negatives, DBFetchData.QuestionTypes.MCQ,
                "___ you like coffee?", "Do",
                "Do", "Does", "Did", "Are", 1,
                "Do is used with I/you/we/they.");

        insertData(db, DBFetchData.Topics.Questions_Negatives, DBFetchData.QuestionTypes.MCQ,
                "___ she go to school every day?", "Does",
                "Do", "Does", "Did", "Is", 1,
                "Does is used with he/she/it.");

        insertData(db, DBFetchData.Topics.Questions_Negatives, DBFetchData.QuestionTypes.Fill_In,
                "She ___ not drink tea.", "does",
                null, null, null, null, 2,
                "She does not drink tea.");

        insertData(db, DBFetchData.Topics.Questions_Negatives, DBFetchData.QuestionTypes.Translate_HU_EN,
                "Nem megyek iskolába vasárnap.", "I do not go to school on Sunday.",
                null, null, null, null, 2,
                "Negative Present Simple sentence.");

        insertData(db, DBFetchData.Topics.Questions_Negatives, DBFetchData.QuestionTypes.Matching,
                "Did -> ?", "past question",
                "negative sentence", "present routine", "past question", "basic sentence order", 2,
                "Did introduces Past Simple questions.");

        insertData(db, DBFetchData.Topics.Questions_Negatives, DBFetchData.QuestionTypes.MCQ,
                "Which sentence is correct?", "She does not drink tea.",
                "She not drinks tea.", "She does not drink tea.", "She do not drinks tea.", "She did not drinks tea.", 3,
                "Use does not + base form.");

        // Sentence structures
        insertData(db, DBFetchData.Topics.Sentence_Structures, DBFetchData.QuestionTypes.MCQ,
                "Choose the correct sentence.", "I read a book.",
                "Read I a book.", "I a book read.", "I read a book.", "Book I read.", 1,
                "Basic order: Subject + Verb + Object.");

        insertData(db, DBFetchData.Topics.Sentence_Structures, DBFetchData.QuestionTypes.MCQ,
                "Choose the correct sentence.", "She drinks water.",
                "Drinks she water.", "She water drinks.", "She drinks water.", "Water she drinks.", 1,
                "Normal English order is subject first.");

        insertData(db, DBFetchData.Topics.Sentence_Structures, DBFetchData.QuestionTypes.Fill_In,
                "They ___ at home.", "are",
                null, null, null, null, 1,
                "Plural subject are.");

        insertData(db, DBFetchData.Topics.Sentence_Structures, DBFetchData.QuestionTypes.Translate_HU_EN,
                "Ő egy tanár.", "He is a teacher.",
                null, null, null, null, 2,
                "Simple nominal sentence with be.");

        insertData(db, DBFetchData.Topics.Sentence_Structures, DBFetchData.QuestionTypes.Matching,
                "Subject + Verb + Object ?", "basic sentence order",
                "past clue", "negative form", "basic sentence order", "question word", 2,
                "This is the standard simple sentence structure.");

        insertData(db, DBFetchData.Topics.Sentence_Structures, DBFetchData.QuestionTypes.MCQ,
                "Which sentence is correct?", "We are happy.",
                "We happy are.", "Are we happy.", "We are happy.", "We is happy.", 3,
                "Plural subject uses are.");

        insertData(db, DBFetchData.Topics.Vocabulary, DBFetchData.QuestionTypes.MCQ,
                "What is the English word for ház?", "house",
                "book", "house", "tree", "milk", 1,
                "The correct translation of ház is house.");

        insertData(db, DBFetchData.Topics.Vocabulary, DBFetchData.QuestionTypes.MCQ,
                "What is the English word for könyv?", "book",
                "book", "chair", "bread", "window", 1,
                "The correct translation of könyv is book.");

        insertData(db, DBFetchData.Topics.Vocabulary, DBFetchData.QuestionTypes.MCQ,
                "What is the English word for víz?", "water",
                "juice", "water", "school", "friend", 1,
                "The correct translation of víz is water.");

        insertData(db, DBFetchData.Topics.Present_Simple, DBFetchData.QuestionTypes.MCQ,
                "He ___ TV every evening.", "watches",
                "watch", "watches", "watched", "watching", 2,
                "Third person singular takes -es here.");

        insertData(db, DBFetchData.Topics.Present_Simple, DBFetchData.QuestionTypes.MCQ,
                "My sister ___ to music every day.", "listens",
                "listen", "listens", "listening", "listened", 2,
                "My sister is third person singular.");

        insertData(db, DBFetchData.Topics.Past_Simple, DBFetchData.QuestionTypes.MCQ,
                "We ___ at home yesterday.", "stayed",
                "stay", "stays", "stayed", "staying", 2,
                "Yesterday is a Past Simple clue.");

        insertData(db, DBFetchData.Topics.Past_Simple, DBFetchData.QuestionTypes.MCQ,
                "She ___ her grandmother last weekend.", "visited",
                "visit", "visits", "visited", "visiting", 2,
                "Last weekend signals Past Simple.");

        insertData(db, DBFetchData.Topics.Questions_Negatives, DBFetchData.QuestionTypes.MCQ,
                "Which question is correct?", "Do they play football?",
                "Does they play football?", "Do they play football?", "Do they plays football?", "Did they play football every day?", 2,
                "With 'they' in Present Simple, use do + base verb.");

        insertData(db, DBFetchData.Topics.Questions_Negatives, DBFetchData.QuestionTypes.MCQ,
                "Which sentence is correct?", "He does not like coffee.",
                "He do not like coffee.", "He does not like coffee.", "He not likes coffee.", "He did not likes coffee.", 2,
                "Use does not + base form with he.");

        insertData(db, DBFetchData.Topics.Sentence_Structures, DBFetchData.QuestionTypes.MCQ,
                "Choose the correct sentence.", "They play in the garden.",
                "Play they in the garden.", "They in the garden play.", "They play in the garden.", "Garden they play in.", 1,
                "Standard word order is Subject + Verb + Place.");

        insertData(db, DBFetchData.Topics.Sentence_Structures, DBFetchData.QuestionTypes.MCQ,
                "Choose the correct sentence.", "I am a student.",
                "Am I a student.", "I student am.", "I am a student.", "Student I am a.", 1,
                "Use subject + be + complement.");

        insertData(db, DBFetchData.Topics.Sentence_Structures, DBFetchData.QuestionTypes.MCQ,
                "Which sentence is correct?", "The cat is under the table.",
                "The cat under the table is.", "Is the cat under the table.", "The cat is under the table.", "Under the table the cat.", 2,
                "This is the correct statement word order.");

        insertData(db, DBFetchData.Topics.Vocabulary, DBFetchData.QuestionTypes.Fill_In,
                "I sit on a ___.", "chair",
                null, null, null, null, 1,
                "A chair is something you sit on.");

        insertData(db, DBFetchData.Topics.Vocabulary, DBFetchData.QuestionTypes.Fill_In,
                "I open the ___ to look outside.", "window",
                null, null, null, null, 1,
                "You look outside through a window.");

        insertData(db, DBFetchData.Topics.Present_Simple, DBFetchData.QuestionTypes.Fill_In,
                "She ___ (read) a book every night.", "reads",
                null, null, null, null, 2,
                "Third person singular: reads.");

        insertData(db, DBFetchData.Topics.Present_Simple, DBFetchData.QuestionTypes.Fill_In,
                "My father ___ (go) to work by car.", "goes",
                null, null, null, null, 2,
                "Third person singular of go is goes.");

        insertData(db, DBFetchData.Topics.Present_Simple, DBFetchData.QuestionTypes.Fill_In,
                "They ___ (study) English after school.", "study",
                null, null, null, null, 1,
                "With they, use the base form.");

        insertData(db, DBFetchData.Topics.Past_Simple, DBFetchData.QuestionTypes.Fill_In,
                "Yesterday we ___ football.", "played",
                null, null, null, null, 2,
                "Past Simple of play is played.");

        insertData(db, DBFetchData.Topics.Past_Simple, DBFetchData.QuestionTypes.Fill_In,
                "Last night I ___ a film.", "watched",
                null, null, null, null, 2,
                "Past Simple of watch is watched.");

        insertData(db, DBFetchData.Topics.Questions_Negatives, DBFetchData.QuestionTypes.Fill_In,
                "___ you like chocolate?", "Do",
                null, null, null, null, 1,
                "Use Do for Present Simple questions with you.");

        insertData(db, DBFetchData.Topics.Questions_Negatives, DBFetchData.QuestionTypes.Fill_In,
                "He did ___ go to school yesterday.", "not",
                null, null, null, null, 2,
                "Past negative is did not + base form.");

        insertData(db, DBFetchData.Topics.Sentence_Structures, DBFetchData.QuestionTypes.Fill_In,
                "She ___ happy.", "is",
                null, null, null, null, 1,
                "Singular subject uses is.");

        insertData(db, DBFetchData.Topics.Vocabulary, DBFetchData.QuestionTypes.Translate_HU_EN,
                "Ez egy könyv.", "This is a book.",
                null, null, null, null, 1,
                "Simple vocabulary translation.");

        insertData(db, DBFetchData.Topics.Vocabulary, DBFetchData.QuestionTypes.Translate_HU_EN,
                "A kutya a kertben van.", "The dog is in the garden.",
                null, null, null, null, 2,
                "Basic vocabulary and place.");

        insertData(db, DBFetchData.Topics.Present_Simple, DBFetchData.QuestionTypes.Translate_HU_EN,
                "Ő minden nap teát iszik.", "She drinks tea every day.",
                null, null, null, null, 2,
                "Routine in Present Simple.");

        insertData(db, DBFetchData.Topics.Present_Simple, DBFetchData.QuestionTypes.Translate_HU_EN,
                "Mi reggel busszal megyünk iskolába.", "We go to school by bus in the morning.",
                null, null, null, null, 2,
                "Routine sentence in Present Simple.");

        insertData(db, DBFetchData.Topics.Past_Simple, DBFetchData.QuestionTypes.Translate_HU_EN,
                "Tegnap fociztam.", "I played football yesterday.",
                null, null, null, null, 2,
                "Past action with yesterday.");

        insertData(db, DBFetchData.Topics.Past_Simple, DBFetchData.QuestionTypes.Translate_HU_EN,
                "Múlt héten meglátogattuk a nagymamánkat.", "We visited our grandmother last week.",
                null, null, null, null, 3,
                "Past Simple with last week.");

        insertData(db, DBFetchData.Topics.Questions_Negatives, DBFetchData.QuestionTypes.Translate_HU_EN,
                "Szereted a tejet?", "Do you like milk?",
                null, null, null, null, 1,
                "Present Simple question.");

        insertData(db, DBFetchData.Topics.Questions_Negatives, DBFetchData.QuestionTypes.Translate_HU_EN,
                "Ő nem játszik teniszt.", "He does not play tennis.",
                null, null, null, null, 2,
                "Negative Present Simple sentence.");

        insertData(db, DBFetchData.Topics.Sentence_Structures, DBFetchData.QuestionTypes.Translate_HU_EN,
                "Mi boldogok vagyunk.", "We are happy.",
                null, null, null, null, 1,
                "Simple sentence with be.");

        insertData(db, DBFetchData.Topics.Sentence_Structures, DBFetchData.QuestionTypes.Translate_HU_EN,
                "A macska az asztal alatt van.", "The cat is under the table.",
                null, null, null, null, 2,
                "Basic sentence structure with place.");

        insertData(db, DBFetchData.Topics.Vocabulary, DBFetchData.QuestionTypes.Matching,
                "Match the word house? ->", "ház",
                "ablak", "kert", "ház", "tej", 1,
                "House means ház.");

        insertData(db, DBFetchData.Topics.Vocabulary, DBFetchData.QuestionTypes.Matching,
                "Match the word chair? ->", "szék",
                "ajtó", "szék", "víz", "iskola", 1,
                "Chair means szék.");

        insertData(db, DBFetchData.Topics.Present_Simple, DBFetchData.QuestionTypes.Matching,
                "every morning -> ?", "Present Simple",
                "Past Simple", "question form", "Present Simple", "negative clue", 2,
                "every morning usually signals Present Simple.");

        insertData(db, DBFetchData.Topics.Past_Simple, DBFetchData.QuestionTypes.Matching,
                "yesterday -> ?", "Past Simple",
                "Present Simple", "Past Simple", "future form", "question word", 2,
                "Yesterday is a Past Simple clue.");

        insertData(db, DBFetchData.Topics.Questions_Negatives, DBFetchData.QuestionTypes.Matching,
                "does not -> ?", "negative sentence",
                "question word", "past clue", "negative sentence", "basic order", 2,
                "Does not is a negative form.");

        insertData(db, DBFetchData.Topics.Sentence_Structures, DBFetchData.QuestionTypes.Matching,
                "Subject + be + complement -> ?", "simple be sentence",
                "past question", "simple be sentence", "negative marker", "time expression", 2,
                "This is a basic sentence pattern with be.");

    }
    @Override
    public void onCreate(SQLiteDatabase db) {

        // QUESTIONS TABLE
        db.execSQL("CREATE TABLE questions (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "topic TEXT," +
                "questionType TEXT NOT NULL,"+
                "Prompt TEXT NOT NULL," +
                "correctAnswer TEXT NOT NULL," +
                "optionA TEXT," +
                "optionB TEXT," +
                "optionC TEXT," +
                "optionD TEXT," +
                "difficulty INTEGER NOT NULL," +
                "explanation TEXT" + ")");


        //TOPICS TABLE
        db.execSQL(DBFetchData.Table.CreateTable +
                DBFetchData.Topics.Table +
                DBFetchData.Topics.ID +
                DBFetchData.Table.IdAutoIncrement +
                DBFetchData.Topics.Code +
                DBFetchData.Table.TextUniqueNotNull +
                DBFetchData.Topics.Title +
                DBFetchData.Table.TextNotNull +
                DBFetchData.Topics.Description +
                DBFetchData.Table.TextMsg
                );




        //ANSWERS TABLE
        db.execSQL("CREATE TABLE answers (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "questionId INTEGER," +
                "topic TEXT," +
                "questionType TEXT,"+
                "difficulty INTEGER," +
                "userAnswer TEXT," +
                "isCorrect INTEGER," +
                "mode TEXT," +
                "timestamp INTEGER)");

        // RESULTS TABLE
        db.execSQL(
                "CREATE TABLE results (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "mode TEXT," +
                        "topic TEXT," +
                        "allQuestions INTEGER," +
                        "correct INTEGER," +
                        "wrong INTEGER," +
                        "score INTEGER," +
                        "timestamp INTEGER" +
                        ")");
        insertQuestions(db);

        db.execSQL("INSERT INTO topics (Code, Title, Description) VALUES ('Vocabulary', 'Vocabulary', 'Everyday English words')");
        db.execSQL("INSERT INTO topics (Code, Title, Description) VALUES ('PresentSimple', 'Present Simple', 'Habits and daily routines')");
        db.execSQL("INSERT INTO topics (Code, Title, Description) VALUES ('PastSimple', 'Past Simple', 'Finished actions in the past')");
        db.execSQL("INSERT INTO topics (Code, Title, Description) VALUES ('QuestionsNegatives', 'Questions and Negatives', 'Question and negative forms')");
        db.execSQL("INSERT INTO topics (Code, Title, Description) VALUES ('SentenceStructures', 'Sentence Structures', 'Basic word order in sentences')");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int OldVersion, int NewVersion) {
        db.execSQL("DROP TABLE IF EXISTS questions");
        db.execSQL("DROP TABLE IF EXISTS results");
        db.execSQL("DROP TABLE IF EXISTS answers");
        db.execSQL("DROP TABLE IF EXISTS topics");

        onCreate(db);
    }
}


