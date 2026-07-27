import com.sebas.fakestore.domain.model.ProductModel

enum class ProductListScreenState { Loading, Error, Empty, Content }

data class ProductListUiState(
    val isLoading: Boolean = true,
    val products: List<ProductModel> = emptyList(),
    val errorMessage: String? = null,
    val userName: String? = null
) {
    val screenState: ProductListScreenState
        get() = when {
            isLoading && products.isEmpty() -> ProductListScreenState.Loading
            errorMessage != null && products.isEmpty() -> ProductListScreenState.Error
            products.isEmpty() -> ProductListScreenState.Empty
            else -> ProductListScreenState.Content
        }
}