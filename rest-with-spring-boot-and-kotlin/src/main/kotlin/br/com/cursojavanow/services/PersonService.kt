package br.com.cursojavanow.services

import br.com.cursojavanow.model.Person
import org.springframework.stereotype.Service
import java.util.concurrent.atomic.AtomicLong
import java.util.logging.Logger

@Service
class PersonService {

    private val counter = AtomicLong()

    private val logger: Logger =
        Logger.getLogger(PersonService::class.java.name)

    fun findAll(): List<Person> {
        logger.info("Finding all people!")

        val persons: MutableList<Person> = ArrayList()

        for (i in 0..7) {
            persons.add(mockPerson(i))
        }

        return persons
    }

    fun findById(id: Long): Person {
        logger.info("Finding one person with ID $id!")

        return mockPerson(id.toInt())
    }

    fun create(person: Person): Person {
        logger.info("Creating one person!")

        return person
    }

    fun update(person: Person): Person {
        logger.info("Updating one person!")

        return person
    }

    fun delete(id: Long) {
        logger.info("Deleting one person with ID $id!")
    }

    private fun mockPerson(index: Int): Person {
        return Person(
            id = counter.incrementAndGet(),
            firstName = "First Name $index",
            lastName = "Last Name $index",
            address = "Some address in Brazil $index",
            gender = "Male"
        )
    }
}
