Feature: Pruebas de Servicios REST para Signup y Login en Demoblaze

  Background:
    * url 'https://api.demoblaze.com'
    * header Content-Type = 'application/json'
    # Generamos un número aleatorio para que el usuario nuevo siempre sea único cada vez que corras la prueba
    * def cantidadAleatoria = java.lang.System.currentTimeMillis()
    * def usuarioNuevo = 'ricardo_' + cantidadAleatoria
    * def claveComun = 'clave1234'

  @CrearUsuarioNuevo
  Scenario: Caso 1 - Crear un nuevo usuario en signup
    Given path 'signup'
    And request { username: '#(usuarioNuevo)', password: '#(claveComun)' }
    When method post
    Then status 200
    # Demoblaze devuelve un JSON vacío o plano en éxito de registro, validamos la estructura básica
    And match response == {}

  @IntentarCrearUsuarioExistente
  Scenario: Caso 2 - Intentar crear un usuario ya existente
    Given path 'signup'
    # Usamos un usuario que ya sabemos que existe físicamente
    And request { username: 'ricardo_gonzalo_test', password: '#(claveComun)' }
    When method post
    Then status 200
    # La API responde con un mensaje de error en formato JSON
    And match response == { errorMessage: 'This user already exist.' }

  @LoginExitoso
  Scenario: Caso 3 - Usuario y password correcto en login
    Given path 'login'
    And request { username: 'ricardo_gonzalo_test', password: '#(claveComun)' }
    When method post
    Then status 200
    # Al loguearse con éxito, la API devuelve un token Auth_token
    And match response contains { Auth_token: '#notnull' }

  @LoginIncorrecto
  Scenario: Caso 4 - Usuario y password incorrecto en login
    Given path 'login'
    And request { username: 'usuario_fantasma_no_existente', password: 'password_erroneo' }
    When method post
    Then status 200
    # La API maneja la falla devolviendo un mensaje controlado
    And match response == { errorMessage: 'User does not exist.' }