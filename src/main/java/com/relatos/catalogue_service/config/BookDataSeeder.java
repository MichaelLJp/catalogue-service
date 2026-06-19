package com.relatos.catalogue_service.config;

import com.relatos.catalogue_service.model.Book;
import com.relatos.catalogue_service.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

/**
 * Siembra el catálogo con 30 libros si la tabla está vacía.
 * Garantiza datos de prueba aunque sqlserver-init no haya corrido a tiempo.
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class BookDataSeeder implements ApplicationRunner {

    private final BookRepository bookRepository;

    @Override
    @Transactional
    public void run(ApplicationArguments args) {
        if (bookRepository.count() > 0) {
            log.info("Catálogo ya tiene {} libros, se omite la siembra", bookRepository.count());
            return;
        }

        log.info("Catálogo vacío: insertando {} libros de muestra", SAMPLE_BOOKS.size());
        bookRepository.saveAll(SAMPLE_BOOKS);
        log.info("Siembra de catálogo completada");
    }

    private static Book book(int index, String titulo, String autor, String genero, String idioma,
                             String descripcion, int precio, String formato, int stock, int year) {
        return Book.builder()
                .titulo(titulo)
                .autor(autor)
                .genero(genero)
                .idioma(idioma)
                .descripcion(descripcion)
                .precioCop(BigDecimal.valueOf(precio))
                .formato(formato)
                .stock(stock)
                .publicacion(year)
                .isbn("978100000" + String.format("%04d", index))
                .visible(true)
                .build();
    }

    private static final List<Book> SAMPLE_BOOKS = List.of(
            book(1, "Cien años de soledad", "Gabriel García Márquez", "Ficción", "Español",
                    "La saga de la familia Buendía a lo largo de siete generaciones en el mítico pueblo de Macondo.", 52000, "Físico", 18, 1967),
            book(2, "El amor en los tiempos del cólera", "Gabriel García Márquez", "Ficción", "Español",
                    "Una historia de amor que se desarrolla a lo largo de más de cincuenta años en el Caribe colombiano.", 48000, "Digital", 99, 1985),
            book(3, "1984", "George Orwell", "Ficción", "Español",
                    "Una distopía que retrata un régimen totalitario que controla cada aspecto de la vida humana.", 38000, "Físico", 25, 1949),
            book(4, "Don Quijote de la Mancha", "Miguel de Cervantes", "Ficción", "Español",
                    "Las aventuras del ingenioso hidalgo Alonso Quijano convertido en caballero andante.", 65000, "Físico", 10, 1605),
            book(5, "La sombra del viento", "Carlos Ruiz Zafón", "Ficción", "Español",
                    "Un niño descubre un misterioso libro y se embarca en una aventura en la Barcelona de posguerra.", 46000, "Digital", 99, 2001),
            book(6, "Rayuela", "Julio Cortázar", "Ficción", "Español",
                    "Novela experimental que puede leerse en múltiples órdenes.", 49000, "Físico", 12, 1963),
            book(7, "Pedro Páramo", "Juan Rulfo", "Ficción", "Español",
                    "Juan Preciado viaja a Comala en busca de su padre y encuentra solo fantasmas.", 35000, "Físico", 20, 1955),
            book(8, "Dune", "Frank Herbert", "Ciencia Ficción", "Español",
                    "Paul Atreides lucha por el control de la especia más valiosa del universo en Arrakis.", 58000, "Físico", 20, 1965),
            book(9, "El señor de los anillos: La comunidad del anillo", "J.R.R. Tolkien", "Fantasía", "Español",
                    "Frodo Bolsón emprende un viaje para destruir un anillo de poder en Mordor.", 62000, "Físico", 25, 1954),
            book(10, "Harry Potter and the Philosopher's Stone", "J.K. Rowling", "Fantasía", "Inglés",
                    "Un niño descubre que es mago y comienza su educación en Hogwarts.", 48000, "Físico", 30, 1997),
            book(11, "Sapiens: De animales a dioses", "Yuval Noah Harari", "No Ficción", "Español",
                    "Un recorrido por la historia de la humanidad desde los primeros homo sapiens.", 62000, "Físico", 28, 2011),
            book(12, "Atomic Habits", "James Clear", "Autoayuda", "Inglés",
                    "Marco probado para construir buenos hábitos mediante pequeños cambios.", 54000, "Físico", 35, 2018),
            book(13, "El nombre de la rosa", "Umberto Eco", "Misterio", "Español",
                    "Un monje investiga misteriosas muertes en una abadía medieval italiana.", 50000, "Físico", 15, 1980),
            book(14, "Gone Girl", "Gillian Flynn", "Misterio", "Inglés",
                    "Amy Dunne desaparece y su esposo Nick se convierte en el principal sospechoso.", 45000, "Digital", 99, 2012),
            book(15, "La chica del tren", "Paula Hawkins", "Misterio", "Español",
                    "Rachel se ve involucrada en la desaparición de una mujer que observaba desde el tren.", 43000, "Físico", 22, 2015),
            book(16, "The Da Vinci Code", "Dan Brown", "Misterio", "Inglés",
                    "Robert Langdon desentraña una conspiración que podría sacudir al cristianismo.", 46000, "Físico", 25, 2003),
            book(17, "Cosmos", "Carl Sagan", "No Ficción", "Español",
                    "Exploración del universo que combina ciencia, filosofía e historia.", 58000, "Físico", 15, 1980),
            book(18, "Diario de Ana Frank", "Ana Frank", "Biografía", "Español",
                    "Diario escrito mientras se escondía de la ocupación nazi en Ámsterdam.", 36000, "Físico", 25, 1947),
            book(19, "Steve Jobs", "Walter Isaacson", "Biografía", "Inglés",
                    "Biografía del cofundador de Apple basada en entrevistas exclusivas.", 68000, "Físico", 20, 2011),
            book(20, "Los 7 hábitos de la gente altamente efectiva", "Stephen R. Covey", "Autoayuda", "Español",
                    "Enfoque basado en principios para resolver problemas personales y profesionales.", 52000, "Físico", 30, 1989),
            book(21, "Hábitos atómicos", "James Clear", "Autoayuda", "Español",
                    "Pequeños cambios que se acumulan en resultados extraordinarios.", 54000, "Digital", 99, 2018),
            book(22, "El hombre en busca de sentido", "Viktor Frankl", "Autoayuda", "Español",
                    "Experiencia en campos de concentración y la teoría de logoterapia.", 38000, "Físico", 26, 1946),
            book(23, "Crónica de una muerte anunciada", "Gabriel García Márquez", "Misterio", "Español",
                    "Reconstrucción del asesinato de Santiago Nasar que nadie impidió.", 34000, "Físico", 23, 1981),
            book(24, "El olvido que seremos", "Héctor Abad Faciolince", "Biografía", "Español",
                    "Homenaje al padre del autor, activista de derechos humanos en Colombia.", 44000, "Físico", 22, 2006),
            book(25, "Fahrenheit 451", "Ray Bradbury", "Ciencia Ficción", "Español",
                    "En un futuro donde los libros están prohibidos, Guy Montag cuestiona el sistema.", 36000, "Físico", 21, 1953),
            book(26, "El problema de los tres cuerpos", "Liu Cixin", "Ciencia Ficción", "Español",
                    "Contacto con una civilización alienígena durante la Revolución Cultural china.", 52000, "Físico", 24, 2008),
            book(27, "La canción de Aquiles", "Madeline Miller", "Ficción", "Español",
                    "Historia de amor y guerra entre Patroclo y Aquiles en Troya.", 46000, "Físico", 21, 2011),
            book(28, "El cuento de la criada", "Margaret Atwood", "Ciencia Ficción", "Español",
                    "Offred es una criada en la República totalitaria de Gilead.", 48000, "Físico", 20, 1985),
            book(29, "Project Hail Mary", "Andy Weir", "Ciencia Ficción", "Inglés",
                    "Ryland Grace despierta solo en una nave con la misión de salvar a la humanidad.", 50000, "Físico", 22, 2021),
            book(30, "Colombia: Una nación a pesar de sí misma", "David Bushnell", "Historia", "Español",
                    "Recorrido por la historia colombiana desde la Conquista hasta el siglo XX.", 54000, "Físico", 13, 1993)
    );
}
