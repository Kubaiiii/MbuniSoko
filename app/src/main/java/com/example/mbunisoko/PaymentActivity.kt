package com.example.mbunisoko

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.loopj.android.http.RequestParams

class PaymentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_payment)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//        fetch the two text views,one image view, one edit text and one button by its id
        val product_name=findViewById<TextView>(R.id.product_name)
        val product_cost=findViewById<TextView>(R.id.product_cost)
        val product_photo=findViewById<ImageView>(R.id.product_photo)
        val phone =findViewById<EditText>(R.id.phone)
        val paybtn=findViewById<Button>(R.id.pay)
//receive product details coming from main activity
        val productname= intent.getStringExtra("product_name")
        val productdescription=intent.getStringExtra("product_description")
        val productphoto=intent.getStringExtra("product_photo")
        val productcost=intent.getIntExtra("product_cost",0)
//        assign the textsviews real data
        product_name.text=productname
        product_cost.text="Ksh $productcost"
//        we wil put the image later
        val imageUrl = "https://hildahmbuni.alwaysdata.net/static/images/${productphoto}"

        //Load image using Glide, Load Faster with Glide
        Glide.with(applicationContext)
            .load(imageUrl )
            .placeholder(R.drawable.ic_launcher_background) // Make sure you have a placeholder image
            .into(product_photo)
//set on click listener to the button
paybtn.setOnClickListener {
//    define your mpesa api
    val api="http://higgs.alwaysdata.net/api/mpesa_payment"
//    define empty envelope
    val data= RequestParams()
    data.put("phone",phone.text.toString())
    data.put("amount",productcost)
//    define the helper and post data
    val helper= ApiHelper(applicationContext)
    helper.post(api,data)

}


    }

}