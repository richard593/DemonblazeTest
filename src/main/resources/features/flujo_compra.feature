# language: es
Característica: Flujo de compra completo en Demoblaze

  @FlujoCompra
  Escenario: Comprar dos productos exitosamente llenando el formulario de checkout
    Dado que el usuario se encuentra en la pagina de inicio
    Cuando agrega los productos "Samsung galaxy s6" y "Nokia lumia 1520" al carrito
    Y visualiza el carrito para proceder al pago
    Entonces el sistema confirma la compra mostrando el mensaje "Thank you for your purchase!"