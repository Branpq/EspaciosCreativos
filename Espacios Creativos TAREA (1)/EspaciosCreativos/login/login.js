document.getElementById("loginForm").addEventListener("submit", async function (e){

    e.preventDefault();

    const email = document.getElementById("email").value;
    const password = document.getElementById("password").value;
    const mensaje = document.getElementById("mensaje");

    const data = {
        email: email,
        password: password
    };

    try {

        const response = await fetch("http://localhost:8080/users/login", {

            method: "POST",

            headers: {
                "Content-Type": "application/json"
            },

            body: JSON.stringify(data)

        });


        if(response.ok){

            const user = await response.json();

            mensaje.textContent =
                "Acceso permitido. Redirigiendo...";

            mensaje.style.color = "green";

            setTimeout(() => {

                if(user.rol === "ADMIN"){

                    window.location.href =
                        "dashboardAdmin.html";

                }

                else{

                    window.location.href =
                        "dashboard.html";

                }

            }, 1000);

        }

        else{

            mensaje.textContent =
                "Credenciales incorrectas. Inténtalo de nuevo.";

            mensaje.style.color = "red";

        }

    }

    catch(error){

        mensaje.textContent =
            "Error en el servidor. Inténtalo de nuevo.";

        mensaje.style.color = "red";

    }

});