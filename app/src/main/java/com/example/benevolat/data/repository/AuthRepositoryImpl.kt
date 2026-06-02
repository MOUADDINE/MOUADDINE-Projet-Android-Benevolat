package com.example.benevolat.data.repository

import com.example.benevolat.data.model.User
import com.google.firebase.auth.FacebookAuthProvider
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.callbackFlow
import javax.inject.Inject
import android.util.Log

class AuthRepositoryImpl @Inject constructor(
    private val auth: FirebaseAuth,
    private val firestore: FirebaseFirestore
) : AuthRepository {

    override val currentUser: User?
        get() = auth.currentUser?.let {
            User(
                uid = it.uid,
                email = it.email ?: "",
                name = it.displayName ?: "",
                role = ""
            )
        }

    // 🔥 LOGIN EMAIL
    override fun loginWithEmail(email: String, password: String) = callbackFlow {
        trySend(Resource.Loading)

        auth.signInWithEmailAndPassword(email, password)
            .addOnSuccessListener { result ->

                firestore.collection("users")
                    .document(result.user!!.uid)
                    .get()
                    .addOnSuccessListener { doc ->

                        val user = doc.toObject(User::class.java)
                            ?: User(
                                uid = result.user!!.uid,
                                email = email,
                                name = "",
                                role = ""
                            )

                        trySend(Resource.Success(user))
                        close()
                    }
                    .addOnFailureListener {
                        trySend(Resource.Failure(it))
                        close()
                    }
            }
            .addOnFailureListener {
                trySend(Resource.Failure(it))
                close()
            }

        awaitClose()
    }

    // 🔥 REGISTER EMAIL
    override fun registerWithEmail(email: String, password: String, name: String, role: String) = callbackFlow {
        trySend(Resource.Loading)

        // Log pour voir si la fonction est bien appelée
        android.util.Log.d("DEBUG_BENEVOLAT", "Tentative d'inscription pour: $email")

        auth.createUserWithEmailAndPassword(email, password)
            .addOnSuccessListener { result ->
                val uid = result.user!!.uid
                val user = User(uid = uid, email = email, name = name, role = role)

                android.util.Log.d("DEBUG_BENEVOLAT", "Auth réussie, ajout dans Firestore pour: $uid")

                firestore.collection("users").document(uid).set(user)
                    .addOnSuccessListener {
                        android.util.Log.d("DEBUG_BENEVOLAT", "Succès total!")
                        trySend(Resource.Success(user))
                        close()
                    }
                    .addOnFailureListener { e ->
                        android.util.Log.e("DEBUG_BENEVOLAT", "Erreur Firestore: ${e.message}")
                        trySend(Resource.Failure(e))
                        close()
                    }
            }
            .addOnFailureListener { e ->
                android.util.Log.e("DEBUG_BENEVOLAT", "Erreur Auth: ${e.message}")
                trySend(Resource.Failure(e))
                close()
            }

        awaitClose { }
    }

    // 🔥 GOOGLE LOGIN
    override fun loginWithGoogle(idToken: String) = callbackFlow {
        trySend(Resource.Loading)

        val credential = GoogleAuthProvider.getCredential(idToken, null)

        auth.signInWithCredential(credential)
            .addOnSuccessListener { result ->

                val user = User(
                    uid = result.user!!.uid,
                    email = result.user!!.email ?: "",
                    name = result.user!!.displayName ?: "",
                    role = "BENEVOLE"
                )

                firestore.collection("users")
                    .document(user.uid)
                    .set(user)
                    .addOnSuccessListener {
                        trySend(Resource.Success(user))
                        close()
                    }
                    .addOnFailureListener {
                        trySend(Resource.Failure(it))
                        close()
                    }
            }
            .addOnFailureListener {
                trySend(Resource.Failure(it))
                close()
            }

        awaitClose()
    }

    // 🔥 FACEBOOK LOGIN
    override fun loginWithFacebook(token: String) = callbackFlow {
        trySend(Resource.Loading)

        val credential = FacebookAuthProvider.getCredential(token)

        auth.signInWithCredential(credential)
            .addOnSuccessListener { result ->

                val user = User(
                    uid = result.user!!.uid,
                    email = result.user!!.email ?: "",
                    name = result.user!!.displayName ?: "",
                    role = "BENEVOLE"
                )

                firestore.collection("users")
                    .document(user.uid)
                    .set(user)
                    .addOnSuccessListener {
                        trySend(Resource.Success(user))
                        close()
                    }
                    .addOnFailureListener {
                        trySend(Resource.Failure(it))
                        close()
                    }
            }
            .addOnFailureListener {
                trySend(Resource.Failure(it))
                close()
            }

        awaitClose()
    }

    // 🔥 RESET PASSWORD
    override fun sendPasswordResetEmail(email: String) = callbackFlow {
        trySend(Resource.Loading)

        auth.sendPasswordResetEmail(email)
            .addOnSuccessListener {
                trySend(Resource.Success(Unit))
                close()
            }
            .addOnFailureListener {
                trySend(Resource.Failure(it))
                close()
            }

        awaitClose()
    }

    override fun logout() {
        auth.signOut()
    }
}