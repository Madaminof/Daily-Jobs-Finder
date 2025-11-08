package com.example.dailyjobsfinder.presentation.HomeScreen.EmployerHomescreen.Jobs

import android.app.TimePickerDialog
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.SupervisorAccount
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.dailyjobsfinder.domain.model.Job
import com.example.dailyjobsfinder.presentation.HomeScreen.WorkerHomescreen.Utils.getCurrentFormattedPostTime
import com.example.dailyjobsfinder.presentation.JobPostViewmodel.JobManagementViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddJobScreen(
    viewModel: JobManagementViewModel = hiltViewModel(),
    navController: NavController
) {
    val state by viewModel.state.collectAsState()
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }
    var title by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var workersCount by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var dateTime by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var jobType by remember { mutableStateOf("day job") }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = { Text("E'lon yaratish") },
                navigationIcon = {
                    IconButton(onClick = {navController.popBackStack()}) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Orqaga",
                            tint = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                },
                colors = TopAppBarDefaults.mediumTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                ),
                modifier = Modifier.fillMaxWidth()
            )
        },
        modifier = Modifier.fillMaxSize()
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            ModernTextField(
                value = title,
                onValueChange = { title = it },
                label = "Ish nomi",
                leadingIcon = { Icon(Icons.Default.Work, contentDescription = null) },
                modifier = Modifier
                    .height(60.dp)
            )

            ModernTextField(
                value = price,
                onValueChange = { price = it },
                label = "Ish haqi (so‘m)",
                leadingIcon = { Icon(Icons.Default.AttachMoney, contentDescription = null) },
                keyboardType = KeyboardType.Number,
                modifier = Modifier
                    .height(60.dp)
                )

            ModernTextField(
                value = location,
                onValueChange = { location = it },
                label = "Manzil",
                leadingIcon = { Icon(Icons.Default.LocationOn, contentDescription = null) },
                modifier = Modifier
                    .height(60.dp)
            )
            ModernTextField(
                value = workersCount,
                onValueChange = { workersCount = it },
                label = "Ishchi soni",
                leadingIcon = { Icon(Icons.Default.SupervisorAccount, contentDescription = null) },
                keyboardType = KeyboardType.Number,
                modifier = Modifier
                    .height(60.dp)
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(
                        selected = jobType == "day job",
                        onClick = { jobType = "day job" }
                    )
                    Text("Vaqtincha", fontSize = 14.sp)
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(
                        selected = jobType == "full time",
                        onClick = { jobType = "full time" }
                    )
                    Text("To‘liq bandlik", fontSize = 14.sp)
                }
            }

            JobDateTimePicker(
                selectedDateTime = dateTime,
                onDateTimeSelected = { dateTime = it },
                jobType = jobType

            )
            PhoneNumberField(
                value = phone,
                onValueChange = { phone = it },
                modifier = Modifier.fillMaxWidth()
            )


            ModernTextField(
                value = description,
                onValueChange = { description = it },
                label = "Tavsif (ixtiyoriy)",
                modifier = Modifier.height(120.dp)
            )


            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = {
                    if (title.isBlank() || price.isBlank() || location.isBlank() || dateTime.isBlank()) {
                        scope.launch {
                            snackbarHostState.showSnackbar("Iltimos, barcha majburiy maydonlarni to‘ldiring.")
                        }
                        return@Button
                    }

                    val job = Job(
                        employerId = "",
                        title = title,
                        price = price,
                        location = location,
                        date = dateTime,
                        workersCount = workersCount.toIntOrNull() ?: 1,
                        description = description,
                        connection = phone.trim(),
                        jobType = jobType,
                        postedAt = getCurrentFormattedPostTime(),
                    )

                    viewModel.postJob(job) {}
                    scope.launch {
                        delay(2000)
                        navController.popBackStack()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp),
                enabled = !state.isLoading
            ) {
                if (state.isLoading) {
                    CircularProgressIndicator(
                        color = MaterialTheme.colorScheme.onPrimary,
                        modifier = Modifier.size(24.dp)
                    )
                } else {
                    Text("E’lon joylash")
                }
            }
            LaunchedEffect(state.errorMessage, state.successMessage) {
                state.errorMessage?.let { error ->
                    val userFriendlyMessage = when {
                        error.contains("404", ignoreCase = true) ||
                                error.contains("Not Found", ignoreCase = true) -> "Ma’lumot topilmadi."

                        error.contains("timeout", ignoreCase = true) -> "So‘rov vaqti tugadi. Iltimos, qayta urinib ko‘ring."

                        error.contains("unable to resolve host", ignoreCase = true) -> "Internetga ulanib bo‘lmadi. Tarmoqni tekshiring."

                        else -> "Xatolik yuz berdi: $error"
                    }
                    snackbarHostState.showSnackbar(userFriendlyMessage)
                    viewModel.clearMessages()
                }

                state.successMessage?.let {
                    snackbarHostState.showSnackbar(it)
                    viewModel.clearMessages()
                }
            }
        }
    }
}

