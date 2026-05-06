package com.example.merahisaab.Utils

import android.content.Context
import com.example.merahisaab.R
import java.io.FileOutputStream

object DatabaseCopyHelper {

    fun copyDatabase(context: Context) {
        val dbName = "kiryana.db"
        val dbPath = context.getDatabasePath(dbName)

        // If already exists → skip
        if (dbPath.exists()) return

        dbPath.parentFile?.mkdirs()

        try {
            val inputStream = context.resources.openRawResource(R.raw.mera_hisaab_db)
            val outputStream = FileOutputStream(dbPath)

            val buffer = ByteArray(1024)
            var length: Int

            while (inputStream.read(buffer).also { length = it } > 0) {
                outputStream.write(buffer, 0, length)
            }

            outputStream.flush()
            outputStream.close()
            inputStream.close()

        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}