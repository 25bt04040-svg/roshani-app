package net.roshani.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import net.roshani.app.model.RoshaniData
import net.roshani.app.ui.components.InquiryFormDialog
import net.roshani.app.ui.components.RoshaniTopAppBar
import net.roshani.app.ui.components.launchPhoneCall
import net.roshani.app.ui.screens.*
import net.roshani.app.ui.theme.RoshaniTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RoshaniTheme {
                RoshaniMainApp()
            }
        }
    }
}

enum class NavigationTab(val title: String, val icon: ImageVector) {
    HOME("Home", Icons.Default.Home),
    SERVICES("Services", Icons.Default.Build),
    COURSES("Courses", Icons.Default.School),
    COMMUNITY("Community", Icons.Default.Groups),
    CONTACT("Contact", Icons.Default.ContactMail),
    ADMIN("Staff", Icons.Default.AdminPanelSettings)
}

@Composable
fun RoshaniMainApp() {
    val context = LocalContext.current
    var currentTab by remember { mutableStateOf(NavigationTab.HOME) }
    var activeInquirySubject by remember { mutableStateOf<String?>(null) }

    if (activeInquirySubject != null) {
        InquiryFormDialog(
            initialServiceOrCourse = activeInquirySubject!!,
            onDismiss = { activeInquirySubject = null }
        )
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            RoshaniTopAppBar(
                onInquiryClick = { activeInquirySubject = "General App Inquiry" },
                onCallClick = { launchPhoneCall(context, RoshaniData.primaryPhone) }
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = MaterialTheme.colorScheme.primary
            ) {
                NavigationTab.entries.forEach { tab ->
                    NavigationBarItem(
                        selected = currentTab == tab,
                        onClick = { currentTab = tab },
                        icon = { Icon(imageVector = tab.icon, contentDescription = tab.title) },
                        label = { Text(tab.title) }
                    )
                }
            }
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { activeInquirySubject = "Floating Quick Inquiry" },
                icon = { Icon(Icons.Default.EditNote, contentDescription = null) },
                text = { Text("Quick Inquiry") },
                containerColor = MaterialTheme.colorScheme.secondary,
                contentColor = MaterialTheme.colorScheme.onSecondary
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (currentTab) {
                NavigationTab.HOME -> HomeScreen(
                    onNavigateToCourses = { currentTab = NavigationTab.COURSES },
                    onNavigateToServices = { currentTab = NavigationTab.SERVICES },
                    onNavigateToCommunity = { currentTab = NavigationTab.COMMUNITY },
                    onOpenInquiry = { subject -> activeInquirySubject = subject }
                )
                NavigationTab.SERVICES -> ServicesScreen(
                    onOpenInquiry = { subject -> activeInquirySubject = subject }
                )
                NavigationTab.COURSES -> CoursesScreen(
                    onOpenInquiry = { subject -> activeInquirySubject = subject }
                )
                NavigationTab.COMMUNITY -> CommunityScreen(
                    onOpenInquiry = { subject -> activeInquirySubject = subject }
                )
                NavigationTab.CONTACT -> ContactScreen(
                    initialSubject = activeInquirySubject ?: "General Inquiry"
                )
                NavigationTab.ADMIN -> AdminScreen()
            }
        }
    }
}
