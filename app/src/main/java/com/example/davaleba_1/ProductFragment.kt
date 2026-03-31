package com.example.davaleba_1



import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment

class ProductFragment : Fragment(R.layout.fragment_product) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnBmw = view.findViewById<View>(R.id.btn_bmw)
        val btnMercedes = view.findViewById<View>(R.id.btn_mercedes)
        val btnPorsche = view.findViewById<View>(R.id.btn_porsche)
        val btnFerrari = view.findViewById<View>(R.id.btn_ferrari)

        // აქ ვამატებთ მესამე პარამეტრს - სურათს
        btnBmw.setOnClickListener { navigateToCheckout("BMW M3 (F80 generation)", 38000.0, R.drawable.img_bmw) }
        btnMercedes.setOnClickListener { navigateToCheckout("Mercedes-Benz CLA-Class", 46400.0, R.drawable.img_mercedes) }
        btnPorsche.setOnClickListener { navigateToCheckout("Porsche 911 GT3 RS", 189000.0, R.drawable.img_porsche) }
        btnFerrari.setOnClickListener { navigateToCheckout("Ferrari 488 Spider", 260000.0, R.drawable.img_ferrari) }
    }

    private fun navigateToCheckout(productName: String, productPrice: Double, imageResId: Int) {
        val checkoutFragment = CheckoutFragment().apply {
            arguments = Bundle().apply {
                putString("PRODUCT_NAME", productName)
                putDouble("PRODUCT_PRICE", productPrice)
                putInt("PRODUCT_IMAGE", imageResId) // სურათი იდება Bundle-ში
            }
        }

        parentFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, checkoutFragment)
            .addToBackStack(null)
            .commit()
    }
}