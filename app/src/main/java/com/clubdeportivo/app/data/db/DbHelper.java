package com.clubdeportivo.app.data.db;

import android.content.Context;
import com.clubdeportivo.app.DatabaseHelper;

/** Fachada de compatibilidad sobre el SQLiteOpenHelper original del proyecto. */
public class DbHelper extends DatabaseHelper {
    public DbHelper(Context context) { super(context); }
}
