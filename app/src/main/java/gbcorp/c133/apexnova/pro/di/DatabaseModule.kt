package gbcorp.c133.apexnova.pro.di

import androidx.room.Room
import gbcorp.c133.apexnova.pro.data.database.APNVDatabase
import org.koin.dsl.module

private const val DB_NAME = "apnv_db"

val databaseModule = module {
    single {
        Room.databaseBuilder(
            context = get(),
            klass = APNVDatabase::class.java,
        name = DB_NAME
        ).build()
    }

    single { get<APNVDatabase>().bookingDao()}

}