package com.example.bookhub.util

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkInfo

class ConnectionManager/*()*/ {

    fun checkConnectivity(context: Context) : Boolean {

        val connectivityManager = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager

        val activeNetwork: NetworkInfo? = connectivityManager.activeNetworkInfo

        if (activeNetwork?.isConnected != null) {   //Here she checks it wrong. Because the value of "activeNetwork?.isConnected" is never return null so checking it with "!= null" is useless.
            return activeNetwork.isConnected
        } else {
            return false
        }

        //This should be like this
        /*if(activeNetwork*//*?.isConnected*//* != null) {
            return activeNetwork.isConnected
        } else {
            return false
        }*/

        //The right approach is this
        /*if (activeNetwork?.isConnected == true) {     //Kotlin idiomatic way
            return true
        } else {
            return false
        }*/

    }

}