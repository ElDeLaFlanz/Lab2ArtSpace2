import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.platform.LocalConfiguration
import com.example.lab2artspace.R
import androidx.compose.ui.tooling.preview.PreviewParameter
import com.example.lab2artspace.data.ArtworkRepository
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource


@Composable
fun ArtSpaceScreen(modifier: Modifier = Modifier) {
    // Получаем список произведений
    val artworks = remember { ArtworkRepository.artworks }

    // Состояние индекса текущего произведения
    var index by rememberSaveable { mutableStateOf(0) }

    // Определяем, можно ли идти в прошлое или в будущее
    val canGoPrev = index > 0
    val canGoNext = index < artworks.lastIndex

    // Текущее произведение
    val current = artworks[index]

    // Получаем ориентацию экрана
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE

    Surface(modifier = modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp), // Убедитесь, что padding используется для всех ориентаций
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Показываем изображение
            ArtworkImage(
                imageResId = current.imageResId,
                imageContentDesc = stringResource(current.imageContentDescResId),
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f) // Это должно гарантировать, что изображение будет занимать доступное пространство
            )

            Spacer(modifier = Modifier.height(16.dp)) // добавляем отступ между изображением и описанием

            // Информация о произведении
            ArtworkInfo(
                title = stringResource(current.titleResId),
                authorYear = stringResource(current.authorYearResId)
            )

            Spacer(modifier = Modifier.height(16.dp)) // добавляем отступ между текстом и кнопками

            // Кнопки навигации
            NavButtons(
                canGoPrev = canGoPrev,
                canGoNext = canGoNext,
                onPrev = { index-- },
                onNext = { index++ }
            )
        }
    }
}

@Composable
fun ArtworkImage(
    imageResId: Int,
    imageContentDesc: String,
    modifier: Modifier = Modifier
) {
    Image(
        painter = painterResource(imageResId),
        contentDescription = imageContentDesc,
        modifier = modifier
    )
}

@Composable
fun ArtworkInfo(title: String, authorYear: String) {
    Text(text = title, style = MaterialTheme.typography.headlineMedium)
    Text(text = authorYear, style = MaterialTheme.typography.bodyMedium)
}

@Composable
fun NavButtons(
    canGoPrev: Boolean,
    canGoNext: Boolean,
    onPrev: () -> Unit,
    onNext: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp), // padding для ширины кнопок
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Button(
            onClick = onPrev,
            enabled = canGoPrev
        ) {
            Text(stringResource(R.string.previous))
        }

        Spacer(modifier = Modifier.width(8.dp))

        Button(
            onClick = onNext,
            enabled = canGoNext
        ) {
            Text(stringResource(R.string.next))
        }
    }
}