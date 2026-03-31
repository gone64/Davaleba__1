package com.example.davaleba_1
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.RadioGroup
import android.widget.TextView
import androidx.fragment.app.Fragment

class CheckoutFragment : Fragment(R.layout.fragment_checkout) {

    private var initialPrice: Double = 0.0
    private var discountedPrice: Double = 0.0
    private var shippingCost: Double = 0.0
    private lateinit var tvTotalPrice: TextView

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tvProductName = view.findViewById<TextView>(R.id.tv_product_name)
        tvTotalPrice = view.findViewById<TextView>(R.id.tv_total_price)
        val rgShipping = view.findViewById<RadioGroup>(R.id.rg_shipping)
        val btnPay = view.findViewById<Button>(R.id.btn_pay)

        // ვპოულობთ სურათის ადგილს დიზაინიდან
        val ivProductImage = view.findViewById<ImageView>(R.id.iv_product_image)

        arguments?.let {
            val name = it.getString("PRODUCT_NAME")
            initialPrice = it.getDouble("PRODUCT_PRICE", 0.0)
            val imageResId = it.getInt("PRODUCT_IMAGE") // ვიღებთ სურათის კოდს

            tvProductName.text = name
            if (imageResId != 0) {
                ivProductImage.setImageResource(imageResId) // ვსვამთ სურათს ეკრანზე!
            }
        }

        discountedPrice = initialPrice * 0.95
        updateTotalPrice()

        rgShipping.setOnCheckedChangeListener { _, checkedId ->
            shippingCost = if (checkedId == R.id.rb_express) {
                1700.0
            } else {
                0.0
            }
            updateTotalPrice()
        }

        btnPay.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, SuccessFragment())
                .commit()
        }
    }

    private fun updateTotalPrice() {
        val finalTotal = discountedPrice + shippingCost
        tvTotalPrice.text = "Total: $%.2f".format(finalTotal)
    }
}