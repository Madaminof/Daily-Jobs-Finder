package com.example.dailyjobsfinder.presentation.HomeScreen.EmployerHomescreen.Jobs.Dialogs

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.content.Context
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.example.dailyjobsfinder.domain.model.Job
import com.example.dailyjobsfinder.presentation.HomeScreen.EmployerHomescreen.Profile.saveImageToInternalStorage
import com.example.dailyjobsfinder.presentation.JobPostViewmodel.JobManagementViewModel
import java.util.Calendar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditJobDialog(
    job: Job,
    viewModel: JobManagementViewModel,
    onDismiss: () -> Unit
) {
    var title by remember { mutableStateOf(job.title) }
    var price by remember { mutableStateOf(job.price) }
    var location by remember { mutableStateOf(job.location) }
    var workersCount by remember { mutableStateOf(job.workersCount.toString()) }
    var connection by remember { mutableStateOf(job.connection) }
    var description by remember { mutableStateOf(job.description ?: "") }
    var dateTime by remember { mutableStateOf(job.date ?: "") }
    var jobType by remember { mutableStateOf(job.jobType) }

    val context = LocalContext.current
    val calendar = Calendar.getInstance()
    val scrollState = rememberScrollState()

    val jobTypes = listOf("full time", "day job")
    var expanded by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Ish e'lonini tahrirlash", style = MaterialTheme.typography.titleMedium) },
        containerColor = MaterialTheme.colorScheme.onSecondaryContainer,
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(scrollState),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Ish nomi") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = price,
                    onValueChange = { price = it },
                    label = { Text("Ish haqi") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = location,
                    onValueChange = { location = it },
                    label = { Text("Manzil") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = workersCount,
                    onValueChange = { workersCount = it },
                    label = { Text("Ishchi soni") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = connection,
                    onValueChange = { connection = it },
                    label = { Text("Bog‘lanish raqami") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                // ✅ Bandlik turi tanlash (Dropdown)
                ExposedDropdownMenuBox(
                    expanded = expanded,
                    onExpandedChange = { expanded = !expanded },
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor()
                            .background(
                                color = MaterialTheme.colorScheme.onSecondaryContainer, // 🎨 bu siz xohlagan fon rangi
                                shape = MaterialTheme.shapes.medium
                            )
                    ) {
                        OutlinedTextField(
                            value = jobType,
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Bandlik turi") },
                            trailingIcon = {
                                ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ExposedDropdownMenuDefaults.textFieldColors(
                                // Matn rangi
                                focusedTextColor = MaterialTheme.colorScheme.secondaryContainer,
                                unfocusedTextColor = MaterialTheme.colorScheme.secondaryContainer,

                                // Label (placeholder) ranglari
                                focusedLabelColor = MaterialTheme.colorScheme.primary,
                                unfocusedLabelColor = MaterialTheme.colorScheme.outline,

                                // Chiziq (indicator) ranglari
                                focusedIndicatorColor = MaterialTheme.colorScheme.primary,
                                unfocusedIndicatorColor = MaterialTheme.colorScheme.surfaceTint,

                                // Container (fon) ranglari
                                focusedContainerColor = MaterialTheme.colorScheme.onSecondaryContainer,
                                unfocusedContainerColor = MaterialTheme.colorScheme.onSecondaryContainer,

                                // Disable holatlar
                                disabledTextColor = MaterialTheme.colorScheme.secondaryContainer,
                                disabledContainerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)
                            )
                        )
                    }

                    ExposedDropdownMenu(
                        expanded = expanded,
                        onDismissRequest = { expanded = false },
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(MaterialTheme.colorScheme.onSecondaryContainer)
                    ) {
                        jobTypes.forEach { type ->
                            DropdownMenuItem(
                                text = { Text(type) },
                                onClick = {
                                    jobType = type
                                    expanded = false
                                }
                            )
                        }
                    }
                }


                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("Tavsif (ixtiyoriy)") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp),
                    maxLines = 5
                )

                // --- Sana/vaqt tanlash ---
                Button(
                    onClick = {
                        if (jobType == "day job") {
                            // ✅ Sana + vaqt tanlash
                            DatePickerDialog(
                                context,
                                { _, year, month, dayOfMonth ->
                                    calendar.set(year, month, dayOfMonth)
                                    // Boshlanish vaqti
                                    TimePickerDialog(
                                        context,
                                        { _, startHour, startMinute ->
                                            val startTime = String.format("%02d:%02d", startHour, startMinute)
                                            // Tugash vaqti
                                            TimePickerDialog(
                                                context,
                                                { _, endHour, endMinute ->
                                                    val endTime = String.format("%02d:%02d", endHour, endMinute)
                                                    dateTime = "${dayOfMonth}-${month + 1}-$year, $startTime - $endTime"
                                                },
                                                17, 0, true
                                            ).show()
                                        },
                                        7, 0, true
                                    ).show()
                                },
                                calendar.get(Calendar.YEAR),
                                calendar.get(Calendar.MONTH),
                                calendar.get(Calendar.DAY_OF_MONTH)
                            ).show()
                        } else {
                            // ✅ Faqat vaqt oralig‘i tanlash (To‘liq bandlik)
                            TimePickerDialog(
                                context,
                                { _, startHour, startMinute ->
                                    val startTime = String.format("%02d:%02d", startHour, startMinute)
                                    TimePickerDialog(
                                        context,
                                        { _, endHour, endMinute ->
                                            val endTime = String.format("%02d:%02d", endHour, endMinute)
                                            dateTime = "$startTime - $endTime"
                                        },
                                        17, 0, true
                                    ).show()
                                },
                                9, 0, true
                            ).show()
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = when {
                            dateTime.isEmpty() -> if (jobType == "Vaqtincha ish")
                                "Sana va vaqtni tanlang"
                            else
                                "Ish vaqtini tanlang"
                            else -> dateTime
                        }
                    )
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    val updatedJob = job.copy(
                        title = title.trim(),
                        price = price.trim(),
                        location = location.trim(),
                        workersCount = workersCount.toIntOrNull() ?: job.workersCount,
                        connection = connection.trim(),
                        description = description.trim(),
                        date = dateTime,
                        jobType = jobType
                    )

                    viewModel.updateJob(
                        job = updatedJob,
                        onSuccess = { onDismiss() },
                        onError = { error ->
                            Toast.makeText(context, error, Toast.LENGTH_SHORT).show()
                        }
                    )
                }
            ) {
                Text("Saqlash")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Bekor qilish")
            }
        },
        shape = MaterialTheme.shapes.large
    )
}


