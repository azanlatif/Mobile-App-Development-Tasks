
package com.example.myfirstapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.myfirstapp.ui.theme.MyFirstAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MyFirstAppTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    StudentRegistrationScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun StudentRegistrationScreen(
    modifier: Modifier = Modifier
) {
    var fullName by remember { mutableStateOf("") }
    var rollNumber by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }

    var selectedProgramme by remember { mutableStateOf("Select programme") }
    var expanded by remember { mutableStateOf(false) }

    var selectedStudyMode by remember { mutableStateOf<String?>(null) }

    var mobileDevelopment by remember { mutableStateOf(false) }
    var webDevelopment by remember { mutableStateOf(false) }
    var softwareTesting by remember { mutableStateOf(false) }

    var receiveUpdates by remember { mutableStateOf(false) }
    var studyHours by remember { mutableIntStateOf(0) }

    var showErrors by remember { mutableStateOf(false) }
    var registrationSuccess by remember { mutableStateOf(false) }

    val programmes = listOf(
        "Software Engineering Technology",
        "Computer Science",
        "Information Technology"
    )

    val nameError = showErrors && fullName.isBlank()
    val rollError = showErrors && rollNumber.isBlank()
    val emailError = showErrors && email.isBlank()
    val programmeError = showErrors && selectedProgramme == "Select programme"
    val studyModeError = showErrors && selectedStudyMode == null

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Text(
            text = "Student Registration Form",
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = "Please enter your details",
            style = MaterialTheme.typography.bodyMedium
        )

        OutlinedTextField(
            value = fullName,
            onValueChange = {
                fullName = it
                registrationSuccess = false
            },
            label = { Text("Full Name") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            isError = nameError
        )

        if (nameError) {
            Text(
                text = "Please enter your full name.",
                color = MaterialTheme.colorScheme.error
            )
        }

        OutlinedTextField(
            value = rollNumber,
            onValueChange = {
                rollNumber = it
                registrationSuccess = false
            },
            label = { Text("Roll Number") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            isError = rollError
        )

        if (rollError) {
            Text(
                text = "Please enter your roll number.",
                color = MaterialTheme.colorScheme.error
            )
        }

        OutlinedTextField(
            value = email,
            onValueChange = {
                email = it
                registrationSuccess = false
            },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email
            ),
            isError = emailError
        )

        if (emailError) {
            Text(
                text = "Please enter your email.",
                color = MaterialTheme.colorScheme.error
            )
        }

        Text(
            text = "Programme",
            style = MaterialTheme.typography.titleMedium
        )

        Box {
            OutlinedButton(
                onClick = { expanded = true },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(selectedProgramme)
            }

            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                programmes.forEach { programme ->
                    DropdownMenuItem(
                        text = { Text(programme) },
                        onClick = {
                            selectedProgramme = programme
                            expanded = false
                            registrationSuccess = false
                        }
                    )
                }
            }
        }

        if (programmeError) {
            Text(
                text = "Please select a programme.",
                color = MaterialTheme.colorScheme.error
            )
        }

        Text(
            text = "Study Mode",
            style = MaterialTheme.typography.titleMedium
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .clickable {
                    selectedStudyMode = "On campus"
                    registrationSuccess = false
                }
        ) {
            RadioButton(
                selected = selectedStudyMode == "On campus",
                onClick = {
                    selectedStudyMode = "On campus"
                    registrationSuccess = false
                }
            )
            Text("On campus")
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .clickable {
                    selectedStudyMode = "Online"
                    registrationSuccess = false
                }
        ) {
            RadioButton(
                selected = selectedStudyMode == "Online",
                onClick = {
                    selectedStudyMode = "Online"
                    registrationSuccess = false
                }
            )
            Text("Online")
        }

        if (studyModeError) {
            Text(
                text = "Please select a study mode.",
                color = MaterialTheme.colorScheme.error
            )
        }

        Text(
            text = "Interests",
            style = MaterialTheme.typography.titleMedium
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .clickable {
                    mobileDevelopment = !mobileDevelopment
                    registrationSuccess = false
                }
        ) {
            Checkbox(
                checked = mobileDevelopment,
                onCheckedChange = {
                    mobileDevelopment = it
                    registrationSuccess = false
                }
            )
            Text("Mobile Development")
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .clickable {
                    webDevelopment = !webDevelopment
                    registrationSuccess = false
                }
        ) {
            Checkbox(
                checked = webDevelopment,
                onCheckedChange = {
                    webDevelopment = it
                    registrationSuccess = false
                }
            )
            Text("Web Development")
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .clickable {
                    softwareTesting = !softwareTesting
                    registrationSuccess = false
                }
        ) {
            Checkbox(
                checked = softwareTesting,
                onCheckedChange = {
                    softwareTesting = it
                    registrationSuccess = false
                }
            )
            Text("Software Testing")
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Receive course updates")

            Switch(
                checked = receiveUpdates,
                onCheckedChange = {
                    receiveUpdates = it
                    registrationSuccess = false
                }
            )
        }

        Text(
            text = "Weekly Study Hours",
            style = MaterialTheme.typography.titleMedium
        )

        Text("Selected hours: $studyHours")

        Slider(
            value = studyHours.toFloat(),
            onValueChange = {
                studyHours = it.toInt()
                registrationSuccess = false
            },
            valueRange = 0f..20f,
            steps = 19
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("0 Hours")
            Text("20 Hours")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                val isValid =
                    fullName.trim().isNotEmpty() &&
                            rollNumber.trim().isNotEmpty() &&
                            email.trim().isNotEmpty() &&
                            selectedProgramme != "Select programme" &&
                            selectedStudyMode != null

                if (isValid) {
                    showErrors = false
                    registrationSuccess = true
                } else {
                    showErrors = true
                    registrationSuccess = false
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Register")
        }

        OutlinedButton(
            onClick = {
                fullName = ""
                rollNumber = ""
                email = ""
                selectedProgramme = "Select programme"
                selectedStudyMode = null
                mobileDevelopment = false
                webDevelopment = false
                softwareTesting = false
                receiveUpdates = false
                studyHours = 0
                expanded = false
                showErrors = false
                registrationSuccess = false
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Reset")
        }

        if (registrationSuccess) {
            Text(
                text = "Registration form completed successfully.",
                color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}
