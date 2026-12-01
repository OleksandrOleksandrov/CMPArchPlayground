package com.oleksandrov.cmp.arch.playground.epic.details.screen.composable

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.ColorImage
import coil3.annotation.ExperimentalCoilApi
import coil3.compose.AsyncImage
import coil3.compose.AsyncImagePreviewHandler
import coil3.compose.LocalAsyncImagePreviewHandler
import com.oleksandrov.cmp.arch.playground.epic.details.model.EpicUiModel
import com.oleksandrov.cmp.arch.playground.presentation.core.styling.theme.AppTheme
import com.oleksandrov.cmp.arch.playground.presentation.core.styling.theme.core.Theme
import com.oleksandrov.cmp.arch.playground.presentation.core.ui.component.CommonBodyText
import com.oleksandrov.cmp.arch.playground.presentation.core.ui.dropShadow
import com.oleksandrov.cmp.arch.playground.presentation.core.ui.preview.AppPreview5Dot5Inch
import com.oleksandrov.cmp.arch.playground.presentation.core.ui.preview.AppPreviewAll

@Composable
internal fun EpicDetailsView(
    modifier: Modifier,
    model: EpicUiModel,
    paddingValues: PaddingValues,
) {
    val roundedCornerShape = RoundedCornerShape(Theme.corner.corner4)
    with(model) {
        Column(
            modifier = modifier
                .padding(paddingValues)
                .padding(horizontal = Theme.spacing.space8)
                .dropShadow(
                    blur = Theme.spacing.space6,
                    offsetY = 0.dp,
                    shape = roundedCornerShape,
                )
                .background(
                    shape = roundedCornerShape,
                    color = Theme.color.themeBnColor.bn50
                )
                .padding(Theme.spacing.space16),
        ) {
            CommonBodyText(
                text = "$caption $date",
                modifier = Modifier,
            )
            Spacer(modifier = Modifier.size(Theme.spacing.space16))
            AsyncImage(
                model = image,
                contentScale = ContentScale.FillWidth,
                contentDescription = caption,
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(Theme.corner.corner4)),
                alignment = Alignment.CenterStart,
                placeholder = Empty.Empty?.let { rememberVectorPainter(it) },
                onError = { state ->
                    val throwable = state.result.throwable
                    println("Coil Error EpicDetailsView: ${throwable.message}")
                    throwable.printStackTrace()
                }
            )
        }
    }
}

val epicUiModelPreview = EpicUiModel(
    identifier = "1",
    image = "",
    caption = "Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua. Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris nisi ut aliquip ex ea commodo consequat. Duis aute irure dolor in reprehenderit in voluptate velit esse cillum dolore eu fugiat nulla pariatur. Excepteur sint occaecat cupidatat non proident, sunt in culpa qui officia deserunt mollit anim id est laborum.",
    date = "2023-10-01"
)

@OptIn(ExperimentalCoilApi::class)
@Composable
@AppPreviewAll
private fun EpicDetailsView_Preview() {
    AppTheme {
        Box(
            modifier = Modifier.padding(12.dp)
        ) {
            val previewHandler = AsyncImagePreviewHandler {
                ColorImage(Color.Gray.toArgb())
            }

            CompositionLocalProvider(LocalAsyncImagePreviewHandler provides previewHandler) {
                EpicDetailsView(
                    modifier = Modifier,
                    model = epicUiModelPreview,
                    paddingValues = PaddingValues(),
                )
            }
        }
    }
}

@Composable
@AppPreview5Dot5Inch
private fun EpicDetailsViewDark_Preview() {
    AppTheme(
        useDarkTheme = true,
    ) {
        Box(
            modifier = Modifier.padding(12.dp)
        ) {
            val previewHandler = AsyncImagePreviewHandler {
                ColorImage(Color.Gray.toArgb())
            }

            CompositionLocalProvider(LocalAsyncImagePreviewHandler provides previewHandler) {
                EpicDetailsView(
                    modifier = Modifier,
                    model = epicUiModelPreview,
                    paddingValues = PaddingValues(),
                )
            }
        }
    }
}