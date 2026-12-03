# Prueba el CRUD de las 4 tablas contra la API (debe estar corriendo en el puerto 8080)
$base = "http://localhost:8080/api"
$suf = Get-Random -Minimum 10000 -Maximum 99999
$bien = 0
$mal = 0

function Llamar($metodo, $ruta, $cuerpo) {
    $codigo = 0
    $texto = ""
    $datos = $null
    try {
        if ($cuerpo -ne $null) {
            $bytes = [System.Text.Encoding]::UTF8.GetBytes(($cuerpo | ConvertTo-Json -Depth 5))
            $r = Invoke-WebRequest -Method $metodo -Uri ($base + $ruta) -ContentType "application/json; charset=utf-8" -Body $bytes -UseBasicParsing
        } else {
            $r = Invoke-WebRequest -Method $metodo -Uri ($base + $ruta) -UseBasicParsing
        }
        $codigo = [int]$r.StatusCode
        $texto = $r.Content
    } catch {
        if ($_.Exception.Response) { $codigo = [int]$_.Exception.Response.StatusCode }
    }
    if ($texto -match '^\s*[\{\[]') { $datos = $texto | ConvertFrom-Json }
    return @{ Codigo = $codigo; Texto = $texto; Datos = $datos }
}

function Probar($nombre, $condicion) {
    if ($condicion) {
        Write-Host ("OK     " + $nombre) -ForegroundColor Green
        $script:bien++
    } else {
        Write-Host ("FALLO  " + $nombre) -ForegroundColor Red
        $script:mal++
    }
}

Write-Host "`n--- USUARIOS ---"
$r = Llamar "POST" "/usuarios/agregar" @{ id = 0; usuario = "prueba$suf"; nombre = "Usuario Prueba"; clave = "123"; activo = $true }
Probar "Agregar usuario" ($r.Codigo -eq 200 -and $r.Datos.id -gt 0)
$uid = $r.Datos.id
Probar "Agregar usuario no devuelve la clave" ($r.Texto -notmatch "clave")
$r = Llamar "GET" "/usuarios/listar" $null
Probar "Listar usuarios" ($r.Codigo -eq 200)
$r = Llamar "GET" "/usuarios/$uid" $null
Probar "Obtener usuario por id" ($r.Codigo -eq 200 -and $r.Datos.id -eq $uid)
$r = Llamar "GET" "/usuarios/999999" $null
Probar "Obtener usuario inexistente da 404" ($r.Codigo -eq 404)
$r = Llamar "PUT" "/usuarios/modificar" @{ id = $uid; usuario = "prueba$suf"; nombre = "Usuario Modificado"; activo = $true }
Probar "Modificar usuario" ($r.Codigo -eq 200 -and $r.Datos.nombre -eq "Usuario Modificado")
$r = Llamar "PUT" "/usuarios/modificar" @{ id = 999999; usuario = "x"; nombre = "x"; clave = "1"; activo = $true }
Probar "Modificar usuario inexistente da 404" ($r.Codigo -eq 404)

Write-Host "`n--- MONEDAS ---"
$r = Llamar "POST" "/monedas/agregar" @{ id = 0; nombre = "Moneda Prueba $suf"; sigla = "MPR"; simbolo = "M$"; emisor = "Banco Prueba" }
Probar "Agregar moneda" ($r.Codigo -eq 200 -and $r.Datos.id -gt 0)
$mid = $r.Datos.id
$r = Llamar "GET" "/monedas/listar" $null
Probar "Listar monedas" ($r.Codigo -eq 200 -and $r.Datos.Count -gt 0)
$r = Llamar "GET" "/monedas/$mid" $null
Probar "Obtener moneda por id" ($r.Codigo -eq 200 -and $r.Datos.id -eq $mid)
$r = Llamar "GET" "/monedas/999999" $null
Probar "Obtener moneda inexistente da 404" ($r.Codigo -eq 404)
$r = Llamar "PUT" "/monedas/modificar" @{ id = $mid; nombre = "Moneda Prueba $suf"; sigla = "MPR"; simbolo = "M$"; emisor = "Banco Modificado" }
Probar "Modificar moneda" ($r.Codigo -eq 200 -and $r.Datos.emisor -eq "Banco Modificado")
$r = Llamar "PUT" "/monedas/modificar" @{ id = 999999; nombre = "x"; sigla = "XXX" }
Probar "Modificar moneda inexistente da 404" ($r.Codigo -eq 404)
$r = Llamar "GET" "/monedas/listarporperiodo/35?desde=2018-01-01&hasta=2018-06-01" $null
Probar "Cambios por periodo (moneda 35, 2018)" ($r.Codigo -eq 200 -and $r.Datos.Count -gt 0)

