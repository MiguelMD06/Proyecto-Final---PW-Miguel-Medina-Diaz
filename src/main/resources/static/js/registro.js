document.addEventListener("DOMContentLoaded", function () {

    const form = document.querySelector("form");

    form.addEventListener("submit", function (e) {
        let isValid = true;
        let messages = [];

        // -------- VALIDACIONES --------

        // NOMBRE (solo letras y espacios)
        const nombre = document.querySelector('[name="nombre"]').value.trim();
        const regexNombre = /^[A-Za-zÁÉÍÓÚáéíóúñÑ\s]+$/;

        if (!regexNombre.test(nombre)) {
            isValid = false;
            messages.push("El nombre solo debe contener letras y espacios.");
        }

        // PRIMER APELLIDO (solo letras sin espacios)
        const primerApellido = document.querySelector('[name="primerApellido"]').value.trim();
        const regexApellido = /^[A-Za-zÁÉÍÓÚáéíóúñÑ]+$/;

        if (!regexApellido.test(primerApellido)) {
            isValid = false;
            messages.push("El primer apellido solo debe contener letras, sin espacios.");
        }

        // SEGUNDO APELLIDO (solo letras sin espacios)
        const segundoApellido = document.querySelector('[name="segundoApellido"]').value.trim();

        if (segundoApellido !== "" && !regexApellido.test(segundoApellido)) {
            isValid = false;
            messages.push("El segundo apellido solo debe contener letras, sin espacios.");
        }

        // EMAIL
        const email = document.querySelector('[name="email"]').value.trim();
        const regexEmail = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;

        if (!regexEmail.test(email)) {
            isValid = false;
            messages.push("Debe ingresar un email válido.");
        }

        // TELÉFONO (solo números, máx 10)
        const telefono = document.querySelector('[name="telefono"]').value.trim();
        const regexTelefono = /^[0-9]{1,10}$/;

        if (!regexTelefono.test(telefono)) {
            isValid = false;
            messages.push("El número de celular solo debe contener números y tener máximo 10 dígitos.");
        }

        // DIRECCIÓN (sin validación adicional)

        // CONTRASEÑA (solo requerido)
        const contrasena = document.querySelector('[name="contrasena"]').value.trim();
        if (contrasena === "") {
            isValid = false;
            messages.push("Debe ingresar una contraseña.");
        }

        // -------- IF INVALIDO --------
        if (!isValid) {
            e.preventDefault();
            alert(messages.join("\n"));
        }
    });

});