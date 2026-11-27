package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import com.example.data.LanguagePreferences
import com.example.data.PediaNormDatabase
import com.example.data.PatientRepository
import com.example.ui.PediaNormApp
import com.example.ui.PediaNormViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val database = PediaNormDatabase.getInstance(applicationContext)
        val languagePrefs = LanguagePreferences(applicationContext)
        val repository = PatientRepository(
            dao = database.patientRecordDao(),
            languagePrefs = languagePrefs
        )
        val viewModel = ViewModelProvider(
            this,
            PediaNormViewModel.Factory(repository)
        )[PediaNormViewModel::class.java]

        setContent {
            PediaNormApp(viewModel = viewModel)
        }
    }
}
