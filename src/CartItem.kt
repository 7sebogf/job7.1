// Класс : Позиция в корзине
class CartItem(val product: Product, var quantity: Int) {
    fun getTotalPrice(): Double = product.price * quantity
}