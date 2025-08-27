package com.example.test3

abstract class Person (val id:Int,val name:String){
    abstract fun getRole():String
    open fun info():String{
        return "ID:$id -Name:$name"
    }

}