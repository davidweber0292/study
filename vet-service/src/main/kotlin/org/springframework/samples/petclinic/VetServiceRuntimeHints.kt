package org.springframework.samples.petclinic

import org.springframework.aot.hint.RuntimeHints
import org.springframework.aot.hint.RuntimeHintsRegistrar
import org.springframework.aot.hint.TypeHint
import org.springframework.samples.petclinic.vet.Vet
import java.util.function.Consumer

class VetServiceRuntimeHints : RuntimeHintsRegistrar {
    override fun registerHints(hints: RuntimeHints, classLoader: ClassLoader?) {
        hints.reflection().registerType(
            Vet::class.java,
            Consumer { typeHint: TypeHint.Builder? -> typeHint!!.withJavaSerialization(true) })
    }
}
