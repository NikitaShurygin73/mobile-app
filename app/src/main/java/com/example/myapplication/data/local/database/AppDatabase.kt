package com.example.myapplication
import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase


@Database(
    entities = [User::class, CAR::class, CartItem::class],
    version = 3,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun carDao(): CARDao
    abstract fun userDao(): UserDao
    abstract fun cartDao(): CartDao

    companion object {
        const val DATABASE_NAME = "car_shop_db"

        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    DATABASE_NAME
                )
                    .addCallback(DatabaseCallback(context))
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
    class DatabaseCallback(
        private val context: Context
    ) : RoomDatabase.Callback() {

        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)


            db.execSQL(
                """
                CREATE TABLE IF NOT EXISTS `users` (
                    `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                    `username` TEXT NOT NULL,
                    `email` TEXT NOT NULL,
                    `password` TEXT NOT NULL
                )
                """.trimIndent()
            )

            db.execSQL(
                """
                CREATE TABLE IF NOT EXISTS `cars` (
                    `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                    `name` TEXT NOT NULL,
                    `manufacturer` TEXT NOT NULL,
                    `price` REAL NOT NULL,
                    `imageUrl` TEXT NOT NULL,
                    `description` TEXT NOT NULL
                )
                """.trimIndent()
            )

            db.execSQL(
                """
                CREATE TABLE IF NOT EXISTS `cart_items` (
                    `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                    `userId` INTEGER NOT NULL,
                    `carId` INTEGER NOT NULL,
                    `quantity` INTEGER NOT NULL,
                    FOREIGN KEY(`userId`) REFERENCES `users`(`id`) ON DELETE CASCADE,
                    FOREIGN KEY(`carId`) REFERENCES `cars`(`id`) ON DELETE CASCADE
                )
                """.trimIndent()
            )


            db.execSQL("INSERT INTO users (username, email, password) VALUES ('admin', 'admin@example.com', 'admin123')")
            db.execSQL("INSERT INTO users (username, email, password) VALUES ('user1', 'user1@example.com', 'password1')")
            db.execSQL("INSERT INTO users (username, email, password) VALUES ('user2', 'user2@example.com', 'password2')")


            val cars = listOf(
                CAR(
                    name = "Porsche 911 Classic",
                    manufacturer = "Stuttgart, Germany",
                    price = 15499.99,
                    imageUrl = "car1",
                    description = "The original Porsche 911 (pronounced nine eleven, German: Neunelfer) is a luxury sports car made by Porsche AG of Stuttgart, Germany. A prototype of the famous, distinctive, and durable design was shown to the public in autumn 1963. Production began in September 1964 and continued through 1989. It was succeeded by a modified version, internally referred to as Porsche 964 but still sold as Porsche 911, as are current models. Mechanically, the 911 was notable for being rear-engined and air-cooled. From its inception, the 911 was modified both by private teams and the factory itself for racing, rallying and other types of automotive competition. The original 911 series is often cited as the most successful competition car ever, especially when its variations are included, mainly the powerful 911-derived 935 which won 24 Hours of Le Mans and other major sports car races outright against prototypes."
                ),
                CAR(
                    name = "Mercedes-Benz W124",
                    manufacturer = "Sindelfingen, Germany",
                    price = 17999.99,
                    imageUrl = "car2",
                    description = "The Mercedes-Benz W124, introduced in 1984, is often considered one of the finest examples of German engineering. Designed to replace the W123, this model featured a revolutionary aerodynamic design that reduced drag and improved fuel efficiency. Its construction emphasized durability, with many W124 vehicles still in operation today. The car offered a range of powertrains, from reliable diesel engines to high-performance petrol variants. Inside, the W124 prioritized comfort and luxury, introducing innovations such as electronically adjustable seats, dual-zone climate control, and advanced sound systems. The introduction of the 500E, a performance variant developed in collaboration with Porsche, showcased Mercedes’ commitment to combining speed with refinement."
                ),
                CAR(
                    name = "Ford Mustang GT350",
                    manufacturer = "Michigan, USA",
                    price = 22000.00,
                    imageUrl = "car3",
                    description = "The Ford Mustang GT350, produced between 1965 and 1970, is one of the most iconic muscle cars ever created. Developed by Carroll Shelby, the GT350 was based on the Ford Mustang fastback and transformed into a high-performance racing machine. Equipped with a powerful 289-cubic-inch V8 engine producing up to 306 horsepower, the GT350 was designed for speed and agility. Its lightweight construction, combined with enhanced suspension and braking systems, made it a formidable competitor on the track. The GT350’s aggressive styling, including racing stripes and side scoops, further solidified its reputation as a performance icon."
                ),
                CAR(
                    name = "BMW E30",
                    manufacturer = "Munich, Germany",
                    price = 17499.99,
                    imageUrl = "car4",
                    description = "The BMW E30, produced from 1982 to 1994, is celebrated as one of the most beloved models in BMW\\'s history. As the second generation of the 3 Series, it introduced a perfect combination of sporty dynamics, elegant design, and everyday practicality. Available in a variety of body styles, including sedans, coupes, convertibles, and station wagons, the E30 catered to diverse customer needs. Its rear-wheel-drive setup and finely tuned suspension made it a joy to drive, establishing BMW as the ultimate driving machine. Inside, the E30 featured a driver-focused cockpit, blending functionality with premium materials."
                ),
                CAR(
                    name = "Ferrari F40",
                    manufacturer = "Maranello, Italy",
                    price = 1499.00,
                    imageUrl = "car5",
                    description = "The Ferrari F40, unveiled in 1987, is one of the most iconic supercars ever produced. Built to commemorate Ferrari\\'s 40th anniversary, it was the last model personally approved by Enzo Ferrari before his passing. Featuring a lightweight, aerodynamic body made of carbon fiber, Kevlar, and aluminum, the F40 was designed with pure performance in mind. It was powered by a 2.9-liter twin-turbocharged V8 engine, producing 471 horsepower, which allowed it to achieve a top speed of 201 mph, making it the fastest production car of its time. The F40 offered a raw and unfiltered driving experience, with no power steering, anti-lock brakes, or electronic aids."
                ),
                CAR(
                    name = "Chevrolet Corvette C3",
                    manufacturer = "St. Louis, Missouri, USA",
                    price = 11254.00,
                    imageUrl = "car6",
                    description = "The Chevrolet Corvette C3, also known as the \"Shark Body\" Corvette, was introduced in 1968 and became an instant classic. Its design, inspired by the Mako Shark II concept car, featured dramatic curves, a long hood, and a sleek, aerodynamic profile that captivated enthusiasts worldwide. Under the hood, the C3 offered a variety of engine options, ranging from the 5.0-liter small-block V8 to the legendary 7.4-liter big-block V8, with power outputs ranging from 300 to 435 horsepower in its early years. The C3 was a true American sports car, combining performance, style, and charisma."
                ),
                CAR(
                    name = "Lamborghini Countach",
                    manufacturer = "Sant’Agata Bolognese, Italy",
                    price = 25499.99,
                    imageUrl = "car7",
                    description = "The Lamborghini Countach is one of the most iconic and influential supercars in automotive history. Introduced in 1974, it set new standards for performance and design with its sharp, angular lines and scissor doors, a feature that became a hallmark of Lamborghini. Designed by Marcello Gandini of Bertone, the Countach pushed boundaries with its radical wedge-shaped silhouette, aggressive stance, and futuristic appearance. Underneath its striking bodywork, the Countach featured a mid-mounted V12 engine, initially producing 375 horsepower, and a five-speed manual transmission, delivering exhilarating performance and a top speed of over 180 mph."
                ),
                CAR(
                    name = "Jaguar E-Type Series 1",
                    manufacturer = "Coventry, England",
                    price = 34499.00,
                    imageUrl = "car8",
                    description = "The Jaguar E-Type Series 1 is celebrated as one of the most beautiful cars ever made and remains an icon of 1960s automotive design. Introduced at the Geneva Motor Show in 1961, the E-Type was praised for its stunning aesthetics and advanced engineering. Its sleek, aerodynamic bodywork was inspired by Jaguar’s racing heritage, specifically the D-Type that won the 24 Hours of Le Mans three times. The E-Type featured a 3.8-liter inline-six engine producing 265 horsepower, paired with a four-speed manual gearbox. It could accelerate from 0 to 60 mph in under seven seconds and reach a top speed of 150 mph, making it one of the fastest production cars of its time."
                )
            )

            val carStmt = db.compileStatement(
                "INSERT INTO cars (name, manufacturer, price, imageUrl, description) VALUES (?, ?, ?, ?, ?)"
            )

            cars.forEach { car ->
                carStmt.bindString(1, car.name)
                carStmt.bindString(2, car.manufacturer)
                carStmt.bindDouble(3, car.price)
                carStmt.bindString(4, car.imageUrl)
                carStmt.bindString(5, car.description)
                carStmt.executeInsert()
                carStmt.clearBindings()
            }

            val cartStmt = db.compileStatement(
                "INSERT INTO cart_items (userId, carId, quantity) VALUES (?, ?, ?)"
            )

            cartStmt.bindLong(1, 1)
            cartStmt.bindLong(2, 1)
            cartStmt.bindLong(3, 1)
            cartStmt.executeInsert()
            cartStmt.clearBindings()

            cartStmt.bindLong(1, 1)
            cartStmt.bindLong(2, 2)
            cartStmt.bindLong(3, 2)
            cartStmt.executeInsert()
            cartStmt.clearBindings()

            cartStmt.bindLong(1, 2)
            cartStmt.bindLong(2, 3)
            cartStmt.bindLong(3, 1)
            cartStmt.executeInsert()
            cartStmt.clearBindings()
        }
    }

}