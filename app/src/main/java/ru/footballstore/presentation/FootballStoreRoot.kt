package ru.footballstore.presentation
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import kotlinx.coroutines.launch
import ru.footballstore.domain.model.Product
import ru.footballstore.presentation.catalog.CatalogViewModel
private val destinations = listOf("Каталог", "Избранное", "Корзина", "О компании", "Доставка", "Контакты")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FootballStoreRoot(viewModel: CatalogViewModel = hiltViewModel()) {
 val state by viewModel.state.collectAsState()
 var selected by remember { mutableStateOf("Каталог") }
 var query by remember { mutableStateOf("") }
 var details by remember { mutableStateOf<Product?>(null) }
 val drawer = rememberDrawerState(DrawerValue.Closed)
 val scope = rememberCoroutineScope()
 val visible = (when (selected) { "Избранное" -> state.saved; "Корзина" -> state.cart; else -> state.products }).filter { it.title.contains(query, ignoreCase = true) }
 ModalNavigationDrawer(drawerState = drawer, drawerContent = {
  ModalDrawerSheet {
   Text("FootballStore", style = MaterialTheme.typography.headlineSmall, modifier = Modifier.padding(20.dp))
   destinations.forEach { destination -> NavigationDrawerItem(label = { Text(destination) }, selected = selected == destination, onClick = { selected = destination; query = ""; scope.launch { drawer.close() } }, modifier = Modifier.padding(horizontal = 12.dp)) }
  }
 }) {
  Scaffold(topBar = { TopAppBar(title = { Text("FootballStore") }, navigationIcon = { IconButton(onClick = { scope.launch { drawer.open() } }) { Icon(Icons.Default.Menu, contentDescription = "Меню") } }, actions = { TextButton(onClick = { selected = "Корзина" }) { Text("Корзина: ${state.cart.size}") } }) }) { padding ->
   Column(Modifier.fillMaxSize().padding(padding).padding(horizontal = 12.dp)) {
    if (selected in listOf("Каталог", "Избранное", "Корзина")) OutlinedTextField(query, { query = it }, label = { Text("Поиск мяча") }, modifier = Modifier.fillMaxWidth())
    when (selected) {
     "О компании" -> InfoPage("FootballStore — учебный интернет-магазин футбольных мячей.")
     "Доставка" -> InfoPage("Информация о доставке и получении заказа.")
     "Контакты" -> InfoPage("Свяжитесь с магазином: support@footballstore.example")
     "Оформление" -> CheckoutPage { selected = "Каталог" }
     "Корзина" -> {
      Text("Корзина", style = MaterialTheme.typography.titleLarge)
      Text("Товаров: ${state.cart.size}")
      Text("Сумма: ${"%.2f".format(state.cart.sumOf { it.price })} ₽")
      state.cart.forEach { product -> ListItem(headlineContent = { Text(product.title) }, supportingContent = { Text("${product.price} ₽") }, trailingContent = { TextButton(onClick = { viewModel.removeFromCart(product) }) { Text("Убрать") } }) }
      if (state.cart.isNotEmpty()) Button(onClick = { selected = "Оформление" }, modifier = Modifier.padding(12.dp)) { Text("Перейти к оформлению") }
     }
     else -> {
      if (state.loading) LinearProgressIndicator(Modifier.fillMaxWidth())
      state.error?.let { Text(it, color = MaterialTheme.colorScheme.error) }
      if (state.products.isEmpty() && !state.loading) { Text("Каталог пока пуст.", modifier = Modifier.padding(16.dp)); Button(onClick = viewModel::refresh) { Text("Обновить") } }
      val columns = if (androidx.compose.ui.platform.LocalConfiguration.current.screenWidthDp >= 600) 3 else 2
      LazyVerticalGrid(columns = GridCells.Fixed(columns), contentPadding = PaddingValues(vertical = 12.dp), horizontalArrangement = Arrangement.spacedBy(10.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
       items(visible, key = { it.id }) { product -> ProductCard(product, state.saved.any { it.id == product.id }, { details = product }, { viewModel.toggleSaved(product) }, { viewModel.addToCart(product) }) }
      }
     }
    }
   }
  }
 }
 details?.let { product ->
  AlertDialog(onDismissRequest = { details = null }, title = { Text(product.title) }, text = { Column { AsyncImage(model = product.imageUrl, contentDescription = product.title, modifier = Modifier.fillMaxWidth().height(150.dp)); Text(product.description); Text("${product.price} ₽") } }, confirmButton = { TextButton(onClick = { viewModel.addToCart(product); details = null }) { Text("В корзину") } }, dismissButton = { TextButton(onClick = { details = null }) { Text("Закрыть") } })
 }
}
@Composable private fun ProductCard(product: Product, saved: Boolean, onOpen: () -> Unit, onSave: () -> Unit, onAdd: () -> Unit) {
 ElevatedCard(onClick = onOpen) { Column(Modifier.padding(10.dp)) {
  AsyncImage(model = product.imageUrl, contentDescription = product.title, modifier = Modifier.fillMaxWidth().height(120.dp))
  Text(product.title, style = MaterialTheme.typography.titleSmall, maxLines = 2)
  Text("${product.price} ₽", style = MaterialTheme.typography.titleMedium)
  Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) { TextButton(onClick = onSave) { Text(if (saved) "★" else "☆") }; TextButton(onClick = onAdd) { Text("В корзину") } }
 } }
}
@Composable private fun InfoPage(text: String) { Text(text, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.padding(20.dp)) }
@Composable private fun CheckoutPage(onDone: () -> Unit) {
 var name by remember { mutableStateOf("") }; var phone by remember { mutableStateOf("") }; var address by remember { mutableStateOf("") }; var confirmed by remember { mutableStateOf(false) }
 Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
  Text("Оформление заказа", style = MaterialTheme.typography.headlineSmall)
  OutlinedTextField(name, { name = it }, label = { Text("ФИО") }, modifier = Modifier.fillMaxWidth())
  OutlinedTextField(phone, { phone = it }, label = { Text("Телефон") }, modifier = Modifier.fillMaxWidth())
  OutlinedTextField(address, { address = it }, label = { Text("Адрес доставки") }, modifier = Modifier.fillMaxWidth())
  Button(onClick = { confirmed = true }, enabled = name.isNotBlank() && phone.isNotBlank() && address.isNotBlank()) { Text("Подтвердить заказ") }
  if (confirmed) { Text("Заказ оформлен. Спасибо за покупку!"); TextButton(onClick = onDone) { Text("Вернуться в каталог") } }
 }
}
