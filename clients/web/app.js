// clients/web/app.js

// Cargar productos y mostrarlos en la tabla
async function loadProducts() {
    try {
        const response = await fetch('http://localhost:8080/api/ventas/productos');
        if (!response.ok) {
            throw new Error(`Error al cargar productos. Código: ${response.status}`);
        }
        const productos = await response.json();
        const tbody = document.getElementById('productTable').getElementsByTagName('tbody')[0];
        tbody.innerHTML = '';
        productos.forEach(producto => {
            const row = tbody.insertRow();
            row.insertCell(0).textContent = producto.nombre;
            row.insertCell(1).textContent = producto.precioUnit.toFixed(2);
            row.insertCell(2).textContent = producto.stock;
        });
    } catch (error) {
        console.error('Error al cargar productos:', error);
        alert('Hubo un error al cargar los productos. Revise la consola.');
    }
}

// Registrar una venta y mostrar el resultado
async function registerSale() {
    const idVendedor = document.getElementById('idVendedor').value;
    const idCliente = document.getElementById('idCliente').value;
    const idProducto = document.getElementById('idProducto').value;
    const cantidad = document.getElementById('cantidad').value;

    try {
        const response = await fetch('http://localhost:8080/api/ventas/', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({
                idVendedor: parseInt(idVendedor),
                idCliente: parseInt(idCliente),
                items: [{ idProducto: parseInt(idProducto), cantidad: parseInt(cantidad) }]
            })
        });

        if (response.ok) {
            const venta = await response.json();
            document.getElementById('result').textContent =
                `Venta registrada con éxito. Total: $${venta.total.toFixed(2)}`;
        } else if (response.status === 409) {
            const errorData = await response.json();
            document.getElementById('result').textContent = `Error: ${errorData.message}`;
        } else {
            throw new Error(`Respuesta inesperada. Código: ${response.status}`);
        }
    } catch (error) {
        console.error('Error al registrar venta:', error);
        document.getElementById('result').textContent =
            'Hubo un error al registrar la venta. Revise la consola.';
    }
}