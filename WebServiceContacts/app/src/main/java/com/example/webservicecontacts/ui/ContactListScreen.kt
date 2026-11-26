package com.example.webservicecontacts.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.webservicecontacts.model.User
import com.example.webservicecontacts.network.RetrofitInstance
import kotlinx.coroutines.CancellationException

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContactListScreen(onContactClick: (Int) -> Unit) {
    var uiState by remember { mutableStateOf<UsersUiState>(UsersUiState.Loading) }
    var request by remember { mutableIntStateOf(0) }
    LaunchedEffect(request) {
        uiState = UsersUiState.Loading
        uiState = try {
            UsersUiState.Success(RetrofitInstance.api.getUsers())
        } catch (cancelled: CancellationException) {
            throw cancelled
        } catch (error: Exception) {
            UsersUiState.Error(loadErrorMessage(error))
        }
    }
    Scaffold(topBar = { TopAppBar(title = { Text("Contacts") }) }) { padding ->
        val modifier = Modifier.padding(padding)
        when (val state = uiState) {
            UsersUiState.Loading -> LoadingContent(modifier)
            is UsersUiState.Error -> ErrorContent(state.message, { request++ }, modifier)
            is UsersUiState.Success -> LazyColumn(modifier.fillMaxSize()) {
                item {
                    Text("JSONPlaceholder · ${state.users.size} contacts", modifier = Modifier.padding(16.dp), style = MaterialTheme.typography.labelLarge)
                }
                if (state.users.isEmpty()) item { Text("No contacts found.", Modifier.padding(16.dp)) }
                items(state.users, key = { it.id }) { user -> ContactRow(user) { onContactClick(user.id) } }
            }
        }
    }
}

@Composable
fun ContactRow(user: User, onClick: () -> Unit) {
    ListItem(
        leadingContent = { Text("☘", color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.headlineSmall) },
        headlineContent = { Text(user.name, fontWeight = FontWeight.SemiBold) },
        supportingContent = { Text(user.email) },
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick)
    )
    HorizontalDivider()
}
