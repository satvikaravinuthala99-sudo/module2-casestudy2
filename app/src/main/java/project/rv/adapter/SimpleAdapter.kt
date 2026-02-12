package project.rv.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import project.rv.databinding.ItemSimpleBinding

class SimpleAdapter(
    private val items: List<String>,
    private val isSteps: Boolean = false
) : RecyclerView.Adapter<SimpleAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemSimpleBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemSimpleBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        if (isSteps) {
            holder.binding.text.text = "${position + 1}. ${items[position]}"
            holder.binding.icon.setImageResource(android.R.drawable.ic_media_play)
        } else {
            holder.binding.text.text = items[position]
            holder.binding.icon.setImageResource(android.R.drawable.ic_menu_agenda)
        }
    }

    override fun getItemCount() = items.size
}
