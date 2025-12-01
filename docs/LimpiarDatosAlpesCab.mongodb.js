db = db.getSiblingDB("alpescab");

db.usuarios.deleteMany({});
db.vehiculos.deleteMany({});
db.servicios.deleteMany({});
db.disponibilidades.deleteMany({});
