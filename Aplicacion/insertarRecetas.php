<?php
header('Content-Type: application/json; charset=utf-8');
header("Access-Control-Allow-Origin: *");

require 'conexion.php';

// Obtener datos del POST
$titulo = isset($_POST['titulo']) ? trim($_POST['titulo']) : "";
$ingredientes = isset($_POST['ingredientes']) ? trim($_POST['ingredientes']) : "";
$descripcion = isset($_POST['descripcion']) ? trim($_POST['descripcion']) : "";
$id_categoria = isset($_POST['id_categoria']) ? intval($_POST['id_categoria']) : 0;

// Validar campos
if ($titulo === "" || $ingredientes === "" || $descripcion === "" || $id_categoria === 0) {
    echo json_encode(["success" => false, "message" => "Todos los campos son obligatorios"]);
    exit;
}

// Insertar en la tabla recetas
$sql = "INSERT INTO recetas (titulo, ingredientes, descripcion, id_categoria) 
        VALUES ('$titulo', '$ingredientes', '$descripcion', $id_categoria)";

if (mysqli_query($conn, $sql)) {
    echo json_encode(["success" => true, "message" => "Receta insertada"]);
} else {
    echo json_encode(["success" => false, "message" => "Error: " . mysqli_error($conn)]);
}

mysqli_close($conn);
?>
