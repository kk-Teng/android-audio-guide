package com.guide.common

fun <T, U> copyProperties(source: T, targetClass: Class<U>): U {
    val target = targetClass.getConstructor().newInstance()
    val sourceProperties = (source as Any).javaClass.declaredFields
    val targetProperties = targetClass.declaredFields
    for (tf in targetProperties) {
        val f = sourceProperties.find { tf.name == it.name }
        if (f != null) {
            tf.isAccessible = true
            f.isAccessible = true
            tf.set(target, f.get(source))
        }
    }
    return target
}