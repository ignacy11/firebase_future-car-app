package com.example.mamy_futurecarapp

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.mamy_futurecarapp.databinding.ActivityMainBinding
import com.google.firebase.Firebase
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.firestore
import kotlin.jvm.java

class MainActivity : AppCompatActivity() {

    lateinit var binding: ActivityMainBinding
    lateinit var carsList: MutableList<FutureCar>
    private lateinit var allCarsList: MutableList<FutureCar>
    lateinit var adapter: CarAdapter
    val db = FirebaseFirestore.getInstance() //to samo co Firebase.firestore


    override fun onCreate(savedInstanceState: Bundle?) {


        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        carsList = mutableListOf()
        allCarsList = mutableListOf()
        adapter = CarAdapter(this, carsList)
        binding.carsGridView.adapter = adapter

        fetchDataFromCloud()

        binding.carsGridView.setOnItemClickListener { _, _, positon, _ ->
            val clickedCar = carsList[positon]

            val intent = Intent(this, CarDetailsActivity::class.java))

            Toast.makeText(this, "Uruchamiam silnik w ${clickedCar.name}",
                Toast.LENGTH_SHORT
                ).show()
        }
        //seedDataBase()
    }

    private fun filterCars(query: String){
        carsList.clear()
        if(query.isEmpty()){
            carsList.addAll(allCarsList)
        }else{
            val lowerCaseQuery = query.lowercase()

            for(car in allCarsList){
                if(car.name.lowercase().contains(lowerCaseQuery)){
                    carsList.add(car)
                }
            }
        }
        adapter.notifyDataSetChanged()
    }


    private fun fetchDataFromCloud(){
        db.collection("cars-mamy")
            .get()
            .addOnSuccessListener { documents ->
                allCarsList.clear()
                carsList.clear() // odpowiada za modyfikowanie

                for (doc in documents){
                    val name = doc.getString("name") ?: "Nieznany pojazd"
                    val imageUrl = doc.getString("imageUrl") ?: ""
                    val year = doc.getLong("productionYear")?.toInt() ?: 0
                    val speed = doc.getLong("topSpeed")?.toInt() ?: 0

                    val price = doc.getLong("price")?.toInt() ?: 0
                    val deliveryTime = doc.getString("deliveryTime") ?: ""

                    val car = FutureCar(name, imageUrl, year, speed, price, deliveryTime)
                    allCarsList.add(car)
                }

                carsList.clear()
                carsList.addAll(allCarsList)

                adapter.notifyDataSetChanged()
            }
            .addOnFailureListener { ex ->
                Toast.makeText(this,
                    "Błąd pobierania", Toast.LENGTH_SHORT).show()
            }
    }



    private fun seedDataBase() {
        val carsList = listOf(
            FutureCar(
                name = "Neo-Tokyo Speeder",
                imageUrl = "https://tie9-olsztyn-programmers.github.io/mobile/myImages/f_car_3.png",
                productionYear = 2222,
                topSpeed = 5050,
                price = 455,
                deliveryTime = "time"
            ),

            FutureCar(
                name = "Brass-Zeppelin X",
                imageUrl = "https://tie9-olsztyn-programmers.github.io/mobile/myImages/f_car_4.png",
                productionYear = 2199,
                topSpeed = 2050,
                price = 750,
                deliveryTime = "time"
            ),
            FutureCar(
                name = "Cyber-Cab X",
                imageUrl = "https://tie9-olsztyn-programmers.github.io/mobile/myImages/f_car_5.png",
                productionYear = 2922,
                topSpeed = 7654,
                price = 300,
                deliveryTime = "time"
            ),
            FutureCar(
                name = "Perun-Glide",
                imageUrl = "https://tie9-olsztyn-programmers.github.io/mobile/myImages/f_car_6.png",
                productionYear = 966,
                topSpeed = 1950,
                price = 600,
                deliveryTime = "time"
            ),
            )

        // 2. Łączymy się z bazą Firestore
        val db = Firebase.firestore

        // 3. Uruchamiamy pętlę - wysyłamy każde auto po kolei
        for (car in carsList) {
            db.collection("cars-mamy")
                .add(car) // Ta metoda automatycznie generuje ID dokumentu i wrzuca dane!
                .addOnSuccessListener {
                    Log.d("FIREBASE_TEST", "Sukces! Dodano auto: ${car.name}")
                }
                .addOnFailureListener { e ->
                    Log.e("FIREBASE_TEST", "Błąd podczas dodawania: ", e)
                }
        }
    }

}