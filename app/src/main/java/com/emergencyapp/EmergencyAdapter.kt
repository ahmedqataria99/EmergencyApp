package com.emergencyapp

import android.app.Activity
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.core.net.toUri

class EmergencyAdapter(
    val activity: Activity,
    val emergencyList: ArrayList<Emergency>
) : RecyclerView.Adapter<EmergencyAdapter.MVH>() {

    class MVH(View: View) : RecyclerView.ViewHolder(View) {
        val parent: CardView = View.findViewById(R.id.parent)
        val image: ImageView = View.findViewById(R.id.image)
        val tv: TextView = View.findViewById(R.id.tv)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MVH {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.emergency_list, parent, false)
        return MVH(view)
    }

    override fun onBindViewHolder(holder: MVH, position: Int) {
       holder.image.setImageResource(emergencyList[position].image)
       holder.tv.text = emergencyList[position].name

       holder.parent.setOnClickListener {
           val i = Intent(Intent.ACTION_DIAL , "tel:${emergencyList[position].number}".toUri())
           activity.startActivity(i)
       }
    }

    override fun getItemCount() = emergencyList.size
}