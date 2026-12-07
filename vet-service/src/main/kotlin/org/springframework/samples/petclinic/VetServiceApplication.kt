package org.springframework.samples.petclinic

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.context.annotation.ImportRuntimeHints

@SpringBootApplication
@ImportRuntimeHints(VetServiceRuntimeHints::class)
class VetServiceApplication

fun main (args : Array<String>) {
    runApplication<VetServiceApplication>(*args)
}
