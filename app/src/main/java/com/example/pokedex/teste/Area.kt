package com.example.pokedex.teste

data class Area(
    val areaId: Int,
    val defaultValue: DefaultValue,
    val maxFloatValue: Double,
    val maxInt32Value: Int,
    val minFloatValue: Double,
    val minInt32Value: Int,
    val supportedEnumValues: List<String>
)