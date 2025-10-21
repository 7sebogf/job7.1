fun main() {
    val products = listOf(
        Product(1, "Ноутбук", 45000.0), Product(2, "Мышь", 1500.0),
        Product(3, "Клавиатура", 3000.0), Product(4, "Монитор", 20000.0),
        Product(5, "Наушники", 5000.0), Product(6, "Колонки", 3500.0),
        Product(7, "Флешка", 800.0), Product(8, "Жесткий диск", 6000.0),
        Product(9, "Веб-камера", 2500.0), Product(10, "Роутер", 4000.0)
    )

    val cart = ShoppingCart()

    while (true) {
        println("\n1. Каталог 2. Добавить 3. Удалить 4. Корзина 5. Выход")
        print("Выберите: ")

        when (readLine()) {
            "1" -> showProducts(products)
            "2" -> addToCart(products, cart)
            "3" -> removeFromCart(cart)
            "4" -> showCart(cart)
            "5" -> { finishOrder(cart); break }
            else -> println("Ошибка! Выберите 1-5")
        }
    }
}

fun showProducts(products: List<Product>) {
    println("\n=== КАТАЛОГ ===")
    products.forEach { println("${it.id}. ${it.name} - ${it.price} руб.") }
}

fun addToCart(products: List<Product>, cart: ShoppingCart) {
    showProducts(products)
    print("Товар и количество: ")
    val input = readLine()?.split(" ")

    if (input?.size == 2) {
        val productId = input[0].toIntOrNull()
        val quantity = input[1].toIntOrNull()
        val product = products.find { it.id == productId }

        if (product != null && quantity != null && quantity > 0) {
            cart.addProduct(product, quantity)
            println("Добавлено: ${product.name} × $quantity")
            showCart(cart)
        } else println("Ошибка!")
    } else println("Введите: номер количество")
}

fun removeFromCart(cart: ShoppingCart) {
    if (cart.isEmpty()) { println("Корзина пуста!"); return }

    showCart(cart)
    print("Позиция и количество для удаления: ")
    val input = readLine()?.split(" ")

    if (input?.size == 2) {
        val itemNumber = input[0].toIntOrNull()
        val quantity = input[1].toIntOrNull()

        if (itemNumber != null && quantity != null && quantity > 0) {
            if (cart.removeProduct(itemNumber, quantity)) {
                println("Товар удален")
                showCart(cart)
            } else println("Неверный номер!")
        } else println("Ошибка!")
    } else println("Введите: номер количество")
}

fun showCart(cart: ShoppingCart) {
    if (cart.isEmpty()) { println("Корзина пуста"); return }

    println("\n=== КОРЗИНА ===")
    cart.getItems().forEachIndexed { i, item ->
        println("${i+1}. ${item.product.name} - ${item.product.price} × ${item.quantity} = ${item.getTotalPrice()} руб.")
    }

    println("\n=== ЧЕК ===")
    println("Сумма: ${"%.2f".format(cart.getTotalPrice())} руб.")
    println("Скидка: ${cart.getDiscountPercent()}% (${"%.2f".format(cart.getDiscountAmount())} руб.)")
    println("ИТОГО: ${"%.2f".format(cart.getFinalPrice())} руб.")
}

fun finishOrder(cart: ShoppingCart) {
    if (cart.isEmpty()) println("Вы ничего не купили!")
    else {
        println("\n=== ВАШ ЗАКАЗ ===")
        showCart(cart)
        println("\nСпасибо за покупку!")
    }
}