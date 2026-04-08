package com.src.smartlearn.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import com.src.smartlearn.database.DBHelper;
import com.src.smartlearn.model.Questions;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;

//Handles the Database Query
//Connects to the database(SQLite)
//Loads questions from database
//Return Question objects
//Saves answers to the database
//Saves final results to the database

public class QuestionRepo {

    private DBHelper dbHelper;

    public QuestionRepo(Context context){
        dbHelper = new DBHelper(context);
    }

    //Function to get random questions for exerciseTest


    public Questions getRandomQuestionByTopicAndDifficulty(String topic, int difficulty, Set<Integer> excludeIds) {
        //Non-repeatable questions since the excludeId set of hash stores the ids of the question.
        //Once a question is loaded, its ID is added immediately
        //That question cannot appear again in the same exercise session
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        StringBuilder sql = new StringBuilder(
                "SELECT * FROM questions WHERE topic=? AND difficulty=?"
        );

        ArrayList<String> args = new ArrayList<>();
        args.add(topic);
        args.add(String.valueOf(difficulty));

        if (excludeIds != null && !excludeIds.isEmpty()) {
            sql.append(" AND id NOT IN (");
            int i = 0;
            for (Integer ignored : excludeIds) {
                if (i > 0) sql.append(",");
                sql.append("?");
                i++;
            }
            sql.append(")");

            for (Integer id : excludeIds) {
                args.add(String.valueOf(id));
            }
        }

        sql.append(" ORDER BY RANDOM() LIMIT 1");

        Cursor cursor = db.rawQuery(sql.toString(), args.toArray(new String[0]));
        Questions q = null;

        if (cursor.moveToFirst()) {
            q = fromC(cursor);
        }
        cursor.close();

        if (q == null) {
            StringBuilder fallbackSql = new StringBuilder(
                    "SELECT * FROM questions WHERE topic=?"
            );

            ArrayList<String> fallbackArgs = new ArrayList<>();
            fallbackArgs.add(topic);

            if (excludeIds != null && !excludeIds.isEmpty()) {
                fallbackSql.append(" AND id NOT IN (");
                int i = 0;
                for (Integer ignored : excludeIds) {
                    if (i > 0) fallbackSql.append(",");
                    fallbackSql.append("?");
                    i++;
                }
                fallbackSql.append(")");

                for (Integer id : excludeIds) {
                    fallbackArgs.add(String.valueOf(id));
                }
            }

            fallbackSql.append(" ORDER BY RANDOM() LIMIT 1");

            Cursor fallback = db.rawQuery(
                    fallbackSql.toString(),
                    fallbackArgs.toArray(new String[0])
            );

            if (fallback.moveToFirst()) {
                q = fromC(fallback);
            }
            fallback.close();
        }

        return q;
    }
    public String getRandomTopic() {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT DISTINCT topic FROM questions ORDER BY RANDOM() LIMIT 1", null);

        String topic = null;
        if (c.moveToFirst()) {
            topic = c.getString(0);
        }
        c.close();
        return topic;
    }
    public List<Questions> getRandomTestQuestions(int limit){
        SQLiteDatabase sqLiteDatabase = dbHelper.getReadableDatabase();
        Cursor cursor = sqLiteDatabase.rawQuery(
                "SELECT * FROM questions ORDER BY RANDOM() LIMIT " + limit, null);

        List<Questions> questionsList = new ArrayList<>();

        if (cursor.moveToFirst()) {
            do {
                questionsList.add(fromC(cursor));
            }while(cursor.moveToNext());
        }

        cursor.close();
        return questionsList;
    }

    public void saveAnswers(int questionId, String topic,String questionType,int difficulty, String userAnswer,
                            boolean isCorrect, String mode){
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put("questionId", questionId);
        values.put("topic", topic);
        values.put("questionType",questionType);
        values.put("difficulty", difficulty);
        values.put("userAnswer", userAnswer);
        values.put("isCorrect", isCorrect ? 1 : 0);
        values.put("mode", mode);
        values.put("timestamp", System.currentTimeMillis());

        db.insert("answers", null, values);
    }

