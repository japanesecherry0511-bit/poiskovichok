package ru.laspen.poiskovichock

import android.util.Log


class Movie {
    var name = String()
    var rating: Double = 8.1
    var description = String()
    fun getNameM():String{
        return name
    }
    fun setNameM(input:String){
        name=input
    }

    fun getRatingM(): Double{
        return rating
    }
    fun setRatingM(input: Double){
        rating=input
    }
    fun getDescriptionM():String{
        return description
    }
    fun setDescriptionM(input:String){
        description=input
    }



}