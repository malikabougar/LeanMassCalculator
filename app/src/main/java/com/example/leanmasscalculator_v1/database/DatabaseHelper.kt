package com.example.leanmasscalculator_v1.database

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.example.leanmasscalculator_v1.models.Calculation
import com.example.leanmasscalculator_v1.models.User

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, DB_NAME, null, DB_VERSION) {

    companion object {
        private const val DB_NAME    = "leanmass.db"
        private const val DB_VERSION = 1

        private const val TABLE_USERS = "users"
        private const val TABLE_CALCS = "calculations"
    }

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("""
            CREATE TABLE $TABLE_USERS (
                id            INTEGER PRIMARY KEY AUTOINCREMENT,
                email         TEXT    UNIQUE NOT NULL,
                password_hash TEXT    NOT NULL,
                genre         TEXT    NOT NULL
            )
        """.trimIndent())

        db.execSQL("""
            CREATE TABLE $TABLE_CALCS (
                id           INTEGER PRIMARY KEY AUTOINCREMENT,
                user_id      INTEGER NOT NULL,
                poids        REAL    NOT NULL,
                taille       REAL    NOT NULL,
                genre        TEXT    NOT NULL,
                lbm          REAL    NOT NULL,
                satisfaisant INTEGER NOT NULL,
                date_time    TEXT    NOT NULL,
                FOREIGN KEY(user_id) REFERENCES $TABLE_USERS(id)
            )
        """.trimIndent())
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_CALCS")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_USERS")
        onCreate(db)
    }

    fun insertUser(user: User): Long {
        return writableDatabase.use { db ->
            val cv = ContentValues().apply {
                put("email",         user.email)
                put("password_hash", user.passwordHash)
                put("genre",         user.genre)
            }
            db.insert(TABLE_USERS, null, cv)
        }
    }

    fun getUserByEmail(email: String): User? {
        return readableDatabase.use { db ->
            db.rawQuery(
                "SELECT * FROM $TABLE_USERS WHERE email = ?",
                arrayOf(email)
            ).use { cursor ->
                if (cursor.moveToFirst()) {
                    User(
                        id           = cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                        email        = cursor.getString(cursor.getColumnIndexOrThrow("email")),
                        passwordHash = cursor.getString(cursor.getColumnIndexOrThrow("password_hash")),
                        genre        = cursor.getString(cursor.getColumnIndexOrThrow("genre"))
                    )
                } else null
            }
        }
    }

    fun emailExists(email: String): Boolean = getUserByEmail(email) != null

    fun insertCalculation(calc: Calculation): Long {
        return writableDatabase.use { db ->
            val cv = ContentValues().apply {
                put("user_id",      calc.userId)
                put("poids",        calc.poids)
                put("taille",       calc.taille)
                put("genre",        calc.genre)
                put("lbm",          calc.lbm)
                put("satisfaisant", if (calc.satisfaisant) 1 else 0)
                put("date_time",    calc.dateTime)
            }
            db.insert(TABLE_CALCS, null, cv)
        }
    }

    fun getCalculationsByUser(userId: Int): List<Calculation> {
        return readableDatabase.use { db ->
            db.rawQuery(
                "SELECT * FROM $TABLE_CALCS WHERE user_id = ? ORDER BY id DESC",
                arrayOf(userId.toString())
            ).use { cursor ->
                buildList {
                    while (cursor.moveToNext()) {
                        add(
                            Calculation(
                                id           = cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                                userId       = cursor.getInt(cursor.getColumnIndexOrThrow("user_id")),
                                poids        = cursor.getDouble(cursor.getColumnIndexOrThrow("poids")),
                                taille       = cursor.getDouble(cursor.getColumnIndexOrThrow("taille")),
                                genre        = cursor.getString(cursor.getColumnIndexOrThrow("genre")),
                                lbm          = cursor.getDouble(cursor.getColumnIndexOrThrow("lbm")),
                                satisfaisant = cursor.getInt(cursor.getColumnIndexOrThrow("satisfaisant")) == 1,
                                dateTime     = cursor.getString(cursor.getColumnIndexOrThrow("date_time"))
                            )
                        )
                    }
                }
            }
        }
    }

    fun deleteCalculation(calcId: Int) {
        writableDatabase.use { db ->
            db.delete(TABLE_CALCS, "id = ?", arrayOf(calcId.toString()))
        }
    }
}
