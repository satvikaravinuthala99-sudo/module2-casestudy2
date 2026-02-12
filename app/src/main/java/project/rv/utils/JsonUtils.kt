package project.rv.utils

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import project.rv.model.Recipe

object JsonUtils {

    fun loadRecipe(context: Context): Recipe {
        val json = context.assets.open("recipes.json")
            .bufferedReader()
            .use { it.readText() }

        val type = object : TypeToken<List<Recipe>>() {}.type
        return Gson().fromJson<List<Recipe>>(json, type)[0]
    }
}
