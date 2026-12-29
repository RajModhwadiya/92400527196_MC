package com.raj.lab8;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.sql.SQLException;

public class SQLLite extends SQLiteOpenHelper {
    public SQLLite(MainActivity mainActivity) {
        super(mainActivity,"DBASE",null,1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("create table emp(ENAME TEXT,ECONTACT TEXT,EADDRESS TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("drop table if exists emp");
        onCreate(db);
    }

    public boolean insertData(String NAME,String CONTACT,String ADDRESS){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("ENAME",NAME);
        cv.put("ECONTACT",CONTACT);
        cv.put("EADDRESS",ADDRESS);
        db.insert("emp",null,cv);

        return true;
    }
}
