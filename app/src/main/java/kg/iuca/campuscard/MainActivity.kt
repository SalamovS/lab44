package kg.iuca.campuscard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private data class Student(val name: String, val id: String)
private val students = listOf(
    Student("Самир", "7727"),
    Student("Аброр", "1654"),
    Student("Умар", "1233"),
    Student("Богдан", "1717")
)
private val ink = Color(0xFF162E43)
private val teal = Color(0xFF00685E)
private val mint = Color(0xFFBAF3DE)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { CampusCardScreen() }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 760)
@Composable
fun CampusCardScreen() {
    var index by rememberSaveable { mutableIntStateOf(0) }
    var spreadButtons by rememberSaveable { mutableStateOf(true) }
    var top by rememberSaveable { mutableStateOf(false) }
    var spreadScreen by rememberSaveable { mutableStateOf(false) }
    val student = students[index]

    MaterialTheme(colorScheme = lightColorScheme(primary = teal, onSurface = ink)) {
        Column(
            Modifier.fillMaxSize().background(Color(0xFFF1F5F6))
                .safeDrawingPadding().verticalScroll(rememberScrollState()).padding(20.dp),
            verticalArrangement = if (spreadScreen) Arrangement.SpaceBetween
                                  else Arrangement.spacedBy(20.dp)
        ) {
            Column(
                Modifier.fillMaxWidth().background(ink, RoundedCornerShape(22.dp)).padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Campus Card", color = Color.White, style = MaterialTheme.typography.headlineSmall)
                ProfileHeader(student.name, "In class · Building B")
                Text("Student ID: " + student.id.ifBlank { "____" }, color = mint)
            }

            Column(Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
                Text("Today", color = ink, style = MaterialTheme.typography.headlineSmall)
                Column(
                    Modifier.fillMaxWidth().padding(top = 12.dp)
                        .background(Color.White, RoundedCornerShape(18.dp)).padding(horizontal = 12.dp)
                ) {
                    ScheduleRow("09:00", "CS101", "Lab 3", large = true, top = top)
                    ScheduleRow("11:00", "Introduction to Android Development with Jetpack Compose", "A-204")
                    ScheduleRow("14:00", "Soft Skills", "Hall 1")
                }
                TextButton(onClick = { top = !top }) {
                    Text("09:00 · " + if (top) "Top" else "CenterVertically")
                }
                TextButton(onClick = { spreadScreen = !spreadScreen }) {
                    Text("Column · " + if (spreadScreen) "SpaceBetween" else "Top")
                }
            }

            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = if (spreadButtons) Arrangement.SpaceBetween
                    else Arrangement.spacedBy(16.dp, Alignment.CenterHorizontally),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(onClick = { index = (index + 1) % students.size }) { Text("Next profile") }
                OutlinedButton(onClick = { spreadButtons = !spreadButtons }) {
                    Text(if (spreadButtons) "Center" else "Spread")
                }
            }
        }
    }
}

@Composable
fun ProfileHeader(name: String, status: String) {
    Row(
        Modifier.padding(vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Box(Modifier.size(56.dp).background(mint, RoundedCornerShape(14.dp)), Alignment.Center) {
            Text(name.take(1), fontSize = 26.sp, color = teal, fontWeight = FontWeight.Bold)
        }
        Column {
            Text(name, color = Color.White, style = MaterialTheme.typography.titleLarge)
            Text(status, color = Color(0xFFC6D9E3), fontSize = 14.sp)
        }
    }
}

@Composable
fun ScheduleRow(time: String, title: String, room: String, large: Boolean = false, top: Boolean = false) {
    Row(
        Modifier.fillMaxWidth().padding(vertical = 14.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = if (top) Alignment.Top else Alignment.CenterVertically
    ) {
        Text(time, Modifier.width(76.dp), color = teal, fontWeight = FontWeight.Bold,
            fontSize = if (large) 24.sp else 16.sp, lineHeight = if (large) 32.sp else 24.sp)
        Text(title, Modifier.weight(1f), color = ink, fontSize = 15.sp, lineHeight = 20.sp)
        Text(room, color = Color(0xFF495C70), fontSize = 14.sp, lineHeight = 20.sp)
    }
}
