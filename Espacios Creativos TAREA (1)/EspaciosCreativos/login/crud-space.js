let editando = false;
let espacioEditando = null;



document.getElementById("spaceForm").addEventListener("submit", async function (e){

    e.preventDefault();

    const id = document.getElementById("id").value;
    const name = document.getElementById("name").value;
    const location = document.getElementById("location").value;
    const type = document.getElementById("type").value;
    const price = document.getElementById("price").value;

    const mensaje = document.getElementById("mensaje");


    if(id === "" || name === "" || location === "" || type === "" || price === ""){

        mensaje.textContent =
            "Todos los campos son obligatorios";

        mensaje.style.color = "red";

        return;
    }



    const data = {

        id: id,
        name: name,
        location: location,
        type: type,
        price: price

    };



    try{

        const response = await fetch(

            editando
            ? `http://localhost:8080/space/edit/${id}`
            : "http://localhost:8080/space/save",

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
                ? "Espacio actualizado correctamente"
                : "Espacio creado correctamente";

            mensaje.style.color = "green";


            const table = document.getElementById("tablaEspacios");


            if(editando){

                espacioEditando.children[1].textContent = name;
                espacioEditando.children[2].textContent = location;
                espacioEditando.children[3].textContent = price;

                editando = false;
                espacioEditando = null;

                document.querySelector("button[type='submit']").textContent =
                    "Crear Espacio";

            }

            else{

                table.innerHTML += `

                <tr>

                    <td>${id}</td>
                    <td>${name}</td>
                    <td>${location}</td>
                    <td>${type}</td>
                    <td>${price}</td>

                    <td>

                        <button class="edit-btn" onclick="editarEspacio(this)">
                            Editar
                        </button>

                        <button class="delete-btn" onclick="eliminarEspacio(this)">
                            Eliminar
                        </button>

                    </td>

                </tr>

                `;

            }


            document.getElementById("spaceForm").reset();

            document.getElementById("id").disabled = false;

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

        const response = await fetch("http://localhost:8080/space");

        const espacios = await response.json();

        const table = document.getElementById("tablaEspacios");


        espacios.forEach(space => {

            table.innerHTML += `

            <tr>

                <td>${space.id}</td>
                <td>${space.name}</td>
                <td>${space.location}</td>
                <td>${space.type}</td>
                <td>${space.price}</td>

                <td>

                    <button class="edit-btn" onclick="editarEspacio(this)">
                        Editar
                    </button>

                    <button class="delete-btn" onclick="eliminarEspacio(this)">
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





async function eliminarEspacio(button){

    const fila = button.parentElement.parentElement;

    const id = fila.children[0].textContent;

    try{

        const response = await fetch(

            `http://localhost:8080/space/delete/${id}`,

            {
                method: "DELETE"
            }

        );



        if(response.ok){

            fila.remove();

        }

        else{

            alert("No se pudo eliminar el espacio");

        }

    }

    catch(error){

        console.log(error);

    }

}





function editarEspacio(button){

    const fila = button.parentElement.parentElement;

    const id = fila.children[0].textContent;
    const name = fila.children[1].textContent;
    const location = fila.children[2].textContent;
    const price = fila.children[3].textContent;

    document.getElementById("id").value = id;
    document.getElementById("name").value = name;
    document.getElementById("location").value = location;
    document.getElementById("price").value = price;

    document.getElementById("id").disabled = true;

    document.querySelector("button[type='submit']").textContent =
        "Actualizar Espacio";

    editando = true;
    espacioEditando = fila;

}