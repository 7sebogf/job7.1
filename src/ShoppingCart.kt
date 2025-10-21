class ShoppingCart {
    private val items = mutableListOf<CartItem>()

    // Общая стоимость без скидки
    fun getTotalPrice(): Double {
        var total = 0.0
        for (item in items) {
            total += item.getTotalPrice()
        }
        return total
    }

    // Процент скидки
    fun getDiscountPercent(): Int {
        val total = getTotalPrice()
        return when {
            total < 5000 -> 0
            total < 15000 -> 5
            total < 50000 -> 10
            else -> 15
        }
    }

    // Сумма скидки
    fun getDiscountAmount(): Double {
        return getTotalPrice() * getDiscountPercent() / 100
    }

    // Итоговая цена
    fun getFinalPrice(): Double {
        return getTotalPrice() - getDiscountAmount()
    }

    // Добавить товар
    fun addProduct(product: Product, quantity: Int) {
        // Ищем такой же товар в корзине
        for (item in items) {
            if (item.product.id == product.id) {
                item.quantity += quantity
                return
            }
        }
        // Если не нашли - добавляем новый
        items.add(CartItem(product, quantity))
    }

    // Удалить товар
    fun removeProduct(itemNumber: Int, quantity: Int): Boolean {
        if (itemNumber < 1 || itemNumber > items.size) return false

        val item = items[itemNumber - 1]
        if (item.quantity <= quantity) {
            items.removeAt(itemNumber - 1)
        } else {
            item.quantity -= quantity
        }
        return true
    }

    // Получить список товаров
    fun getItems(): List<CartItem> = items.toList()

    // Очистить корзину
    fun clear() = items.clear()

    // Проверить пуста ли корзина
    fun isEmpty(): Boolean = items.isEmpty()
}