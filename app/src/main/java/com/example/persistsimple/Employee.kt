package com.example.persistsimple

 data class Employee(val firstName: String, val lastName: String, val sSN: String){
    fun convertOut(): String {
        return firstName + "," + lastName + "," + this.sSN
    }
}