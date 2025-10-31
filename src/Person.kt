fun main(){
    val naruto: Hero = Hero()
    naruto.name = "Наруто Узумаки"
    naruto.gender = "Мужской"
    naruto.role = "Хокаге"
    naruto.hp = 200
    naruto. mp = 150
    println("Имя: ${naruto.name} \nПол: ${naruto.gender} \nКласс: ${naruto.role} \nЗдоровье: ${naruto.hp} \nМана: ${naruto.mp}")
val sasuke = Hero()
    sasuke.name = "Саске Учиха"
    sasuke.gender = "Мужской"
    sasuke.role = "Шиноби-отступник"
    sasuke.hp = 120
    sasuke. mp = 180
    println("Имя: ${sasuke.name} \nПол: ${sasuke.gender} \nКласс: ${sasuke.role} \nЗдоровье: ${sasuke.hp} \nМана: ${sasuke.mp}")
    val satory = Hero()
    satory.name = "Годжо Сатору"
    satory.gender = "Мужской"
    satory.role = "Маг Проклятий"
    satory.hp = 160
    satory. mp = 300
    println("Имя: ${satory.name} \nПол: ${satory.gender} \nКласс: ${satory.role} \nЗдоровье: ${satory.hp} \nМана: ${satory.mp}")
val hero = Hero()
    println("Введите имя героя: ")
    hero.name = readln()
    println("Введите пол героя: ")
    hero.gender = readln()
    println("Введите класс героя: ")
    hero.role = readln()
    println("Введите здоровье героя: ")
    hero.hp = readln().toInt()
    println("Введите ману героя: ")
    hero.mp = readln().toInt()

    println("Введите уровень героя: ")
    hero.hp = readln().toInt()
    println("Введите стихию героя: ")
    hero.name = readln()
    println("Имя: ${hero.name} \nПол: ${hero.gender} \nКласс: ${hero.role} \nЗдоровье: ${hero.hp} \nМана: ${hero.mp} \nУровень: ${hero.mp} \nСтихия: ${hero.name}")

}
