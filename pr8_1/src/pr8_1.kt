fun main(){
    val train1 =Array (3) {i->Train()}
    for (i in 0..2) {
        train1[i].number
        println("Введите точку отпраления")
        train1[i].departpoint
        println("введите точку прибытия")
        train1[i].decartpoint
        println("введите дату отпраления")
        train1[i].start
        println("введите время отправления")
        train1[i].timestart
        println("введите время пути")
        train1[i].traveltime
    }

    println("расписание")
    for (i in 0..2) {
        train1[i].printName()
    }

}
