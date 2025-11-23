package com.example.thirtydays

import androidx.benchmark.traceprocessor.Row
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.thirtydays.data.SuperPower
import com.example.thirtydays.data.SuperPowerRepository

@Preview(showBackground = true)
@Composable
fun SuperPowersScreen(
    modifier: Modifier = Modifier
) {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_medium)),
        modifier = modifier
            .fillMaxSize()
            .padding(dimensionResource(R.dimen.padding_medium))
    ) {
        itemsIndexed(SuperPowerRepository.superpowers) { index, item ->
            SuperPowerCard(
                index = index,
                superPower = item
            )
        }
    }
}

@Composable
fun SuperPowerCard(
    index: Int,
    superPower: SuperPower,
    modifier: Modifier = Modifier
) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerHigh
        ),
        modifier = modifier
    ) {
        Image(
            painter = painterResource(superPower.imgResId),
            contentDescription = stringResource(superPower.nameResId),
            contentScale = ContentScale.FillWidth
        )

        Column(
            modifier = Modifier.padding(
                dimensionResource(R.dimen.padding_medium)
            )
        ) {
            Text(
                text = stringResource(R.string.day, index + 1),
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = stringResource(superPower.nameResId),
                style = MaterialTheme.typography.displayMedium,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = stringResource(superPower.descResId),
                style = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.Justify
            )
        }
    }
}