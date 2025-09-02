async function gallery() {
    const response = await fetch("http://localhost:8080/photoz");
    const photos = await response.json();
    const gallery = document.getElementById("gallery");
    photos.forEach(photo => {
        const photoId = photo.id;
        const img = document.createElement("img");
        img.src = `http://localhost:8080/photoz/view/${photo.id}`;
        img.alt = photo.fileName;
        img.width = 200;
        gallery.appendChild(img);
    });
}

window.onload = gallery();