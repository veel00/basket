class Basket {
    val items = mutableListOf<Product>()
    val total: Double
        get() = items.sumOf { it.price }

    val discount: Double
        get() = when {
            total < 5000 -> 0.0
            total <= 15000 -> 0.05
            total <= 50000 -> 0.1
            else -> 0.15
        }

    private var finalDiscount: Double = discount
    var promoDiscount: Double
        get() = finalDiscount
        set(value) {
            finalDiscount = if (value > discount) value else discount
        }

    val finalCost: Double
        get() = total - (total * finalDiscount)

    fun add(product: Product, quantity: Int) {
        for (i in 1..quantity) {
            items.add(product)
        }
    }

    fun remove(product: Product) {
        while (product in items) {
            items.remove(product)
        }
    }

    fun basketInfo() {
        val counts = items.groupingBy { it }.eachCount()
        println(total)
        println("ваша скидка: ${finalDiscount * 100}%")
        println("к оплате - $finalCost")
    }

    fun promoUse(choice: Int) {
        val sales = listOf(0.05, 0.1, 0.15, 0.2, 0.25).shuffled()
        promoDiscount = sales[choice]
    }
}