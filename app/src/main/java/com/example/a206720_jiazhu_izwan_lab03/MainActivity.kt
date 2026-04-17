package com.example.a206720_jiazhu_izwan_lab03

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a206720_jiazhu_izwan_lab03.ui.theme.AppAccentYellow
import com.example.a206720_jiazhu_izwan_lab03.ui.theme.AppGrayText
import com.example.a206720_jiazhu_izwan_lab03.ui.theme.HealthCardBlue
import com.example.a206720_jiazhu_izwan_lab03.ui.theme.HealthCardRing
import com.example.a206720_jiazhu_izwan_lab03.ui.theme.LightBlueCard
import com.example.a206720_jiazhu_izwan_lab03.ui.theme.OrangeHighlight
import com.example.a206720_jiazhu_izwan_lab03.ui.theme.WellTrackTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WellTrackTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    WellTrackHomeScreen()
                }
            }
        }
    }
}

@Composable
fun WellTrackHomeScreen() {
    var waterInput by remember { mutableStateOf("") }
    var waterDisplay by remember { mutableStateOf("6 glasses") }
    var message by remember { mutableStateOf("No update yet.") }
    var expanded by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {
        HeaderSection()
        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Matric No: A206720",
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(14.dp))
        BigActionButton()
        Spacer(modifier = Modifier.height(18.dp))
        TodayTitleSection()
        Spacer(modifier = Modifier.height(14.dp))

        MainHealthCard(
            waterDisplay = waterDisplay,
            expanded = expanded,
            onToggleExpand = { expanded = !expanded }
        )

        Spacer(modifier = Modifier.height(10.dp))
        IndicatorDots()
        Spacer(modifier = Modifier.height(16.dp))

        InteractionSection(
            waterInput = waterInput,
            onWaterInputChange = { waterInput = it },
            onUpdateClick = {
                message = if (waterInput.isNotBlank()) {
                    waterDisplay = "$waterInput glasses"
                    "Water intake updated: $waterInput glasses"
                } else {
                    "Please enter your water intake first."
                }
            },
            message = message
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            SmallCard(
                title = "Steps",
                subtitle = "Daily Count",
                value = "7,200",
                modifier = Modifier.weight(1f)
            )
            SmallCard(
                title = "Exercise",
                subtitle = "Active Time",
                value = "45 min",
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))
        BottomCard()
        Spacer(modifier = Modifier.height(16.dp))
        BottomNavBar()
    }
}

@Composable
fun HeaderSection() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            AppCard(
                shape = CircleShape,
                padding = 0.dp,
                bg = LightBlueCard
            ) {
                Box(
                    modifier = Modifier.size(68.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.health_icon),
                        contentDescription = "Health Icon",
                        modifier = Modifier.size(52.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column {
                Text(
                    text = "WellTrack",
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "Track your healthy lifestyle",
                    fontSize = 13.sp,
                    color = AppGrayText
                )
            }
        }

        AppCard(
            shape = CircleShape,
            padding = 0.dp
        ) {
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .border(1.dp, Color(0xFFB0BEC5), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "🔔",
                    fontSize = 16.sp
                )
            }
        }
    }
}

@Composable
fun BigActionButton() {
    AppCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(28.dp),
        bg = AppAccentYellow
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 14.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Start Healthy Day",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
        }
    }
}

@Composable
fun TodayTitleSection() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "Today",
            fontSize = 34.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )

        AppCard(
            shape = RoundedCornerShape(20.dp),
            bg = LightBlueCard,
            elevation = 2.dp
        ) {
            Text(
                text = "Edit",
                color = MaterialTheme.colorScheme.onBackground,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
            )
        }
    }
}

