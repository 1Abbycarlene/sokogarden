package com.example.kiboko_sokogarden

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val signUp = findViewById<Button>(R.id.Sign_up)
        val signIn = findViewById<Button>(R.id.Sign_in)
                signUp.setOnClickListener {
            val intent = Intent (applicationContext, SignUp::class.java)
            startActivity(intent)
        }
        signIn.setOnClickListener {
            val intent = Intent (applicationContext, SignIn::class.java)
            startActivity(intent)
        }
//find the button and text view by ID
        val logout = findViewById<Button>(R.id.logout)
        val txtUser = findViewById<TextView>(R.id.txtUser)
        val prefs = getSharedPreferences("user_session",MODE_PRIVATE)
        val username = prefs.getString("username",null)
        if (username == null){
            //user not loged in
            //if user not loged in show the log out button
            txtUser.visibility = View.GONE
            logout.visibility = View.GONE
            //show the sign in and the signup button
            signUp.visibility = View.VISIBLE
            signIn.visibility = View.VISIBLE
        }else{
            //show the log out button and the text view
            txtUser.text = "Welcome $username"
            txtUser.visibility = View.VISIBLE
            logout.visibility = View.VISIBLE
            //don't show the sign in and sign up button
            signIn.visibility = View.GONE
            signUp.visibility = View.GONE
        }
        logout.setOnClickListener {
            //clear the saved user
            val prefs  = getSharedPreferences("user_session",MODE_PRIVATE)
            prefs.edit().clear().apply()
            txtUser.visibility = View.GONE
            logout.visibility = View.GONE
            //show the sign in and the signup button
            signUp.visibility = View.VISIBLE
            signIn.visibility = View.VISIBLE

        }
    }
}