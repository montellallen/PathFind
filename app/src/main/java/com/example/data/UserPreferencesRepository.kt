package com.example.data

import android.content.Context
import android.net.Uri
import android.provider.OpenableColumns
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "pathfind_profile")

private const val MAX_RESUME_BYTES = 15L * 1024L * 1024L // 15 MB safety cap
private const val MAX_PHOTO_BYTES = 12L * 1024L * 1024L // 12 MB safety cap

data class UserProfilePrefs(
    val displayName: String = "",
    val headline: String = "",
    val birthMonth: String = "",
    val birthDay: String = "",
    val birthYear: String = "",
    val zipCode: String = "32202",
    val situation: String = "Looking for a career pivot",
    val hasCompletedOnboarding: Boolean = false,
    val profilePicturePath: String? = null,
    val resumeFilePath: String? = null,
    val resumeFileName: String? = null,
    val resumeMimeType: String? = null,
    val resumeSizeBytes: Long = 0L,
    val resumeUpdatedAt: Long = 0L,
    val resumeScanJson: String? = null,
)

data class SavedResumeInfo(
    val filePath: String,
    val fileName: String,
    val mimeType: String,
    val sizeBytes: Long,
    val updatedAt: Long,
)

class UserPreferencesRepository(private val context: Context) {

    private object Keys {
        val DISPLAY_NAME = stringPreferencesKey("display_name")
        val HEADLINE = stringPreferencesKey("headline")
        val BIRTH_MONTH = stringPreferencesKey("birth_month")
        val BIRTH_DAY = stringPreferencesKey("birth_day")
        val BIRTH_YEAR = stringPreferencesKey("birth_year")
        val ZIP_CODE = stringPreferencesKey("zip_code")
        val SITUATION = stringPreferencesKey("situation")
        val ONBOARDING_DONE = booleanPreferencesKey("onboarding_done")
        val PROFILE_PICTURE_PATH = stringPreferencesKey("profile_picture_path")
        val RESUME_FILE_PATH = stringPreferencesKey("resume_file_path")
        val RESUME_FILE_NAME = stringPreferencesKey("resume_file_name")
        val RESUME_MIME_TYPE = stringPreferencesKey("resume_mime_type")
        val RESUME_SIZE_BYTES = longPreferencesKey("resume_size_bytes")
        val RESUME_UPDATED_AT = longPreferencesKey("resume_updated_at")
        val RESUME_SCAN_JSON = stringPreferencesKey("resume_scan_json")
    }

    val userProfileFlow: Flow<UserProfilePrefs> = context.dataStore.data.map { prefs ->
        val savedPhotoPath = prefs[Keys.PROFILE_PICTURE_PATH]?.takeIf { path ->
            path.isNotBlank() && File(path).exists()
        }
        val savedResumePath = prefs[Keys.RESUME_FILE_PATH]?.takeIf { path ->
            path.isNotBlank() && File(path).exists()
        }
        UserProfilePrefs(
            displayName = prefs[Keys.DISPLAY_NAME] ?: "",
            headline = prefs[Keys.HEADLINE] ?: "",
            birthMonth = prefs[Keys.BIRTH_MONTH] ?: "",
            birthDay = prefs[Keys.BIRTH_DAY] ?: "",
            birthYear = prefs[Keys.BIRTH_YEAR] ?: "",
            zipCode = prefs[Keys.ZIP_CODE] ?: "32202",
            situation = prefs[Keys.SITUATION] ?: "Looking for a career pivot",
            hasCompletedOnboarding = prefs[Keys.ONBOARDING_DONE] ?: false,
            profilePicturePath = savedPhotoPath,
            resumeFilePath = savedResumePath,
            resumeFileName = if (savedResumePath != null) prefs[Keys.RESUME_FILE_NAME] else null,
            resumeMimeType = if (savedResumePath != null) prefs[Keys.RESUME_MIME_TYPE] else null,
            resumeSizeBytes = if (savedResumePath != null) prefs[Keys.RESUME_SIZE_BYTES] ?: 0L else 0L,
            resumeUpdatedAt = if (savedResumePath != null) prefs[Keys.RESUME_UPDATED_AT] ?: 0L else 0L,
            resumeScanJson = if (savedResumePath != null) prefs[Keys.RESUME_SCAN_JSON] else null,
        )
    }

    suspend fun saveProfile(
        displayName: String,
        headline: String,
        birthMonth: String,
        birthDay: String,
        birthYear: String,
        zipCode: String,
        situation: String,
    ) {
        context.dataStore.edit { prefs ->
            prefs[Keys.DISPLAY_NAME] = displayName.trim()
            prefs[Keys.HEADLINE] = headline.trim()
            prefs[Keys.BIRTH_MONTH] = birthMonth
            prefs[Keys.BIRTH_DAY] = birthDay
            prefs[Keys.BIRTH_YEAR] = birthYear
            prefs[Keys.ZIP_CODE] = zipCode
            prefs[Keys.SITUATION] = situation
            prefs[Keys.ONBOARDING_DONE] = true
        }
    }

