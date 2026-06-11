package com.project.livedata.viewmodel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.project.livedata.repository.ProjectRepository
import com.project.livedata.model.Project
import androidx.lifecycle.ViewModel

class ProjectViewModel : ViewModel()
{
    private val repository = ProjectRepository()
    private val _students = MutableLiveData<List<Project>>()

    val students: LiveData<List<Project>> get() =_students
    init{
        _students.value = repository.getStudents()
    }

    fun addStudent(name: String){
        repository.addStudent(
            Project(name)
        )
        _students.value = repository.getStudents()
    }
}