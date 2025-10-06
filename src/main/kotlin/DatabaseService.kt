// DatabaseService.kt
import com.mongodb.ConnectionString
import com.mongodb.MongoClientSettings
import org.bson.codecs.configuration.CodecRegistries
import org.bson.codecs.pojo.PojoCodecProvider
import org.litote.kmongo.coroutine.CoroutineCollection
import org.litote.kmongo.coroutine.coroutine
import org.litote.kmongo.reactivestreams.KMongo

object DatabaseService {
    private val connectionString = ConnectionString(
        System.getenv("MONGODB_URI") ?: "mongodb://localhost:27017/university_catalog"
    )
    private val codecRegistry = CodecRegistries.fromRegistries(
        MongoClientSettings.getDefaultCodecRegistry(),
        CodecRegistries.fromProviders(PojoCodecProvider.builder().automatic(true).build())
    )

    private val settings = MongoClientSettings.builder()
        .applyConnectionString(connectionString)
        .codecRegistry(codecRegistry)
        .build()

    private val client = KMongo.createClient(settings).coroutine

    val database = client.getDatabase("university_catalog")
    fun getCollection(): CoroutineCollection<University> =
        database.getCollection("universities")
    init {
        println("✅ Подключение к MongoDB установлено")
    }
}