    suspend fun saveProfilePictureFromUri(uri: Uri): String? = withContext(Dispatchers.IO) {
        try {
            val resolver = context.contentResolver
            val dir = File(context.filesDir, "profile").apply { mkdirs() }
            val ext = when (resolver.getType(uri)) {
                "image/png" -> "png"
                "image/webp" -> "webp"
                else -> "jpg"
            }
            val target = File(dir, "avatar_${System.currentTimeMillis()}.$ext")
            var totalCopied = 0L

            val copied = resolver.openInputStream(uri)?.use { input ->
                FileOutputStream(target).use { output ->
                    val buffer = ByteArray(8192)
                    while (true) {
                        val read = input.read(buffer)
                        if (read == -1) break
                        totalCopied += read
                        if (totalCopied > MAX_PHOTO_BYTES) {
                            return@withContext null
                        }
                        output.write(buffer, 0, read)
                    }
                    true
                }
            } ?: false

            if (!copied || totalCopied == 0L) {
                target.delete()
                return@withContext null
            }

            // Clean up any older avatar files in the profile directory
            dir.listFiles()?.forEach { file ->
                if (file.absolutePath != target.absolutePath) {
                    file.delete()
                }
            }

            context.dataStore.edit { prefs ->
                prefs[Keys.PROFILE_PICTURE_PATH] = target.absolutePath
            }
            target.absolutePath
        } catch (_: Exception) {
            null
        }
    }

    suspend fun removeProfilePicture() = withContext(Dispatchers.IO) {
        val dir = File(context.filesDir, "profile")
        dir.listFiles()?.forEach { it.delete() }
        context.dataStore.edit { prefs ->
            prefs.remove(Keys.PROFILE_PICTURE_PATH)
        }
    }

    suspend fun saveResumeFromUri(uri: Uri): SavedResumeInfo? = withContext(Dispatchers.IO) {
        try {
            val resolver = context.contentResolver
            val metadata = queryDocumentMeta(uri)
            if (metadata.sizeBytes > MAX_RESUME_BYTES) {
                return@withContext null
            }

            val mimeType = resolver.getType(uri) ?: guessMimeType(metadata.displayName)
            val safeFileName = sanitizeFileName(metadata.displayName)
            val dir = File(context.filesDir, "resumes").apply { mkdirs() }
            val target = File(dir, "${System.currentTimeMillis()}_$safeFileName")

            var totalCopied = 0L
            val copied = resolver.openInputStream(uri)?.use { input ->
                FileOutputStream(target).use { output ->
                    val buffer = ByteArray(8192)
                    while (true) {
                        val read = input.read(buffer)
                        if (read == -1) break
                        totalCopied += read
                        if (totalCopied > MAX_RESUME_BYTES) {
                            target.delete()
                            return@withContext null
                        }
                        output.write(buffer, 0, read)
                    }
                    true
                }
            } ?: false

            if (!copied || totalCopied == 0L) {
                target.delete()
                return@withContext null
            }

            // Keep only the current resume file on disk
            dir.listFiles()?.forEach { file ->
                if (file.absolutePath != target.absolutePath) {
                    file.delete()
                }
            }

            val now = System.currentTimeMillis()
            val saved = SavedResumeInfo(
                filePath = target.absolutePath,
                fileName = safeFileName,
                mimeType = mimeType,
                sizeBytes = totalCopied,
                updatedAt = now,
            )

            context.dataStore.edit { prefs ->
                prefs[Keys.RESUME_FILE_PATH] = saved.filePath
                prefs[Keys.RESUME_FILE_NAME] = saved.fileName
                prefs[Keys.RESUME_MIME_TYPE] = saved.mimeType
                prefs[Keys.RESUME_SIZE_BYTES] = saved.sizeBytes
                prefs[Keys.RESUME_UPDATED_AT] = saved.updatedAt
                prefs.remove(Keys.RESUME_SCAN_JSON)
            }
            saved
        } catch (_: Exception) {
            null
        }
    }

    suspend fun saveResumeScanJson(json: String) {
        context.dataStore.edit { prefs ->
            prefs[Keys.RESUME_SCAN_JSON] = json
        }
    }

    suspend fun removeResume() = withContext(Dispatchers.IO) {
        val dir = File(context.filesDir, "resumes")
        dir.listFiles()?.forEach { it.delete() }
        context.dataStore.edit { prefs ->
            prefs.remove(Keys.RESUME_FILE_PATH)
            prefs.remove(Keys.RESUME_FILE_NAME)
            prefs.remove(Keys.RESUME_MIME_TYPE)
            prefs.remove(Keys.RESUME_SIZE_BYTES)
            prefs.remove(Keys.RESUME_UPDATED_AT)
            prefs.remove(Keys.RESUME_SCAN_JSON)
        }
    }

    private data class DocumentMeta(val displayName: String, val sizeBytes: Long)

    private fun queryDocumentMeta(uri: Uri): DocumentMeta {
        var name = "resume.pdf"
        var size = 0L
        context.contentResolver.query(
            uri,
            arrayOf(OpenableColumns.DISPLAY_NAME, OpenableColumns.SIZE),
            null,
            null,
            null,
        )?.use { cursor ->
            if (cursor.moveToFirst()) {
                val nameIndex = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
                val sizeIndex = cursor.getColumnIndex(OpenableColumns.SIZE)
                if (nameIndex >= 0 && !cursor.isNull(nameIndex)) {
                    name = cursor.getString(nameIndex) ?: name
                }
                if (sizeIndex >= 0 && !cursor.isNull(sizeIndex)) {
                    size = cursor.getLong(sizeIndex)
                }
            }
        }
        return DocumentMeta(displayName = name, sizeBytes = size)
    }

    private fun sanitizeFileName(rawName: String): String {
        val base = File(rawName).name
        val cleaned = base.replace(Regex("[^A-Za-z0-9._ -]"), "_").trim()
        return cleaned.ifBlank { "resume.pdf" }.take(80)
    }

    private fun guessMimeType(fileName: String): String = when (fileName.substringAfterLast('.', "").lowercase()) {
        "pdf" -> "application/pdf"
        "doc" -> "application/msword"
        "docx" -> "application/vnd.openxmlformats-officedocument.wordprocessingml.document"
        "txt" -> "text/plain"
        "rtf" -> "application/rtf"
        else -> "application/octet-stream"
    }
}
