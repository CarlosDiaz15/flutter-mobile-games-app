package com.android.mobile.games.app.games.fruitmerge.model

import com.android.mobile.games.app.games.fruitninja.model.FruitNinjaItemType

enum class FruitMergeFruitType(
    val label: String,
    val radiusRatio: Float,
    val points: Int,
    val ninjaType: FruitNinjaItemType
) {

    APPLE(
        label = "Apple",
        radiusRatio = 0.058f,
        points = 2,
        ninjaType = FruitNinjaItemType.APPLE
    ),

    ORANGE(
        label = "Orange",
        radiusRatio = 0.068f,
        points = 5,
        ninjaType = FruitNinjaItemType.ORANGE
    ),

    BANANA(
        label = "Banana",
        radiusRatio = 0.08f,
        points = 11,
        ninjaType = FruitNinjaItemType.BANANA
    ),

    COCONUT(
        label = "Coconut",
        radiusRatio = 0.094f,
        points = 23,
        ninjaType = FruitNinjaItemType.COCONUT
    ),

    PINEAPPLE(
        label = "Pineapple",
        radiusRatio = 0.112f,
        points = 47,
        ninjaType = FruitNinjaItemType.PINEAPPLE
    ),

    WATERMELON(
        label = "Watermelon",
        radiusRatio = 0.136f,
        points = 95,
        ninjaType = FruitNinjaItemType.WATERMELON
    );

    fun next(): FruitMergeFruitType? {
        val nextIndex = ordinal + 1

        return entries.getOrNull(nextIndex)
    }
}
