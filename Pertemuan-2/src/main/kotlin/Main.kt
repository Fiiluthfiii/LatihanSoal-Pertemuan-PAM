fun main(args: Array<String>) {
    when (args.firstOrNull()) {
        "p2-coroutine" -> latihanCoroutine()
        "p2-flow" -> latihanFlow()
        else -> println("Pilih latihan: p2-coroutine atau p2-flow")
    }
}
