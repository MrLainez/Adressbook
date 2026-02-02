import java.io.*

class AddressBook {
    // Atributo HashMap: Key = Número, Value = Nombre
    private val contacts: HashMap<String?, String?>
    private val FILE_NAME = "contactos.csv"

    init {
        this.contacts = HashMap<String?, String?>()
    }

    // Carga los contactos del archivo al HashMap
    fun load() {
        val file = File(FILE_NAME)
        if (!file.exists()) {
            return
        }

        try {
            BufferedReader(FileReader(file)).use { br ->
                var line: String?
                while ((br.readLine().also { line = it }) != null) {
                    val parts: Array<String?> =
                        line!!.split(",".toRegex()).dropLastWhile { it.isEmpty() }.toTypedArray()
                    if (parts.size == 2) {
                        val numero = parts[0]!!.trim { it <= ' ' }
                        val nombre = parts[1]!!.trim { it <= ' ' }
                        contacts.put(numero, nombre)
                    }
                }
                println(">> Datos cargados correctamente.")
            }
        } catch (e: IOException) {
            println("Error al cargar: " + e.message)
        }
    }

    // Guarda el HashMap actual en el archivo
    fun save() {
        try {
            BufferedWriter(FileWriter(FILE_NAME)).use { bw ->
                for (entry in contacts.entries) {
                    bw.write(entry.key + "," + entry.value)
                    bw.newLine()
                }
            }
        } catch (e: IOException) {
            println("Error al guardar: " + e.message)
        }
    }

    // Muestra los contactos
    fun list() {
        println("\n--- Lista de Contactos ---")
        if (contacts.isEmpty()) {
            println("La agenda está vacía.")
        } else {
            for (entry in contacts.entries) {
                println(entry.key + " : " + entry.value)
            }
        }
        println("--------------------------")
    }

    // Crea un contacto
    fun create(number: String?, name: String?) {
        if (contacts.containsKey(number)) {
            println("¡Error! Ya existe un contacto con el número: " + number)
        } else {
            contacts.put(number, name)
            save() // Guardado automático
            println("Contacto agregado exitosamente.")
        }
    }

    // Borra un contacto
    fun delete(number: String?) {
        if (contacts.containsKey(number)) {
            contacts.remove(number)
            save() // Guardado automático
            println("Contacto eliminado exitosamente.")
        } else {
            println("No se encontró el número: " + number)
        }
    }
}
