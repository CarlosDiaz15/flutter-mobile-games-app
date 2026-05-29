package com.android.mobile.games.app.games.fruitninja.util

import androidx.compose.ui.geometry.Offset
import com.android.mobile.games.app.games.fruitninja.model.FruitNinjaDifficulty
import com.android.mobile.games.app.games.fruitninja.model.FruitNinjaItem
import com.android.mobile.games.app.games.fruitninja.model.FruitNinjaItemType
import kotlin.math.pow
import kotlin.math.sqrt
import kotlin.random.Random

fun createRandomFruitNinjaItem(
    id: Long,
    screenWidth: Float,
    screenHeight: Float,
    difficulty: FruitNinjaDifficulty
): FruitNinjaItem {
    val type = createRandomItemType(difficulty)
    val playfieldScale = getPlayfieldScale(
        screenWidth = screenWidth,
        screenHeight = screenHeight
    )
    val radius = getItemRadius(type) * playfieldScale

    val startX = radius + Random.nextFloat() * (screenWidth - radius * 2f).coerceAtLeast(1f)
    val startY = screenHeight + radius

    val velocityXRange = (screenWidth * 0.01f).coerceIn(2.5f, 6.25f)
    val velocityX = Random.nextFloat() * velocityXRange * 2f - velocityXRange
    val baseVelocityY = -screenHeight * (0.022f + Random.nextFloat() * 0.018f)
    val velocityY = baseVelocityY * difficulty.initialSpeedMultiplier

    return FruitNinjaItem(
        id = id,
        type = type,
        position = Offset(startX, startY),
        velocity = Offset(velocityX, velocityY),
        radius = radius
    )
}

fun isPointInsideItem(
    point: Offset,
    item: FruitNinjaItem
): Boolean {
    val distance = sqrt(
        (point.x - item.position.x).pow(2) +
                (point.y - item.position.y).pow(2)
    )

    return distance <= item.radius
}

private fun createRandomItemType(
    difficulty: FruitNinjaDifficulty
): FruitNinjaItemType {
    val bombRoll = Random.nextInt(100)

    if (bombRoll < difficulty.bombProbability) {
        return FruitNinjaItemType.BOMB
    }

    val fruits = listOf(
        FruitNinjaItemType.APPLE,
        FruitNinjaItemType.BANANA,
        FruitNinjaItemType.WATERMELON,
        FruitNinjaItemType.ORANGE,
        FruitNinjaItemType.PINEAPPLE,
        FruitNinjaItemType.COCONUT
    )

    return fruits.random()
}

private fun getItemRadius(
    type: FruitNinjaItemType
): Float {
    return when (type) {
        FruitNinjaItemType.BOMB -> 44f
        FruitNinjaItemType.BANANA -> 56f
        FruitNinjaItemType.PINEAPPLE -> 58f
        FruitNinjaItemType.WATERMELON -> 60f
        FruitNinjaItemType.COCONUT -> 52f
        FruitNinjaItemType.APPLE,
        FruitNinjaItemType.ORANGE -> 50f
    }
}

private fun getPlayfieldScale(
    screenWidth: Float,
    screenHeight: Float
): Float {
    val widthScale = screenWidth / 411f
    val heightScale = screenHeight / 891f

    return minOf(widthScale, heightScale)
        .coerceIn(0.74f, 1.28f)
}
