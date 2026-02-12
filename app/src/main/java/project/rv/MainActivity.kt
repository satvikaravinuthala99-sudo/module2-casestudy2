package project.rv

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import project.rv.adapter.SimpleAdapter
import project.rv.databinding.ActivityMainBinding
import project.rv.utils.JsonUtils

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // ViewBinding setup
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Load recipe data from assets/recipes.json
        val recipe = JsonUtils.loadRecipe(this)

        // Set recipe title
        binding.title.text = recipe.name

        // ---- LOAD IMAGE FROM res/drawable ----
        val imageResId = resources.getIdentifier(
            recipe.image,        // must be like "vegbiryani"
            "drawable",
            packageName
        )

        if (imageResId != 0) {
            binding.image.setImageResource(imageResId)
        }
        // ------------------------------------

        // Ingredients RecyclerView
        binding.ingredientsRecycler.layoutManager =
            LinearLayoutManager(this)
        binding.ingredientsRecycler.adapter =
            SimpleAdapter(recipe.ingredients, false)

        // Steps RecyclerView
        binding.stepsRecycler.layoutManager =
            LinearLayoutManager(this)
        binding.stepsRecycler.adapter =
            SimpleAdapter(recipe.steps, true)
    }
}