package com.example.lastimado

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp

@Composable
fun TopicItem(topic: Topic, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .padding(8.dp)
            .width(160.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = topic.imageResId),
            contentDescription = stringResource(id = topic.nameResId),
            modifier = Modifier
                .height(120.dp)
                .fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = stringResource(id = topic.nameResId),
            style = MaterialTheme.typography.titleMedium
        )
        Text(
            text = "${topic.courseCount} courses",
            style = MaterialTheme.typography.bodySmall
        )
    }
}
