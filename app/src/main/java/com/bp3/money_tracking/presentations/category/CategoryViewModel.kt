package com.bp3.money_tracking.presentations.category


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bp3.money_tracking.data.local.entity.CategoryEntity
import com.bp3.money_tracking.repositories.CategoryRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CategoryViewModel @Inject constructor(
    private val repository: CategoryRepository
) : ViewModel() {

    private val _categories = MutableStateFlow<List<CategoryEntity>>(emptyList())
    val categories: StateFlow<List<CategoryEntity>> = _categories

    private val _categoryDetail = MutableStateFlow<CategoryEntity?>(null)
    val categoryDetail: StateFlow<CategoryEntity?> = _categoryDetail

    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    init {
        getAllCategories()
    }

    fun getAllCategories() {
        viewModelScope.launch {
            _loading.value = true
            try {
                repository.getAllCategories().collect {
                    _categories.value = it
                }
            } catch (e: Exception) {
                _error.value = e.localizedMessage
            } finally {
                _loading.value = false
            }
        }
    }

    fun loadCategoryById(id: Int) = viewModelScope.launch {
        val data = repository.getCategoryById(id)
        _categoryDetail.value = data
    }

    fun insertCategory(category: CategoryEntity) {
        viewModelScope.launch {
            repository.insertCategory(category)
        }
    }

    fun updateCategory(category: CategoryEntity) {
        viewModelScope.launch {
            repository.updateCategory(category)
        }
    }

    fun deleteCategory(category: CategoryEntity) {
        viewModelScope.launch {
            repository.deleteCategory(category)
        }
    }
}