$(document).ready(function() {
    cargarUsuarios();
    $('#usuarios').DataTable();
});

async function cargarUsuarios() {
    const request = await fetch("/usuarios", {
        method: "GET",
        headers: {
            "Accept": "application/json",
            "Content-Type": "application/json"
        },
    });

    const usuarios = await request.json();
    let listadoHTML = "";

    for (let usuario of usuarios) {
        let botonEliminar = `<a href="#" onclick="eliminarUsuario('${usuario.id}')" class="btn btn-danger btn-circle btn-sm">
                                <i class="fas fa-trash"></i>
                             </a>`;
        let usuarioHTML = `<tr>
                                <td>${usuario.id}</td>
                                <td>${usuario.nombre} ${usuario.apellido}</td>
                                <td>${usuario.email}</td>
                                <td>${usuario.telefono}</td>
                                <td>${botonEliminar}</td>
                            </tr>`;
        listadoHTML += usuarioHTML;
    }
    document.querySelector("#usuarios tbody").innerHTML = listadoHTML;
}
     async function eliminarUsuario(id){
         console.log(id,"Hola");
         if(!confirm('Desea eliminar usuario?')){
         return;
         }
         const request = await fetch('/usuarios/' + id, {
         method: 'DELETE',
         headers: {
         'Accept': 'application/json',
         'Content-Type': 'application/json'
         },
         });
         location.reload();
      }