package org.example

import java.lang.IO.readln

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val price1 = getPrice("Enter the first product price: ")
    val price2 = getPrice("Enter the second product price: ")
    val price3 = getPrice("Enter the third product price: ")
    val list = listOf(price1, price2, price3)
    var count=0
    var sum =0.0
    for (item in list) {
        count++
        sum+=item
        if (item == 0.0){
            println("Item number $count is a gift")
        }
    }
    println("The total price is $sum")
    var purchaseLabel : String
    if (sum > 100)  {
        sum= sum*0.9
        println("VIP discount $sum")
        purchaseLabel = "VIP purchase"
    }
    else if (sum > 50){
        purchaseLabel = "Standard purchase"
    }
    else{
        purchaseLabel = "Economy purchase"
    }
    println(purchaseLabel)
}
fun getPrice(output : String) : Double {
    println(output)
    val input = readln()
    if (input == "") {
        return 0.0
    }
    val price = input.toDoubleOrNull()
    if (price == null || price < 0) {
        println("Not a valid price")
        return getPrice(output)
    }
    return price
}