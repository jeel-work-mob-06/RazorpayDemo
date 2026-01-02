package com.razorpaydemo;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.razorpay.Checkout;

import org.json.JSONObject;

public class MainActivity extends AppCompatActivity {

    EditText txt_ammount;
    Button pay_btn;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        txt_ammount = findViewById(R.id.ammount);
        pay_btn = findViewById(R.id.pay_btn);

        pay_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(txt_ammount.getText().toString().trim().equals("")){
                    txt_ammount.setError("Ammount required");
                } else if (Integer.parseInt(txt_ammount.getText().toString().trim())<=0) {
                    txt_ammount.setError("Valid Ammount Required");
                }
                else{
                    startPayment();
                }
            }
        });

    }

    private void startPayment() {


        /**
         * Instantiate Checkout
         */
        Checkout checkout = new Checkout();
        checkout.setKeyID("rzp_test_RuarEwHlG7Urxn");

        /**
         * Set your logo here
         */
        checkout.setImage(R.drawable.application);

        /**
         * Reference to current activity
         */
        final Activity activity = this;

        /**
         * Pass your payment options to the Razorpay Checkout as a JSONObject
         */
        try {
            JSONObject options = new JSONObject();

            options.put("name", "CollexaHub");
            options.put("description", "Reference No. #123456");
            options.put("image", R.mipmap.ic_launcher);
            //options.put("order_id", "order_DBJOWzybf0sJbb");//from response of step 3.
            options.put("theme.color", "#3399cc");
            options.put("currency", "INR");
            options.put("amount", String.valueOf(Integer.parseInt(txt_ammount.getText().toString())*100));//pass amount in currency subunits
            options.put("prefill.email", "jeelparekh837@gmail.com");
            options.put("prefill.contact","+919328072977");
            JSONObject retryObj = new JSONObject();
            retryObj.put("enabled", true);
            retryObj.put("max_count", 4);
            options.put("retry", retryObj);
            checkout.open(activity, options);

        } catch(Exception e) {
            Log.e("RESPONSE_RAZORPAY", "Error in starting Razorpay Checkout", e);
        }

    }
}