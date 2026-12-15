package com.example.ejer11_listviewnopersonalizado

import android.os.Parcelable

data class Producto(var nombre: String, var precio: Double)
{
    override fun toString(): String {
        return nombre
    }
}
