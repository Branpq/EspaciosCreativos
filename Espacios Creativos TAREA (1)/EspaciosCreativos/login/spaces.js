window.addEventListener("DOMContentLoaded", () => {

    cargarEspacios();

});



async function cargarEspacios(){

    try{

        const response = await fetch(
            "http://localhost:8080/space"
        );

        const espacios = await response.json();

        mostrarTabla(espacios);

    }

    catch(error){

        console.log(error);

    }

}



function mostrarTabla(espacios){

    const table = document.getElementById("tablaEspacios");

    table.innerHTML = "";



    espacios.forEach(space => {

        table.innerHTML += `

        <tr>

            <td>${space.id}</td>
            <td>${space.name}</td>
            <td>${space.location}</td>
            <td>${space.price}</td>

        </tr>

        `;

    });

}



async function buscarEspacios(){

    const id = document.getElementById("buscarId").value;
    const nombre = document.getElementById("buscarNombre").value;
    const location = document.getElementById("buscarLocation").value;

    try{

        const response = await fetch(
            "http://localhost:8080/space"
        );

        let espacios = await response.json();



        if(id !== ""){

            espacios = espacios.filter(space =>
                space.id == id
            );

        }



        if(nombre !== ""){

            espacios = espacios.filter(space =>
                space.name.toLowerCase().includes(nombre.toLowerCase())
            );

        }



        if(location !== ""){

            espacios = espacios.filter(space =>
                space.location.toLowerCase().includes(location.toLowerCase())
            );

        }



        mostrarTabla(espacios);

    }

    catch(error){

        console.log(error);

    }

}