@Composable
fun JobDateTimePicker(
    selectedDateTime: String,
    onDateTimeSelected: (String) -> Unit,
    jobType: String
) {
    val context = LocalContext.current
    val calendar = Calendar.getInstance()
    var displayText by remember { mutableStateOf(selectedDateTime) }

    Button(
        onClick = {
            if (jobType == "day job") {
                android.app.DatePickerDialog(
                    context,
                    { _, year, month, dayOfMonth ->
                        calendar.set(year, month, dayOfMonth)
                        TimePickerDialog(
                            context,
                            { _, startHour, startMinute ->
                                val startTime = String.format("%02d:%02d", startHour, startMinute)
                                TimePickerDialog(
                                    context,
                                    { _, endHour, endMinute ->
                                        val endTime = String.format("%02d:%02d", endHour, endMinute)
                                        val formatted = "${dayOfMonth}-${month + 1}-$year, $startTime - $endTime"
                                        displayText = formatted
                                        onDateTimeSelected(formatted)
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
                TimePickerDialog(
                    context,
                    { _, startHour, startMinute ->
                        val startTime = String.format("%02d:%02d", startHour, startMinute)
                        TimePickerDialog(
                            context,
                            { _, endHour, endMinute ->
                                val endTime = String.format("%02d:%02d", endHour, endMinute)
                                val formatted = "$startTime - $endTime"
                                displayText = formatted
                                onDateTimeSelected(formatted)
                            },
                            17, 0, true
                        ).show()
                    },
                    7, 0, true
                ).show()
            }
        },
        modifier = Modifier
            .fillMaxWidth()
            .height(60.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.onSecondaryContainer,
        ),
        shape = MaterialTheme.shapes.medium
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = if (displayText.isEmpty()) {
                    if (jobType == "Vaqtincha") "Ish kuni va vaqt oralig‘ini tanlang"
                    else "Ish vaqtini tanlang"
                } else displayText,
                color = MaterialTheme.colorScheme.surfaceTint.copy(alpha = 0.8f)
            )
            Icon(
                Icons.Default.CalendarMonth,
                contentDescription = "Select Date",
                tint = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ModernTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    leadingIcon: @Composable (() -> Unit)? = null,
    keyboardType: KeyboardType = KeyboardType.Text,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier
            .fillMaxWidth(),
        singleLine = keyboardType != KeyboardType.Text || label != "Tavsif (ixtiyoriy)",
        textStyle = LocalTextStyle.current.copy(
            fontSize = MaterialTheme.typography.bodyLarge.fontSize,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.9f) // label va placeholder biroz hira
        ),
        label = { Text(label, color = MaterialTheme.colorScheme.surfaceTint.copy(alpha = 0.2f)) },
        placeholder = { Text("Ma'lumot kiriting...", color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f)) },
        leadingIcon = leadingIcon,
        shape = MaterialTheme.shapes.large,
        colors = TextFieldDefaults.outlinedTextFieldColors(
            focusedBorderColor = MaterialTheme.colorScheme.primary,
            unfocusedBorderColor = MaterialTheme.colorScheme.surfaceTint.copy(alpha = 0.4f),
            cursorColor = MaterialTheme.colorScheme.primary,
            focusedLabelColor = MaterialTheme.colorScheme.primary,
            disabledLeadingIconColor = MaterialTheme.colorScheme.primary,
            focusedLeadingIconColor = MaterialTheme.colorScheme.primary,
            unfocusedLeadingIconColor = MaterialTheme.colorScheme.primary
        ),
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        maxLines = if (keyboardType == KeyboardType.Text && label == "Tavsif (ixtiyoriy)") 5 else 1 // description uchun multi-line
    )
}

@Composable
fun PhoneNumberField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val prefix = "+998 "

    ModernTextField(
        value = if (value.startsWith(prefix)) value else prefix + value,
        onValueChange = { newValue ->
            // Faqat raqamlarni olish
            val digits = newValue.removePrefix(prefix).filter { it.isDigit() }

            // Faqat 9 ta raqamgacha cheklaymiz
            val limited = digits.take(9)

            // Prefiks bilan qaytaramiz
            onValueChange(prefix + limited)
        },
        label = "Telefon raqami",
        leadingIcon = { Icon(Icons.Default.Phone, contentDescription = null) },
        keyboardType = KeyboardType.Number,
        modifier = modifier.height(60.dp)
    )
}