@Composable
fun MainHealthCard(
    waterDisplay: String,
    expanded: Boolean,
    onToggleExpand: () -> Unit
) {
    AppCard(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onToggleExpand() }
            .animateContentSize(),
        shape = RoundedCornerShape(24.dp),
        bg = HealthCardBlue,
        elevation = 6.dp
    ) {
        Column {

            Text(
                text = "Health Summary",
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Daily Goal Progress",
                color = Color(0xFFEAF6FF),
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(18.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(110.dp)
                        .border(8.dp, HealthCardRing, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "78",
                            color = Color.White,
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "bpm",
                            color = Color.White,
                            fontSize = 14.sp
                        )
                    }
                }

                Column {
                    InfoText("Water", waterDisplay)
                    Spacer(modifier = Modifier.height(10.dp))
                    InfoText("Sleep", "7.5 hr")
                }
            }

            if (expanded) {
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "More Health Details",
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text("Steps Goal: 10,000", color = Color.White, fontSize = 15.sp)
                Text("Sleep Goal: 8 hr", color = Color.White, fontSize = 15.sp)
                Text("Mood Status: Good", color = Color.White, fontSize = 15.sp)
            }
        }
    }
}

@Composable
fun InfoText(label: String, value: String) {
    Text(
        text = label,
        color = Color.White,
        fontSize = 15.sp
    )
    Text(
        text = value,
        color = Color.White,
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold
    )
}

@Composable
fun IndicatorDots() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center
    ) {
        repeat(4) { index ->
            Text(
                text = "●",
                color = if (index == 0) MaterialTheme.colorScheme.primary else Color.Gray,
                fontSize = 12.sp
            )
            if (index < 3) Spacer(modifier = Modifier.width(6.dp))
        }
    }
}

@Composable
fun InteractionSection(
    waterInput: String,
    onWaterInputChange: (String) -> Unit,
    onUpdateClick: () -> Unit,
    message: String
) {
    AppCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp)
    ) {
        Column {
            SectionTitle("Update Water Intake")
            Text(
                text = "Enter today's water intake:",
                color = AppGrayText,
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = waterInput,
                onValueChange = onWaterInputChange,
                label = { Text("Water glasses") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = onUpdateClick,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            ) {
                Text(
                    text = "Update Water",
                    color = Color.White,
                    fontSize = 16.sp
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = message,
                color = MaterialTheme.colorScheme.onBackground,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
fun SmallCard(
    title: String,
    subtitle: String,
    value: String,
    modifier: Modifier = Modifier
) {
    AppCard(
        modifier = modifier,
        shape = RoundedCornerShape(22.dp)
    ) {
        Column {
            SectionTitle(title)
            Text(
                text = subtitle,
                color = AppGrayText,
                fontSize = 13.sp
            )
            Spacer(modifier = Modifier.height(14.dp))
            Text(
                text = value,
                color = OrangeHighlight,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun BottomCard() {
    AppCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp)
    ) {
        Column {
            SectionTitle("Weight")
            Text(
                text = "Last 90 days",
                fontSize = 14.sp,
                color = AppGrayText
            )
        }
    }
}

@Composable
fun BottomNavBar() {
    AppCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Text("Home", color = MaterialTheme.colorScheme.onBackground, fontWeight = FontWeight.Bold)
            Text("Diary", color = AppGrayText)
            Text("Track", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
            Text("Stats", color = AppGrayText)
            Text("More", color = AppGrayText)
        }
    }
}

@Composable
fun SectionTitle(text: String) {
    Text(
        text = text,
        color = MaterialTheme.colorScheme.onBackground,
        fontSize = 20.sp,
        fontWeight = FontWeight.Bold
    )
}

@Composable
fun AppCard(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(22.dp),
    bg: Color = MaterialTheme.colorScheme.surface,
    elevation: Dp = 4.dp,
    padding: Dp = 16.dp,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = modifier,
        shape = shape,
        colors = CardDefaults.cardColors(containerColor = bg),
        elevation = CardDefaults.cardElevation(defaultElevation = elevation)
    ) {
        Column(
            modifier = Modifier.padding(padding),
            content = content
        )
    }
}

@Preview(showBackground = true)
@Composable
fun WellTrackPreview() {
    WellTrackTheme {
        WellTrackHomeScreen()
    }
}