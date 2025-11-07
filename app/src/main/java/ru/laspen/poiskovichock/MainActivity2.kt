package ru.laspen.poiskovichock

import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Log
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity2 : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.search_result)


        val avengers= Movie()
        avengers.setNameM("Мстители")
        avengers.setRatingM(8.1)
        avengers.setDescriptionM("супер пупер фильм")
        Log.v("Rating",avengers.getDescriptionM())
        Log.v("Name",avengers.getNameM())

        val kraken= Movie()
        kraken.setNameM("Кракен")
        kraken.setRatingM(6.4)
        kraken.setDescriptionM("хз норм фильм на разок")

        Log.v("Rating",kraken.getDescriptionM())
        Log.v("Name",kraken.getNameM())

        val uncharted= Movie()
        uncharted.setNameM("Анчартед")
        uncharted.setRatingM(6.8)
        uncharted.setDescriptionM("норм")
        Log.v("Description",uncharted.getDescriptionM())
        Log.v("Name",uncharted.getNameM())



        val movieList = ArrayList<Movie>()
        movieList.add(uncharted)
        movieList.add(avengers)
        movieList.add(kraken)



        val textFile1=findViewById<TextView>(R.id.filmname1)
        textFile1.setText(movieList.get(0).getNameM())

        val textFile2=findViewById<TextView>(R.id.filmname2)
        textFile2.setText(movieList.get(1).getNameM())

        val textFile3=findViewById<TextView>(R.id.filmname3)
        textFile3.setText(movieList.get(2).getNameM())




    }
}