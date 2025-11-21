<?php
header('Content-Type: application/json; charset=utf-8');
header("Access-Control-Allow-Origin: *");

include('conexion.php');

$email = isset($_POST['email']) ? trim($_POST['email']) : "";
$clave = isset($_POST['clave']) ? trim($_POST['clave']) : "";

$stmt = $conn->prepare("SELECT * FROM usuarios WHERE correo = ? AND clave = ?");

//Sustituimos los ?, por las variables que obtuvimos por isset()
$stmt->bind_param("ss", $email, $clave);
//Ejecutamos el Query
$stmt->execute();
//Obtenemos los resultados
$result = $stmt->get_result();

//Verificamos que existe por lo menos un registro ENCONTRADO
if ($result->num_rows > 0) {
    //Devuelve un JSON con success: true.
    echo json_encode(["success" => true, "message" => "Usuario encontrado"]);
} else {
    //Devuelve un JSON con success: false y el mensaje de error.
    echo json_encode(["success" => false, "message" => "Credenciales inválidas"]);
}
//Cierra la conexión con la base de datos para liberar recursos.
$stmt->close();
$conn->close();
?>