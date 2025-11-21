<?php
$servername = "localhost";
$username = "root";
$password = "";
$dbname = "aplicacion";

$conn = new mysqli($servername, $username, $password, $dbname);
if ($conn->connect_error) {
    die(); 
}
?>