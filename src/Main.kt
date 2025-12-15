fun main() {

    val product1 = Product(1, "Ноутбук", 45000.0)
    val product2 = Product(2, "Мышь", 1500.0)
    val product3 = Product(3, "Клавиатура", 3000.0)

    // Создаем корзину
    val basket = Basket()

    // Добавляем товары
    println("ДОБАВЛЕНИЕ ТОВАРОВ")
    basket.add(product1, 1)
    basket.add(product2, 2)
    basket.add(product3, 1)

    // Выводим информацию о корзине
    println("\nИНФОРМАЦИЯ О КОРЗИНЕ")
    basket.basketInfo()

    // Применяем промо-скидку
    println("\nПРИМЕНЕНИЕ ПРОМО-СКИДКИ")
    basket.promoUse(2) // Выбираем третий элемент из перемешанного списка
    println("После применения промо-скидки:")
    basket.basketInfo()

    // Удаляем товар
    println("\nУДАЛЕНИЕ ТОВАРА")
    basket.remove(product2)
    println("После удаления мыши:")
    basket.basketInfo()

    // Добавляем еще товаров для изменения скидки
    println("\nДОБАВЛЕНИЕ ДОПОЛНИТЕЛЬНЫХ ТОВАРОВ")
    basket.add(product1, 1) // Еще один ноутбук
    basket.basketInfo()

    // Демонстрация работы со списком слов
    println("\nРАБОТА СО СПИСКОМ СЛОВ")
    val words = listOf("FIRST", "SECOND", "THIRD", "FOURTH", "FIFTH")
    println("Список слов: $words")
    println("Перемешанный список: ${words.shuffled()}")
}