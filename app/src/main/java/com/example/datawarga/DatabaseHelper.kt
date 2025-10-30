package com.example.datawarga

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

data class Warga(
    val id: Int = 0,
    val nama: String,
    val nik: String,
    val kabupaten: String,
    val kecamatan: String,
    val desa: String,
    val rt: String,
    val rw: String,
    val gender: String,
    val status: String
)

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "datawarga.db"
        private const val DATABASE_VERSION = 1
        private const val TABLE_WARGA = "warga"
        private const val ID = "id"
        private const val NAMA = "nama"
        private const val NIK = "nik"
        private const val KABUPATEN = "kabupaten"
        private const val KECAMATAN = "kecamatan"
        private const val DESA = "desa"
        private const val RT = "rt"
        private const val RW = "rw"
        private const val GENDER = "gender"
        private const val STATUS = "status"
    }

    override fun onCreate(db: SQLiteDatabase?) {
        val createTable = """
            CREATE TABLE $TABLE_WARGA (
                $ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $NAMA TEXT,
                $NIK TEXT,
                $KABUPATEN TEXT,
                $KECAMATAN TEXT,
                $DESA TEXT,
                $RT TEXT,
                $RW TEXT,
                $GENDER TEXT,
                $STATUS TEXT
            )
        """.trimIndent()
        db?.execSQL(createTable)
    }

    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
        db?.execSQL("DROP TABLE IF EXISTS $TABLE_WARGA")
        onCreate(db)
    }

    fun insertWarga(warga: Warga): Boolean {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(NAMA, warga.nama)
            put(NIK, warga.nik)
            put(KABUPATEN, warga.kabupaten)
            put(KECAMATAN, warga.kecamatan)
            put(DESA, warga.desa)
            put(RT, warga.rt)
            put(RW, warga.rw)
            put(GENDER, warga.gender)
            put(STATUS, warga.status)
        }
        val result = db.insert(TABLE_WARGA, null, values)
//        db.close()
        return result != -1L
    }

    fun getAllWarga(): List<Warga> {
        val list = mutableListOf<Warga>()
        val db = readableDatabase
        val cursor: Cursor = db.rawQuery("SELECT * FROM $TABLE_WARGA", null)
        if (cursor.moveToFirst()) {
            do {
                val warga = Warga(
                    id = cursor.getInt(0),
                    nama = cursor.getString(1),
                    nik = cursor.getString(2),
                    kabupaten = cursor.getString(3),
                    kecamatan = cursor.getString(4),
                    desa = cursor.getString(5),
                    rt = cursor.getString(6),
                    rw = cursor.getString(7),
                    gender = cursor.getString(8),
                    status = cursor.getString(9)
                )
                list.add(warga)
            } while (cursor.moveToNext())
        }
        cursor.close()
//        db.close()
        return list
    }

    fun deleteAllData() {
        val db = writableDatabase
        db.execSQL("DELETE FROM $TABLE_WARGA")
//        db.close()
    }
}
