package com.example.benevolat

import android.content.pm.PackageManager
import android.os.Bundle
import android.util.Base64
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.rememberNavController
import com.example.benevolat.navigation.NavGraph
import com.example.benevolat.ui.theme.BenevolatTheme
import com.google.firebase.firestore.FirebaseFirestore
import dagger.hilt.android.AndroidEntryPoint
import java.security.MessageDigest
import java.security.NoSuchAlgorithmException

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // --- CODE CORRIGÉ POUR RÉCUPÉRER LA KEY HASH ---
        try {
            val info = packageManager.getPackageInfo("com.example.benevolat", PackageManager.GET_SIGNATURES)

            // On utilise l'opérateur "?:" (Elvis operator) pour fournir une liste vide si signatures est null
            val signatures = info.signatures ?: emptyArray()

            for (signature in signatures) {
                val md = MessageDigest.getInstance("SHA")
                md.update(signature.toByteArray())
                val keyHash = Base64.encodeToString(md.digest(), Base64.DEFAULT)
                Log.e("MA_CLE_FACEBOOK", "KEY HASH: $keyHash")
            }
        } catch (e: Exception) {
            Log.e("MA_CLE_FACEBOOK", "Erreur: ${e.message}")
        }
        // ------------------------------------------------

        // TEST FIREBASE CONNECTION
        val db = FirebaseFirestore.getInstance()
        val test = hashMapOf("message" to "connexion ok")

        db.collection("test")
            .add(test)
            .addOnSuccessListener { Log.d("FIREBASE_TEST", "SUCCESS") }
            .addOnFailureListener { e -> Log.e("FIREBASE_TEST", "ERROR", e) }

        setContent {
            BenevolatTheme {
                val navController = rememberNavController()
                NavGraph(navController = navController)
            }
        }
    }
}