    public void saveResults(String mode, String topic, int allQuestions, int correct, int wrong){
        int score = (allQuestions == 0) ? 0 : (correct * 100) / allQuestions;

        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues contentValues = new ContentValues();


        contentValues.put("mode", mode);
        contentValues.put("topic", topic);
        contentValues.put("allQuestions", allQuestions);
        contentValues.put("correct", correct);
        contentValues.put("wrong", wrong);
        contentValues.put("score", score);
        contentValues.put("timestamp", System.currentTimeMillis());

        db.insert("results", null, contentValues);
    }
    public boolean isAnswerCorrect(Questions question, String userAnswer){
        if(question == null || userAnswer == null){
            return false;
        }
        return normalizeAnswer(userAnswer).equals(normalizeAnswer(question.getCorrectAnswer()));
    }
    private String normalizeAnswer(String answer){
        return answer.trim().replaceAll("\\s+", " ").toLowerCase(Locale.ROOT);
    }

    public StatsSummary getOverallStats() {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor c = db.rawQuery(
                "SELECT COUNT(*), IFNULL(SUM(correct),0), IFNULL(SUM(wrong),0), IFNULL(AVG(score),0) FROM results",
                null
        );

        StatsSummary summary = new StatsSummary();
        if (c.moveToFirst()) {
            summary.sessions = c.getInt(0);
            summary.correct = c.getInt(1);
            summary.wrong = c.getInt(2);
            summary.avgScore = c.getInt(3);
        }
        c.close();
        return summary;
    }

    public StatsSummary getTopicStats(String topic) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor c = db.rawQuery(
                "SELECT COUNT(*), IFNULL(SUM(correct),0), IFNULL(SUM(wrong),0), IFNULL(AVG(score),0) FROM results WHERE topic=?",
                new String[]{topic}
        );

        StatsSummary summary = new StatsSummary();
        if (c.moveToFirst()) {
            summary.sessions = c.getInt(0);
            summary.correct = c.getInt(1);
            summary.wrong = c.getInt(2);
            summary.avgScore = c.getInt(3);
        }
        c.close();
        return summary;
    }


    private String buildExcludeClause(Set<Integer> excludeIds) {
        if (excludeIds == null || excludeIds.isEmpty()) return "";
        StringBuilder sb = new StringBuilder(" AND id NOT IN (");
        for (int i = 0; i < excludeIds.size(); i++) {
            sb.append("?");
            if (i < excludeIds.size() - 1) sb.append(",");
        }
        sb.append(")");
        return sb.toString();
    }

    private void addExcludeArgs(List<String> args, Set<Integer> excludeIds) {
        if (excludeIds == null) return;
        for (Integer id : excludeIds) {
            args.add(String.valueOf(id));
        }
    }

    private Questions fromC(Cursor cursor){
        return new Questions(
                cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                cursor.getString(cursor.getColumnIndexOrThrow("topic")),
                cursor.getString(cursor.getColumnIndexOrThrow("questionType")),
                cursor.getString(cursor.getColumnIndexOrThrow("Prompt")),
                cursor.getString(cursor.getColumnIndexOrThrow("correctAnswer")),
                cursor.getString(cursor.getColumnIndexOrThrow("optionA")),
                cursor.getString(cursor.getColumnIndexOrThrow("optionB")),
                cursor.getString(cursor.getColumnIndexOrThrow("optionC")),
                cursor.getString(cursor.getColumnIndexOrThrow("optionD")),
                cursor.getInt(cursor.getColumnIndexOrThrow("difficulty")),
                cursor.getString(cursor.getColumnIndexOrThrow("explanation"))
        );
    }

    public static class StatsSummary {
        public int sessions;
        public int correct;
        public int wrong;
        public int avgScore;
    }
}
