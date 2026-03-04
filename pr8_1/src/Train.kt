class Train {
    val number= readLine()
    val departpoint = readLine()
    val decartpoint = readLine()
    val start = readLine()
    val timestart = readLine()
    val traveltime = readLine()

    fun printName(){
        println("Поезд $number маршрута $departpoint-$decartpoint, отправляется $start $timestart, поездка продлится $traveltime ")
    }
}