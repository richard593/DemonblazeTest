Feature: Prueba de conectividad API Demoblaze

  Scenario: Verificar que el endpoint de productos responde con éxito
    Given url 'https://api.demoblaze.com/entries'
    When method get
    Then status 200