package gbcorp.c133.apexnova.pro.ui.state

sealed class APNVDataUiState<out T> {

    object Initial : APNVDataUiState<Nothing>()
    object Empty : APNVDataUiState<Nothing>()

    data class Populated<T : Any>(val data: T) : APNVDataUiState<T>()

    companion object {
        fun <T> from(list: List<T>) = if (list.isEmpty()) Empty else Populated(list)

        fun <T : Any> from(data: T?): APNVDataUiState<T> = if (data == null) Empty else Populated(data)
    }
}