package com.project.livedata.repository
import com.project.livedata.model.Project

class ProjectRepository {
    private val projectList = ArrayList<Project>()

    fun addStudent(project: Project){
        projectList.add(project)
    }

    fun getStudents(): List<Project>{
        return projectList
    }
}