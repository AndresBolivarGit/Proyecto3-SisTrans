// ============================
// CARGA DE DATOS (10 USUARIOS, 10 VEHÍCULOS, 10 SERVICIOS, 10 DISPONIBILIDADES)
// ============================

db = db.getSiblingDB("alpescab");



// ============================
// 1. USUARIOS
// ============================
db.usuarios.insertMany([
  {
    _id: 1,
    cedula: 1010000001,
    nombre: "Juan Pérez",
    correo: "juan.perez@example.com",
    celular: "3001110001",
    rol: "SERVICIOS",
    tarjetas: [
      { idTarjeta: 1, numero: "4111111111111111", nombreTarjeta: "Visa Gold", fechaVencimiento: new Date("2026-03-01"), codigoSeguridad: "123" }
    ]
  },
  {
    _id: 2,
    cedula: 1010000002,
    nombre: "María Gómez",
    correo: "maria.gomez@example.com",
    celular: "3001110002",
    rol: "CONDUCTOR",
    tarjetas: null
  },
  {
    _id: 3,
    cedula: 1010000003,
    nombre: "Carlos Ruiz",
    correo: "carlos.ruiz@example.com",
    celular: "3001110003",
    rol: "SERVICIOS",
    tarjetas: null
  },
  {
    _id: 4,
    cedula: 1010000004,
    nombre: "Laura Ramírez",
    correo: "laura.ramirez@example.com",
    celular: "3001110004",
    rol: "CONDUCTOR",
    tarjetas: null
  },
  {
    _id: 5,
    cedula: 1010000005,
    nombre: "David Torres",
    correo: "david.torres@example.com",
    celular: "3001110005",
    rol: "SERVICIOS",
    tarjetas: [
      { idTarjeta: 2, numero: "5500000000000004", nombreTarjeta: "Master Platinum", fechaVencimiento: new Date("2027-09-15"), codigoSeguridad: "321" }
    ]
  },
  {
    _id: 6,
    cedula: 1010000006,
    nombre: "Sofía Hernández",
    correo: "sofia.hernandez@example.com",
    celular: "3001110006",
    rol: "CONDUCTOR",
    tarjetas: null
  },
  {
    _id: 7,
    cedula: 1010000007,
    nombre: "Felipe Castro",
    correo: "felipe.castro@example.com",
    celular: "3001110007",
    rol: "SERVICIOS",
    tarjetas: null
  },
  {
    _id: 8,
    cedula: 1010000008,
    nombre: "Carolina Díaz",
    correo: "carolina.diaz@example.com",
    celular: "3001110008",
    rol: "CONDUCTOR",
    tarjetas: null
  },
  {
    _id: 9,
    cedula: 1010000009,
    nombre: "Andrés Molina",
    correo: "andres.molina@example.com",
    celular: "3001110009",
    rol: "SERVICIOS",
    tarjetas: null
  },
  {
    _id: 10,
    cedula: 1010000010,
    nombre: "Valentina Suárez",
    correo: "valentina.suarez@example.com",
    celular: "3001110010",
    rol: "CONDUCTOR",
    tarjetas: null
  }
]);

// ============================
// 2. VEHÍCULOS
// ============================

db.vehiculos.insertMany([
  { _id: 1, placa: "AAA111", tipo: "carro", marca: "Toyota", modelo: 2020, color: "Gris", ciudadPlaca: "Bogotá", capacidadPasajero: 4, nivelTransporte: "ESTANDAR", cedulaDueno: 1010000002 },
  { _id: 2, placa: "BBB222", tipo: "carro", marca: "Mazda", modelo: 2021, color: "Rojo", ciudadPlaca: "Cali", capacidadPasajero: 4, nivelTransporte: "CONFORT", cedulaDueno: 1010000004 },
  { _id: 3, placa: "CCC333", tipo: "motocicleta", marca: "Yamaha", modelo: 2020, color: "Negro", ciudadPlaca: "Medellín", capacidadPasajero: 1, nivelTransporte: null, cedulaDueno: 1010000006 },
  { _id: 4, placa: "DDD444", tipo: "carro", marca: "Kia", modelo: 2019, color: "Blanco", ciudadPlaca: "Bogotá", capacidadPasajero: 4, nivelTransporte: "ESTANDAR", cedulaDueno: 1010000006 },
  { _id: 5, placa: "EEE555", tipo: "carro", marca: "Renault", modelo: 2022, color: "Azul", ciudadPlaca: "Cali", capacidadPasajero: 4, nivelTransporte: "LARGE", cedulaDueno: 1010000004 },
  { _id: 6, placa: "FFF666", tipo: "motocicleta", marca: "Honda", modelo: 2018, color: "Verde", ciudadPlaca: "Bogotá", capacidadPasajero: 1, nivelTransporte: null, cedulaDueno: 1010000002 },
  { _id: 7, placa: "GGG777", tipo: "carro", marca: "Chevrolet", modelo: 2020, color: "Gris", ciudadPlaca: "Barranquilla", capacidadPasajero: 4, nivelTransporte: "CONFORT", cedulaDueno: 1010000008 },
  { _id: 8, placa: "HHH888", tipo: "carro", marca: "Hyundai", modelo: 2021, color: "Negro", ciudadPlaca: "Medellín", capacidadPasajero: 4, nivelTransporte: "LARGE", cedulaDueno: 1010000008 },
  { _id: 9, placa: "III999", tipo: "carro", marca: "Ford", modelo: 2023, color: "Blanco", ciudadPlaca: "Cali", capacidadPasajero: 4, nivelTransporte: "ESTANDAR", cedulaDueno: 1010000006 },
  { _id: 10, placa: "JJJ000", tipo: "motocicleta", marca: "Suzuki", modelo: 2020, color: "Rojo", ciudadPlaca: "Bogotá", capacidadPasajero: 1, nivelTransporte: null, cedulaDueno: 1010000002 }
]);


