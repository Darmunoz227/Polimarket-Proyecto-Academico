import requests

def verificar_disponibilidad():
    id_producto = input("Enter product ID: ")
    cantidad = input("Enter quantity: ")

    url = f"http://localhost:8080/api/bodega/disponibilidad/{id_producto}?cantidad={cantidad}"

    try:
        response = requests.get(url)
        response.raise_for_status()

        if response.json():
            print("Stock available.")
        else:
            print("No stock available.")

    except requests.exceptions.RequestException as e:
        print(f"Error: {e}")

def registrar_entrega():
    id_venta = input("Enter sale ID: ")
    direccion = input("Enter address: ")

    url = "http://localhost:8080/api/entregas/"
    data = {
        "idVenta": id_venta,
        "direccion": direccion
    }

    try:
        response = requests.post(url, json=data)
        response.raise_for_status()

        entrega_info = response.json()
        # FIX: el campo del DTO es 'idEntrega', no 'id'
        print(f"Entrega registered. ID: {entrega_info.get('idEntrega')}, Estado: {entrega_info.get('estado')}")

    except requests.exceptions.RequestException as e:
        print(f"Error: {e}")

def main():
    while True:
        print("\nMenu:")
        print("1. Verificar disponibilidad")
        print("2. Registrar entrega")
        print("3. Salir")

        choice = input("Choose an option (1/2/3): ")

        if choice == '1':
            verificar_disponibilidad()
        elif choice == '2':
            registrar_entrega()
        elif choice == '3':
            break
        else:
            print("Invalid option. Please try again.")

if __name__ == "__main__":
    main()