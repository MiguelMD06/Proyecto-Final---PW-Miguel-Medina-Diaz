// Script para cambiar entre paneles
const gestionBtns = document.querySelectorAll(".gestion-btn");
const panels = document.querySelectorAll(".panel-producto");

gestionBtns.forEach((btn) => {
  btn.addEventListener("click", () => {
    // Quitar activo de todos los botones
    gestionBtns.forEach((b) => b.classList.remove("btn-lime", "active"));
    gestionBtns.forEach((b) => b.classList.add("btn-outline-dark"));

    // Activar el botón seleccionado
    btn.classList.remove("btn-outline-dark");
    btn.classList.add("btn-lime", "active");

    // Mostrar el panel correspondiente
    const panelToShow = btn.getAttribute("data-panel");
    panels.forEach((p) => p.classList.remove("active-panel"));
    panels.forEach((p) => p.classList.add("d-none"));
    document.getElementById(`panel-${panelToShow}`).classList.remove("d-none");
  });
});

/* PANEL SWITCH */
document.querySelectorAll(".gestion-btn").forEach((btn) => {
  btn.addEventListener("click", () => {
    document
      .querySelectorAll(".gestion-btn")
      .forEach((b) => b.classList.remove("active"));
    btn.classList.add("active");

    document
      .querySelectorAll(".panel-producto")
      .forEach((p) => p.classList.add("d-none"));
    document
      .getElementById("panel-" + btn.dataset.panel)
      .classList.remove("d-none");
  });
});

/* TALLAS (ADD / REMOVE) for create form */
function addTalla() {
  const cont = document.getElementById("tallas-container");
  const index = cont.querySelectorAll(".talla-item").length;
  const html = `
    <div class="row g-2 align-items-center talla-item mt-2">
      <div class="col-6">
        <input type="text" name="tallas[${index}].talla" class="form-control" placeholder="Talla (ej: M)">
      </div>
      <div class="col-4">
        <input type="number" name="tallas[${index}].stock" class="form-control" placeholder="Stock" min="0">
      </div>
      <div class="col-2 text-end">
        <button type="button" class="btn btn-sm btn-outline-danger" onclick="removeTalla(this)">&times;</button>
      </div>
    </div>`;
  cont.insertAdjacentHTML("beforeend", html);
}

function removeTalla(btn) {
  const item = btn.closest(".talla-item");
  if (item) item.remove();
  // reindex names
  const cont = document.getElementById("tallas-container");
  const items = cont.querySelectorAll(".talla-item");
  items.forEach((it, i) => {
    const tallaInput = it.querySelector(
      'input[name^="tallas["][name$=".talla"]'
    );
    const stockInput = it.querySelector(
      'input[name^="tallas["][name$=".stock"]'
    );
    if (tallaInput) tallaInput.name = `tallas[${i}].talla`;
    if (stockInput) stockInput.name = `tallas[${i}].stock`;
  });
}

/* TALLAS for edit form (similar, but works in edit container) */
function addTallaEdit(talla = "", stock = 0, existingId = null) {
  const cont = document.getElementById("tallas-edit-container");
  const index = cont.querySelectorAll(".talla-edit-item").length;
  // If existingId provided, include a hidden input to indicate existing TallaStock id (so backend can update/delete)
  const existingHidden = existingId
    ? `<input type="hidden" name="tallas[${index}].id" value="${existingId}">`
    : "";
  const html = `
    <div class="row g-2 align-items-center talla-edit-item mt-2">
      ${existingHidden}
      <div class="col-6">
        <input type="text" name="tallas[${index}].talla" class="form-control" placeholder="Talla" value="${talla}">
      </div>
      <div class="col-4">
        <input type="number" name="tallas[${index}].stock" class="form-control" placeholder="Stock" min="0" value="${stock}">
      </div>
      <div class="col-2 text-end">
        <button type="button" class="btn btn-sm btn-outline-danger" onclick="removeTallaEdit(this)">&times;</button>
      </div>
    </div>`;
  cont.insertAdjacentHTML("beforeend", html);
}

function removeTallaEdit(btn) {
  const item = btn.closest(".talla-edit-item");
  if (item) item.remove();
  // reindex
  const cont = document.getElementById("tallas-edit-container");
  const items = cont.querySelectorAll(".talla-edit-item");
  items.forEach((it, i) => {
    const idInput = it.querySelector('input[type="hidden"]');
    const tallaInput = it.querySelector('input[name$=".talla"]');
    const stockInput = it.querySelector('input[name$=".stock"]');
    if (idInput) idInput.name = `tallas[${i}].id`;
    if (tallaInput) tallaInput.name = `tallas[${i}].talla`;
    if (stockInput) stockInput.name = `tallas[${i}].stock`;
  });
}

/* EDIT: cuando el admin selecciona un producto, pedimos JSON al backend y rellenamos el formulario.
       Debes exponer en backend un endpoint: GET /admin/productos/{id}/json
       que devuelva:
       {
         "id": 1,
         "nombre": "...",
         "descripcion": "...",
         "price": 123.45,
         "subcategoria": 5,
         "sizes": [
            {"id": 10, "talla":"M","stock":20},
            ...
         ]
       }
    */
document
  .getElementById("select-edit-product")
  .addEventListener("change", function () {
    const prodId = this.value;
    if (!prodId) {
      // limpiar formulario
      document.getElementById("form-edit").reset();
      document.getElementById("edit-id").value = "";
      document.getElementById("tallas-edit-container").innerHTML = "";
      return;
    }

    fetch(window.location.origin + "/api/admin/productos/" + prodId)
      .then((response) => {
        if (!response.ok) throw new Error("No se pudo obtener el producto");
        return response.json();
      })
      .then((data) => {
        // llenar campos
        document.getElementById("edit-id").value = data.id || "";
        document.getElementById("edit-nombre").value = data.nombre || "";
        document.getElementById("edit-price").value = data.precio || "";
        document.getElementById("edit-descripcion").value =
          data.descripcion || "";
        // subcategoria
        if (data.subcategoria) {
          document.getElementById("edit-subcategoria").value =
            data.subcategoria;
        }
        // tallas
        const cont = document.getElementById("tallas-edit-container");
        cont.innerHTML = "";
        if (Array.isArray(data.tallas)) {
          data.tallas.forEach((s) => {
            // s may contain id, talla, stock
            addTallaEdit(s.talla || "", s.stock || 0, s.id || null);
          });
        }
      })
      .catch((err) => {
        console.error(err);
        alert(
          "No se pudo cargar el producto para edición. Asegúrate de que /admin/productos/{id}/json exista en el backend."
        );
      });
  });
