<?php
header('Content-Type: application/json; charset= utf-8');
header("Access-Control-Allow-Origin: *"); 

include "conexion.php";

$query = $conn->query("SELECT id, categoria FROM categorias");

$categorias = array();

while ($row = $query->fetch_assoc()) {
    $categorias[] = $row;
}

echo json_encode([
    "success" => true,
    "categorias" => $categorias
]);


?>