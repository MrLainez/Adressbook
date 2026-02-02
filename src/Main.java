import java.util.*

object Main {
    @JvmStatic
    fun main(args: Array<String>) {
        // Instanciamos la clase AddressBook
        val addressBook = AddressBook()

        // Cargamos los datos al iniciar la aplicación
        addressBook.load()

        val scanner = Scanner(System.`in`)
        var running = true

        println("Bienvenido a su Agenda Telefónica")

        while (running) {
            println("\nSelecciona una opción:")
            println("1. Listar contactos")
            println("2. Crear contacto")
            println("3. Borrar contacto")
            println("4. Salir")
            print("Opción: ")

            val option = scanner.nextLine()

            when (option) {
                "1" -> addressBook.list()
                "2" -> {
                    print("Ingresa el número telefónico: ")
                    val number = scanner.nextLine()
                    print("Ingresa el nombre: ")
                    val name = scanner.nextLine()

                    // Llamamos al metodo create de la otra clase
                    addressBook.create(number, name)
                }

                "3" -> {
                    print("Ingresa el número telefónico a eliminar: ")
                    val deleteNumber = scanner.nextLine()

                    // Llamamos al metodo delete de la otra clase
                    addressBook.delete(deleteNumber)
                }

                "4" -> {
                    println("Cerrando agenda...")
                    running = false
                }

                else -> println("Opción no válida, intenta de nuevo.")
            }
        }
        scanner.close()
    }
}