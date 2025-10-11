fun main(){
    val naruto: Hero = Hero()
    naruto.name = "Наруто Узумаки"
    naruto.gender = "Мужской"
    naruto.role = "Хокаге"
    naruto.hp = 200
    naruto.mp = 150
    println("Имя: ${naruto.name} \nПол: ${naruto.gender} \nКласс: ${naruto.role}\nЗдоровье: ${naruto.hp}'\n Мана: ${naruto.mp}")
    val sasuke = Hero()
    sasuke.name = "Саске Учиха"
    sasuke.gender = "Мужской"
    sasuke.role = "Шиноби-отступник"
    sasuke.hp = 120
    sasuke.mp = 180
    println("Имя: ${sasuke.name} \nПол: ${sasuke.gender} \nКласс: ${sasuke.role}\nЗдоровье: ${sasuke.hp}'\n Мана: ${sasuke.mp}")
    val hero = Hero()
    print("Введите имя героя: ")
    hero.name = readln()
    print("Введите пол героя: ")
    hero.gender = readln()
    print("Введите класс героя: ")
    hero.role = readln()
    print("Введите здоровье героя: ")
    hero.hp = readln().toInt()
    print("Введите ману героя: ")
    hero.mp = readln().toInt()
    println("Имя: ${hero.name} \nПол: ${hero.gender} \nКласс: ${hero.role}\nЗдоровье: ${hero.hp}'\n Мана: ${hero.mp}")
fun sayHello() {
    println("Я - $name, мой путь только начинается!")
}
fun showStats(){
    println()
}



}


