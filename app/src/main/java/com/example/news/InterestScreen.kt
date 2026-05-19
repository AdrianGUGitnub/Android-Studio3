package com.example.news

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.news.data.InterestBo

@Composable
fun InterestsScreen(viewModel: InterestViewModel, modifier: Modifier = Modifier) {
    val interests by viewModel.interestsState.collectAsState()
    Column(modifier = modifier
        .fillMaxSize()
        .padding(16.dp)) {
        Text(
            text = stringResource(id = R.string.nav_interests),
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(interests) { interest ->
                InterestItem(
                    interest = interest,
                    onCheckedChange = { viewModel.toggleInterest(interest) }
                )
            }
        }
    }
}

@Composable
fun InterestItem(interest: InterestBo, onCheckedChange: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = R.drawable.logo),
                contentDescription = null,
                modifier = Modifier.size(40.dp)
            )
            Text(
                text = interest.name,
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 16.dp),
                style = MaterialTheme.typography.bodyLarge
            )
            IconButton(onClick = onCheckedChange) {
                Icon(
                    painter = if (interest.isSelected) {
                        painterResource(id = R.drawable.plus)
                    } else {
                        painterResource(id = R.drawable.minus)
                    },
                    contentDescription = "Toggle Interest",
                    tint = Color.Unspecified
                )
            }
        }
    }
}