@Composable
fun AddEmployerProfileDialog(
    context: Context,
    onDismiss: () -> Unit,
    onSave: (String, String?) -> Unit
) {
    var companyName by remember { mutableStateOf("") }
    var photoUri by remember { mutableStateOf<Uri?>(null) }

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri -> photoUri = uri }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Profil yaratish") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = companyName,
                    onValueChange = { companyName = it },
                    label = { Text("Kompaniya nomi") },
                    modifier = Modifier.fillMaxWidth()
                )
                photoUri?.let {
                    Image(
                        painter = rememberAsyncImagePainter(it),
                        contentDescription = null,
                        modifier = Modifier
                            .size(100.dp)
                            .clip(CircleShape)
                            .clickable { launcher.launch("image/*") }
                    )
                } ?: Button(onClick = { launcher.launch("image/*") }) {
                    Text("Rasm tanlash")
                }
            }
        },
        confirmButton = {
            TextButton(onClick = {
                if (companyName.isBlank()) return@TextButton
                val photoPath = photoUri?.let {
                    saveImageToInternalStorage(
                        context,
                        it,
                        "profile_${System.currentTimeMillis()}.jpg"
                    )
                }
                onSave(companyName, photoPath)
                onDismiss()
            }) { Text("Saqlash") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Bekor qilish") } }
    )
}
