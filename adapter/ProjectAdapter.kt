package com.project.livedata.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.project.livedata.R
import com.project.livedata.model.Project

class ProjectAdapter : RecyclerView.Adapter<ProjectAdapter.StudentViewHolder>() {
    private var projects = listOf<Project>()
    class StudentViewHolder(itemView: View): RecyclerView.ViewHolder(itemView)
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StudentViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_project,
            parent, false)
        return StudentViewHolder(view)
    }

    override fun getItemCount(): Int {
        return projects.size
    }

    override fun onBindViewHolder(holder: StudentViewHolder, position: Int) {
        val txtName = holder.itemView.findViewById<TextView>(
            R.id.textView
        )
        txtName.text = projects[position].name
    }
    fun setData(data: List<Project>) {
        projects = data
        notifyDataSetChanged()
    }

}