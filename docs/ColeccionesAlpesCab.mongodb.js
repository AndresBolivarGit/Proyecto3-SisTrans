// ============================================
//  CREACIÓN DE COLECCIONES ALPESCAB
// ============================================

db = db.getSiblingDB("alpescab");

// ============================
// 1. USUARIOS
// ============================
db.createCollection("usuarios", {
  validator: {
    $jsonSchema: {
      bsonType: "object",
      required: ["_id", "cedula", "nombre", "correo", "rol"],
      properties: {
        _id: { bsonType: "int" },
        cedula: { bsonType: "int" },
        nombre: { bsonType: "string", maxLength: 100 },
        correo: { bsonType: "string", maxLength: 100, pattern: "^.+@.+$" },
        celular: { bsonType: ["string", "null"], maxLength: 20 },
        rol: { bsonType: "string", enum: ["SERVICIOS", "CONDUCTOR"] },

        tarjetas: {
          bsonType: ["array", "null"],
          items: {
            bsonType: "object",
            required: [
              "idTarjeta",
              "numero",
              "nombreTarjeta",
              "fechaVencimiento",
              "codigoSeguridad"
            ],
            properties: {
              idTarjeta: { bsonType: "int" },
              numero: { bsonType: "string", maxLength: 20 },
              nombreTarjeta: { bsonType: "string", maxLength: 100 },
              fechaVencimiento: { bsonType: "date" },
              codigoSeguridad: { bsonType: "string", maxLength: 4 }
            }
          }
        }
      }
    }
  }
});

db.usuarios.createIndex({ cedula: 1 }, { unique: true });
db.usuarios.createIndex({ correo: 1 }, { unique: true });


// ============================
// 2. VEHÍCULOS
// ============================
db.createCollection("vehiculos", {
  validator: {
    $jsonSchema: {
      bsonType: "object",
      required: ["_id", "placa", "tipo", "cedulaDueno"],
      properties: {
        _id: { bsonType: "int" },
        placa: { bsonType: "string", maxLength: 10 },
        tipo: {
          bsonType: "string",
          enum: ["carro", "camioneta", "motocicleta", "PICKUP"]
        },
        marca: { bsonType: ["string", "null"], maxLength: 50 },
        modelo: { bsonType: ["int", "null"] },
        color: { bsonType: ["string", "null"], maxLength: 30 },
        ciudadPlaca: { bsonType: ["string", "null"], maxLength: 50 },
        capacidadPasajero: { bsonType: ["int", "null"] },

        nivelTransporte: {
          bsonType: ["string", "null"],
          enum: ["ESTANDAR", "CONFORT", "LARGE", null]
        },

        cedulaDueno: { bsonType: "int" }
      }
    }
  }
});

db.vehiculos.createIndex({ placa: 1 }, { unique: true });
db.vehiculos.createIndex({ cedulaDueno: 1 });


// ============================
// 3. SERVICIOS
// ============================
db.createCollection("servicios", {
  validator: {
    $jsonSchema: {
      bsonType: "object",
      required: ["_id", "tipo", "cedulaSolicitante", "origen"],
      properties: {
        _id: { bsonType: "int" },

        fechaHoraInicio: { bsonType: ["date", "null"] },
        fechaHoraFin: { bsonType: ["date", "null"] },
        distancia: { bsonType: ["string", "null"], maxLength: 50 },
        costoTotal: { bsonType: ["double", "int", "null"] },

        tipo: {
          bsonType: "string",
          enum: ["PASAJEROS", "COMIDA", "MERCANCIA"]
        },

        cedulaSolicitante: { bsonType: "int" },
        cedulaConductor: { bsonType: ["int", "null"] },
        placaVehiculo: { bsonType: ["string", "null"], maxLength: 10 },
        tarjetaCredito: { bsonType: ["string", "null"], maxLength: 20 },

        origen: {
          bsonType: "object",
          required: ["idOrigen", "direccion", "ciudad"],
          properties: {
            idOrigen: { bsonType: "int" },
            direccion: { bsonType: "string", maxLength: 255 },
            ciudad: { bsonType: "string", maxLength: 100 },
            coordenadas: { bsonType: ["string", "null"], maxLength: 100 },
            tipoPunto: {
              bsonType: ["string", "null"],
              enum: ["ORIGEN", "DESTINO", null]
            }
          }
        },

        destinos: {
          bsonType: ["array", "null"],
          items: {
            bsonType: "object",
            required: ["idDestino", "direccion", "ciudad", "orden"],
            properties: {
              idDestino: { bsonType: "int" },
              direccion: { bsonType: "string", maxLength: 255 },
              ciudad: { bsonType: "string", maxLength: 100 },
              coordenadas: { bsonType: ["string", "null"], maxLength: 100 },
              tipoPunto: {
                bsonType: ["string", "null"],
                enum: ["ORIGEN", "DESTINO", null]
              },
              orden: { bsonType: "int" }
            }
          }
        },

        detalle: {
          bsonType: ["object", "null"],
          properties: {
            idDetalle: { bsonType: "int" },
            nivel: {
              bsonType: ["string", "null"],
              enum: ["ESTANDAR", "CONFORT", "LARGE", null]
            },
            nombreRestaurante: { bsonType: ["string", "null"], maxLength: 100 },
            carga: { bsonType: ["double", "int", "null"] }
          }
        }
      }
    }
  }
});

db.servicios.createIndex({ cedulaSolicitante: 1, fechaHoraInicio: -1 });
db.servicios.createIndex({ cedulaConductor: 1, fechaHoraInicio: -1 });
db.servicios.createIndex({ tipo: 1 });
db.servicios.createIndex({ "origen.ciudad": 1 });
db.servicios.createIndex({ "destinos.ciudad": 1 });


// ============================
// 4. DISPONIBILIDADES
// ============================
db.createCollection("disponibilidades", {
  validator: {
    $jsonSchema: {
      bsonType: "object",
      required: [
        "_id",
        "cedulaConductor",
        "placaVehiculo",
        "dia",
        "franjaHoraria",
        "tipoTransporte",
        "estado"
      ],
      properties: {
        _id: { bsonType: "int" },
        cedulaConductor: { bsonType: "int" },
        placaVehiculo: { bsonType: "string", maxLength: 10 },
        dia: { bsonType: "date" },
        franjaHoraria: { bsonType: "string", maxLength: 50 },
        tipoTransporte: {
          bsonType: "string",
          enum: [
            "TRANSPORTE_PASAJEROS",
            "TRANSPORTE_MERCANCIA",
            "ENTREGA_COMIDA"
          ]
        },
        estado: {
          bsonType: "string",
          enum: ["DISPONIBLE", "ENSERVICIO"]
        }
      }
    }
  }
});

db.disponibilidades.createIndex({ cedulaConductor: 1, dia: 1 });
db.disponibilidades.createIndex({ placaVehiculo: 1, dia: 1 });