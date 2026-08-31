package org.unizd.rma.blajic.presentation.util

fun Any?.orUnknown(): String = this?.toString() ?: "nepoznato"

fun Boolean.toYesNo(): String = if (this) "Da" else "Ne"

fun Double?.asPercentage(): String = if (this == null) "nepoznato" else "$this %"