// ============================
// 3. SERVICIOS
// ============================

db.servicios.insertMany([

  // ----- SERVICIO 1 -----
  {
    _id: 1,
    fechaHoraInicio: new Date("2025-11-25T08:00:00Z"),
    fechaHoraFin: new Date("2025-11-25T08:30:00Z"),
    distancia: "10 km",
    costoTotal: 20000,
    tipo: "PASAJEROS",
    cedulaSolicitante: 1010000001,
    cedulaConductor: 1010000002,
    placaVehiculo: "AAA111",
    tarjetaCredito: "4111111111111111",
    origen: { idOrigen: 1, direccion: "Calle 10 # 5-30", ciudad: "Bogotá", coordenadas: "4.60,-74.07", tipoPunto: "ORIGEN" },
    destinos: [
      { idDestino: 1, direccion: "Cra 15 # 85-20", ciudad: "Bogotá", coordenadas: "4.67,-74.05", tipoPunto: "DESTINO", orden: 1 }
    ],
    detalle: { idDetalle: 1, nivel: "ESTANDAR", nombreRestaurante: null, carga: null }
  },

  // ----- SERVICIO 2 -----
  {
    _id: 2,
    fechaHoraInicio: new Date("2025-11-26T10:00:00Z"),
    fechaHoraFin: new Date("2025-11-26T10:20:00Z"),
    distancia: "6 km",
    costoTotal: 15000,
    tipo: "COMIDA",
    cedulaSolicitante: 1010000003,
    cedulaConductor: 1010000004,
    placaVehiculo: "BBB222",
    tarjetaCredito: "4111111111111111",
    origen: { idOrigen: 2, direccion: "Restaurante La Arepa", ciudad: "Cali", coordenadas: "3.43,-76.52", tipoPunto: "ORIGEN" },
    destinos: [
      { idDestino: 2, direccion: "Barrio El Lido", ciudad: "Cali", coordenadas: "3.44,-76.53", tipoPunto: "DESTINO", orden: 1 }
    ],
    detalle: { idDetalle: 2, nivel: null, nombreRestaurante: "La Arepa", carga: null }
  },

  // ----- SERVICIO 3 -----
  {
    _id: 3,
    fechaHoraInicio: new Date("2025-11-26T14:00:00Z"),
    fechaHoraFin: new Date("2025-11-26T14:40:00Z"),
    distancia: "12 km",
    costoTotal: 22000,
    tipo: "PASAJEROS",
    cedulaSolicitante: 1010000004,
    cedulaConductor: 1010000006,
    placaVehiculo: "CCC333",
    tarjetaCredito: "4111111111111111",
    origen: { idOrigen: 3, direccion: "Av Caracas # 40-20", ciudad: "Bogotá", coordenadas: "4.63,-74.07", tipoPunto: "ORIGEN" },
    destinos: [
      { idDestino: 3, direccion: "Calle 80 # 90-10", ciudad: "Bogotá", coordenadas: "4.69,-74.08", tipoPunto: "DESTINO", orden: 1 }
    ],
    detalle: { idDetalle: 3, nivel: "CONFORT", nombreRestaurante: null, carga: null }
  },

  // ----- SERVICIO 4 -----
  {
    _id: 4,
    fechaHoraInicio: new Date("2025-11-27T09:00:00Z"),
    fechaHoraFin: new Date("2025-11-27T09:25:00Z"),
    distancia: "7 km",
    costoTotal: 14000,
    tipo: "COMIDA",
    cedulaSolicitante: 1010000005,
    cedulaConductor: 1010000002,
    placaVehiculo: "FFF666",
    tarjetaCredito: "5500000000000004",
    origen: { idOrigen: 4, direccion: "Hamburguesas del Parque", ciudad: "Bogotá", coordenadas: "4.64,-74.06", tipoPunto: "ORIGEN" },
    destinos: [
      { idDestino: 4, direccion: "Conjunto Los Rosales", ciudad: "Bogotá", coordenadas: "4.65,-74.07", tipoPunto: "DESTINO", orden: 1 }
    ],
    detalle: { idDetalle: 4, nivel: null, nombreRestaurante: "Hamburguesas del Parque", carga: null }
  },

  // ----- SERVICIO 5 -----
  {
    _id: 5,
    fechaHoraInicio: new Date("2025-11-28T11:30:00Z"),
    fechaHoraFin: new Date("2025-11-28T12:10:00Z"),
    distancia: "18 km",
    costoTotal: 30000,
    tipo: "MERCANCIA",
    cedulaSolicitante: 1010000006,
    cedulaConductor: 1010000008,
    placaVehiculo: "HHH888",
    tarjetaCredito: "4111111111111111",
    origen: { idOrigen: 5, direccion: "Zona Industrial Itagüí", ciudad: "Medellín", coordenadas: "6.18,-75.61", tipoPunto: "ORIGEN" },
    destinos: [
      { idDestino: 5, direccion: "Bodega Central Guayabal", ciudad: "Medellín", coordenadas: "6.22,-75.60", tipoPunto: "DESTINO", orden: 1 }
    ],
    detalle: { idDetalle: 5, nivel: null, nombreRestaurante: null, carga: 120 }
  },

  // ----- SERVICIO 6 -----
  {
    _id: 6,
    fechaHoraInicio: new Date("2025-11-29T08:00:00Z"),
    fechaHoraFin: new Date("2025-11-29T08:50:00Z"),
    distancia: "20 km",
    costoTotal: 35000,
    tipo: "PASAJEROS",
    cedulaSolicitante: 1010000007,
    cedulaConductor: 1010000004,
    placaVehiculo: "BBB222",
    tarjetaCredito: "5500000000000004",
    origen: { idOrigen: 6, direccion: "Estación MIO Unicentro", ciudad: "Cali", coordenadas: "3.38,-76.53", tipoPunto: "ORIGEN" },
    destinos: [
      { idDestino: 6, direccion: "Aeropuerto Alfonso Bonilla", ciudad: "Cali", coordenadas: "3.54,-76.38", tipoPunto: "DESTINO", orden: 1 }
    ],
    detalle: { idDetalle: 6, nivel: "LARGE", nombreRestaurante: null, carga: null }
  },

  // ----- SERVICIO 7 -----
  {
    _id: 7,
    fechaHoraInicio: new Date("2025-11-29T15:00:00Z"),
    fechaHoraFin: new Date("2025-11-29T15:30:00Z"),
    distancia: "9 km",
    costoTotal: 17000,
    tipo: "COMIDA",
    cedulaSolicitante: 1010000008,
    cedulaConductor: 1010000006,
    placaVehiculo: "III999",
    tarjetaCredito: "4111111111111111",
    origen: { idOrigen: 7, direccion: "Pizza Rápida", ciudad: "Medellín", coordenadas: "6.24,-75.57", tipoPunto: "ORIGEN" },
    destinos: [
      { idDestino: 7, direccion: "Barrio Laureles", ciudad: "Medellín", coordenadas: "6.26,-75.58", tipoPunto: "DESTINO", orden: 1 }
    ],
    detalle: { idDetalle: 7, nivel: null, nombreRestaurante: "Pizza Rápida", carga: null }
  },

  // ----- SERVICIO 8 -----
  {
    _id: 8,
    fechaHoraInicio: new Date("2025-11-30T07:40:00Z"),
    fechaHoraFin: new Date("2025-11-30T08:20:00Z"),
    distancia: "15 km",
    costoTotal: 26000,
    tipo: "PASAJEROS",
    cedulaSolicitante: 1010000009,
    cedulaConductor: 1010000008,
    placaVehiculo: "GGG777",
    tarjetaCredito: "4111111111111111",
    origen: { idOrigen: 8, direccion: "Terminal del Norte", ciudad: "Bogotá", coordenadas: "4.76,-74.05", tipoPunto: "ORIGEN" },
    destinos: [
      { idDestino: 8, direccion: "Centro Internacional", ciudad: "Bogotá", coordenadas: "4.61,-74.07", tipoPunto: "DESTINO", orden: 1 }
    ],
    detalle: { idDetalle: 8, nivel: "ESTANDAR", nombreRestaurante: null, carga: null }
  },

  // ----- SERVICIO 9 -----
  {
    _id: 9,
    fechaHoraInicio: new Date("2025-11-30T12:10:00Z"),
    fechaHoraFin: new Date("2025-11-30T12:50:00Z"),
    distancia: "22 km",
    costoTotal: 38000,
    tipo: "MERCANCIA",
    cedulaSolicitante: 1010000010,
    cedulaConductor: 1010000002,
    placaVehiculo: "FFF666",
    tarjetaCredito: "5500000000000004",
    origen: { idOrigen: 9, direccion: "Parque Industrial Mosquera", ciudad: "Bogotá", coordenadas: "4.70,-74.23", tipoPunto: "ORIGEN" },
    destinos: [
      { idDestino: 9, direccion: "Zona Franca Fontibón", ciudad: "Bogotá", coordenadas: "4.68,-74.14", tipoPunto: "DESTINO", orden: 1 }
    ],
    detalle: { idDetalle: 9, nivel: null, nombreRestaurante: null, carga: 200 }
  },

  // ----- SERVICIO 10 -----
  {
    _id: 10,
    fechaHoraInicio: new Date("2025-12-01T09:00:00Z"),
    fechaHoraFin: new Date("2025-12-01T09:35:00Z"),
    distancia: "14 km",
    costoTotal: 24000,
    tipo: "PASAJEROS",
    cedulaSolicitante: 1010000003,
    cedulaConductor: 1010000004,
    placaVehiculo: "BBB222",
    tarjetaCredito: "4111111111111111",
    origen: { idOrigen: 10, direccion: "Av Suba # 100", ciudad: "Bogotá", coordenadas: "4.74,-74.09", tipoPunto: "ORIGEN" },
    destinos: [
      { idDestino: 10, direccion: "Calle 26 # 42", ciudad: "Bogotá", coordenadas: "4.64,-74.09", tipoPunto: "DESTINO", orden: 1 }
    ],
    detalle: { idDetalle: 10, nivel: "CONFORT", nombreRestaurante: null, carga: null }
  }

]);


