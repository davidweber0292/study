package org.springframework.samples.petclinic.vet

import jakarta.xml.bind.annotation.XmlElement
import jakarta.xml.bind.annotation.XmlRootElement

@XmlRootElement
class Vets {
    private var vets: MutableList<VetDto>? = null

    @get:XmlElement
    val vetList: MutableList<VetDto>
        get() {
            if (vets == null) {
                vets = ArrayList<VetDto>()
            }
            return vets!!
        }
}
