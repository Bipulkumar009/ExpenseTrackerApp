package com.example.myexpensetracker.ui.screens

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.Locale

@Composable
fun BalanceCard(
    monthLabel: String = "This Month",
    monthlyIncome: Double = 0.0,
    monthlyExpense: Double = 0.0
) {

    val isDark = isSystemInDarkTheme()
    val monthlyBalance = monthlyIncome - monthlyExpense

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isDark) Color(0xFF323334) else Color(0xFFF2F2F2),
            contentColor = if (isDark) Color.White else Color.Black
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                text = monthLabel,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Monthly Balance",
                fontSize = 18.sp,
            )
            Text(
                text = String.format(Locale.getDefault(), "₹%.2f", monthlyBalance),
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(12.dp),
                ) {
                    Text(
                        text = "Income",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Medium,
                        color = if (isDark) Color(0xFF4CAF50) else Color(0xFF085E0B)
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = String.format(Locale.getDefault(), "₹%.2f", monthlyIncome),
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                VerticalDivider(
                    modifier = Modifier.height(55.dp),
                    thickness = 1.dp,
                    color = MaterialTheme.colorScheme.outlineVariant
                )

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(12.dp)
                ) {
                    Text(
                        text = "Expense",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Medium,
                        color = if (isDark) Color(0xFFF44336) else Color(0xFFB71C1C)
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = String.format(Locale.getDefault(), "₹%.2f",monthlyExpense),
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}
