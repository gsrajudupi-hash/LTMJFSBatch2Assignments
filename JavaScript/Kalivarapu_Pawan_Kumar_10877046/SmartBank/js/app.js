import { simulateBankingRequest } from "./api.js";

const serviceCards = document.getElementById("serviceCards");
const serviceStatus = document.getElementById("serviceStatus");

async function loadServices() {

    serviceStatus.textContent = "Loading banking services...";

    try {

        const response = await fetch("./data/services.json");

        if (!response.ok) {
            throw new Error("Unable to load banking services.");
        }

        const services = await response.json();

        // Demonstrate Promise and async/await
        const loadedServices =
            await simulateBankingRequest(services);

        serviceCards.replaceChildren();

        loadedServices.forEach(service => {

            const card = document.createElement("article");
            card.className = "service-card";

            const heading = document.createElement("h3");
            heading.textContent = service.name;

            const description = document.createElement("p");
            description.textContent = service.description;

            card.append(heading, description);

            serviceCards.appendChild(card);
        });

        serviceStatus.textContent = "";

    } catch (error) {

        serviceStatus.textContent =
            "Unable to load services. Please refresh the page.";

        console.error(error);
    }
}

loadServices();