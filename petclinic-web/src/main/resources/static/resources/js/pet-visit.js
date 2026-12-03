document.addEventListener("DOMContentLoaded", () => {

    document.querySelectorAll(".visit-container")
        .forEach(container => {

            const petId = container.dataset.petId;

            fetch(`/api/visits/${petId}/visits`)
                .then(response => response.json())
                .then(visits => {

                    visits.forEach(visit => {

                        const row =
                            document.createElement("tr");

                        row.innerHTML =
                            `<td>${visit.date}</td>
                             <td>${visit.description}</td>
                             <td>${visit.vetName}</td>
                             <td>${visit.specialties}</td>`;

                        container.appendChild(row);

                    });

                });

        });

});
