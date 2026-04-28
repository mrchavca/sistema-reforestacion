const API = "/api/arboles";

let map;
let markers = [];
let chart;
let latSeleccionada = null;
let lngSeleccionada = null;
let marcadorSeleccionado;

// MAPA
function iniciarMapa() {
    map = L.map('map').setView([13.6929, -89.2182], 8);

    L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png')
    .addTo(map);

    map.on('click', function(e) {
        latSeleccionada = e.latlng.lat;
        lngSeleccionada = e.latlng.lng;

        if (marcadorSeleccionado) {
            map.removeLayer(marcadorSeleccionado);
        }

        marcadorSeleccionado = L.marker([latSeleccionada, lngSeleccionada])
            .addTo(map)
            .bindPopup("Ubicación seleccionada")
            .openPopup();
    });
}

// VALIDACIONES
function validar() {

    let nombre = nombreInput.value.trim();
    let tipo = tipoInput.value.trim();
    let ubicacion = ubicacionInput.value.trim();
    let cantidad = cantidadInput.value;

    if (!nombre || !tipo || !ubicacion || !cantidad)
        return "Campos vacíos";

    let texto = /^[a-zA-Z\s]+$/;

    if (!texto.test(nombre)) return "Nombre inválido";
    if (!texto.test(tipo)) return "Tipo inválido";
    if (!texto.test(ubicacion)) return "Ubicación inválida";

    if (isNaN(cantidad) || cantidad <= 0)
        return "Cantidad inválida";

    return "";
}

// ELEMENTOS
const nombreInput = document.getElementById("nombre");
const tipoInput = document.getElementById("tipo");
const ubicacionInput = document.getElementById("ubicacion");
const cantidadInput = document.getElementById("cantidad");
const lista = document.getElementById("lista");

// GUARDAR


  function guardar() {

    let error = validar();

    if (error) {
        document.getElementById("error").innerText = error;
        return;
    }

    if (!latSeleccionada) {
        document.getElementById("error").innerText = "Selecciona ubicación en el mapa";
        return;
    }

    const data = {
        nombreVoluntario: nombreInput.value,
        tipoArbol: tipoInput.value,
        ubicacion: ubicacionInput.value,
        cantidad: parseInt(cantidadInput.value),
        lat: latSeleccionada,
        lng: lngSeleccionada
    };

    // 🔥 IMPORTANTE: detectar si es edición
    let idEditar = document.getElementById("idEditar");

    if (!idEditar) {
        idEditar = document.createElement("input");
        idEditar.type = "hidden";
        idEditar.id = "idEditar";
        document.body.appendChild(idEditar);
    }

    if (idEditar.value) {
        // EDITAR
        fetch(API + "/" + idEditar.value, {
            method: "PUT",
            headers: {"Content-Type": "application/json"},
            body: JSON.stringify(data)
        }).then(() => {
            idEditar.value = "";
            listar();
        });

    } else {
        // CREAR
        fetch(API, {
            method: "POST",
            headers: {"Content-Type": "application/json"},
            body: JSON.stringify(data)
        }).then(() => listar());
    }
}

// ELIMINAR
function eliminar(id) {
    fetch(API + "/" + id, { method: "DELETE" })
    .then(() => listar());
}

// LISTAR
function listar() {
    fetch(API)
    .then(res => res.json())
    .then(data => {

        lista.innerHTML = "";

        markers.forEach(m => map.removeLayer(m));
        markers = [];

        let nombres = [];
        let cantidades = [];

        data.forEach(a => {

           lista.innerHTML += `
    <div class="card">
        <b>${a.nombreVoluntario}</b><br>
        ${a.tipoArbol}<br>
        ${a.cantidad}<br><br>

        <button class="btn-editar" onclick='editar(${JSON.stringify(a)})'>Editar</button>
        <button class="btn-eliminar" onclick="eliminar(${a.id})">Eliminar</button>
    </div>
`;

            nombres.push(a.nombreVoluntario);
            cantidades.push(a.cantidad);

            if (a.lat && a.lng) {
                let marker = L.marker([a.lat, a.lng]).addTo(map);
                markers.push(marker);
            }
        });

        crearGrafica(nombres, cantidades);
    });
}

// GRÁFICA
function crearGrafica(nombres, cantidades) {

    if (chart) chart.destroy();

    chart = new Chart(document.getElementById("grafica"), {
        type: 'bar',
        data: {
            labels: nombres,
            datasets: [{
                label: 'Árboles',
                data: cantidades
            }]
        }
    });
}
function editar(a) {

    document.getElementById("nombre").value = a.nombreVoluntario;
    document.getElementById("tipo").value = a.tipoArbol;
    document.getElementById("ubicacion").value = a.ubicacion;
    document.getElementById("cantidad").value = a.cantidad;

    latSeleccionada = a.lat;
    lngSeleccionada = a.lng;

    let idEditar = document.getElementById("idEditar");

    if (!idEditar) {
        idEditar = document.createElement("input");
        idEditar.type = "hidden";
        idEditar.id = "idEditar";
        document.body.appendChild(idEditar);
    }

    idEditar.value = a.id;
}
// BUSCAR
function buscarLugar() {
    let lugar = document.getElementById("buscar").value;

    fetch(`https://nominatim.openstreetmap.org/search?format=json&q=${lugar}`)
    .then(res => res.json())
    .then(data => {

        if (data.length > 0) {
            let lat = data[0].lat;
            let lon = data[0].lon;

            map.setView([lat, lon], 12);
        }
    });
}

// INICIO
window.onload = function() {
    iniciarMapa();
    listar();
};