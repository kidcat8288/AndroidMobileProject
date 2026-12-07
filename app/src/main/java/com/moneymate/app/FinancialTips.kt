package com.moneymate.app

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun FinancialTipsCard() {
    val tips = listOf(
        "Set a weekly spending limit to avoid unnecessary purchases.",
        "Track your daily expenses to understand your spending habits.",
        "Review unused subscriptions and cancel ones you no longer need.",
        "Plan your grocery shopping before visiting the store.",
        "Set aside a small amount of money for emergencies when possible."
    )

    var tipIndex by rememberSaveable { mutableStateOf(0) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer,
            contentColor = MaterialTheme.colorScheme.onSecondaryContainer
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "Money Tips",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Text(tips[tipIndex])

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                TextButton(
                    onClick = {
                        tipIndex = (tipIndex + 1) % tips.size
                    }
                ) {
                    Text("Next tip")
                }
            }
        }
    }
}
