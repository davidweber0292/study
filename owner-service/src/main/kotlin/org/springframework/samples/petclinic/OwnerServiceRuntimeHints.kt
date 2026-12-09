package org.springframework.samples.petclinic

import org.springframework.aot.hint.RuntimeHints
import org.springframework.aot.hint.RuntimeHintsRegistrar
import org.springframework.aot.hint.TypeHint
import org.springframework.samples.petclinic.model.BaseEntity
import org.springframework.samples.petclinic.model.Person
import org.springframework.samples.petclinic.owner.Owner
import java.util.function.Consumer
import kotlin.jvm.java

class OwnerServiceRuntimeHints : RuntimeHintsRegistrar {
    override fun registerHints(hints: RuntimeHints, classLoader: ClassLoader?) {
        hints.reflection().registerType(
            Owner::class.java,
            Consumer { typeHint: TypeHint.Builder? -> typeHint!!.withJavaSerialization(true) })
        hints.reflection().registerType(
            BaseEntity::class.java
        ) { it.withJavaSerialization(true) }

        hints.reflection().registerType(
            Person::class.java
        ) { it.withJavaSerialization(true) }
    }
}
