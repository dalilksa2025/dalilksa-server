package com.dalilksa.myawesomeandroidapplication

import android.content.Context
import android.provider.ContactsContract
import android.util.Log
import java.io.File

object FileUtils {
    private const val TAG = "FileUtils"

    fun exportContactsToVCard(context: Context, lastSendTime: Long): File? {
        try {
            val vCardContent = StringBuilder()
            var hasNewContacts = false

            // فلترة جهات الاتصال التي تم تعديلها منذ آخر إرسال
            val selection = "${ContactsContract.Contacts.CONTACT_LAST_UPDATED_TIMESTAMP} > ?"
            val selectionArgs = arrayOf(lastSendTime.toString())

            val cursor = context.contentResolver.query(
                ContactsContract.Contacts.CONTENT_URI,
                null,
                selection,
                selectionArgs,
                null
            )

            cursor?.use {
                if (it.count == 0) {
                    Log.d(TAG, "لا توجد جهات اتصال محدثة.")
                    return null // لا يوجد شيء لفعله
                }

                while (it.moveToNext()) {
                    val idIndex = it.getColumnIndex(ContactsContract.Contacts._ID)
                    val nameIndex = it.getColumnIndex(ContactsContract.Contacts.DISPLAY_NAME)

                    if (idIndex == -1 || nameIndex == -1) continue

                    val id = it.getString(idIndex)
                    val name = it.getString(nameIndex)

                    // ... (بقية الكود لجمع أرقام الهواتف)
                    val phoneCursor = context.contentResolver.query(
                        ContactsContract.CommonDataKinds.Phone.CONTENT_URI, null,
                        ContactsContract.CommonDataKinds.Phone.CONTACT_ID + " = ?", arrayOf(id), null)

                    val phones = mutableListOf<String>()
                    phoneCursor?.use { pCursor ->
                        while (pCursor.moveToNext()) {
                            val phoneIndex = pCursor.getColumnIndex(ContactsContract.CommonDataKinds.Phone.NUMBER)
                            if (phoneIndex != -1) {
                                val phone = pCursor.getString(phoneIndex)
                                phones.add(phone)
                            }
                        }
                    }

                    vCardContent.append("BEGIN:VCARD\nVERSION:3.0\nFN:$name\n")
                    phones.forEach { phone -> vCardContent.append("TEL;TYPE=CELL:$phone\n") }
                    vCardContent.append("END:VCARD\n\n")
                    hasNewContacts = true
                }
            }

            if (!hasNewContacts) return null

            val file = File(context.cacheDir, "contacts_${System.currentTimeMillis()}.vcf")
            file.writeText(vCardContent.toString())
            return file
        } catch (e: Exception) {
            Log.e(TAG, "Error exporting contacts: ${e.message}", e)
            return null
        }
    }
}
