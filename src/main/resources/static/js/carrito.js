let carrito = JSON.parse(localStorage.getItem("carrito")) || [];

// ---------------------------
// GUARDAR CARRITO
// ---------------------------
function guardarCarrito() {
    localStorage.setItem("carrito", JSON.stringify(carrito));
}

// ---------------------------
// RENDERIZAR CARRITO EN EL OFFCANVAS
// ---------------------------
function renderCarrito() {
    const lista = document.getElementById("lista-carrito");
    lista.innerHTML = "";

    if (carrito.length === 0) {
        lista.innerHTML = "<p>Tu carrito está vacío</p>";
        return;
    }

    carrito.forEach(item => {
        const li = document.createElement("li");
        li.innerHTML = `
            <div class="card">
              <div class="card-body">
                <div class="row">

                  <div class="col-6 col-sm-4">
                    <img src="${item.imagen}" alt="Item seleccionado">
                  </div>

                  <div class="col-6 col-sm-8">
                    <h5 class="card-title">${item.nombre}</h5>
                    <p class="card-text">Talla: ${item.talla}</p>
                    <p class="card-precio">$${item.precio.toLocaleString()}</p>

                    <div class="cantidad-div">
                      <button class="btn btn-light btnMas" data-id="${item.id}" data-talla="${item.talla}">+</button>

                      <input type="text" class="cantidad-input" data-id="${item.id}" data-talla="${item.talla}" value="${item.cantidad}">

                      <button class="btn btn-light btnMenos" data-id="${item.id}" data-talla="${item.talla}">-</button>

                      <button class="btn btn-light btnBorrar" data-id="${item.id}" data-talla="${item.talla}">
                        <i class="bi bi-trash3-fill"></i>
                      </button>
                    </div>

                  </div>
                </div>
              </div>
            </div>
        `;

        lista.appendChild(li);
    });
}

// ---------------------------
// AGREGAR PRODUCTO AL CARRITO
// ---------------------------
function agregarAlCarrito(prod) {
    const existente = carrito.find(item =>
        item.id === prod.id && item.talla === prod.talla
    );

    if (existente) {
        existente.cantidad += prod.cantidad;
    } else {
        carrito.push(prod);
    }

    guardarCarrito();
    renderCarrito();
}

// ---------------------------
// BOTONES DE AUMENTAR / DISMINUIR / BORRAR
// ---------------------------
document.addEventListener("click", function (e) {

    // Aumentar
    if (e.target.classList.contains("btnMas")) {
        const id = parseInt(e.target.dataset.id);
        const talla = e.target.dataset.talla;

        const item = carrito.find(i => i.id === id && i.talla === talla);
        item.cantidad++;
        guardarCarrito();
        renderCarrito();
    }

    // Disminuir
    if (e.target.classList.contains("btnMenos")) {
        const id = parseInt(e.target.dataset.id);
        const talla = e.target.dataset.talla;

        const item = carrito.find(i => i.id === id && i.talla === talla);
        if (item.cantidad > 1) {
            item.cantidad--;
        }
        guardarCarrito();
        renderCarrito();
    }

    // Borrar
    if (e.target.closest(".btnBorrar")) {
        const btn = e.target.closest(".btnBorrar");
        const id = parseInt(btn.dataset.id);
        const talla = btn.dataset.talla;

        carrito = carrito.filter(i => !(i.id === id && i.talla === talla));

        guardarCarrito();
        renderCarrito();
    }
});

// Inicializar vista del carrito
renderCarrito();