// ============================
// 4. DISPONIBILIDADES
// ============================

db.disponibilidades.insertMany([
  { _id: 1, cedulaConductor: 1010000002, placaVehiculo: "AAA111", dia: new Date("2025-11-25"), franjaHoraria: "08:00-12:00", tipoTransporte: "TRANSPORTE_PASAJEROS", estado: "DISPONIBLE" },
  { _id: 2, cedulaConductor: 1010000004, placaVehiculo: "BBB222", dia: new Date("2025-11-25"), franjaHoraria: "14:00-18:00", tipoTransporte: "TRANSPORTE_PASAJEROS", estado: "ENSERVICIO" },
  { _id: 3, cedulaConductor: 1010000006, placaVehiculo: "CCC333", dia: new Date("2025-11-26"), franjaHoraria: "09:00-12:00", tipoTransporte: "ENTREGA_COMIDA", estado: "DISPONIBLE" },
  { _id: 4, cedulaConductor: 1010000002, placaVehiculo: "FFF666", dia: new Date("2025-11-26"), franjaHoraria: "13:00-17:00", tipoTransporte: "ENTREGA_COMIDA", estado: "ENSERVICIO" },
  { _id: 5, cedulaConductor: 1010000008, placaVehiculo: "GGG777", dia: new Date("2025-11-25"), franjaHoraria: "08:00-11:00", tipoTransporte: "TRANSPORTE_MERCANCIA", estado: "DISPONIBLE" },
  { _id: 6, cedulaConductor: 1010000008, placaVehiculo: "HHH888", dia: new Date("2025-11-27"), franjaHoraria: "10:00-15:00", tipoTransporte: "TRANSPORTE_PASAJEROS", estado: "ENSERVICIO" },
  { _id: 7, cedulaConductor: 1010000006, placaVehiculo: "III999", dia: new Date("2025-11-27"), franjaHoraria: "07:00-10:00", tipoTransporte: "TRANSPORTE_PASAJEROS", estado: "DISPONIBLE" },
  { _id: 8, cedulaConductor: 1010000002, placaVehiculo: "JJJ000", dia: new Date("2025-11-28"), franjaHoraria: "12:00-16:00", tipoTransporte: "ENTREGA_COMIDA", estado: "ENSERVICIO" },
  { _id: 9, cedulaConductor: 1010000004, placaVehiculo: "BBB222", dia: new Date("2025-11-29"), franjaHoraria: "09:00-13:00", tipoTransporte: "TRANSPORTE_MERCANCIA", estado: "DISPONIBLE" },
  { _id: 10, cedulaConductor: 1010000006, placaVehiculo: "CCC333", dia: new Date("2025-11-29"), franjaHoraria: "15:00-19:00", tipoTransporte: "TRANSPORTE_PASAJEROS", estado: "ENSERVICIO" }
]);
