package org.springframework.samples.petclinic

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.context.annotation.ImportRuntimeHints

@SpringBootApplication
@ImportRuntimeHints(OwnerServiceRuntimeHints::class)
class OwnerServiceApplication

fun main (args : Array<String>) {
    runApplication<OwnerServiceApplication>(*args)
}
