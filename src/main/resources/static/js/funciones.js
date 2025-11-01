// Validaciones y confirmaciones simples

document.addEventListener("DOMContentLoaded", () => {
    const forms = document.querySelectorAll("form");

    forms.forEach(form => {
        form.addEventListener("submit", (e) => {
            const inputs = form.querySelectorAll("input[required]");
            for (const input of inputs) {
                if (!input.value.trim()) {
                    alert("Por favor complete todos los campos requeridos.");
                    e.preventDefault();
                    return;
                }
            }

            if (form.action.includes("/eliminar")) {
                const confirmar = confirm("¿Está seguro de eliminar esta solicitud?");
                if (!confirmar) e.preventDefault();
            }
        });
    });
});
