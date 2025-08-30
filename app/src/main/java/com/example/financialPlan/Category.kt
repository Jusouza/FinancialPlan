package com.example.financialPlan

import com.example.financialplan.R

enum class Category { LIST, FOOD, TRANSPORT, CLOTHES, HOUSE, ENTERTAINMENT, HEALTH, OTHER;

    companion object }
enum class ColorTag { GREEN, BLUE, ORANGE, RED, YELLOW }

fun Category.iconRes(): Int = when (this) {
    Category.LIST -> R.drawable.ic_list
    Category.FOOD -> R.drawable.ic_food
    Category.TRANSPORT -> R.drawable.ic_auto
    Category.CLOTHES -> R.drawable.ic_clothes
    Category.HOUSE -> R.drawable.ic_house
    Category.ENTERTAINMENT -> R.drawable.ic_fun
    Category.HEALTH -> R.drawable.ic_health
    Category.OTHER -> R.drawable.ic_extra

}

fun Category.label(): Int = when (this) {
    Category.LIST -> R.string.label_list
    Category.FOOD -> R.string.label_food
    Category.TRANSPORT -> R.string.label_transportation
    Category.CLOTHES -> R.string.label_clothes
    Category.HOUSE -> R.string.label_house
    Category.ENTERTAINMENT -> R.string.label_entertainment
    Category.HEALTH -> R.string.label_health
    Category.OTHER -> R.string.label_other
}


