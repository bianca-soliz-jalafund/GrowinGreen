package com.example.finalproyect.data.local.database

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import android.content.Context
import com.example.finalproyect.data.local.entities.*
import com.example.finalproyect.data.local.dao.*

@Database(
    entities = [
        UserEntity::class,
        PlantEntity::class,
        PlaceEntity::class,
        TaskEntity::class,
        PostEntity::class
    ],
    version = 3,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    
    abstract fun userDao(): UserDao
    abstract fun plantDao(): PlantDao
    abstract fun placeDao(): PlaceDao
    abstract fun taskDao(): TaskDao
    abstract fun postDao(): PostDao
    
    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null
        
        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "plant_care_database"
                )
                    .addMigrations(MIGRATION_2_3) // <<<- AÑADE LA MIGRACIÓN
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
        val MIGRATION_2_3 = object : androidx.room.migration.Migration(2, 3) {
            override fun migrate(db: androidx.sqlite.db.SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE users ADD COLUMN wateringScore INTEGER NOT NULL DEFAULT 0")
                db.execSQL("ALTER TABLE users ADD COLUMN fertilizingScore INTEGER NOT NULL DEFAULT 0")
                db.execSQL("ALTER TABLE users ADD COLUMN pruningScore INTEGER NOT NULL DEFAULT 0")
                db.execSQL("ALTER TABLE users ADD COLUMN socialScore INTEGER NOT NULL DEFAULT 0")
                // Cambiar totalPoints a BIGINT (Long) por consistencia
                db.execSQL("ALTER TABLE users RENAME TO users_old")
                db.execSQL("CREATE TABLE users (uid TEXT NOT NULL, email TEXT NOT NULL, username TEXT NOT NULL, profileImageUrl TEXT, totalPoints INTEGER NOT NULL DEFAULT 0, createdAt INTEGER, lastSyncAt INTEGER, wateringScore INTEGER NOT NULL DEFAULT 0, fertilizingScore INTEGER NOT NULL DEFAULT 0, pruningScore INTEGER NOT NULL DEFAULT 0, socialScore INTEGER NOT NULL DEFAULT 0, PRIMARY KEY(uid))")
                db.execSQL("INSERT INTO users (uid, email, username, profileImageUrl, totalPoints, createdAt, lastSyncAt) SELECT uid, email, username, profileImageUrl, totalPoints, createdAt, lastSyncAt FROM users_old")
                db.execSQL("DROP TABLE users_old")
            }
        }
    }
}