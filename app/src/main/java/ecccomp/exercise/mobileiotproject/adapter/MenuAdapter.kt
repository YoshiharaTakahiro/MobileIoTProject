package ecccomp.exercise.mobileiotproject.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import ecccomp.exercise.mobileiotproject.R
import ecccomp.exercise.mobileiotproject.model.MenuItem

class MenuAdapter(private val dataSet: Array<MenuItem>, private val onItemClick:(MenuItem) -> Unit) : RecyclerView.Adapter<MenuAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view){
        val iconImage : ImageView
        val titleText : TextView
        val contentText : TextView

        init {
            iconImage = view.findViewById(R.id.menuIcon)
            titleText = view.findViewById(R.id.exerciseTitle)
            contentText = view.findViewById(R.id.exerciseContent)
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MenuAdapter.ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.menu_item, parent, false)

        return ViewHolder(view)    }

    override fun onBindViewHolder(holder: MenuAdapter.ViewHolder, position: Int) {

        val item = dataSet[position]

        holder.iconImage.setImageResource(item.iconResId)
        holder.titleText.text = item.title
        holder.contentText.text = item.content

        holder.itemView.setOnClickListener{
            onItemClick(item)
        }
    }

    override fun getItemCount(): Int {
        return dataSet.size
    }
}