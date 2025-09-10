package dev.terry1921.avatest.data.dto

import com.google.gson.JsonArray
import com.google.gson.JsonDeserializationContext
import com.google.gson.JsonDeserializer
import com.google.gson.JsonElement
import com.google.gson.JsonNull
import com.google.gson.JsonObject
import com.google.gson.JsonSerializationContext
import com.google.gson.JsonSerializer
import java.lang.reflect.Type

class ValuesAdapter : JsonSerializer<Values>, JsonDeserializer<Values> {
    override fun deserialize(
        json: JsonElement?,
        typeOfT: Type?,
        context: JsonDeserializationContext
    ): Values? {
        if (json == null || json.isJsonNull) return null

        return when {
            json.isJsonArray -> {
                val list = json.asJsonArray.mapNotNull { it.asString }
                Values.ListValues(list)
            }

            json.isJsonObject -> {
                val obj = json.asJsonObject
                val map = buildMap<String, String> {
                    for ((k, v) in obj.entrySet()) {
                        if (v.isJsonPrimitive && v.asJsonPrimitive.isString) {
                            put(k, v.asString)
                        }
                    }
                }
                Values.MapValues(map)
            }

            else -> null
        }
    }

    override fun serialize(
        src: Values?,
        typeOfSrc: Type?,
        context: JsonSerializationContext
    ): JsonElement? {
        return when (src) {
            is Values.ListValues -> JsonArray().apply { src.list.forEach { add(it) } }
            is Values.MapValues -> JsonObject().apply {
                src.map.forEach { (k, v) -> addProperty(k, v) }
            }

            null -> JsonNull.INSTANCE
        }
    }
}