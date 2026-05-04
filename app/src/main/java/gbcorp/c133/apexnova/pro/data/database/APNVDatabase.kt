package gbcorp.c133.apexnova.pro.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import gbcorp.c133.apexnova.pro.data.dao.BookingDao
import gbcorp.c133.apexnova.pro.data.database.converter.Converters
import gbcorp.c133.apexnova.pro.data.entity.APNVBookingEntity

@Database(
    entities = [APNVBookingEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class APNVDatabase : RoomDatabase() {

    abstract fun bookingDao(): BookingDao
}

