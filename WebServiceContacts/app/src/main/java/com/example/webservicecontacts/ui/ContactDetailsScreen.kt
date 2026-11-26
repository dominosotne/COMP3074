package com.example.webservicecontacts.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.webservicecontacts.model.User
import com.example.webservicecontacts.network.RetrofitInstance
import kotlinx.coroutines.CancellationException

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContactDetailsScreen(userId: Int?, onBack: () -> Unit) {
    var uiState by remember(userId) { mutableStateOf<UserUiState>(UserUiState.Loading) }
    var request by remember { mutableIntStateOf(0) }
    LaunchedEffect(userId, request) {
        uiState = UserUiState.Loading
        uiState = if (userId == null || userId <= 0) UserUiState.Error("Invalid user ID.") else try {
            UserUiState.Success(RetrofitInstance.api.getUser(userId))
        } catch (cancelled: CancellationException) {
            throw cancelled
        } catch (error: Exception) {
            UserUiState.Error(loadErrorMessage(error))
        }
    }
    Scaffold(topBar = {
        TopAppBar(title = { Text("Contact Details") }, navigationIcon = {
            TextButton(onClick = onBack) { Text("← Back") }
        })
    }) { padding ->
        val modifier = Modifier.padding(padding)
        when (val state = uiState) {
            UserUiState.Loading -> LoadingContent(modifier)
            is UserUiState.Error -> ErrorContent(state.message, { request++ }, modifier)
            is UserUiState.Success -> ContactDetails(state.user, modifier)
        }
    }
}

@Composable
fun ContactDetails(user: User, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    Column(modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(user.name, style = MaterialTheme.typography.headlineMedium)
        DetailRow("ID", user.id.toString())
        DetailRow("Username", user.username)
        DetailRow("Email", user.email)
        Text("Phone", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
        TextButton(onClick = { dialPhoneNumber(context, user.phone) }, contentPadding = PaddingValues(horizontal = 0.dp)) { Text(user.phone) }
        DetailRow("Website", user.website)
        HorizontalDivider()
        Text("Address", style = MaterialTheme.typography.titleLarge)
        DetailRow("Street", user.address.street)
        DetailRow("Suite", user.address.suite)
        DetailRow("City", user.address.city)
        DetailRow("Zip code", user.address.zipcode)
        DetailRow("Latitude", user.address.geo.lat)
        DetailRow("Longitude", user.address.geo.lng)
        HorizontalDivider()
        Text("Company", style = MaterialTheme.typography.titleLarge)
        DetailRow("Name", user.company.name)
        DetailRow("Catch phrase", user.company.catchPhrase)
        DetailRow("Business", user.company.bs)
    }
}

@Composable
fun DetailRow(label: String, value: String) {
    Column {
        Text(label, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
        Text(value, style = MaterialTheme.typography.bodyLarge)
    }
}
