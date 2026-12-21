package ru.footballstore.presentation.catalog

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import ru.footballstore.domain.model.Product
import ru.footballstore.domain.usecase.GetProductsUseCase
import ru.footballstore.domain.usecase.ObserveSavedProductsUseCase
import ru.footballstore.domain.usecase.SaveProductUseCase
import ru.footballstore.domain.repository.ProductRepository

data class CatalogUiState(
    val products: List<Product> = emptyList(),
    val saved: List<Product> = emptyList(),
    val cart: List<Product> = emptyList(),
    val loading: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class CatalogViewModel @Inject constructor(
    private val getProducts: GetProductsUseCase,
    observeSaved: ObserveSavedProductsUseCase,
    private val saveProduct: SaveProductUseCase,
    private val repository: ProductRepository
) : ViewModel() {
    private val products = kotlinx.coroutines.flow.MutableStateFlow<List<Product>>(emptyList())
    private val cart = kotlinx.coroutines.flow.MutableStateFlow<List<Product>>(emptyList())
    private val loading = kotlinx.coroutines.flow.MutableStateFlow(false)
    private val error = kotlinx.coroutines.flow.MutableStateFlow<String?>(null)
    private val saved = observeSaved()

    val state: StateFlow<CatalogUiState> = combine(products, saved, cart, loading, error) {
            items, favorites, basket, isLoading, message ->
        CatalogUiState(items, favorites, basket, isLoading, message)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), CatalogUiState())

    init { refresh() }

    fun refresh() {
        viewModelScope.launch {
            loading.value = true
            getProducts().onSuccess { products.value = it; error.value = null }
                .onFailure { error.value = "Не удалось загрузить каталог. Проверьте подключение к интернету." }
            loading.value = false
        }
    }

    fun toggleSaved(product: Product) {
        viewModelScope.launch {
            if (savedValueContains(product.id)) repository.removeProduct(product.id)
            else saveProduct(product)
        }
    }

    private suspend fun savedValueContains(id: Int): Boolean {
        return kotlinx.coroutines.flow.first(saved).any { it.id == id }
    }

    fun addToCart(product: Product) {
        cart.value = cart.value + product
    }

    fun removeFromCart(product: Product) {
        cart.value = cart.value.filterNot { it.id == product.id }
    }
}
