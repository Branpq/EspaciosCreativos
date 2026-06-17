let editando = false;
let usuarioEditando = null;



document.getElementById("userForm").addEventListener("submit", async function (e){

    e.preventDefault();

    const id = document.getElementById("id").value;
    const name = document.getElementById("name").value;
    const email = document.getElementById("email").value;
    const password = document.getElementById("password").value;
    const type = document.getElementById("type").value;

    const mensaje = document.getElementById("mensaje");


    if(id === "" || name === "" || email === ""){

        mensaje.textContent =
            "Todos los campos son obligatorios";

        mensaje.style.color = "red";

        return;
    }


    if(!email.endsWith("@espacioscreativos.com")){

        mensaje.textContent =
            "El correo debe terminar en @espacioscreativos.com";

        mensaje.style.color = "red";

        return;
    }


    if(!editando){

        const passwordRegex =
        /^(?=.*[A-Z])(?=.*[a-z])(?=.*\d)(?=.*[@$!%*?&.#_-])[A-Za-z\d@$!%*?&.#_-]{8,}$/;


        if(!passwordRegex.test(password)){

            mensaje.textContent =
            "La contraseña debe tener mínimo 8 caracteres, mayúscula, minúscula, número y símbolo";

            mensaje.style.color = "red";

            return;
        }

    }



    const data = {

        id: id,
        name: name,
        email: email,
        password: password,
        rol: type

    };



    try{

        const response = await fetch(

            editando
            ? `http://localhost:8080/users/edit/${id}`
            : "http://localhost:8080/users/save",

            {

                method: editando ? "PUT" : "POST",

                headers: {
                    "Content-Type": "application/json"
                },

                body: JSON.stringify(data)

            }

        );



        if(response.ok){

            mensaje.textContent =
                editando
                ? "Usuario actualizado correctamente"
                : "Usuario creado correctamente";

            mensaje.style.color = "green";


            const table = document.getElementById("tablaUsuarios");


            if(editando){

                usuarioEditando.children[1].textContent = name;
                usuarioEditando.children[2].textContent = email;

                editando = false;
                usuarioEditando = null;

                document.querySelector("button[type='submit']").textContent =
                    "Crear Usuario";

            }

            else{

                table.innerHTML += `

                <tr>

                    <td>${id}</td>
                    <td>${name}</td>
                    <td>${email}</td>

                    <td>

                        <button class="edit-btn" onclick="editarUsuario(this)">
                            Editar
                        </button>

                        <button class="delete-btn" onclick="eliminarUsuario(this)">
                            Eliminar
                        </button>

                    </td>

                </tr>

                `;

            }


            document.getElementById("userForm").reset();

            document.getElementById("id").disabled = false;
            document.getElementById("type").disabled = false;

            document.getElementById("passwordGroup").style.display = "block";

        }

        else{

            const errorText = await response.text();

            mensaje.textContent = errorText;

            mensaje.style.color = "red";

        }

    }

    catch(error){

        console.log(error);

        mensaje.textContent =
            "Error en el servidor. Inténtalo de nuevo.";

        mensaje.style.color = "red";

    }

});





window.addEventListener("DOMContentLoaded", async () => {

    try {

        const response = await fetch("http://localhost:8080/users");

        const usuarios = await response.json();

        const table = document.getElementById("tablaUsuarios");


        usuarios.forEach(user => {

            table.innerHTML += `

            <tr>

                <td>${user.id}</td>
                <td>${user.name}</td>
                <td>${user.email}</td>

                <td>

                    <button class="edit-btn" onclick="editarUsuario(this)">
                        Editar
                    </button>

                    <button class="delete-btn" onclick="eliminarUsuario(this)">
                        Eliminar
                    </button>

                </td>

            </tr>

            `;

        });

    }

    catch (error) {

        console.log(error);

    }

});





async function eliminarUsuario(button){

    const fila = button.parentElement.parentElement;

    const id = fila.children[0].textContent;

    try{

        const response = await fetch(

            `http://localhost:8080/users/delete/${id}`,

            {
                method: "DELETE"
            }

        );



        if(response.ok){

            fila.remove();

        }

        else{

            alert("No se pudo eliminar el usuario");

        }

    }

    catch(error){

        console.log(error);

    }

}





function editarUsuario(button){

    const fila = button.parentElement.parentElement;

    const id = fila.children[0].textContent;
    const name = fila.children[1].textContent;
    const email = fila.children[2].textContent;

    document.getElementById("id").value = id;
    document.getElementById("name").value = name;
    document.getElementById("email").value = email;

    document.getElementById("id").disabled = true;
    document.getElementById("type").disabled = true;

    document.getElementById("passwordGroup").style.display = "none";

    document.querySelector("button[type='submit']").textContent =
        "Actualizar Usuario";

    editando = true;
    usuarioEditando = fila;

}