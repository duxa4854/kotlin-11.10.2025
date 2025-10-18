import jdk.jfr.DataAmount

class Hero {
    var name: String = "Undefined"
    var gender: String = "Не указан"
    var role: String = "Бродяга"
    var hp: Int = 100
    var mp: Int = 50
    var level: Int = 10
    var element: String = "не указана"
    fun sayHello() {
        println("Я - $name, мой путь только начинается!")
    }
    fun showStats(){
        println("Имя: $name | Класс: $role | HP: $hp | Mp: $mp | Level: $level | Elemeny: $element")
    }
    fun meditate(){
        println("$name медитирует...")
        mp += 20
        println("Мана восстановлена! Текущая мана: $mp")
    }
    fun takeDamage(){
        println("$name получает урон!")
        hp -= 10
        println("Осталось здоровья : $hp")
    }
    fun greet(name: String){
        println("Привет, $name!")
    }
    fun takeDamage(amount: Int){
        println("$name получает $amount урона!")
        hp -= amount
        if (hp < 0) hp = 0
        println("Осталось здоровья: $hp")
    }
    fun attack(enemy: Enemy, damage: Int){
        println("$name атакует врага ${enemy.name}!")
        enemy.takeDamage(amount = damage)
    }
}
