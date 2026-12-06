package org.springframework.samples.petclinic.config

import org.springframework.boot.test.context.TestConfiguration
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Primary
import org.springframework.samples.petclinic.vet.LocalVetClient
import org.springframework.samples.petclinic.vet.VetClient
import org.springframework.samples.petclinic.vet.VetService

@TestConfiguration
open class LocalVetClientConfig {
    @Bean
    @Primary
    open fun vetClient(vetService: VetService): VetClient {
        return LocalVetClient(vetService)
    }
}