Write-Host "`n--- PAISES ---"
$r = Llamar "POST" "/paises/agregar" @{ id = 0; nombre = "Pais Prueba $suf"; codigoAlfa2 = "PP"; codigoAlfa3 = "PPR"; moneda = @{ id = $mid } }
Probar "Agregar pais" ($r.Codigo -eq 200 -and $r.Datos.id -gt 0)
$pid2 = $r.Datos.id
$r = Llamar "POST" "/paises/agregar" @{ id = 0; nombre = "Pais Sin Moneda $suf"; codigoAlfa2 = "XX"; codigoAlfa3 = "XXX"; moneda = @{ id = 999999 } }
Probar "Agregar pais con moneda inexistente da 400" ($r.Codigo -eq 400)
$r = Llamar "GET" "/paises/listar" $null
Probar "Listar paises" ($r.Codigo -eq 200)
$r = Llamar "GET" "/paises/$pid2" $null
Probar "Obtener pais por id" ($r.Codigo -eq 200 -and $r.Datos.id -eq $pid2)
$r = Llamar "GET" "/paises/999999" $null
Probar "Obtener pais inexistente da 404" ($r.Codigo -eq 404)
$r = Llamar "PUT" "/paises/modificar" @{ id = $pid2; nombre = "Pais Modificado $suf"; codigoAlfa2 = "PM"; codigoAlfa3 = "PMO"; moneda = @{ id = $mid } }
Probar "Modificar pais" ($r.Codigo -eq 200 -and $r.Datos.codigoAlfa2 -eq "PM")
$r = Llamar "PUT" "/paises/modificar" @{ id = 999999; nombre = "x"; codigoAlfa2 = "NN"; codigoAlfa3 = "NNN"; moneda = @{ id = $mid } }
Probar "Modificar pais inexistente da 404" ($r.Codigo -eq 404)

Write-Host "`n--- CAMBIOS DE MONEDA ---"
$r = Llamar "POST" "/cambiosmoneda/agregar" @{ id = 0; moneda = @{ id = $mid }; fecha = "2030-01-01"; valor = 4000.5 }
Probar "Agregar cambio" ($r.Codigo -eq 200 -and $r.Datos.id -gt 0)
$cid = $r.Datos.id
$r = Llamar "POST" "/cambiosmoneda/agregar" @{ id = 0; moneda = @{ id = 999999 }; fecha = "2030-02-01"; valor = 1 }
Probar "Agregar cambio con moneda inexistente da 400" ($r.Codigo -eq 400)
$r = Llamar "GET" "/cambiosmoneda/listar" $null
Probar "Listar cambios" ($r.Codigo -eq 200)
$r = Llamar "GET" "/cambiosmoneda/$cid" $null
Probar "Obtener cambio por id" ($r.Codigo -eq 200 -and $r.Datos.id -eq $cid)
$r = Llamar "GET" "/cambiosmoneda/999999" $null
Probar "Obtener cambio inexistente da 404" ($r.Codigo -eq 404)
$r = Llamar "PUT" "/cambiosmoneda/modificar" @{ id = $cid; moneda = @{ id = $mid }; fecha = "2030-01-01"; valor = 4100 }
Probar "Modificar cambio" ($r.Codigo -eq 200 -and $r.Datos.valor -eq 4100)
$r = Llamar "PUT" "/cambiosmoneda/modificar" @{ id = 999999; moneda = @{ id = $mid }; fecha = "2030-03-01"; valor = 1 }
Probar "Modificar cambio inexistente da 404" ($r.Codigo -eq 404)

Write-Host "`n--- ELIMINAR (orden inverso) ---"
$r = Llamar "DELETE" "/monedas/eliminar/$mid" $null
Probar "Eliminar moneda en uso responde false" ($r.Codigo -eq 200 -and $r.Texto -eq "false")
$r = Llamar "DELETE" "/cambiosmoneda/eliminar/$cid" $null
Probar "Eliminar cambio" ($r.Codigo -eq 200 -and $r.Texto -eq "true")
$r = Llamar "DELETE" "/paises/eliminar/$pid2" $null
Probar "Eliminar pais" ($r.Codigo -eq 200 -and $r.Texto -eq "true")
$r = Llamar "DELETE" "/monedas/eliminar/$mid" $null
Probar "Eliminar moneda" ($r.Codigo -eq 200 -and $r.Texto -eq "true")
$r = Llamar "DELETE" "/usuarios/eliminar/$uid" $null
Probar "Eliminar usuario" ($r.Codigo -eq 200 -and $r.Texto -eq "true")
$r = Llamar "DELETE" "/usuarios/eliminar/999999" $null
Probar "Eliminar usuario inexistente responde false" ($r.Codigo -eq 200 -and $r.Texto -eq "false")

Write-Host ("`nResultado: " + $bien + " bien, " + $mal + " mal")
