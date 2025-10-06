// Main.kt
import kotlinx.coroutines.runBlocking
import org.litote.kmongo.regex
import java.util.Scanner

suspend fun main() {


    println("Введите страну (например, 'Russian Federation'):")
    val country = readLine() ?: "Russian Federation"

    println("Загружаем список вузов...")
    val universities = ApiService.fetchUniversities(country)

    if (universities.isEmpty()) {
        println("Нет данных для указанной страны.")
        return
    }

    val collection = DatabaseService.getCollection()

    println("Сохраняем в базу данных...")
    collection.deleteMany() // очищаем старые данные
    collection.insertMany(universities)

    println("Данные сохранены. Всего: ${universities.size} вузов.")

    while (true) {
        println("\nВведите часть названия вуза для поиска (или 'exit' для выхода):")
        val query =  readLine() ?: "Poly"
        if (query.equals("exit", ignoreCase = true)) break

        val results = collection
            .find(University::name regex "(?i).*${query}.*")
            .toList()

        if (results.isEmpty()) {
            println("Ничего не найдено.")
        } else {
            println("Найдено:")
            results.forEach { u -> println("- ${u.name} (${u.country})") }
        }
    }

    println("До свидания!")
}