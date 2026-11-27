package com.oleksandrov.cmp.arch.playground.epic.screen.composable

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.oleksandrov.cmp.arch.playground.epic.model.EpicUiModel
import com.oleksandrov.cmp.arch.playground.epic.model.PictureOfDayUiModel
import com.oleksandrov.cmp.arch.playground.epic.screen.mockList
import com.oleksandrov.cmp.arch.playground.presentation.core.styling.theme.AppTheme
import com.oleksandrov.cmp.arch.playground.presentation.core.styling.theme.core.Theme
import com.oleksandrov.cmp.arch.playground.presentation.core.ui.preview.AppPreview5Dot5Inch
import com.oleksandrov.cmp.arch.playground.presentation.core.ui.preview.AppPreviewAll

@Composable
internal fun EPICList(
    modifier: Modifier,
    paddingValues: PaddingValues,
    lazyState: LazyListState,
    pictureOfDayUiModel: PictureOfDayUiModel? = null,
    list: List<EpicUiModel>,
    onClick: (EpicUiModel) -> Unit,
) {
    LazyColumn(
        modifier = modifier,
        contentPadding = paddingValues,
        state = lazyState,
        content = {
            item {
                pictureOfDayUiModel?.let {
                    PictureOfDay(
                        modifier = Modifier,
                        pictureOfDayUiModel = it,
                    )
                }
            }
            itemsIndexed(
                items = list,
                key = { _, item -> item.identifier.orEmpty() }
            ) { index, item ->
                EPICListItem(
                    modifier = Modifier
                        .padding(horizontal = Theme.spacing.space8)
                        .padding(
                            top = if (index == 0) 0.dp else Theme.spacing.space8,
                            bottom = if (index == list.size - 1) 0.dp else Theme.spacing.space8,
                        )
                        .clickable { onClick(item) },
                    item = item,
                )
            }
        }
    )
}

@Composable
@AppPreviewAll
private fun EPICList_Preview() {
    AppTheme {
        EPICList(
            modifier = Modifier,
            pictureOfDayUiModel = null,
            list = mockList,
            paddingValues = PaddingValues(0.dp),
            lazyState = LazyListState(0, 0),
            onClick = {},
        )
    }
}

@Composable
@AppPreview5Dot5Inch
private fun EPICListDark_Preview() {
    AppTheme(
        useDarkTheme = true,
    ) {
        EPICList(
            modifier = Modifier,
            pictureOfDayUiModel = null,
            list = mockList,
            paddingValues = PaddingValues(0.dp),
            lazyState = LazyListState(0, 0),
            onClick = {},
        )
    }
}
