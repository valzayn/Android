package com.example.jaga;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.widget.TextView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.content.Intent;
import android.view.View;
import android.widget.Button;

import java.util.List;

public class CartActivity extends AppCompatActivity {

    TextView totalPrice;
    RecyclerView recyclerView;
    TextView cartCountText;
    Button checkoutButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        totalPrice = findViewById(R.id.totalPrice);
        recyclerView = findViewById(R.id.cartRecycler);
        cartCountText = findViewById(R.id.cartCountText);
        checkoutButton = findViewById(R.id.checkoutButton);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<Product> cartProducts = MainActivity.cart;

        LinearLayout menuButton = findViewById(R.id.menuButton);
        ImageView clearCart = findViewById(R.id.clearCart);

        menuButton.setOnClickListener(v -> finish());

        clearCart.setOnClickListener(v -> {

            for(Product p : MainActivity.cart){
                p.count = 0;
            }

            MainActivity.cart.clear();

            recyclerView.getAdapter().notifyDataSetChanged();

            updateTotal();
            updateCartCount();

            MainActivity.productAdapter.notifyDataSetChanged();
        });

        checkoutButton.setOnClickListener(v -> {

            for(Product p : MainActivity.products){
                p.count = 0;
            }

            MainActivity.cart.clear();

            Intent intent = new Intent(CartActivity.this, OrderSuccessActivity.class);
            startActivity(intent);
        });

        CartAdapter adapter = new CartAdapter(cartProducts);
        recyclerView.setAdapter(adapter);

        updateTotal();
        updateCartCount();
    }

    void updateTotal(){

        int total = 0;

        for(Product product : MainActivity.cart){
            total += product.price * product.count;
        }

        totalPrice.setText(total + " ₽");
    }

    void updateCartCount(){

        int count = MainActivity.cart.size();

        if(count > 0){
            cartCountText.setText(String.valueOf(count));
            cartCountText.setVisibility(View.VISIBLE);
        }else{
            cartCountText.setVisibility(View.GONE);
        }
    }
}