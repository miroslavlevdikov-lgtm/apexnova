package gbcorp.c133.apexnova.pro.ui.composable.shared

import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import gbcorp.c133.apexnova.pro.ui.state.APNVDataUiState

@Composable
fun <T> APNVContentWrapper(
    modifier: Modifier = Modifier,
    dataState: APNVDataUiState<T>,
    dataPopulated: @Composable (() -> Unit),
    dataEmpty: @Composable (() -> Unit),
    dataInitial: @Composable (() -> Unit) = {},
) {
    Box(modifier = modifier) {
        when (dataState) {
            is APNVDataUiState.Populated -> {
                dataPopulated()
            }

            APNVDataUiState.Empty -> {
                dataEmpty()
            }

            APNVDataUiState.Initial -> {
                dataInitial()
            }
        }
    }
}