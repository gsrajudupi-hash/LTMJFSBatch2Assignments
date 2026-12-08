const galleryImages = document.querySelectorAll(".gallery-image");

const previewImage = document.getElementById("previewImage");
const previewTitle = document.getElementById("previewTitle");

galleryImages.forEach((image) => {

    // Mouse enters the image
    image.addEventListener("mouseenter", () => {

        image.style.transform = "scale(1.1)";

        // Display title during hover
        const titleElement = image.parentElement.querySelector(".image-title");

        if (titleElement) {
            titleElement.textContent = image.title;
            titleElement.style.display = "block";
        }
    });

    // Mouse leaves the image
    image.addEventListener("mouseleave", () => {

        image.style.transform = "scale(1)";

        const titleElement = image.parentElement.querySelector(".image-title");

        if (titleElement) {
            titleElement.style.display = "none";
        }
    });

    // Click to preview
    image.addEventListener("click", () => {

        previewImage.src = image.src;
        previewImage.alt = image.alt;
        previewTitle.textContent = image.title;

    });

});