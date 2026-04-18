package com.example.kiboko_sokogarden

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

class SignUp : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_up)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //find views by ID
        val username = findViewById<EditText>(R.id.User_name)
        val email = findViewById<EditText>(R.id.email)
        val password = findViewById<EditText>(R.id.Pass_word)
        val phoneNumber = findViewById<EditText>(R.id.phoneNumber)
        val signIn = findViewById<TextView>(R.id.signIn_acc)
        val signUp = findViewById<Button>(R.id.signUpBtn)
        // setting up an intent for sign in activity
        signIn.setOnClickListener {
            val intent = Intent (applicationContext,signIn::class.java)
            startActivity(intent)
        }
        //setting up on click listener to the button
        signUp.setOnClickListener {
            val api = "http://malombeswala.alwaysdata.net/api/signup"
            val data = RequestParams()
            data.put("username",username.text.toString())
            data.put("email",email.text.toString())
            data.put("password",password.text.toString())
            data.put("phone number",phoneNumber.text.toString())
            //access the api helper
            val helper = ApiHelper(this)
            //call the post method
            helper.post(api,data)
        }
    }
}