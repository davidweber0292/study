package org.springframework.samples.petclinic

import org.springframework.aot.hint.RuntimeHints
import org.springframework.aot.hint.RuntimeHintsRegistrar
import org.springframework.aot.hint.TypeHint
import org.springframework.samples.petclinic.model.BaseEntity
import org.springframework.samples.petclinic.visit.Visit
import java.util.function.Consumer

class VisitServiceRuntimeHints : RuntimeHintsRegistrar {
    override fun registerHints(hints: RuntimeHints, classLoader: ClassLoader?) {
        hints.reflection().registerType(
            Visit::class.java,
            Consumer { typeHint: TypeHint.Builder? -> typeHint!!.withJavaSerialization(true) })
        hints.reflection().registerType(
            BaseEntity::class.java
        ) { it.withJavaSerialization(true) }
    }
}
