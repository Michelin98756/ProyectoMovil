<?php
header('Content-Type: application/json; charset= utf-8');
header("Access-Control-Allow-Origin: *"); 

require 'conexion.php';

$email = isset($_POST['email']) ? trim($_POST['email']) : "";
$nombre = isset($_POST['nombre']) ? trim($_POST['nombre']) : "";
$contrasenia = isset($_POST['clave']) ? trim($_POST['clave']) : "";


$sql = "INSERT INTO usuarios (nombre,correo,clave) VALUES ('$nombre','$email','$contrasenia' )";

if (mysqli_query($conn, $sql)) {
    echo json_encode(["success" => true, "message" => "Usuario insertado"]);
} else {
    echo json_encode(["success" => false, "message" => "Error: " . mysqli_error($conn)]);
}

mysqli_close($conn);

?>