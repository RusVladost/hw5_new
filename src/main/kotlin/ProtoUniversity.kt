import kotlinx.serialization.Serializable

@Serializable
data class University(
    var name: String = "",
    var country: String = "",
    var alpha_two_code: String = "",
    var web_pages: List<String> = emptyList(),
    var domains: List<String> = emptyList()
)