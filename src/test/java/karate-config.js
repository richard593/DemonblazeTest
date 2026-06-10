function fn() {
  var config = {
    env: karate.env // configuración básica de entorno
  };

  // Forzar a Karate a tirar error si el servidor no responde en 5 segundos
  karate.configure('connectTimeout', 5000);
  karate.configure('readTimeout', 5000);

  return config;
}