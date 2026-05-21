package com.example.diagmoviles2

object Repositorio {
    // Arreglo fijo de 10 espacios, inicializados en null
    private val articulos = arrayOfNulls<Articulo>(10)

    fun agregar(articulo: Articulo): String {
        // 1. Validar si el ID ya existe
        if (buscarPorId(articulo.id) != null) return "Error: El ID ya existe"

        // 2. Buscar espacio vacío
        for (i in articulos.indices) {
            if (articulos[i] == null) {
                articulos[i] = articulo
                return "Artículo agregado (Posición $i)"
            }
        }
        return "Error: Inventario lleno (Máx 10)"
    }

    fun editar(articulo: Articulo): Boolean {
        for (i in articulos.indices) {
            // Buscamos el artículo por ID (no nulo) y lo reemplazamos
            if (articulos[i] != null && articulos[i]?.id == articulo.id) {
                articulos[i] = articulo
                return true
            }
        }
        return false
    }

    fun eliminar(id: String): Boolean {
        for (i in articulos.indices) {
            if (articulos[i] != null && articulos[i]?.id == id) {
                articulos[i] = null // Liberamos el espacio
                return true
            }
        }
        return false
    }

    fun obtenerTodos(): List<Articulo> {
        // Filtramos los nulos para mostrar solo los existentes en la lista
        return articulos.filterNotNull()
    }

    private fun buscarPorId(id: String): Articulo? {
        return articulos.filterNotNull().find { it.id == id }
    }
}