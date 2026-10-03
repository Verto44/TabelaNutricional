package com.zenkailabs.tabelanutricional.ui.component.home

import android.media.Image
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.zenkailabs.tabelanutricional.R
import com.zenkailabs.tabelanutricional.ui.theme.LocalSizing
import com.zenkailabs.tabelanutricional.ui.theme.TabelaNutricionalTheme
import com.zenkailabs.tabelanutricional.ui.theme.Typography

enum class WellnessNewsTag(val description: String) {
    WELLNESS(description = "Bem-estar"),
    NUTRITTION(description = "Nutrição"),
    FOOD_EDUCATION(description = "Educação alimentar")
}

data class WellnessNews(
    val title: String,
    @DrawableRes val imageRes: Int,
    val readTimeMinutes: Int,
    val tags: List<WellnessNewsTag>
)

@Composable
fun WellnessNewsCard(
    modifier: Modifier = Modifier,
    wellnessNews: WellnessNews
) {
    Column(
        modifier = modifier
    ) {
        Image(
            modifier = Modifier.fillMaxWidth(),
            contentScale = ContentScale.Crop,
            painter = painterResource(id = wellnessNews.imageRes),
            contentDescription = stringResource(id = R.string.imagem_noticia_saude_em_foco)
        )
        LazyRow(
            modifier = Modifier.padding(top = LocalSizing.current.xs),
            horizontalArrangement = Arrangement.spacedBy(LocalSizing.current.xs)
        ) {
            items(wellnessNews.tags.size) { index ->
                Text(
                    style = Typography.titleSmall.copy(fontSize = 12.sp),
                    text = wellnessNews.tags[index].description,
                )
            }
        }
        Text(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = LocalSizing.current.md),
            text = wellnessNews.title,
            style = Typography.titleSmall.copy(fontSize = 12.sp),
            minLines = 3,
            maxLines = 3,
            overflow = TextOverflow.Ellipsis,
        )
        Text(
            text = "${wellnessNews.readTimeMinutes} MIN" ,
            style = Typography.titleSmall.copy(color = MaterialTheme.colorScheme.onSecondary, fontSize = 12.sp),

        )
    }
}

@Preview(showBackground = true)
@Composable
private fun WellnessNewsCardPreview() {
    TabelaNutricionalTheme {
        WellnessNewsCard(
            modifier = Modifier
                .padding(LocalSizing.current.md)
                .width(LocalSizing.current.x4l),
            wellnessNews = WellnessNews(
                title = "A importancia da tabela nutricional na alimentação consciente",
                readTimeMinutes = 5,
                imageRes = R.drawable.img_nutritional_news_1,
                tags = listOf(
                    WellnessNewsTag.WELLNESS,
                    WellnessNewsTag.NUTRITTION,
                    WellnessNewsTag.FOOD_EDUCATION
                )
            )
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun WellnessNewsCardListPreview() {
    TabelaNutricionalTheme {
        LazyRow(
            modifier = Modifier.padding(LocalSizing.current.md),
            horizontalArrangement = Arrangement.spacedBy(LocalSizing.current.sm)
        ) {
            items(count = 3) {
                WellnessNewsCard(
                    modifier = Modifier.width(LocalSizing.current.x4l),
                    wellnessNews = WellnessNews(
                        title = "A importancia da tabela nutricional na alimentação consciente",
                        readTimeMinutes = 5,
                        imageRes = R.drawable.img_nutritional_news_1,
                        tags = listOf(
                            WellnessNewsTag.WELLNESS,
                            WellnessNewsTag.NUTRITTION,
                            WellnessNewsTag.FOOD_EDUCATION
                        )
                    )
                )
            }

        }
    }
}