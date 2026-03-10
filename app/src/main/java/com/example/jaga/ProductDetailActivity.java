package com.example.jaga;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.content.Intent;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

public class ProductDetailActivity extends AppCompatActivity {

    Product product;
    TextView selectedSize = null;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_detail);

        TextView sizeXXS = findViewById(R.id.sizeXXS);
        TextView sizeXS = findViewById(R.id.sizeXS);
        TextView sizeS = findViewById(R.id.sizeS);
        TextView sizeM = findViewById(R.id.sizeM);
        TextView sizeL = findViewById(R.id.sizeL);
        TextView sizeXL = findViewById(R.id.sizeXL);

        View.OnClickListener sizeClick = v -> {

            if(selectedSize != null){
                selectedSize.setBackgroundResource(R.drawable.bg_category_unselected);
                selectedSize.setTextColor(getResources().getColor(android.R.color.black));
            }

            selectedSize = (TextView) v;
            selectedSize.setBackgroundResource(R.drawable.bg_category_selected);
            selectedSize.setTextColor(getResources().getColor(android.R.color.white));

        };

        sizeXXS.setOnClickListener(sizeClick);
        sizeXS.setOnClickListener(sizeClick);
        sizeS.setOnClickListener(sizeClick);
        sizeM.setOnClickListener(sizeClick);
        sizeL.setOnClickListener(sizeClick);
        sizeXL.setOnClickListener(sizeClick);

        ImageView image = findViewById(R.id.productImage);
        TextView title = findViewById(R.id.productTitle);
        TextView desc = findViewById(R.id.productDesc);
        Button addButton = findViewById(R.id.addButton);


        int index = getIntent().getIntExtra("index", 0);

        product = MainActivity.products.get(index);

        image.setImageResource(product.image);
        title.setText(product.title);
        desc.setText(product.description);

        addButton.setText("В корзину · " + product.price + " ₽");

        addButton.setOnClickListener(v -> {

            product.count++;

            if(!MainActivity.cart.contains(product)){
                MainActivity.cart.add(product);
            }

            MainActivity.productAdapter.notifyDataSetChanged();

            finish();
        });
    }
}