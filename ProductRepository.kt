package com.example.acecommerce.data.repository

import android.util.Log
import com.example.acecommerce.data.models.Product
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

interface ProductRepository {
    fun getAllProducts(): Flow<List<Product>>
    fun uploadProduct(product: Product)
    suspend fun deleteProduct(product: Product)
    suspend fun updateProduct(product: Product)
}

class ProductRepoImpl(): ProductRepository{
    override fun getAllProducts(): Flow<List<Product>> = callbackFlow {
        val dbRef = FirebaseDatabase.getInstance().reference.child("products")
        Log.d("seeProduct", ""+dbRef)
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val products = mutableListOf<Product>()
                for (child in snapshot.children){
                    val product = child.getValue(Product::class.java)
                    product?.let { products.add(it) }
                }
                trySend(products).isSuccess
                Log.d("seeProduct", ""+products)

            }

            override fun onCancelled(error: DatabaseError) {
                close(error.toException())
            }
        }
        dbRef.addValueEventListener(listener)
        awaitClose { dbRef.removeEventListener(listener) }
    }

    override fun uploadProduct(product: Product) {
        Log.d("addProduct", " $product")
        val dbRef = FirebaseDatabase.getInstance().reference
        val newProductRef = dbRef.child("products").push()
        val firebaseId = newProductRef.key?: return
        val productWithId = product.copy(id = firebaseId)
        newProductRef.setValue(productWithId)
        Log.d("addProduct", "upload product $firebaseId")
    }

    override suspend fun deleteProduct(product: Product) {
        val firebaseId = product.id
        if(firebaseId.isNotEmpty()){
            // here we get a reference to the db in firebase
            val dbRef = FirebaseDatabase.getInstance().reference
                .child("products").child(firebaseId)
            dbRef.removeValue().await()
        } else {
            throw IllegalArgumentException("Firebase id is empty")
        }
    }

    override suspend fun updateProduct(product: Product) {

    }

}