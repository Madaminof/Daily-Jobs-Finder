package com.example.dailyjobsfinder.presentation.HomeScreen.EmployerHomescreen.Profile

import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.BusinessCenter
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.Key
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.People
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.example.dailyjobsfinder.presentation.HomeScreen.EmployerHomescreen.Jobs.Dialogs.AddEmployerProfileDialog
import com.example.dailyjobsfinder.presentation.JobPostViewmodel.JobManagementViewModel
import java.io.File


fun Modifier.extantionModifier(): Modifier{
    return this
        .padding(start = 24.dp, bottom = 8.dp)
}

@Composable
fun EmployerProfileScreen(
    onLogout: () -> Unit,
    navController: NavController,
) {
    val viewModel: JobManagementViewModel = hiltViewModel()
    val state by viewModel.state.collectAsState()

    val scrollState = rememberScrollState()

    if (state.isLoading) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }
        return
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .background(MaterialTheme.colorScheme.background)
    ) {
            ProfileHeaderCard(
                status = "Faol ish beruvchi",
            )

        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Umumiy sozlamalar",
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(start = 16.dp)
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .clip(MaterialTheme.shapes.medium)
                .background(MaterialTheme.colorScheme.background)
        ) {
            ProfileSettingItem(
                icon = Icons.Default.BusinessCenter,
                title = "Kompaniya ma'lumotlari",
                description = "Tashkilot nomini, manzilini tahrirlash",
                onClick = { /* navigatsiya yoki dialog */ }
            )
            Divider(color = MaterialTheme.colorScheme.outlineVariant)
            ProfileSettingItem(
                icon = Icons.Default.People,
                title = "Jamoa a'zolari",
                description = "Xodimlarga kirish huquqini boshqarish",
                onClick = { }
            )
        }

        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Xavfsizlik",
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(start = 16.dp)
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .clip(MaterialTheme.shapes.medium)
                .background(MaterialTheme.colorScheme.background)
        ) {
            ProfileSettingItem(
                icon = Icons.Default.Key,
                title = "Parolni o'zgartirish",
                description = "Profilingiz xavfsizligini ta'minlang",
                onClick = {  }
            )
            Divider(color = MaterialTheme.colorScheme.outlineVariant)
            ProfileSettingItem(
                icon = Icons.Default.Notifications,
                title = "Bildirishnomalar",
                description = "Ogohlantirishlarni sozlash",
                onClick = {  }
            )
        }

        Spacer(modifier = Modifier.height(32.dp))
        Button(
            onClick = onLogout,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
                .padding(horizontal = 16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFDB4747))
        ) {
            Icon(Icons.Default.ExitToApp, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text("Tizimdan chiqish", fontWeight = FontWeight.SemiBold)
        }
        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
fun ProfileHeaderCard(
    status: String,
    viewModel: EmployerProfileViewModel = hiltViewModel(),
) {
    val context = LocalContext.current
    val profile by viewModel.profile.collectAsState()
    var showEditDialog by remember { mutableStateOf(false) }
    val companyName = profile?.companyName ?: "Noma’lum kompaniya"
    val photoPath = profile?.photoUrl

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.15f)
        ),
    ) {
        Row(
            modifier = Modifier
                .padding(20.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primary),
                contentAlignment = Alignment.Center
            ) {
                val imageUri = remember(photoPath) {
                    photoPath?.let { Uri.fromFile(File(it)) }
                }

                if (imageUri != null) {
                    Image(
                        painter = rememberAsyncImagePainter(model = imageUri),
                        contentDescription = "Profile Image",
                        modifier = Modifier
                            .fillMaxSize()
                            .clip(CircleShape),
                        contentScale = ContentScale.Crop
                    )
                } else {
                    Text(
                        text = companyName.firstOrNull()?.uppercase() ?: "?",
                        color = MaterialTheme.colorScheme.onPrimary,
                        fontSize = 34.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                }

            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 8.dp),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = companyName,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = status,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                )
            }
            IconButton(onClick = { showEditDialog = true }) {
                Icon(
                    imageVector = Icons.Default.Edit,
                    contentDescription = "Edit",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(24.dp)
                )
            }
        }
        if (showEditDialog) {
            AddEmployerProfileDialog(
                onDismiss = { showEditDialog = false },
                onSave = { name, savedPath ->
                    viewModel.saveProfile(
                        uid = viewModel.currentUid1.toString(),
                        companyName = name,
                        photoUrl = savedPath ?: profile?.photoUrl
                    )
                    showEditDialog = false
                },
                context = context
            )
        }
    }
}
@Composable
fun ProfileSettingItem(
    icon: ImageVector,
    title: String,
    description: String,
    onClick: () -> Unit
) {
    ListItem(
        colors = ListItemDefaults.colors(
            containerColor = MaterialTheme.colorScheme.surfaceTint.copy(0.05f),
            headlineColor = MaterialTheme.colorScheme.onTertiary,
        ),
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 64.dp)
            .clickable { onClick() },
        headlineContent = { Text(title, fontWeight = FontWeight.Medium) },
        supportingContent = { Text(description, style = MaterialTheme.typography.bodySmall) },
        leadingContent = {
            Icon(
                icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary
            )
        },
        trailingContent = {
            Icon(
                Icons.Default.ArrowForwardIos,
                contentDescription = null,
                modifier = Modifier.size(16.dp),
                tint = MaterialTheme.colorScheme.outline
            )
        },
    )
}