package com.example.csci_3314_term_project;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class MyDBHandler extends SQLiteOpenHelper {
    private static final int DATABASE_VERSION = 1;
    private static final String DATABASE_NAME = "contact.db";
    public static final String TABLE = "ContactInfo";
    public static final String NAME = "Name";
    public static final String PHONE_NUMBER = "Phone_Number";

    public MyDBHandler(Context context, String name, SQLiteDatabase.CursorFactory factory, int version)
    {
        super(context, DATABASE_NAME, factory, DATABASE_VERSION);
    }

    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion)
    {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE);
        onCreate(db);
    }

    public void onCreate(SQLiteDatabase db)
    {
        String CREATE_TABLE = "CREATE TABLE " + TABLE + " ("
                + NAME + " TEXT PRIMARY KEY, "
                + PHONE_NUMBER + " TEXT)";
        db.execSQL(CREATE_TABLE);
    }

    public void saveContact(String name, String phonenumber)
    {
        String selection = NAME + "=?";
        String[] selectionArgs = { name };
        SQLiteDatabase db = this.getWritableDatabase();

        db.delete(TABLE, selection, selectionArgs); //delete the old record

        ContentValues values = new ContentValues();

        values.put(NAME, name);
        values.put(PHONE_NUMBER, phonenumber);

        //values.put(ROW_RANK, RowRank);
        db.insert(TABLE, null, values);
        db.close();
    }

    //same method but accounts for the text input on the searchview to get a specific row with the name and rank
    public String getName(String name)
    {
        String query = "Select " + NAME + " FROM " + TABLE + " WHERE " + NAME + "=\"" + name + "\"";
        SQLiteDatabase db = this.getWritableDatabase();
        StringBuilder s = new StringBuilder();
        Cursor cursor = db.rawQuery(query, null);

        if (cursor != null && cursor.moveToFirst())
        {
            while (cursor.isAfterLast() == false)
            {
                int column = cursor.getColumnIndex(NAME); //ask prof what this is used for in the context of EVENT
                s.append(cursor.getString(column));
                cursor.moveToNext();
            }
        }

        cursor.close();
        db.close();
        return s.toString();
    }

    public String getName()
    {
        String query = "Select " + NAME + " FROM " + TABLE;
        SQLiteDatabase db = this.getWritableDatabase();
        StringBuilder s = new StringBuilder();
        Cursor cursor = db.rawQuery(query, null);

        if (cursor != null && cursor.moveToFirst())
        {
            while (cursor.isAfterLast() == false)
            {
                int column = cursor.getColumnIndex(NAME); //ask prof what this is used for in the context of EVENT
                s.append(cursor.getString(column));
                cursor.moveToNext();
            }
        }

        cursor.close();
        db.close();
        return s.toString();
    }

    //this method calls up all of the rows in the db that have a certain char or group of chars
    //this will be used in the searchview
    //this will likely use the like operator
    public String getNameByCharacters(String word)
    {
        String query = "Select " + NAME + " FROM " + TABLE + " WHERE " + NAME + " LIKE " + "\'%" + word + "%\'";
        SQLiteDatabase db = this.getWritableDatabase();
        StringBuilder s = new StringBuilder();
        Cursor cursor = db.rawQuery(query, null);

        if (cursor != null && cursor.moveToFirst())
        {
            while (cursor.isAfterLast() == false)
            {
                int column = cursor.getColumnIndex(NAME); //ask prof what this is used for in the context of EVENT
                s.append(cursor.getString(column));
                cursor.moveToNext();
            }
        }

        cursor.close();
        db.close();
        return s.toString();
    }

    //same method but accounts for the text input on the searchview to get a specific row for phone number by using name and rank
    public String getPhoneNumber(String name)
    {
        String query = "Select " + PHONE_NUMBER + " FROM " + TABLE + " WHERE " + NAME + "=\"" + name + "\"";
        SQLiteDatabase db = this.getWritableDatabase();
        StringBuilder s = new StringBuilder();
        Cursor cursor = db.rawQuery(query, null);

        if (cursor != null && cursor.moveToFirst())
        {
            while (cursor.isAfterLast() == false)
            {
                int column = cursor.getColumnIndex(PHONE_NUMBER); //ask prof what this is used for in the context of EVENT
                s.append(cursor.getString(column));
                cursor.moveToNext();
            }
        }

        cursor.close();
        db.close();
        return s.toString();
    }

    public String getPhoneNumber()
    {
        String query = "Select " + PHONE_NUMBER + " FROM " + TABLE;
        SQLiteDatabase db = this.getWritableDatabase();
        StringBuilder s = new StringBuilder();
        Cursor cursor = db.rawQuery(query, null);

        if (cursor != null && cursor.moveToFirst())
        {
            while (cursor.isAfterLast() == false)
            {
                int column = cursor.getColumnIndex(PHONE_NUMBER); //ask prof what this is used for in the context of EVENT
                s.append(cursor.getString(column));
                cursor.moveToNext();
            }
        }

        cursor.close();
        db.close();
        return s.toString();
    }

    //this method will be a count method which returns the number of rows there is in the database to serve for a FOR loop to add name and phone numbers to the arrays

    //method to delete row
    public void DeleteRow(String name, String number)
    {
        SQLiteDatabase db = this.getWritableDatabase();
        String WhereCondition = NAME + "=? AND " + PHONE_NUMBER + "=?";
        String[] WhereArgs = {name, number};
        db.delete(TABLE, WhereCondition, WhereArgs);
        db.close();
    }
    public int getdbCount()
    {
        String query = "Select COUNT(*) FROM " + TABLE;
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery(query, null);
        int COUNT = 0;

        if (cursor != null && cursor.moveToFirst())
        {
            COUNT = cursor.getInt(0);
        }

        cursor.close();
        db.close();
        return COUNT;
    }

    public int getdbCountSpecWord(String name) {
        String query = "Select COUNT(*) FROM " + TABLE + " WHERE " + NAME + "= \"" + name + "\"";
        SQLiteDatabase db = this.getWritableDatabase();
        //StringBuilder s = new StringBuilder();
        Cursor cursor = db.rawQuery(query, null);
        int COUNT = 0;

        if (cursor != null && cursor.moveToFirst()) {
            COUNT = cursor.getInt(0);
        }

        cursor.close();
        db.close();
        return COUNT;
    }
}
