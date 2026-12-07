---
title: Flusso API — TechNova Solutions v1.0.0
language_tabs:
  - shell: Shell
  - http: HTTP
  - javascript: JavaScript
  - ruby: Ruby
  - python: Python
  - php: PHP
  - java: Java
  - go: Go
toc_footers: []
includes: []
search: true
highlight_theme: darkula
headingLevel: 2

---

<!-- Generator: Widdershins v4.0.1 -->

<h1 id="flusso-api-technova-solutions">Flusso API — TechNova Solutions v1.0.0</h1>

> Scroll down for code samples, example requests and responses. Select a language for code samples from the tabs above or the mobile navigation menu.

API REST para la gestión integral de incidencias tecnológicas

Base URLs:

* <a href="http://localhost:8080">http://localhost:8080</a>

# Authentication

- HTTP Authentication, scheme: bearer 

<h1 id="flusso-api-technova-solutions-reportes">Reportes</h1>

Indicadores del dashboard y estadísticas avanzadas de desempeño

## resumen

<a id="opIdresumen"></a>

> Code samples

```shell
# You can also use wget
curl -X GET http://localhost:8080/api/reports/summary \
  -H 'Accept: */*' \
  -H 'Authorization: Bearer {access-token}'

```

```http
GET http://localhost:8080/api/reports/summary HTTP/1.1
Host: localhost:8080
Accept: */*

```

```javascript

const headers = {
  'Accept':'*/*',
  'Authorization':'Bearer {access-token}'
};

fetch('http://localhost:8080/api/reports/summary',
{
  method: 'GET',

  headers: headers
})
.then(function(res) {
    return res.json();
}).then(function(body) {
    console.log(body);
});

```

```ruby
require 'rest-client'
require 'json'

headers = {
  'Accept' => '*/*',
  'Authorization' => 'Bearer {access-token}'
}

result = RestClient.get 'http://localhost:8080/api/reports/summary',
  params: {
  }, headers: headers

p JSON.parse(result)

```

```python
import requests
headers = {
  'Accept': '*/*',
  'Authorization': 'Bearer {access-token}'
}

r = requests.get('http://localhost:8080/api/reports/summary', headers = headers)

print(r.json())

```

```php
<?php

require 'vendor/autoload.php';

$headers = array(
    'Accept' => '*/*',
    'Authorization' => 'Bearer {access-token}',
);

$client = new \GuzzleHttp\Client();

// Define array of request body.
$request_body = array();

try {
    $response = $client->request('GET','http://localhost:8080/api/reports/summary', array(
        'headers' => $headers,
        'json' => $request_body,
       )
    );
    print_r($response->getBody()->getContents());
 }
 catch (\GuzzleHttp\Exception\BadResponseException $e) {
    // handle exception or api errors.
    print_r($e->getMessage());
 }

 // ...

```

```java
URL obj = new URL("http://localhost:8080/api/reports/summary");
HttpURLConnection con = (HttpURLConnection) obj.openConnection();
con.setRequestMethod("GET");
int responseCode = con.getResponseCode();
BufferedReader in = new BufferedReader(
    new InputStreamReader(con.getInputStream()));
String inputLine;
StringBuffer response = new StringBuffer();
while ((inputLine = in.readLine()) != null) {
    response.append(inputLine);
}
in.close();
System.out.println(response.toString());

```

```go
package main

import (
       "bytes"
       "net/http"
)

func main() {

    headers := map[string][]string{
        "Accept": []string{"*/*"},
        "Authorization": []string{"Bearer {access-token}"},
    }

    data := bytes.NewBuffer([]byte{jsonReq})
    req, err := http.NewRequest("GET", "http://localhost:8080/api/reports/summary", data)
    req.Header = headers

    client := &http.Client{}
    resp, err := client.Do(req)
    // ...
}

```

`GET /api/reports/summary`

*Obtener resumen del dashboard*

Devuelve el conteo real de tickets desde MySQL acotado al alcance del rol autenticado, filtrando por rango de fechas (por defecto el mes actual) o histórico completo con all=true.

<h3 id="resumen-parameters">Parameters</h3>

|Name|In|Type|Required|Description|
|---|---|---|---|---|
|from|query|string(date)|false|Fecha inicial del rango (YYYY-MM-DD). Por defecto: primer día del mes actual|
|to|query|string(date)|false|Fecha final del rango (YYYY-MM-DD). Por defecto: fecha actual|
|all|query|boolean|false|Si es true, ignora el rango de fechas y devuelve el histórico completo|

> Example responses

> 200 Response

<h3 id="resumen-responses">Responses</h3>

|Status|Meaning|Description|Schema|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|Indicadores obtenidos correctamente|[ResumenDashboardResponseDto](#schemaresumendashboardresponsedto)|
|400|[Bad Request](https://tools.ietf.org/html/rfc7231#section-6.5.1)|Rango de fechas inválido|[ResumenDashboardResponseDto](#schemaresumendashboardresponsedto)|
|401|[Unauthorized](https://tools.ietf.org/html/rfc7235#section-3.1)|Autenticación requerida o token inválido|[ResumenDashboardResponseDto](#schemaresumendashboardresponsedto)|

<aside class="warning">
To perform this operation, you must be authenticated by means of one of the following methods:
BearerAuth
</aside>

## avanzado

<a id="opIdavanzado"></a>

> Code samples

```shell
# You can also use wget
curl -X GET http://localhost:8080/api/reports/advanced \
  -H 'Accept: */*' \
  -H 'Authorization: Bearer {access-token}'

```

```http
GET http://localhost:8080/api/reports/advanced HTTP/1.1
Host: localhost:8080
Accept: */*

```

```javascript

const headers = {
  'Accept':'*/*',
  'Authorization':'Bearer {access-token}'
};

fetch('http://localhost:8080/api/reports/advanced',
{
  method: 'GET',

  headers: headers
})
.then(function(res) {
    return res.json();
}).then(function(body) {
    console.log(body);
});

```

```ruby
require 'rest-client'
require 'json'

headers = {
  'Accept' => '*/*',
  'Authorization' => 'Bearer {access-token}'
}

result = RestClient.get 'http://localhost:8080/api/reports/advanced',
  params: {
  }, headers: headers

p JSON.parse(result)

```

```python
import requests
headers = {
  'Accept': '*/*',
  'Authorization': 'Bearer {access-token}'
}

r = requests.get('http://localhost:8080/api/reports/advanced', headers = headers)

print(r.json())

```

```php
<?php

require 'vendor/autoload.php';

$headers = array(
    'Accept' => '*/*',
    'Authorization' => 'Bearer {access-token}',
);

$client = new \GuzzleHttp\Client();

// Define array of request body.
$request_body = array();

try {
    $response = $client->request('GET','http://localhost:8080/api/reports/advanced', array(
        'headers' => $headers,
        'json' => $request_body,
       )
    );
    print_r($response->getBody()->getContents());
 }
 catch (\GuzzleHttp\Exception\BadResponseException $e) {
    // handle exception or api errors.
    print_r($e->getMessage());
 }

 // ...

```

```java
URL obj = new URL("http://localhost:8080/api/reports/advanced");
HttpURLConnection con = (HttpURLConnection) obj.openConnection();
con.setRequestMethod("GET");
int responseCode = con.getResponseCode();
BufferedReader in = new BufferedReader(
    new InputStreamReader(con.getInputStream()));
String inputLine;
StringBuffer response = new StringBuffer();
while ((inputLine = in.readLine()) != null) {
    response.append(inputLine);
}
in.close();
System.out.println(response.toString());

```

```go
package main

import (
       "bytes"
       "net/http"
)

func main() {

    headers := map[string][]string{
        "Accept": []string{"*/*"},
        "Authorization": []string{"Bearer {access-token}"},
    }

    data := bytes.NewBuffer([]byte{jsonReq})
    req, err := http.NewRequest("GET", "http://localhost:8080/api/reports/advanced", data)
    req.Header = headers

    client := &http.Client{}
    resp, err := client.Do(req)
    // ...
}

```

`GET /api/reports/advanced`

*Obtener estadísticas avanzadas*

Calcula el tiempo promedio global y por técnico de resolución en horas, filtrando por rango de fechas (por defecto el mes actual) o histórico completo con all=true (solo ADMIN).

<h3 id="avanzado-parameters">Parameters</h3>

|Name|In|Type|Required|Description|
|---|---|---|---|---|
|from|query|string(date)|false|Fecha inicial del rango (YYYY-MM-DD). Por defecto: primer día del mes actual|
|to|query|string(date)|false|Fecha final del rango (YYYY-MM-DD). Por defecto: fecha actual|
|all|query|boolean|false|Si es true, ignora el rango de fechas y devuelve el histórico completo|

> Example responses

> 200 Response

<h3 id="avanzado-responses">Responses</h3>

|Status|Meaning|Description|Schema|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|Estadísticas avanzadas obtenidas correctamente|[ReporteAvanzadoResponseDto](#schemareporteavanzadoresponsedto)|
|400|[Bad Request](https://tools.ietf.org/html/rfc7231#section-6.5.1)|Rango de fechas inválido|[ReporteAvanzadoResponseDto](#schemareporteavanzadoresponsedto)|
|401|[Unauthorized](https://tools.ietf.org/html/rfc7235#section-3.1)|Autenticación requerida o token inválido|[ReporteAvanzadoResponseDto](#schemareporteavanzadoresponsedto)|
|403|[Forbidden](https://tools.ietf.org/html/rfc7231#section-6.5.3)|Acceso denegado (requiere rol ADMIN)|[ReporteAvanzadoResponseDto](#schemareporteavanzadoresponsedto)|

<aside class="warning">
To perform this operation, you must be authenticated by means of one of the following methods:
BearerAuth
</aside>

<h1 id="flusso-api-technova-solutions-comentarios">Comentarios</h1>

Comentarios cronológicos asociados a un ticket

## listarComentarios

<a id="opIdlistarComentarios"></a>

> Code samples

```shell
# You can also use wget
curl -X GET http://localhost:8080/api/tickets/{ticketId}/comments \
  -H 'Accept: */*' \
  -H 'Authorization: Bearer {access-token}'

```

```http
GET http://localhost:8080/api/tickets/{ticketId}/comments HTTP/1.1
Host: localhost:8080
Accept: */*

```

```javascript

const headers = {
  'Accept':'*/*',
  'Authorization':'Bearer {access-token}'
};

fetch('http://localhost:8080/api/tickets/{ticketId}/comments',
{
  method: 'GET',

  headers: headers
})
.then(function(res) {
    return res.json();
}).then(function(body) {
    console.log(body);
});

```

```ruby
require 'rest-client'
require 'json'

headers = {
  'Accept' => '*/*',
  'Authorization' => 'Bearer {access-token}'
}

result = RestClient.get 'http://localhost:8080/api/tickets/{ticketId}/comments',
  params: {
  }, headers: headers

p JSON.parse(result)

```

```python
import requests
headers = {
  'Accept': '*/*',
  'Authorization': 'Bearer {access-token}'
}

r = requests.get('http://localhost:8080/api/tickets/{ticketId}/comments', headers = headers)

print(r.json())

```

```php
<?php

require 'vendor/autoload.php';

$headers = array(
    'Accept' => '*/*',
    'Authorization' => 'Bearer {access-token}',
);

$client = new \GuzzleHttp\Client();

// Define array of request body.
$request_body = array();

try {
    $response = $client->request('GET','http://localhost:8080/api/tickets/{ticketId}/comments', array(
        'headers' => $headers,
        'json' => $request_body,
       )
    );
    print_r($response->getBody()->getContents());
 }
 catch (\GuzzleHttp\Exception\BadResponseException $e) {
    // handle exception or api errors.
    print_r($e->getMessage());
 }

 // ...

```

```java
URL obj = new URL("http://localhost:8080/api/tickets/{ticketId}/comments");
HttpURLConnection con = (HttpURLConnection) obj.openConnection();
con.setRequestMethod("GET");
int responseCode = con.getResponseCode();
BufferedReader in = new BufferedReader(
    new InputStreamReader(con.getInputStream()));
String inputLine;
StringBuffer response = new StringBuffer();
while ((inputLine = in.readLine()) != null) {
    response.append(inputLine);
}
in.close();
System.out.println(response.toString());

```

```go
package main

import (
       "bytes"
       "net/http"
)

func main() {

    headers := map[string][]string{
        "Accept": []string{"*/*"},
        "Authorization": []string{"Bearer {access-token}"},
    }

    data := bytes.NewBuffer([]byte{jsonReq})
    req, err := http.NewRequest("GET", "http://localhost:8080/api/tickets/{ticketId}/comments", data)
    req.Header = headers

    client := &http.Client{}
    resp, err := client.Do(req)
    // ...
}

```

`GET /api/tickets/{ticketId}/comments`

*Listar comentarios*

Devuelve los comentarios del ticket en orden cronológico.

<h3 id="listarcomentarios-parameters">Parameters</h3>

|Name|In|Type|Required|Description|
|---|---|---|---|---|
|ticketId|path|integer(int64)|true|ID del ticket|

> Example responses

> 200 Response

<h3 id="listarcomentarios-responses">Responses</h3>

|Status|Meaning|Description|Schema|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|Comentarios obtenidos correctamente|Inline|
|401|[Unauthorized](https://tools.ietf.org/html/rfc7235#section-3.1)|Autenticación requerida o token inválido|Inline|
|403|[Forbidden](https://tools.ietf.org/html/rfc7231#section-6.5.3)|Sin permisos para acceder al ticket|Inline|
|404|[Not Found](https://tools.ietf.org/html/rfc7231#section-6.5.4)|Ticket no encontrado|Inline|

<h3 id="listarcomentarios-responseschema">Response Schema</h3>

Status Code **200**

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|*anonymous*|[[CommentResponseDto](#schemacommentresponsedto)]|false|none|[Comentario registrado en un ticket]|
|» id|integer(int64)|false|read-only|ID del comentario|
|» contenido|string|false|none|Texto del comentario|
|» ticketId|integer(int64)|false|none|ID del ticket al que pertenece|
|» autorId|integer(int64)|false|none|ID del usuario que escribió el comentario|
|» autorNombre|string|false|none|Nombre del autor del comentario|
|» fechaCreacion|string(date-time)|false|read-only|Fecha y hora de creación del comentario|

Status Code **401**

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|*anonymous*|[[CommentResponseDto](#schemacommentresponsedto)]|false|none|[Comentario registrado en un ticket]|
|» id|integer(int64)|false|read-only|ID del comentario|
|» contenido|string|false|none|Texto del comentario|
|» ticketId|integer(int64)|false|none|ID del ticket al que pertenece|
|» autorId|integer(int64)|false|none|ID del usuario que escribió el comentario|
|» autorNombre|string|false|none|Nombre del autor del comentario|
|» fechaCreacion|string(date-time)|false|read-only|Fecha y hora de creación del comentario|

Status Code **403**

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|*anonymous*|[[CommentResponseDto](#schemacommentresponsedto)]|false|none|[Comentario registrado en un ticket]|
|» id|integer(int64)|false|read-only|ID del comentario|
|» contenido|string|false|none|Texto del comentario|
|» ticketId|integer(int64)|false|none|ID del ticket al que pertenece|
|» autorId|integer(int64)|false|none|ID del usuario que escribió el comentario|
|» autorNombre|string|false|none|Nombre del autor del comentario|
|» fechaCreacion|string(date-time)|false|read-only|Fecha y hora de creación del comentario|

Status Code **404**

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|*anonymous*|[[CommentResponseDto](#schemacommentresponsedto)]|false|none|[Comentario registrado en un ticket]|
|» id|integer(int64)|false|read-only|ID del comentario|
|» contenido|string|false|none|Texto del comentario|
|» ticketId|integer(int64)|false|none|ID del ticket al que pertenece|
|» autorId|integer(int64)|false|none|ID del usuario que escribió el comentario|
|» autorNombre|string|false|none|Nombre del autor del comentario|
|» fechaCreacion|string(date-time)|false|read-only|Fecha y hora de creación del comentario|

<aside class="warning">
To perform this operation, you must be authenticated by means of one of the following methods:
BearerAuth
</aside>

## crearComentario

<a id="opIdcrearComentario"></a>

> Code samples

```shell
# You can also use wget
curl -X POST http://localhost:8080/api/tickets/{ticketId}/comments \
  -H 'Content-Type: application/json' \
  -H 'Accept: */*' \
  -H 'Authorization: Bearer {access-token}'

```

```http
POST http://localhost:8080/api/tickets/{ticketId}/comments HTTP/1.1
Host: localhost:8080
Content-Type: application/json
Accept: */*

```

```javascript
const inputBody = '{
  "contenido": "Se reemplazó el cable de red"
}';
const headers = {
  'Content-Type':'application/json',
  'Accept':'*/*',
  'Authorization':'Bearer {access-token}'
};

fetch('http://localhost:8080/api/tickets/{ticketId}/comments',
{
  method: 'POST',
  body: inputBody,
  headers: headers
})
.then(function(res) {
    return res.json();
}).then(function(body) {
    console.log(body);
});

```

```ruby
require 'rest-client'
require 'json'

headers = {
  'Content-Type' => 'application/json',
  'Accept' => '*/*',
  'Authorization' => 'Bearer {access-token}'
}

result = RestClient.post 'http://localhost:8080/api/tickets/{ticketId}/comments',
  params: {
  }, headers: headers

p JSON.parse(result)

```

```python
import requests
headers = {
  'Content-Type': 'application/json',
  'Accept': '*/*',
  'Authorization': 'Bearer {access-token}'
}

r = requests.post('http://localhost:8080/api/tickets/{ticketId}/comments', headers = headers)

print(r.json())

```

```php
<?php

require 'vendor/autoload.php';

$headers = array(
    'Content-Type' => 'application/json',
    'Accept' => '*/*',
    'Authorization' => 'Bearer {access-token}',
);

$client = new \GuzzleHttp\Client();

// Define array of request body.
$request_body = array();

try {
    $response = $client->request('POST','http://localhost:8080/api/tickets/{ticketId}/comments', array(
        'headers' => $headers,
        'json' => $request_body,
       )
    );
    print_r($response->getBody()->getContents());
 }
 catch (\GuzzleHttp\Exception\BadResponseException $e) {
    // handle exception or api errors.
    print_r($e->getMessage());
 }

 // ...

```

```java
URL obj = new URL("http://localhost:8080/api/tickets/{ticketId}/comments");
HttpURLConnection con = (HttpURLConnection) obj.openConnection();
con.setRequestMethod("POST");
int responseCode = con.getResponseCode();
BufferedReader in = new BufferedReader(
    new InputStreamReader(con.getInputStream()));
String inputLine;
StringBuffer response = new StringBuffer();
while ((inputLine = in.readLine()) != null) {
    response.append(inputLine);
}
in.close();
System.out.println(response.toString());

```

```go
package main

import (
       "bytes"
       "net/http"
)

func main() {

    headers := map[string][]string{
        "Content-Type": []string{"application/json"},
        "Accept": []string{"*/*"},
        "Authorization": []string{"Bearer {access-token}"},
    }

    data := bytes.NewBuffer([]byte{jsonReq})
    req, err := http.NewRequest("POST", "http://localhost:8080/api/tickets/{ticketId}/comments", data)
    req.Header = headers

    client := &http.Client{}
    resp, err := client.Do(req)
    // ...
}

```

`POST /api/tickets/{ticketId}/comments`

*Crear comentario*

Agrega un comentario al ticket.

> Body parameter

```json
{
  "contenido": "Se reemplazó el cable de red"
}
```

<h3 id="crearcomentario-parameters">Parameters</h3>

|Name|In|Type|Required|Description|
|---|---|---|---|---|
|ticketId|path|integer(int64)|true|ID del ticket|
|body|body|[CommentRequestDto](#schemacommentrequestdto)|true|none|

> Example responses

> 201 Response

<h3 id="crearcomentario-responses">Responses</h3>

|Status|Meaning|Description|Schema|
|---|---|---|---|
|201|[Created](https://tools.ietf.org/html/rfc7231#section-6.3.2)|Comentario creado correctamente|[CommentResponseDto](#schemacommentresponsedto)|
|400|[Bad Request](https://tools.ietf.org/html/rfc7231#section-6.5.1)|Datos de entrada inválidos|[CommentResponseDto](#schemacommentresponsedto)|
|401|[Unauthorized](https://tools.ietf.org/html/rfc7235#section-3.1)|Autenticación requerida o token inválido|[CommentResponseDto](#schemacommentresponsedto)|
|403|[Forbidden](https://tools.ietf.org/html/rfc7231#section-6.5.3)|Sin permisos para acceder al ticket|[CommentResponseDto](#schemacommentresponsedto)|
|404|[Not Found](https://tools.ietf.org/html/rfc7231#section-6.5.4)|Ticket no encontrado|[CommentResponseDto](#schemacommentresponsedto)|
|409|[Conflict](https://tools.ietf.org/html/rfc7231#section-6.5.8)|No se puede comentar en un ticket cerrado|[CommentResponseDto](#schemacommentresponsedto)|

<aside class="warning">
To perform this operation, you must be authenticated by means of one of the following methods:
BearerAuth
</aside>

<h1 id="flusso-api-technova-solutions-auditor-a">Auditoría</h1>

Bitácora de asignaciones, reasignaciones y operaciones administrativas (solo ADMIN)

## obtenerRegistros

<a id="opIdobtenerRegistros"></a>

> Code samples

```shell
# You can also use wget
curl -X GET http://localhost:8080/api/audit \
  -H 'Accept: */*' \
  -H 'Authorization: Bearer {access-token}'

```

```http
GET http://localhost:8080/api/audit HTTP/1.1
Host: localhost:8080
Accept: */*

```

```javascript

const headers = {
  'Accept':'*/*',
  'Authorization':'Bearer {access-token}'
};

fetch('http://localhost:8080/api/audit',
{
  method: 'GET',

  headers: headers
})
.then(function(res) {
    return res.json();
}).then(function(body) {
    console.log(body);
});

```

```ruby
require 'rest-client'
require 'json'

headers = {
  'Accept' => '*/*',
  'Authorization' => 'Bearer {access-token}'
}

result = RestClient.get 'http://localhost:8080/api/audit',
  params: {
  }, headers: headers

p JSON.parse(result)

```

```python
import requests
headers = {
  'Accept': '*/*',
  'Authorization': 'Bearer {access-token}'
}

r = requests.get('http://localhost:8080/api/audit', headers = headers)

print(r.json())

```

```php
<?php

require 'vendor/autoload.php';

$headers = array(
    'Accept' => '*/*',
    'Authorization' => 'Bearer {access-token}',
);

$client = new \GuzzleHttp\Client();

// Define array of request body.
$request_body = array();

try {
    $response = $client->request('GET','http://localhost:8080/api/audit', array(
        'headers' => $headers,
        'json' => $request_body,
       )
    );
    print_r($response->getBody()->getContents());
 }
 catch (\GuzzleHttp\Exception\BadResponseException $e) {
    // handle exception or api errors.
    print_r($e->getMessage());
 }

 // ...

```

```java
URL obj = new URL("http://localhost:8080/api/audit");
HttpURLConnection con = (HttpURLConnection) obj.openConnection();
con.setRequestMethod("GET");
int responseCode = con.getResponseCode();
BufferedReader in = new BufferedReader(
    new InputStreamReader(con.getInputStream()));
String inputLine;
StringBuffer response = new StringBuffer();
while ((inputLine = in.readLine()) != null) {
    response.append(inputLine);
}
in.close();
System.out.println(response.toString());

```

```go
package main

import (
       "bytes"
       "net/http"
)

func main() {

    headers := map[string][]string{
        "Accept": []string{"*/*"},
        "Authorization": []string{"Bearer {access-token}"},
    }

    data := bytes.NewBuffer([]byte{jsonReq})
    req, err := http.NewRequest("GET", "http://localhost:8080/api/audit", data)
    req.Header = headers

    client := &http.Client{}
    resp, err := client.Do(req)
    // ...
}

```

`GET /api/audit`

*Consultar bitácora de auditoría*

Lista registros paginados de auditoría ordenados del más reciente al más antiguo.

<h3 id="obtenerregistros-parameters">Parameters</h3>

|Name|In|Type|Required|Description|
|---|---|---|---|---|
|entityType|query|string|false|Filtrar por tipo de entidad, ej. TICKET|
|entityId|query|integer(int64)|false|Filtrar por ID de entidad|
|search|query|string|false|Buscar por usuario, acción, entidad o detalle|
|date|query|string(date)|false|Filtrar por fecha exacta (YYYY-MM-DD)|
|page|query|integer(int32)|false|Número de página (base 0)|
|size|query|integer(int32)|false|Tamaño de página (1-100)|

> Example responses

> 200 Response

<h3 id="obtenerregistros-responses">Responses</h3>

|Status|Meaning|Description|Schema|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|Bitácora obtenida correctamente|[PaginaResponseDtoRegistroAuditoriaResponseDto](#schemapaginaresponsedtoregistroauditoriaresponsedto)|
|400|[Bad Request](https://tools.ietf.org/html/rfc7231#section-6.5.1)|Parámetros de paginación inválidos|[PaginaResponseDtoRegistroAuditoriaResponseDto](#schemapaginaresponsedtoregistroauditoriaresponsedto)|
|401|[Unauthorized](https://tools.ietf.org/html/rfc7235#section-3.1)|Autenticación requerida o token inválido|[PaginaResponseDtoRegistroAuditoriaResponseDto](#schemapaginaresponsedtoregistroauditoriaresponsedto)|
|403|[Forbidden](https://tools.ietf.org/html/rfc7231#section-6.5.3)|Acceso denegado (requiere rol ADMIN)|[PaginaResponseDtoRegistroAuditoriaResponseDto](#schemapaginaresponsedtoregistroauditoriaresponsedto)|

<aside class="warning">
To perform this operation, you must be authenticated by means of one of the following methods:
BearerAuth
</aside>

<h1 id="flusso-api-technova-solutions-usuarios">Usuarios</h1>

Consulta de perfil propio, técnicos activos y gestión de roles

## listarUsuarios

<a id="opIdlistarUsuarios"></a>

> Code samples

```shell
# You can also use wget
curl -X GET http://localhost:8080/api/users \
  -H 'Accept: */*' \
  -H 'Authorization: Bearer {access-token}'

```

```http
GET http://localhost:8080/api/users HTTP/1.1
Host: localhost:8080
Accept: */*

```

```javascript

const headers = {
  'Accept':'*/*',
  'Authorization':'Bearer {access-token}'
};

fetch('http://localhost:8080/api/users',
{
  method: 'GET',

  headers: headers
})
.then(function(res) {
    return res.json();
}).then(function(body) {
    console.log(body);
});

```

```ruby
require 'rest-client'
require 'json'

headers = {
  'Accept' => '*/*',
  'Authorization' => 'Bearer {access-token}'
}

result = RestClient.get 'http://localhost:8080/api/users',
  params: {
  }, headers: headers

p JSON.parse(result)

```

```python
import requests
headers = {
  'Accept': '*/*',
  'Authorization': 'Bearer {access-token}'
}

r = requests.get('http://localhost:8080/api/users', headers = headers)

print(r.json())

```

```php
<?php

require 'vendor/autoload.php';

$headers = array(
    'Accept' => '*/*',
    'Authorization' => 'Bearer {access-token}',
);

$client = new \GuzzleHttp\Client();

// Define array of request body.
$request_body = array();

try {
    $response = $client->request('GET','http://localhost:8080/api/users', array(
        'headers' => $headers,
        'json' => $request_body,
       )
    );
    print_r($response->getBody()->getContents());
 }
 catch (\GuzzleHttp\Exception\BadResponseException $e) {
    // handle exception or api errors.
    print_r($e->getMessage());
 }

 // ...

```

```java
URL obj = new URL("http://localhost:8080/api/users");
HttpURLConnection con = (HttpURLConnection) obj.openConnection();
con.setRequestMethod("GET");
int responseCode = con.getResponseCode();
BufferedReader in = new BufferedReader(
    new InputStreamReader(con.getInputStream()));
String inputLine;
StringBuffer response = new StringBuffer();
while ((inputLine = in.readLine()) != null) {
    response.append(inputLine);
}
in.close();
System.out.println(response.toString());

```

```go
package main

import (
       "bytes"
       "net/http"
)

func main() {

    headers := map[string][]string{
        "Accept": []string{"*/*"},
        "Authorization": []string{"Bearer {access-token}"},
    }

    data := bytes.NewBuffer([]byte{jsonReq})
    req, err := http.NewRequest("GET", "http://localhost:8080/api/users", data)
    req.Header = headers

    client := &http.Client{}
    resp, err := client.Do(req)
    // ...
}

```

`GET /api/users`

*Listar todos los usuarios*

Devuelve todos los usuarios registrados para el panel de administración (solo ADMIN).

> Example responses

> 200 Response

<h3 id="listarusuarios-responses">Responses</h3>

|Status|Meaning|Description|Schema|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|Usuarios obtenidos correctamente|Inline|
|401|[Unauthorized](https://tools.ietf.org/html/rfc7235#section-3.1)|Autenticación requerida o token inválido|Inline|
|403|[Forbidden](https://tools.ietf.org/html/rfc7231#section-6.5.3)|Acceso denegado (requiere rol ADMIN)|Inline|

<h3 id="listarusuarios-responseschema">Response Schema</h3>

Status Code **200**

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|*anonymous*|[[UserResponseDto](#schemauserresponsedto)]|false|none|[Información pública de un usuario]|
|» id|integer(int64)|false|read-only|ID del usuario|
|» nombre|string|false|none|Nombre completo del usuario|
|» email|string(email)|false|none|Correo electrónico del usuario|
|» rol|string|false|none|Rol del usuario en el sistema|
|» active|boolean|false|none|Indica si el usuario está activo|
|» createdAt|string(date-time)|false|none|Fecha y hora de creación de la cuenta|

#### Enumerated Values

|Property|Value|
|---|---|
|rol|ADMIN|
|rol|TECHNICIAN|
|rol|USER|

Status Code **401**

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|*anonymous*|[[UserResponseDto](#schemauserresponsedto)]|false|none|[Información pública de un usuario]|
|» id|integer(int64)|false|read-only|ID del usuario|
|» nombre|string|false|none|Nombre completo del usuario|
|» email|string(email)|false|none|Correo electrónico del usuario|
|» rol|string|false|none|Rol del usuario en el sistema|
|» active|boolean|false|none|Indica si el usuario está activo|
|» createdAt|string(date-time)|false|none|Fecha y hora de creación de la cuenta|

#### Enumerated Values

|Property|Value|
|---|---|
|rol|ADMIN|
|rol|TECHNICIAN|
|rol|USER|

Status Code **403**

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|*anonymous*|[[UserResponseDto](#schemauserresponsedto)]|false|none|[Información pública de un usuario]|
|» id|integer(int64)|false|read-only|ID del usuario|
|» nombre|string|false|none|Nombre completo del usuario|
|» email|string(email)|false|none|Correo electrónico del usuario|
|» rol|string|false|none|Rol del usuario en el sistema|
|» active|boolean|false|none|Indica si el usuario está activo|
|» createdAt|string(date-time)|false|none|Fecha y hora de creación de la cuenta|

#### Enumerated Values

|Property|Value|
|---|---|
|rol|ADMIN|
|rol|TECHNICIAN|
|rol|USER|

<aside class="warning">
To perform this operation, you must be authenticated by means of one of the following methods:
BearerAuth
</aside>

## crearUsuario

<a id="opIdcrearUsuario"></a>

> Code samples

```shell
# You can also use wget
curl -X POST http://localhost:8080/api/users \
  -H 'Content-Type: application/json' \
  -H 'Accept: */*' \
  -H 'Authorization: Bearer {access-token}'

```

```http
POST http://localhost:8080/api/users HTTP/1.1
Host: localhost:8080
Content-Type: application/json
Accept: */*

```

```javascript
const inputBody = '{
  "nombre": "Carlos Gómez",
  "email": "carlos@technova.com",
  "password": "Password123!",
  "rol": "TECHNICIAN"
}';
const headers = {
  'Content-Type':'application/json',
  'Accept':'*/*',
  'Authorization':'Bearer {access-token}'
};

fetch('http://localhost:8080/api/users',
{
  method: 'POST',
  body: inputBody,
  headers: headers
})
.then(function(res) {
    return res.json();
}).then(function(body) {
    console.log(body);
});

```

```ruby
require 'rest-client'
require 'json'

headers = {
  'Content-Type' => 'application/json',
  'Accept' => '*/*',
  'Authorization' => 'Bearer {access-token}'
}

result = RestClient.post 'http://localhost:8080/api/users',
  params: {
  }, headers: headers

p JSON.parse(result)

```

```python
import requests
headers = {
  'Content-Type': 'application/json',
  'Accept': '*/*',
  'Authorization': 'Bearer {access-token}'
}

r = requests.post('http://localhost:8080/api/users', headers = headers)

print(r.json())

```

```php
<?php

require 'vendor/autoload.php';

$headers = array(
    'Content-Type' => 'application/json',
    'Accept' => '*/*',
    'Authorization' => 'Bearer {access-token}',
);

$client = new \GuzzleHttp\Client();

// Define array of request body.
$request_body = array();

try {
    $response = $client->request('POST','http://localhost:8080/api/users', array(
        'headers' => $headers,
        'json' => $request_body,
       )
    );
    print_r($response->getBody()->getContents());
 }
 catch (\GuzzleHttp\Exception\BadResponseException $e) {
    // handle exception or api errors.
    print_r($e->getMessage());
 }

 // ...

```

```java
URL obj = new URL("http://localhost:8080/api/users");
HttpURLConnection con = (HttpURLConnection) obj.openConnection();
con.setRequestMethod("POST");
int responseCode = con.getResponseCode();
BufferedReader in = new BufferedReader(
    new InputStreamReader(con.getInputStream()));
String inputLine;
StringBuffer response = new StringBuffer();
while ((inputLine = in.readLine()) != null) {
    response.append(inputLine);
}
in.close();
System.out.println(response.toString());

```

```go
package main

import (
       "bytes"
       "net/http"
)

func main() {

    headers := map[string][]string{
        "Content-Type": []string{"application/json"},
        "Accept": []string{"*/*"},
        "Authorization": []string{"Bearer {access-token}"},
    }

    data := bytes.NewBuffer([]byte{jsonReq})
    req, err := http.NewRequest("POST", "http://localhost:8080/api/users", data)
    req.Header = headers

    client := &http.Client{}
    resp, err := client.Do(req)
    // ...
}

```

`POST /api/users`

*Crear usuario*

Permite a un administrador crear un usuario con rol USER, TECHNICIAN o ADMIN y registra el evento en auditoría.

> Body parameter

```json
{
  "nombre": "Carlos Gómez",
  "email": "carlos@technova.com",
  "password": "Password123!",
  "rol": "TECHNICIAN"
}
```

<h3 id="crearusuario-parameters">Parameters</h3>

|Name|In|Type|Required|Description|
|---|---|---|---|---|
|body|body|[CrearUsuarioAdminRequestDto](#schemacrearusuarioadminrequestdto)|true|none|

> Example responses

> 201 Response

<h3 id="crearusuario-responses">Responses</h3>

|Status|Meaning|Description|Schema|
|---|---|---|---|
|201|[Created](https://tools.ietf.org/html/rfc7231#section-6.3.2)|Usuario creado correctamente|[UserResponseDto](#schemauserresponsedto)|
|400|[Bad Request](https://tools.ietf.org/html/rfc7231#section-6.5.1)|Datos de entrada inválidos|[UserResponseDto](#schemauserresponsedto)|
|401|[Unauthorized](https://tools.ietf.org/html/rfc7235#section-3.1)|Autenticación requerida o token inválido|[UserResponseDto](#schemauserresponsedto)|
|403|[Forbidden](https://tools.ietf.org/html/rfc7231#section-6.5.3)|Acceso denegado (requiere rol ADMIN)|[UserResponseDto](#schemauserresponsedto)|
|409|[Conflict](https://tools.ietf.org/html/rfc7231#section-6.5.8)|El correo electrónico ya está registrado|[UserResponseDto](#schemauserresponsedto)|

<aside class="warning">
To perform this operation, you must be authenticated by means of one of the following methods:
BearerAuth
</aside>

## cambiarEstado

<a id="opIdcambiarEstado"></a>

> Code samples

```shell
# You can also use wget
curl -X PATCH http://localhost:8080/api/users/{id}/status \
  -H 'Content-Type: application/json' \
  -H 'Accept: */*' \
  -H 'Authorization: Bearer {access-token}'

```

```http
PATCH http://localhost:8080/api/users/{id}/status HTTP/1.1
Host: localhost:8080
Content-Type: application/json
Accept: */*

```

```javascript
const inputBody = '{
  "active": false
}';
const headers = {
  'Content-Type':'application/json',
  'Accept':'*/*',
  'Authorization':'Bearer {access-token}'
};

fetch('http://localhost:8080/api/users/{id}/status',
{
  method: 'PATCH',
  body: inputBody,
  headers: headers
})
.then(function(res) {
    return res.json();
}).then(function(body) {
    console.log(body);
});

```

```ruby
require 'rest-client'
require 'json'

headers = {
  'Content-Type' => 'application/json',
  'Accept' => '*/*',
  'Authorization' => 'Bearer {access-token}'
}

result = RestClient.patch 'http://localhost:8080/api/users/{id}/status',
  params: {
  }, headers: headers

p JSON.parse(result)

```

```python
import requests
headers = {
  'Content-Type': 'application/json',
  'Accept': '*/*',
  'Authorization': 'Bearer {access-token}'
}

r = requests.patch('http://localhost:8080/api/users/{id}/status', headers = headers)

print(r.json())

```

```php
<?php

require 'vendor/autoload.php';

$headers = array(
    'Content-Type' => 'application/json',
    'Accept' => '*/*',
    'Authorization' => 'Bearer {access-token}',
);

$client = new \GuzzleHttp\Client();

// Define array of request body.
$request_body = array();

try {
    $response = $client->request('PATCH','http://localhost:8080/api/users/{id}/status', array(
        'headers' => $headers,
        'json' => $request_body,
       )
    );
    print_r($response->getBody()->getContents());
 }
 catch (\GuzzleHttp\Exception\BadResponseException $e) {
    // handle exception or api errors.
    print_r($e->getMessage());
 }

 // ...

```

```java
URL obj = new URL("http://localhost:8080/api/users/{id}/status");
HttpURLConnection con = (HttpURLConnection) obj.openConnection();
con.setRequestMethod("PATCH");
int responseCode = con.getResponseCode();
BufferedReader in = new BufferedReader(
    new InputStreamReader(con.getInputStream()));
String inputLine;
StringBuffer response = new StringBuffer();
while ((inputLine = in.readLine()) != null) {
    response.append(inputLine);
}
in.close();
System.out.println(response.toString());

```

```go
package main

import (
       "bytes"
       "net/http"
)

func main() {

    headers := map[string][]string{
        "Content-Type": []string{"application/json"},
        "Accept": []string{"*/*"},
        "Authorization": []string{"Bearer {access-token}"},
    }

    data := bytes.NewBuffer([]byte{jsonReq})
    req, err := http.NewRequest("PATCH", "http://localhost:8080/api/users/{id}/status", data)
    req.Header = headers

    client := &http.Client{}
    resp, err := client.Do(req)
    // ...
}

```

`PATCH /api/users/{id}/status`

*Activar o desactivar usuario*

Cambia el estado activo/inactivo de otro usuario y registra el evento en auditoría (solo ADMIN).

> Body parameter

```json
{
  "active": false
}
```

<h3 id="cambiarestado-parameters">Parameters</h3>

|Name|In|Type|Required|Description|
|---|---|---|---|---|
|id|path|integer(int64)|true|ID del usuario a modificar|
|body|body|[CambiarEstadoUsuarioRequestDto](#schemacambiarestadousuariorequestdto)|true|none|

> Example responses

> 200 Response

<h3 id="cambiarestado-responses">Responses</h3>

|Status|Meaning|Description|Schema|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|Estado del usuario actualizado correctamente|[UserResponseDto](#schemauserresponsedto)|
|400|[Bad Request](https://tools.ietf.org/html/rfc7231#section-6.5.1)|Datos de entrada inválidos|[UserResponseDto](#schemauserresponsedto)|
|401|[Unauthorized](https://tools.ietf.org/html/rfc7235#section-3.1)|Autenticación requerida o token inválido|[UserResponseDto](#schemauserresponsedto)|
|403|[Forbidden](https://tools.ietf.org/html/rfc7231#section-6.5.3)|Acceso denegado (requiere rol ADMIN)|[UserResponseDto](#schemauserresponsedto)|
|404|[Not Found](https://tools.ietf.org/html/rfc7231#section-6.5.4)|Usuario no encontrado|[UserResponseDto](#schemauserresponsedto)|
|409|[Conflict](https://tools.ietf.org/html/rfc7231#section-6.5.8)|Un administrador no puede modificar el estado de su propia cuenta|[UserResponseDto](#schemauserresponsedto)|

<aside class="warning">
To perform this operation, you must be authenticated by means of one of the following methods:
BearerAuth
</aside>

## cambiarRol

<a id="opIdcambiarRol"></a>

> Code samples

```shell
# You can also use wget
curl -X PATCH http://localhost:8080/api/users/{id}/role \
  -H 'Content-Type: application/json' \
  -H 'Accept: */*' \
  -H 'Authorization: Bearer {access-token}'

```

```http
PATCH http://localhost:8080/api/users/{id}/role HTTP/1.1
Host: localhost:8080
Content-Type: application/json
Accept: */*

```

```javascript
const inputBody = '{
  "rol": "TECHNICIAN"
}';
const headers = {
  'Content-Type':'application/json',
  'Accept':'*/*',
  'Authorization':'Bearer {access-token}'
};

fetch('http://localhost:8080/api/users/{id}/role',
{
  method: 'PATCH',
  body: inputBody,
  headers: headers
})
.then(function(res) {
    return res.json();
}).then(function(body) {
    console.log(body);
});

```

```ruby
require 'rest-client'
require 'json'

headers = {
  'Content-Type' => 'application/json',
  'Accept' => '*/*',
  'Authorization' => 'Bearer {access-token}'
}

result = RestClient.patch 'http://localhost:8080/api/users/{id}/role',
  params: {
  }, headers: headers

p JSON.parse(result)

```

```python
import requests
headers = {
  'Content-Type': 'application/json',
  'Accept': '*/*',
  'Authorization': 'Bearer {access-token}'
}

r = requests.patch('http://localhost:8080/api/users/{id}/role', headers = headers)

print(r.json())

```

```php
<?php

require 'vendor/autoload.php';

$headers = array(
    'Content-Type' => 'application/json',
    'Accept' => '*/*',
    'Authorization' => 'Bearer {access-token}',
);

$client = new \GuzzleHttp\Client();

// Define array of request body.
$request_body = array();

try {
    $response = $client->request('PATCH','http://localhost:8080/api/users/{id}/role', array(
        'headers' => $headers,
        'json' => $request_body,
       )
    );
    print_r($response->getBody()->getContents());
 }
 catch (\GuzzleHttp\Exception\BadResponseException $e) {
    // handle exception or api errors.
    print_r($e->getMessage());
 }

 // ...

```

```java
URL obj = new URL("http://localhost:8080/api/users/{id}/role");
HttpURLConnection con = (HttpURLConnection) obj.openConnection();
con.setRequestMethod("PATCH");
int responseCode = con.getResponseCode();
BufferedReader in = new BufferedReader(
    new InputStreamReader(con.getInputStream()));
String inputLine;
StringBuffer response = new StringBuffer();
while ((inputLine = in.readLine()) != null) {
    response.append(inputLine);
}
in.close();
System.out.println(response.toString());

```

```go
package main

import (
       "bytes"
       "net/http"
)

func main() {

    headers := map[string][]string{
        "Content-Type": []string{"application/json"},
        "Accept": []string{"*/*"},
        "Authorization": []string{"Bearer {access-token}"},
    }

    data := bytes.NewBuffer([]byte{jsonReq})
    req, err := http.NewRequest("PATCH", "http://localhost:8080/api/users/{id}/role", data)
    req.Header = headers

    client := &http.Client{}
    resp, err := client.Do(req)
    // ...
}

```

`PATCH /api/users/{id}/role`

*Cambiar rol de un usuario*

Actualiza el rol de otro usuario y registra el cambio en auditoría (solo ADMIN).

> Body parameter

```json
{
  "rol": "TECHNICIAN"
}
```

<h3 id="cambiarrol-parameters">Parameters</h3>

|Name|In|Type|Required|Description|
|---|---|---|---|---|
|id|path|integer(int64)|true|ID del usuario a modificar|
|body|body|[CambiarRolRequestDto](#schemacambiarrolrequestdto)|true|none|

> Example responses

> 200 Response

<h3 id="cambiarrol-responses">Responses</h3>

|Status|Meaning|Description|Schema|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|Rol actualizado correctamente|[UserResponseDto](#schemauserresponsedto)|
|400|[Bad Request](https://tools.ietf.org/html/rfc7231#section-6.5.1)|Datos de entrada inválidos|[UserResponseDto](#schemauserresponsedto)|
|401|[Unauthorized](https://tools.ietf.org/html/rfc7235#section-3.1)|Autenticación requerida o token inválido|[UserResponseDto](#schemauserresponsedto)|
|403|[Forbidden](https://tools.ietf.org/html/rfc7231#section-6.5.3)|Acceso denegado (requiere rol ADMIN)|[UserResponseDto](#schemauserresponsedto)|
|404|[Not Found](https://tools.ietf.org/html/rfc7231#section-6.5.4)|Usuario no encontrado|[UserResponseDto](#schemauserresponsedto)|
|409|[Conflict](https://tools.ietf.org/html/rfc7231#section-6.5.8)|Un administrador no puede modificar su propio rol|[UserResponseDto](#schemauserresponsedto)|

<aside class="warning">
To perform this operation, you must be authenticated by means of one of the following methods:
BearerAuth
</aside>

## listarTecnicos

<a id="opIdlistarTecnicos"></a>

> Code samples

```shell
# You can also use wget
curl -X GET http://localhost:8080/api/users/technicians \
  -H 'Accept: */*' \
  -H 'Authorization: Bearer {access-token}'

```

```http
GET http://localhost:8080/api/users/technicians HTTP/1.1
Host: localhost:8080
Accept: */*

```

```javascript

const headers = {
  'Accept':'*/*',
  'Authorization':'Bearer {access-token}'
};

fetch('http://localhost:8080/api/users/technicians',
{
  method: 'GET',

  headers: headers
})
.then(function(res) {
    return res.json();
}).then(function(body) {
    console.log(body);
});

```

```ruby
require 'rest-client'
require 'json'

headers = {
  'Accept' => '*/*',
  'Authorization' => 'Bearer {access-token}'
}

result = RestClient.get 'http://localhost:8080/api/users/technicians',
  params: {
  }, headers: headers

p JSON.parse(result)

```

```python
import requests
headers = {
  'Accept': '*/*',
  'Authorization': 'Bearer {access-token}'
}

r = requests.get('http://localhost:8080/api/users/technicians', headers = headers)

print(r.json())

```

```php
<?php

require 'vendor/autoload.php';

$headers = array(
    'Accept' => '*/*',
    'Authorization' => 'Bearer {access-token}',
);

$client = new \GuzzleHttp\Client();

// Define array of request body.
$request_body = array();

try {
    $response = $client->request('GET','http://localhost:8080/api/users/technicians', array(
        'headers' => $headers,
        'json' => $request_body,
       )
    );
    print_r($response->getBody()->getContents());
 }
 catch (\GuzzleHttp\Exception\BadResponseException $e) {
    // handle exception or api errors.
    print_r($e->getMessage());
 }

 // ...

```

```java
URL obj = new URL("http://localhost:8080/api/users/technicians");
HttpURLConnection con = (HttpURLConnection) obj.openConnection();
con.setRequestMethod("GET");
int responseCode = con.getResponseCode();
BufferedReader in = new BufferedReader(
    new InputStreamReader(con.getInputStream()));
String inputLine;
StringBuffer response = new StringBuffer();
while ((inputLine = in.readLine()) != null) {
    response.append(inputLine);
}
in.close();
System.out.println(response.toString());

```

```go
package main

import (
       "bytes"
       "net/http"
)

func main() {

    headers := map[string][]string{
        "Accept": []string{"*/*"},
        "Authorization": []string{"Bearer {access-token}"},
    }

    data := bytes.NewBuffer([]byte{jsonReq})
    req, err := http.NewRequest("GET", "http://localhost:8080/api/users/technicians", data)
    req.Header = headers

    client := &http.Client{}
    resp, err := client.Do(req)
    // ...
}

```

`GET /api/users/technicians`

*Listar técnicos activos*

Devuelve los técnicos activos (solo ADMIN).

> Example responses

> 200 Response

<h3 id="listartecnicos-responses">Responses</h3>

|Status|Meaning|Description|Schema|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|Técnicos obtenidos correctamente|Inline|
|401|[Unauthorized](https://tools.ietf.org/html/rfc7235#section-3.1)|Autenticación requerida o token inválido|Inline|
|403|[Forbidden](https://tools.ietf.org/html/rfc7231#section-6.5.3)|Acceso denegado (requiere rol ADMIN)|Inline|

<h3 id="listartecnicos-responseschema">Response Schema</h3>

Status Code **200**

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|*anonymous*|[[UserResponseDto](#schemauserresponsedto)]|false|none|[Información pública de un usuario]|
|» id|integer(int64)|false|read-only|ID del usuario|
|» nombre|string|false|none|Nombre completo del usuario|
|» email|string(email)|false|none|Correo electrónico del usuario|
|» rol|string|false|none|Rol del usuario en el sistema|
|» active|boolean|false|none|Indica si el usuario está activo|
|» createdAt|string(date-time)|false|none|Fecha y hora de creación de la cuenta|

#### Enumerated Values

|Property|Value|
|---|---|
|rol|ADMIN|
|rol|TECHNICIAN|
|rol|USER|

Status Code **401**

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|*anonymous*|[[UserResponseDto](#schemauserresponsedto)]|false|none|[Información pública de un usuario]|
|» id|integer(int64)|false|read-only|ID del usuario|
|» nombre|string|false|none|Nombre completo del usuario|
|» email|string(email)|false|none|Correo electrónico del usuario|
|» rol|string|false|none|Rol del usuario en el sistema|
|» active|boolean|false|none|Indica si el usuario está activo|
|» createdAt|string(date-time)|false|none|Fecha y hora de creación de la cuenta|

#### Enumerated Values

|Property|Value|
|---|---|
|rol|ADMIN|
|rol|TECHNICIAN|
|rol|USER|

Status Code **403**

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|*anonymous*|[[UserResponseDto](#schemauserresponsedto)]|false|none|[Información pública de un usuario]|
|» id|integer(int64)|false|read-only|ID del usuario|
|» nombre|string|false|none|Nombre completo del usuario|
|» email|string(email)|false|none|Correo electrónico del usuario|
|» rol|string|false|none|Rol del usuario en el sistema|
|» active|boolean|false|none|Indica si el usuario está activo|
|» createdAt|string(date-time)|false|none|Fecha y hora de creación de la cuenta|

#### Enumerated Values

|Property|Value|
|---|---|
|rol|ADMIN|
|rol|TECHNICIAN|
|rol|USER|

<aside class="warning">
To perform this operation, you must be authenticated by means of one of the following methods:
BearerAuth
</aside>

## obtenerPerfilActual

<a id="opIdobtenerPerfilActual"></a>

> Code samples

```shell
# You can also use wget
curl -X GET http://localhost:8080/api/users/me \
  -H 'Accept: */*' \
  -H 'Authorization: Bearer {access-token}'

```

```http
GET http://localhost:8080/api/users/me HTTP/1.1
Host: localhost:8080
Accept: */*

```

```javascript

const headers = {
  'Accept':'*/*',
  'Authorization':'Bearer {access-token}'
};

fetch('http://localhost:8080/api/users/me',
{
  method: 'GET',

  headers: headers
})
.then(function(res) {
    return res.json();
}).then(function(body) {
    console.log(body);
});

```

```ruby
require 'rest-client'
require 'json'

headers = {
  'Accept' => '*/*',
  'Authorization' => 'Bearer {access-token}'
}

result = RestClient.get 'http://localhost:8080/api/users/me',
  params: {
  }, headers: headers

p JSON.parse(result)

```

```python
import requests
headers = {
  'Accept': '*/*',
  'Authorization': 'Bearer {access-token}'
}

r = requests.get('http://localhost:8080/api/users/me', headers = headers)

print(r.json())

```

```php
<?php

require 'vendor/autoload.php';

$headers = array(
    'Accept' => '*/*',
    'Authorization' => 'Bearer {access-token}',
);

$client = new \GuzzleHttp\Client();

// Define array of request body.
$request_body = array();

try {
    $response = $client->request('GET','http://localhost:8080/api/users/me', array(
        'headers' => $headers,
        'json' => $request_body,
       )
    );
    print_r($response->getBody()->getContents());
 }
 catch (\GuzzleHttp\Exception\BadResponseException $e) {
    // handle exception or api errors.
    print_r($e->getMessage());
 }

 // ...

```

```java
URL obj = new URL("http://localhost:8080/api/users/me");
HttpURLConnection con = (HttpURLConnection) obj.openConnection();
con.setRequestMethod("GET");
int responseCode = con.getResponseCode();
BufferedReader in = new BufferedReader(
    new InputStreamReader(con.getInputStream()));
String inputLine;
StringBuffer response = new StringBuffer();
while ((inputLine = in.readLine()) != null) {
    response.append(inputLine);
}
in.close();
System.out.println(response.toString());

```

```go
package main

import (
       "bytes"
       "net/http"
)

func main() {

    headers := map[string][]string{
        "Accept": []string{"*/*"},
        "Authorization": []string{"Bearer {access-token}"},
    }

    data := bytes.NewBuffer([]byte{jsonReq})
    req, err := http.NewRequest("GET", "http://localhost:8080/api/users/me", data)
    req.Header = headers

    client := &http.Client{}
    resp, err := client.Do(req)
    // ...
}

```

`GET /api/users/me`

*Consultar perfil propio*

Devuelve los datos del usuario autenticado.

> Example responses

> 200 Response

<h3 id="obtenerperfilactual-responses">Responses</h3>

|Status|Meaning|Description|Schema|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|Perfil obtenido correctamente|[UserResponseDto](#schemauserresponsedto)|
|401|[Unauthorized](https://tools.ietf.org/html/rfc7235#section-3.1)|Autenticación requerida o token inválido|[UserResponseDto](#schemauserresponsedto)|

<aside class="warning">
To perform this operation, you must be authenticated by means of one of the following methods:
BearerAuth
</aside>

<h1 id="flusso-api-technova-solutions-tickets">Tickets</h1>

Gestión de incidencias, filtros, paginación y ciclo de vida

## obtenerTicket

<a id="opIdobtenerTicket"></a>

> Code samples

```shell
# You can also use wget
curl -X GET http://localhost:8080/api/tickets/{id} \
  -H 'Accept: */*' \
  -H 'Authorization: Bearer {access-token}'

```

```http
GET http://localhost:8080/api/tickets/{id} HTTP/1.1
Host: localhost:8080
Accept: */*

```

```javascript

const headers = {
  'Accept':'*/*',
  'Authorization':'Bearer {access-token}'
};

fetch('http://localhost:8080/api/tickets/{id}',
{
  method: 'GET',

  headers: headers
})
.then(function(res) {
    return res.json();
}).then(function(body) {
    console.log(body);
});

```

```ruby
require 'rest-client'
require 'json'

headers = {
  'Accept' => '*/*',
  'Authorization' => 'Bearer {access-token}'
}

result = RestClient.get 'http://localhost:8080/api/tickets/{id}',
  params: {
  }, headers: headers

p JSON.parse(result)

```

```python
import requests
headers = {
  'Accept': '*/*',
  'Authorization': 'Bearer {access-token}'
}

r = requests.get('http://localhost:8080/api/tickets/{id}', headers = headers)

print(r.json())

```

```php
<?php

require 'vendor/autoload.php';

$headers = array(
    'Accept' => '*/*',
    'Authorization' => 'Bearer {access-token}',
);

$client = new \GuzzleHttp\Client();

// Define array of request body.
$request_body = array();

try {
    $response = $client->request('GET','http://localhost:8080/api/tickets/{id}', array(
        'headers' => $headers,
        'json' => $request_body,
       )
    );
    print_r($response->getBody()->getContents());
 }
 catch (\GuzzleHttp\Exception\BadResponseException $e) {
    // handle exception or api errors.
    print_r($e->getMessage());
 }

 // ...

```

```java
URL obj = new URL("http://localhost:8080/api/tickets/{id}");
HttpURLConnection con = (HttpURLConnection) obj.openConnection();
con.setRequestMethod("GET");
int responseCode = con.getResponseCode();
BufferedReader in = new BufferedReader(
    new InputStreamReader(con.getInputStream()));
String inputLine;
StringBuffer response = new StringBuffer();
while ((inputLine = in.readLine()) != null) {
    response.append(inputLine);
}
in.close();
System.out.println(response.toString());

```

```go
package main

import (
       "bytes"
       "net/http"
)

func main() {

    headers := map[string][]string{
        "Accept": []string{"*/*"},
        "Authorization": []string{"Bearer {access-token}"},
    }

    data := bytes.NewBuffer([]byte{jsonReq})
    req, err := http.NewRequest("GET", "http://localhost:8080/api/tickets/{id}", data)
    req.Header = headers

    client := &http.Client{}
    resp, err := client.Do(req)
    // ...
}

```

`GET /api/tickets/{id}`

*Consultar ticket*

Devuelve el detalle de un ticket si el usuario tiene acceso.

<h3 id="obtenerticket-parameters">Parameters</h3>

|Name|In|Type|Required|Description|
|---|---|---|---|---|
|id|path|integer(int64)|true|ID del ticket|

> Example responses

> 200 Response

<h3 id="obtenerticket-responses">Responses</h3>

|Status|Meaning|Description|Schema|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|Ticket obtenido correctamente|[TicketResponseDto](#schematicketresponsedto)|
|401|[Unauthorized](https://tools.ietf.org/html/rfc7235#section-3.1)|Autenticación requerida o token inválido|[TicketResponseDto](#schematicketresponsedto)|
|403|[Forbidden](https://tools.ietf.org/html/rfc7231#section-6.5.3)|Sin permisos para acceder al ticket|[TicketResponseDto](#schematicketresponsedto)|
|404|[Not Found](https://tools.ietf.org/html/rfc7231#section-6.5.4)|Ticket no encontrado|[TicketResponseDto](#schematicketresponsedto)|

<aside class="warning">
To perform this operation, you must be authenticated by means of one of the following methods:
BearerAuth
</aside>

## actualizarTicket

<a id="opIdactualizarTicket"></a>

> Code samples

```shell
# You can also use wget
curl -X PUT http://localhost:8080/api/tickets/{id} \
  -H 'Content-Type: application/json' \
  -H 'Accept: */*' \
  -H 'Authorization: Bearer {access-token}'

```

```http
PUT http://localhost:8080/api/tickets/{id} HTTP/1.1
Host: localhost:8080
Content-Type: application/json
Accept: */*

```

```javascript
const inputBody = '{
  "titulo": "No enciende el monitor",
  "descripcion": "El monitor de la oficina 204 no muestra imagen desde esta mañana",
  "categoria": "HARDWARE",
  "prioridad": "ALTA"
}';
const headers = {
  'Content-Type':'application/json',
  'Accept':'*/*',
  'Authorization':'Bearer {access-token}'
};

fetch('http://localhost:8080/api/tickets/{id}',
{
  method: 'PUT',
  body: inputBody,
  headers: headers
})
.then(function(res) {
    return res.json();
}).then(function(body) {
    console.log(body);
});

```

```ruby
require 'rest-client'
require 'json'

headers = {
  'Content-Type' => 'application/json',
  'Accept' => '*/*',
  'Authorization' => 'Bearer {access-token}'
}

result = RestClient.put 'http://localhost:8080/api/tickets/{id}',
  params: {
  }, headers: headers

p JSON.parse(result)

```

```python
import requests
headers = {
  'Content-Type': 'application/json',
  'Accept': '*/*',
  'Authorization': 'Bearer {access-token}'
}

r = requests.put('http://localhost:8080/api/tickets/{id}', headers = headers)

print(r.json())

```

```php
<?php

require 'vendor/autoload.php';

$headers = array(
    'Content-Type' => 'application/json',
    'Accept' => '*/*',
    'Authorization' => 'Bearer {access-token}',
);

$client = new \GuzzleHttp\Client();

// Define array of request body.
$request_body = array();

try {
    $response = $client->request('PUT','http://localhost:8080/api/tickets/{id}', array(
        'headers' => $headers,
        'json' => $request_body,
       )
    );
    print_r($response->getBody()->getContents());
 }
 catch (\GuzzleHttp\Exception\BadResponseException $e) {
    // handle exception or api errors.
    print_r($e->getMessage());
 }

 // ...

```

```java
URL obj = new URL("http://localhost:8080/api/tickets/{id}");
HttpURLConnection con = (HttpURLConnection) obj.openConnection();
con.setRequestMethod("PUT");
int responseCode = con.getResponseCode();
BufferedReader in = new BufferedReader(
    new InputStreamReader(con.getInputStream()));
String inputLine;
StringBuffer response = new StringBuffer();
while ((inputLine = in.readLine()) != null) {
    response.append(inputLine);
}
in.close();
System.out.println(response.toString());

```

```go
package main

import (
       "bytes"
       "net/http"
)

func main() {

    headers := map[string][]string{
        "Content-Type": []string{"application/json"},
        "Accept": []string{"*/*"},
        "Authorization": []string{"Bearer {access-token}"},
    }

    data := bytes.NewBuffer([]byte{jsonReq})
    req, err := http.NewRequest("PUT", "http://localhost:8080/api/tickets/{id}", data)
    req.Header = headers

    client := &http.Client{}
    resp, err := client.Do(req)
    // ...
}

```

`PUT /api/tickets/{id}`

*Actualizar ticket*

Permite al solicitante editar el ticket mientras siga ABIERTA y sin técnico asignado.

> Body parameter

```json
{
  "titulo": "No enciende el monitor",
  "descripcion": "El monitor de la oficina 204 no muestra imagen desde esta mañana",
  "categoria": "HARDWARE",
  "prioridad": "ALTA"
}
```

<h3 id="actualizarticket-parameters">Parameters</h3>

|Name|In|Type|Required|Description|
|---|---|---|---|---|
|id|path|integer(int64)|true|ID del ticket|
|body|body|[ActualizarTicketRequestDto](#schemaactualizarticketrequestdto)|true|none|

> Example responses

> 200 Response

<h3 id="actualizarticket-responses">Responses</h3>

|Status|Meaning|Description|Schema|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|Ticket actualizado correctamente|[TicketResponseDto](#schematicketresponsedto)|
|400|[Bad Request](https://tools.ietf.org/html/rfc7231#section-6.5.1)|Datos de entrada inválidos|[TicketResponseDto](#schematicketresponsedto)|
|401|[Unauthorized](https://tools.ietf.org/html/rfc7235#section-3.1)|Autenticación requerida o token inválido|[TicketResponseDto](#schematicketresponsedto)|
|403|[Forbidden](https://tools.ietf.org/html/rfc7231#section-6.5.3)|Solo el solicitante puede modificar el ticket|[TicketResponseDto](#schematicketresponsedto)|
|404|[Not Found](https://tools.ietf.org/html/rfc7231#section-6.5.4)|Ticket no encontrado|[TicketResponseDto](#schematicketresponsedto)|
|409|[Conflict](https://tools.ietf.org/html/rfc7231#section-6.5.8)|El ticket ya no se puede modificar|[TicketResponseDto](#schematicketresponsedto)|

<aside class="warning">
To perform this operation, you must be authenticated by means of one of the following methods:
BearerAuth
</aside>

## listarTickets

<a id="opIdlistarTickets"></a>

> Code samples

```shell
# You can also use wget
curl -X GET http://localhost:8080/api/tickets \
  -H 'Accept: */*' \
  -H 'Authorization: Bearer {access-token}'

```

```http
GET http://localhost:8080/api/tickets HTTP/1.1
Host: localhost:8080
Accept: */*

```

```javascript

const headers = {
  'Accept':'*/*',
  'Authorization':'Bearer {access-token}'
};

fetch('http://localhost:8080/api/tickets',
{
  method: 'GET',

  headers: headers
})
.then(function(res) {
    return res.json();
}).then(function(body) {
    console.log(body);
});

```

```ruby
require 'rest-client'
require 'json'

headers = {
  'Accept' => '*/*',
  'Authorization' => 'Bearer {access-token}'
}

result = RestClient.get 'http://localhost:8080/api/tickets',
  params: {
  }, headers: headers

p JSON.parse(result)

```

```python
import requests
headers = {
  'Accept': '*/*',
  'Authorization': 'Bearer {access-token}'
}

r = requests.get('http://localhost:8080/api/tickets', headers = headers)

print(r.json())

```

```php
<?php

require 'vendor/autoload.php';

$headers = array(
    'Accept' => '*/*',
    'Authorization' => 'Bearer {access-token}',
);

$client = new \GuzzleHttp\Client();

// Define array of request body.
$request_body = array();

try {
    $response = $client->request('GET','http://localhost:8080/api/tickets', array(
        'headers' => $headers,
        'json' => $request_body,
       )
    );
    print_r($response->getBody()->getContents());
 }
 catch (\GuzzleHttp\Exception\BadResponseException $e) {
    // handle exception or api errors.
    print_r($e->getMessage());
 }

 // ...

```

```java
URL obj = new URL("http://localhost:8080/api/tickets");
HttpURLConnection con = (HttpURLConnection) obj.openConnection();
con.setRequestMethod("GET");
int responseCode = con.getResponseCode();
BufferedReader in = new BufferedReader(
    new InputStreamReader(con.getInputStream()));
String inputLine;
StringBuffer response = new StringBuffer();
while ((inputLine = in.readLine()) != null) {
    response.append(inputLine);
}
in.close();
System.out.println(response.toString());

```

```go
package main

import (
       "bytes"
       "net/http"
)

func main() {

    headers := map[string][]string{
        "Accept": []string{"*/*"},
        "Authorization": []string{"Bearer {access-token}"},
    }

    data := bytes.NewBuffer([]byte{jsonReq})
    req, err := http.NewRequest("GET", "http://localhost:8080/api/tickets", data)
    req.Header = headers

    client := &http.Client{}
    resp, err := client.Do(req)
    // ...
}

```

`GET /api/tickets`

*Listar tickets*

Lista tickets paginados con búsqueda y filtros, según la visibilidad del rol autenticado.

<h3 id="listartickets-parameters">Parameters</h3>

|Name|In|Type|Required|Description|
|---|---|---|---|---|
|solicitanteId|query|integer(int64)|false|Filtrar por ID del solicitante (solo aplica para ADMIN)|
|tecnicoId|query|integer(int64)|false|Filtrar por ID del técnico asignado (solo aplica para ADMIN)|
|id|query|integer(int64)|false|Filtrar por ID del ticket|
|search|query|string|false|Texto a buscar|
|status|query|string|false|Filtrar por estado|
|priority|query|string|false|Filtrar por prioridad|
|category|query|string|false|Filtrar por categoría|
|page|query|integer(int32)|false|Número de página (base 0)|
|size|query|integer(int32)|false|Tamaño de página (1-100)|
|sort|query|string|false|Orden: campo,dirección. Campos: id, fechaCreacion, fechaActualizacion, prioridad, estado|

#### Enumerated Values

|Parameter|Value|
|---|---|
|status|ABIERTA|
|status|ASIGNADA|
|status|EN_PROCESO|
|status|RESUELTA|
|status|CERRADA|
|priority|BAJA|
|priority|MEDIA|
|priority|ALTA|
|priority|CRITICA|
|category|HARDWARE|
|category|SOFTWARE|
|category|REDES|
|category|ACCESOS|
|category|OTROS|

> Example responses

> 200 Response

<h3 id="listartickets-responses">Responses</h3>

|Status|Meaning|Description|Schema|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|Tickets obtenidos correctamente|[PaginaResponseDtoTicketResponseDto](#schemapaginaresponsedtoticketresponsedto)|
|400|[Bad Request](https://tools.ietf.org/html/rfc7231#section-6.5.1)|Filtros, paginación u ordenamiento inválidos|[PaginaResponseDtoTicketResponseDto](#schemapaginaresponsedtoticketresponsedto)|
|401|[Unauthorized](https://tools.ietf.org/html/rfc7235#section-3.1)|Autenticación requerida o token inválido|[PaginaResponseDtoTicketResponseDto](#schemapaginaresponsedtoticketresponsedto)|

<aside class="warning">
To perform this operation, you must be authenticated by means of one of the following methods:
BearerAuth
</aside>

## crearTicket

<a id="opIdcrearTicket"></a>

> Code samples

```shell
# You can also use wget
curl -X POST http://localhost:8080/api/tickets \
  -H 'Content-Type: application/json' \
  -H 'Accept: */*' \
  -H 'Authorization: Bearer {access-token}'

```

```http
POST http://localhost:8080/api/tickets HTTP/1.1
Host: localhost:8080
Content-Type: application/json
Accept: */*

```

```javascript
const inputBody = '{
  "titulo": "No enciende el monitor",
  "descripcion": "El monitor de la oficina 204 no muestra imagen desde esta mañana",
  "categoria": "HARDWARE",
  "prioridad": "ALTA"
}';
const headers = {
  'Content-Type':'application/json',
  'Accept':'*/*',
  'Authorization':'Bearer {access-token}'
};

fetch('http://localhost:8080/api/tickets',
{
  method: 'POST',
  body: inputBody,
  headers: headers
})
.then(function(res) {
    return res.json();
}).then(function(body) {
    console.log(body);
});

```

```ruby
require 'rest-client'
require 'json'

headers = {
  'Content-Type' => 'application/json',
  'Accept' => '*/*',
  'Authorization' => 'Bearer {access-token}'
}

result = RestClient.post 'http://localhost:8080/api/tickets',
  params: {
  }, headers: headers

p JSON.parse(result)

```

```python
import requests
headers = {
  'Content-Type': 'application/json',
  'Accept': '*/*',
  'Authorization': 'Bearer {access-token}'
}

r = requests.post('http://localhost:8080/api/tickets', headers = headers)

print(r.json())

```

```php
<?php

require 'vendor/autoload.php';

$headers = array(
    'Content-Type' => 'application/json',
    'Accept' => '*/*',
    'Authorization' => 'Bearer {access-token}',
);

$client = new \GuzzleHttp\Client();

// Define array of request body.
$request_body = array();

try {
    $response = $client->request('POST','http://localhost:8080/api/tickets', array(
        'headers' => $headers,
        'json' => $request_body,
       )
    );
    print_r($response->getBody()->getContents());
 }
 catch (\GuzzleHttp\Exception\BadResponseException $e) {
    // handle exception or api errors.
    print_r($e->getMessage());
 }

 // ...

```

```java
URL obj = new URL("http://localhost:8080/api/tickets");
HttpURLConnection con = (HttpURLConnection) obj.openConnection();
con.setRequestMethod("POST");
int responseCode = con.getResponseCode();
BufferedReader in = new BufferedReader(
    new InputStreamReader(con.getInputStream()));
String inputLine;
StringBuffer response = new StringBuffer();
while ((inputLine = in.readLine()) != null) {
    response.append(inputLine);
}
in.close();
System.out.println(response.toString());

```

```go
package main

import (
       "bytes"
       "net/http"
)

func main() {

    headers := map[string][]string{
        "Content-Type": []string{"application/json"},
        "Accept": []string{"*/*"},
        "Authorization": []string{"Bearer {access-token}"},
    }

    data := bytes.NewBuffer([]byte{jsonReq})
    req, err := http.NewRequest("POST", "http://localhost:8080/api/tickets", data)
    req.Header = headers

    client := &http.Client{}
    resp, err := client.Do(req)
    // ...
}

```

`POST /api/tickets`

*Crear ticket*

Crea una solicitud de soporte en estado ABIERTA.

> Body parameter

```json
{
  "titulo": "No enciende el monitor",
  "descripcion": "El monitor de la oficina 204 no muestra imagen desde esta mañana",
  "categoria": "HARDWARE",
  "prioridad": "ALTA"
}
```

<h3 id="crearticket-parameters">Parameters</h3>

|Name|In|Type|Required|Description|
|---|---|---|---|---|
|body|body|[CrearTicketRequestDto](#schemacrearticketrequestdto)|true|none|

> Example responses

> 201 Response

<h3 id="crearticket-responses">Responses</h3>

|Status|Meaning|Description|Schema|
|---|---|---|---|
|201|[Created](https://tools.ietf.org/html/rfc7231#section-6.3.2)|Ticket creado correctamente|[TicketResponseDto](#schematicketresponsedto)|
|400|[Bad Request](https://tools.ietf.org/html/rfc7231#section-6.5.1)|Datos de entrada inválidos|[TicketResponseDto](#schematicketresponsedto)|
|401|[Unauthorized](https://tools.ietf.org/html/rfc7235#section-3.1)|Autenticación requerida o token inválido|[TicketResponseDto](#schematicketresponsedto)|

<aside class="warning">
To perform this operation, you must be authenticated by means of one of the following methods:
BearerAuth
</aside>

## cambiarEstado_1

<a id="opIdcambiarEstado_1"></a>

> Code samples

```shell
# You can also use wget
curl -X PATCH http://localhost:8080/api/tickets/{id}/status \
  -H 'Content-Type: application/json' \
  -H 'Accept: */*' \
  -H 'Authorization: Bearer {access-token}'

```

```http
PATCH http://localhost:8080/api/tickets/{id}/status HTTP/1.1
Host: localhost:8080
Content-Type: application/json
Accept: */*

```

```javascript
const inputBody = '{
  "estado": "EN_PROCESO"
}';
const headers = {
  'Content-Type':'application/json',
  'Accept':'*/*',
  'Authorization':'Bearer {access-token}'
};

fetch('http://localhost:8080/api/tickets/{id}/status',
{
  method: 'PATCH',
  body: inputBody,
  headers: headers
})
.then(function(res) {
    return res.json();
}).then(function(body) {
    console.log(body);
});

```

```ruby
require 'rest-client'
require 'json'

headers = {
  'Content-Type' => 'application/json',
  'Accept' => '*/*',
  'Authorization' => 'Bearer {access-token}'
}

result = RestClient.patch 'http://localhost:8080/api/tickets/{id}/status',
  params: {
  }, headers: headers

p JSON.parse(result)

```

```python
import requests
headers = {
  'Content-Type': 'application/json',
  'Accept': '*/*',
  'Authorization': 'Bearer {access-token}'
}

r = requests.patch('http://localhost:8080/api/tickets/{id}/status', headers = headers)

print(r.json())

```

```php
<?php

require 'vendor/autoload.php';

$headers = array(
    'Content-Type' => 'application/json',
    'Accept' => '*/*',
    'Authorization' => 'Bearer {access-token}',
);

$client = new \GuzzleHttp\Client();

// Define array of request body.
$request_body = array();

try {
    $response = $client->request('PATCH','http://localhost:8080/api/tickets/{id}/status', array(
        'headers' => $headers,
        'json' => $request_body,
       )
    );
    print_r($response->getBody()->getContents());
 }
 catch (\GuzzleHttp\Exception\BadResponseException $e) {
    // handle exception or api errors.
    print_r($e->getMessage());
 }

 // ...

```

```java
URL obj = new URL("http://localhost:8080/api/tickets/{id}/status");
HttpURLConnection con = (HttpURLConnection) obj.openConnection();
con.setRequestMethod("PATCH");
int responseCode = con.getResponseCode();
BufferedReader in = new BufferedReader(
    new InputStreamReader(con.getInputStream()));
String inputLine;
StringBuffer response = new StringBuffer();
while ((inputLine = in.readLine()) != null) {
    response.append(inputLine);
}
in.close();
System.out.println(response.toString());

```

```go
package main

import (
       "bytes"
       "net/http"
)

func main() {

    headers := map[string][]string{
        "Content-Type": []string{"application/json"},
        "Accept": []string{"*/*"},
        "Authorization": []string{"Bearer {access-token}"},
    }

    data := bytes.NewBuffer([]byte{jsonReq})
    req, err := http.NewRequest("PATCH", "http://localhost:8080/api/tickets/{id}/status", data)
    req.Header = headers

    client := &http.Client{}
    resp, err := client.Do(req)
    // ...
}

```

`PATCH /api/tickets/{id}/status`

*Cambiar estado*

Cambia el estado del ticket respetando las transiciones y roles permitidos.

> Body parameter

```json
{
  "estado": "EN_PROCESO"
}
```

<h3 id="cambiarestado_1-parameters">Parameters</h3>

|Name|In|Type|Required|Description|
|---|---|---|---|---|
|id|path|integer(int64)|true|ID del ticket|
|body|body|[CambiarEstadoRequestDto](#schemacambiarestadorequestdto)|true|none|

> Example responses

> 200 Response

<h3 id="cambiarestado_1-responses">Responses</h3>

|Status|Meaning|Description|Schema|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|Estado actualizado correctamente|[TicketResponseDto](#schematicketresponsedto)|
|400|[Bad Request](https://tools.ietf.org/html/rfc7231#section-6.5.1)|Datos de entrada inválidos|[TicketResponseDto](#schematicketresponsedto)|
|401|[Unauthorized](https://tools.ietf.org/html/rfc7235#section-3.1)|Autenticación requerida o token inválido|[TicketResponseDto](#schematicketresponsedto)|
|403|[Forbidden](https://tools.ietf.org/html/rfc7231#section-6.5.3)|Sin permisos para realizar esta transición|[TicketResponseDto](#schematicketresponsedto)|
|404|[Not Found](https://tools.ietf.org/html/rfc7231#section-6.5.4)|Ticket no encontrado|[TicketResponseDto](#schematicketresponsedto)|
|409|[Conflict](https://tools.ietf.org/html/rfc7231#section-6.5.8)|Transición de estado no permitida|[TicketResponseDto](#schematicketresponsedto)|

<aside class="warning">
To perform this operation, you must be authenticated by means of one of the following methods:
BearerAuth
</aside>

## asignarTecnico

<a id="opIdasignarTecnico"></a>

> Code samples

```shell
# You can also use wget
curl -X PATCH http://localhost:8080/api/tickets/{id}/assign \
  -H 'Content-Type: application/json' \
  -H 'Accept: */*' \
  -H 'Authorization: Bearer {access-token}'

```

```http
PATCH http://localhost:8080/api/tickets/{id}/assign HTTP/1.1
Host: localhost:8080
Content-Type: application/json
Accept: */*

```

```javascript
const inputBody = '{
  "tecnicoId": 5
}';
const headers = {
  'Content-Type':'application/json',
  'Accept':'*/*',
  'Authorization':'Bearer {access-token}'
};

fetch('http://localhost:8080/api/tickets/{id}/assign',
{
  method: 'PATCH',
  body: inputBody,
  headers: headers
})
.then(function(res) {
    return res.json();
}).then(function(body) {
    console.log(body);
});

```

```ruby
require 'rest-client'
require 'json'

headers = {
  'Content-Type' => 'application/json',
  'Accept' => '*/*',
  'Authorization' => 'Bearer {access-token}'
}

result = RestClient.patch 'http://localhost:8080/api/tickets/{id}/assign',
  params: {
  }, headers: headers

p JSON.parse(result)

```

```python
import requests
headers = {
  'Content-Type': 'application/json',
  'Accept': '*/*',
  'Authorization': 'Bearer {access-token}'
}

r = requests.patch('http://localhost:8080/api/tickets/{id}/assign', headers = headers)

print(r.json())

```

```php
<?php

require 'vendor/autoload.php';

$headers = array(
    'Content-Type' => 'application/json',
    'Accept' => '*/*',
    'Authorization' => 'Bearer {access-token}',
);

$client = new \GuzzleHttp\Client();

// Define array of request body.
$request_body = array();

try {
    $response = $client->request('PATCH','http://localhost:8080/api/tickets/{id}/assign', array(
        'headers' => $headers,
        'json' => $request_body,
       )
    );
    print_r($response->getBody()->getContents());
 }
 catch (\GuzzleHttp\Exception\BadResponseException $e) {
    // handle exception or api errors.
    print_r($e->getMessage());
 }

 // ...

```

```java
URL obj = new URL("http://localhost:8080/api/tickets/{id}/assign");
HttpURLConnection con = (HttpURLConnection) obj.openConnection();
con.setRequestMethod("PATCH");
int responseCode = con.getResponseCode();
BufferedReader in = new BufferedReader(
    new InputStreamReader(con.getInputStream()));
String inputLine;
StringBuffer response = new StringBuffer();
while ((inputLine = in.readLine()) != null) {
    response.append(inputLine);
}
in.close();
System.out.println(response.toString());

```

```go
package main

import (
       "bytes"
       "net/http"
)

func main() {

    headers := map[string][]string{
        "Content-Type": []string{"application/json"},
        "Accept": []string{"*/*"},
        "Authorization": []string{"Bearer {access-token}"},
    }

    data := bytes.NewBuffer([]byte{jsonReq})
    req, err := http.NewRequest("PATCH", "http://localhost:8080/api/tickets/{id}/assign", data)
    req.Header = headers

    client := &http.Client{}
    resp, err := client.Do(req)
    // ...
}

```

`PATCH /api/tickets/{id}/assign`

*Asignar técnico*

Asigna o reasigna un técnico al ticket (solo ADMIN).

> Body parameter

```json
{
  "tecnicoId": 5
}
```

<h3 id="asignartecnico-parameters">Parameters</h3>

|Name|In|Type|Required|Description|
|---|---|---|---|---|
|id|path|integer(int64)|true|ID del ticket|
|body|body|[AsignarTecnicoRequestDto](#schemaasignartecnicorequestdto)|true|none|

> Example responses

> 200 Response

<h3 id="asignartecnico-responses">Responses</h3>

|Status|Meaning|Description|Schema|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|Técnico asignado correctamente|[TicketResponseDto](#schematicketresponsedto)|
|400|[Bad Request](https://tools.ietf.org/html/rfc7231#section-6.5.1)|Datos de entrada inválidos|[TicketResponseDto](#schematicketresponsedto)|
|401|[Unauthorized](https://tools.ietf.org/html/rfc7235#section-3.1)|Autenticación requerida o token inválido|[TicketResponseDto](#schematicketresponsedto)|
|403|[Forbidden](https://tools.ietf.org/html/rfc7231#section-6.5.3)|Acceso denegado (requiere rol ADMIN)|[TicketResponseDto](#schematicketresponsedto)|
|404|[Not Found](https://tools.ietf.org/html/rfc7231#section-6.5.4)|Ticket o técnico no encontrado|[TicketResponseDto](#schematicketresponsedto)|
|409|[Conflict](https://tools.ietf.org/html/rfc7231#section-6.5.8)|Estado del ticket no permitido o técnico no activo|[TicketResponseDto](#schematicketresponsedto)|

<aside class="warning">
To perform this operation, you must be authenticated by means of one of the following methods:
BearerAuth
</aside>

<h1 id="flusso-api-technova-solutions-autenticaci-n">Autenticación</h1>

Registro de usuarios e inicio de sesión con JWT

## registrar

<a id="opIdregistrar"></a>

> Code samples

```shell
# You can also use wget
curl -X POST http://localhost:8080/api/auth/register \
  -H 'Content-Type: application/json' \
  -H 'Accept: */*' \
  -H 'Authorization: Bearer {access-token}'

```

```http
POST http://localhost:8080/api/auth/register HTTP/1.1
Host: localhost:8080
Content-Type: application/json
Accept: */*

```

```javascript
const inputBody = '{
  "nombre": "Claire Redfield",
  "email": "claire@technova.com",
  "password": "Password123!"
}';
const headers = {
  'Content-Type':'application/json',
  'Accept':'*/*',
  'Authorization':'Bearer {access-token}'
};

fetch('http://localhost:8080/api/auth/register',
{
  method: 'POST',
  body: inputBody,
  headers: headers
})
.then(function(res) {
    return res.json();
}).then(function(body) {
    console.log(body);
});

```

```ruby
require 'rest-client'
require 'json'

headers = {
  'Content-Type' => 'application/json',
  'Accept' => '*/*',
  'Authorization' => 'Bearer {access-token}'
}

result = RestClient.post 'http://localhost:8080/api/auth/register',
  params: {
  }, headers: headers

p JSON.parse(result)

```

```python
import requests
headers = {
  'Content-Type': 'application/json',
  'Accept': '*/*',
  'Authorization': 'Bearer {access-token}'
}

r = requests.post('http://localhost:8080/api/auth/register', headers = headers)

print(r.json())

```

```php
<?php

require 'vendor/autoload.php';

$headers = array(
    'Content-Type' => 'application/json',
    'Accept' => '*/*',
    'Authorization' => 'Bearer {access-token}',
);

$client = new \GuzzleHttp\Client();

// Define array of request body.
$request_body = array();

try {
    $response = $client->request('POST','http://localhost:8080/api/auth/register', array(
        'headers' => $headers,
        'json' => $request_body,
       )
    );
    print_r($response->getBody()->getContents());
 }
 catch (\GuzzleHttp\Exception\BadResponseException $e) {
    // handle exception or api errors.
    print_r($e->getMessage());
 }

 // ...

```

```java
URL obj = new URL("http://localhost:8080/api/auth/register");
HttpURLConnection con = (HttpURLConnection) obj.openConnection();
con.setRequestMethod("POST");
int responseCode = con.getResponseCode();
BufferedReader in = new BufferedReader(
    new InputStreamReader(con.getInputStream()));
String inputLine;
StringBuffer response = new StringBuffer();
while ((inputLine = in.readLine()) != null) {
    response.append(inputLine);
}
in.close();
System.out.println(response.toString());

```

```go
package main

import (
       "bytes"
       "net/http"
)

func main() {

    headers := map[string][]string{
        "Content-Type": []string{"application/json"},
        "Accept": []string{"*/*"},
        "Authorization": []string{"Bearer {access-token}"},
    }

    data := bytes.NewBuffer([]byte{jsonReq})
    req, err := http.NewRequest("POST", "http://localhost:8080/api/auth/register", data)
    req.Header = headers

    client := &http.Client{}
    resp, err := client.Do(req)
    // ...
}

```

`POST /api/auth/register`

*Registrar usuario*

Crea una cuenta nueva con rol USER.

> Body parameter

```json
{
  "nombre": "Claire Redfield",
  "email": "claire@technova.com",
  "password": "Password123!"
}
```

<h3 id="registrar-parameters">Parameters</h3>

|Name|In|Type|Required|Description|
|---|---|---|---|---|
|body|body|[RegisterRequestDto](#schemaregisterrequestdto)|true|none|

> Example responses

> 201 Response

<h3 id="registrar-responses">Responses</h3>

|Status|Meaning|Description|Schema|
|---|---|---|---|
|201|[Created](https://tools.ietf.org/html/rfc7231#section-6.3.2)|Usuario registrado correctamente|[UserResponseDto](#schemauserresponsedto)|
|400|[Bad Request](https://tools.ietf.org/html/rfc7231#section-6.5.1)|Datos de entrada inválidos|[UserResponseDto](#schemauserresponsedto)|
|409|[Conflict](https://tools.ietf.org/html/rfc7231#section-6.5.8)|El correo electrónico ya está registrado|[UserResponseDto](#schemauserresponsedto)|

<aside class="warning">
To perform this operation, you must be authenticated by means of one of the following methods:
BearerAuth
</aside>

## login

<a id="opIdlogin"></a>

> Code samples

```shell
# You can also use wget
curl -X POST http://localhost:8080/api/auth/login \
  -H 'Content-Type: application/json' \
  -H 'Accept: */*' \
  -H 'Authorization: Bearer {access-token}'

```

```http
POST http://localhost:8080/api/auth/login HTTP/1.1
Host: localhost:8080
Content-Type: application/json
Accept: */*

```

```javascript
const inputBody = '{
  "email": "usuario@technova.com",
  "password": "Password123!"
}';
const headers = {
  'Content-Type':'application/json',
  'Accept':'*/*',
  'Authorization':'Bearer {access-token}'
};

fetch('http://localhost:8080/api/auth/login',
{
  method: 'POST',
  body: inputBody,
  headers: headers
})
.then(function(res) {
    return res.json();
}).then(function(body) {
    console.log(body);
});

```

```ruby
require 'rest-client'
require 'json'

headers = {
  'Content-Type' => 'application/json',
  'Accept' => '*/*',
  'Authorization' => 'Bearer {access-token}'
}

result = RestClient.post 'http://localhost:8080/api/auth/login',
  params: {
  }, headers: headers

p JSON.parse(result)

```

```python
import requests
headers = {
  'Content-Type': 'application/json',
  'Accept': '*/*',
  'Authorization': 'Bearer {access-token}'
}

r = requests.post('http://localhost:8080/api/auth/login', headers = headers)

print(r.json())

```

```php
<?php

require 'vendor/autoload.php';

$headers = array(
    'Content-Type' => 'application/json',
    'Accept' => '*/*',
    'Authorization' => 'Bearer {access-token}',
);

$client = new \GuzzleHttp\Client();

// Define array of request body.
$request_body = array();

try {
    $response = $client->request('POST','http://localhost:8080/api/auth/login', array(
        'headers' => $headers,
        'json' => $request_body,
       )
    );
    print_r($response->getBody()->getContents());
 }
 catch (\GuzzleHttp\Exception\BadResponseException $e) {
    // handle exception or api errors.
    print_r($e->getMessage());
 }

 // ...

```

```java
URL obj = new URL("http://localhost:8080/api/auth/login");
HttpURLConnection con = (HttpURLConnection) obj.openConnection();
con.setRequestMethod("POST");
int responseCode = con.getResponseCode();
BufferedReader in = new BufferedReader(
    new InputStreamReader(con.getInputStream()));
String inputLine;
StringBuffer response = new StringBuffer();
while ((inputLine = in.readLine()) != null) {
    response.append(inputLine);
}
in.close();
System.out.println(response.toString());

```

```go
package main

import (
       "bytes"
       "net/http"
)

func main() {

    headers := map[string][]string{
        "Content-Type": []string{"application/json"},
        "Accept": []string{"*/*"},
        "Authorization": []string{"Bearer {access-token}"},
    }

    data := bytes.NewBuffer([]byte{jsonReq})
    req, err := http.NewRequest("POST", "http://localhost:8080/api/auth/login", data)
    req.Header = headers

    client := &http.Client{}
    resp, err := client.Do(req)
    // ...
}

```

`POST /api/auth/login`

*Iniciar sesión*

Valida las credenciales y devuelve un token JWT.

> Body parameter

```json
{
  "email": "usuario@technova.com",
  "password": "Password123!"
}
```

<h3 id="login-parameters">Parameters</h3>

|Name|In|Type|Required|Description|
|---|---|---|---|---|
|body|body|[LoginRequestDto](#schemaloginrequestdto)|true|none|

> Example responses

> 200 Response

<h3 id="login-responses">Responses</h3>

|Status|Meaning|Description|Schema|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|Inicio de sesión correcto|[AuthResponseDto](#schemaauthresponsedto)|
|400|[Bad Request](https://tools.ietf.org/html/rfc7231#section-6.5.1)|Datos de entrada inválidos|[AuthResponseDto](#schemaauthresponsedto)|
|401|[Unauthorized](https://tools.ietf.org/html/rfc7235#section-3.1)|Credenciales inválidas|[AuthResponseDto](#schemaauthresponsedto)|

<aside class="warning">
To perform this operation, you must be authenticated by means of one of the following methods:
BearerAuth
</aside>

<h1 id="flusso-api-technova-solutions-historial-de-cambios">Historial de Cambios</h1>

Consulta cronológica de transiciones de estado de un ticket

## obtenerHistorial

<a id="opIdobtenerHistorial"></a>

> Code samples

```shell
# You can also use wget
curl -X GET http://localhost:8080/api/tickets/{ticketId}/history \
  -H 'Accept: */*' \
  -H 'Authorization: Bearer {access-token}'

```

```http
GET http://localhost:8080/api/tickets/{ticketId}/history HTTP/1.1
Host: localhost:8080
Accept: */*

```

```javascript

const headers = {
  'Accept':'*/*',
  'Authorization':'Bearer {access-token}'
};

fetch('http://localhost:8080/api/tickets/{ticketId}/history',
{
  method: 'GET',

  headers: headers
})
.then(function(res) {
    return res.json();
}).then(function(body) {
    console.log(body);
});

```

```ruby
require 'rest-client'
require 'json'

headers = {
  'Accept' => '*/*',
  'Authorization' => 'Bearer {access-token}'
}

result = RestClient.get 'http://localhost:8080/api/tickets/{ticketId}/history',
  params: {
  }, headers: headers

p JSON.parse(result)

```

```python
import requests
headers = {
  'Accept': '*/*',
  'Authorization': 'Bearer {access-token}'
}

r = requests.get('http://localhost:8080/api/tickets/{ticketId}/history', headers = headers)

print(r.json())

```

```php
<?php

require 'vendor/autoload.php';

$headers = array(
    'Accept' => '*/*',
    'Authorization' => 'Bearer {access-token}',
);

$client = new \GuzzleHttp\Client();

// Define array of request body.
$request_body = array();

try {
    $response = $client->request('GET','http://localhost:8080/api/tickets/{ticketId}/history', array(
        'headers' => $headers,
        'json' => $request_body,
       )
    );
    print_r($response->getBody()->getContents());
 }
 catch (\GuzzleHttp\Exception\BadResponseException $e) {
    // handle exception or api errors.
    print_r($e->getMessage());
 }

 // ...

```

```java
URL obj = new URL("http://localhost:8080/api/tickets/{ticketId}/history");
HttpURLConnection con = (HttpURLConnection) obj.openConnection();
con.setRequestMethod("GET");
int responseCode = con.getResponseCode();
BufferedReader in = new BufferedReader(
    new InputStreamReader(con.getInputStream()));
String inputLine;
StringBuffer response = new StringBuffer();
while ((inputLine = in.readLine()) != null) {
    response.append(inputLine);
}
in.close();
System.out.println(response.toString());

```

```go
package main

import (
       "bytes"
       "net/http"
)

func main() {

    headers := map[string][]string{
        "Accept": []string{"*/*"},
        "Authorization": []string{"Bearer {access-token}"},
    }

    data := bytes.NewBuffer([]byte{jsonReq})
    req, err := http.NewRequest("GET", "http://localhost:8080/api/tickets/{ticketId}/history", data)
    req.Header = headers

    client := &http.Client{}
    resp, err := client.Do(req)
    // ...
}

```

`GET /api/tickets/{ticketId}/history`

*Consultar historial*

Devuelve los cambios de estado del ticket en orden cronológico.

<h3 id="obtenerhistorial-parameters">Parameters</h3>

|Name|In|Type|Required|Description|
|---|---|---|---|---|
|ticketId|path|integer(int64)|true|ID del ticket|

> Example responses

> 200 Response

<h3 id="obtenerhistorial-responses">Responses</h3>

|Status|Meaning|Description|Schema|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|Historial obtenido correctamente|Inline|
|401|[Unauthorized](https://tools.ietf.org/html/rfc7235#section-3.1)|Autenticación requerida o token inválido|Inline|
|403|[Forbidden](https://tools.ietf.org/html/rfc7231#section-6.5.3)|Sin permisos para acceder al ticket|Inline|
|404|[Not Found](https://tools.ietf.org/html/rfc7231#section-6.5.4)|Ticket no encontrado|Inline|

<h3 id="obtenerhistorial-responseschema">Response Schema</h3>

Status Code **200**

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|*anonymous*|[[HistorialCambioResponseDto](#schemahistorialcambioresponsedto)]|false|none|[Registro de un cambio de estado de un ticket]|
|» id|integer(int64)|false|none|ID del registro de historial|
|» estadoAnterior|string|false|none|Estado del ticket antes del cambio|
|» estadoNuevo|string|false|none|Estado del ticket después del cambio|
|» nombreResponsable|string|false|none|Nombre del usuario que realizó el cambio|
|» fechaCambio|string(date-time)|false|none|Fecha y hora del cambio|

#### Enumerated Values

|Property|Value|
|---|---|
|estadoAnterior|ABIERTA|
|estadoAnterior|ASIGNADA|
|estadoAnterior|EN_PROCESO|
|estadoAnterior|RESUELTA|
|estadoAnterior|CERRADA|
|estadoNuevo|ABIERTA|
|estadoNuevo|ASIGNADA|
|estadoNuevo|EN_PROCESO|
|estadoNuevo|RESUELTA|
|estadoNuevo|CERRADA|

Status Code **401**

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|*anonymous*|[[HistorialCambioResponseDto](#schemahistorialcambioresponsedto)]|false|none|[Registro de un cambio de estado de un ticket]|
|» id|integer(int64)|false|none|ID del registro de historial|
|» estadoAnterior|string|false|none|Estado del ticket antes del cambio|
|» estadoNuevo|string|false|none|Estado del ticket después del cambio|
|» nombreResponsable|string|false|none|Nombre del usuario que realizó el cambio|
|» fechaCambio|string(date-time)|false|none|Fecha y hora del cambio|

#### Enumerated Values

|Property|Value|
|---|---|
|estadoAnterior|ABIERTA|
|estadoAnterior|ASIGNADA|
|estadoAnterior|EN_PROCESO|
|estadoAnterior|RESUELTA|
|estadoAnterior|CERRADA|
|estadoNuevo|ABIERTA|
|estadoNuevo|ASIGNADA|
|estadoNuevo|EN_PROCESO|
|estadoNuevo|RESUELTA|
|estadoNuevo|CERRADA|

Status Code **403**

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|*anonymous*|[[HistorialCambioResponseDto](#schemahistorialcambioresponsedto)]|false|none|[Registro de un cambio de estado de un ticket]|
|» id|integer(int64)|false|none|ID del registro de historial|
|» estadoAnterior|string|false|none|Estado del ticket antes del cambio|
|» estadoNuevo|string|false|none|Estado del ticket después del cambio|
|» nombreResponsable|string|false|none|Nombre del usuario que realizó el cambio|
|» fechaCambio|string(date-time)|false|none|Fecha y hora del cambio|

#### Enumerated Values

|Property|Value|
|---|---|
|estadoAnterior|ABIERTA|
|estadoAnterior|ASIGNADA|
|estadoAnterior|EN_PROCESO|
|estadoAnterior|RESUELTA|
|estadoAnterior|CERRADA|
|estadoNuevo|ABIERTA|
|estadoNuevo|ASIGNADA|
|estadoNuevo|EN_PROCESO|
|estadoNuevo|RESUELTA|
|estadoNuevo|CERRADA|

Status Code **404**

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|*anonymous*|[[HistorialCambioResponseDto](#schemahistorialcambioresponsedto)]|false|none|[Registro de un cambio de estado de un ticket]|
|» id|integer(int64)|false|none|ID del registro de historial|
|» estadoAnterior|string|false|none|Estado del ticket antes del cambio|
|» estadoNuevo|string|false|none|Estado del ticket después del cambio|
|» nombreResponsable|string|false|none|Nombre del usuario que realizó el cambio|
|» fechaCambio|string(date-time)|false|none|Fecha y hora del cambio|

#### Enumerated Values

|Property|Value|
|---|---|
|estadoAnterior|ABIERTA|
|estadoAnterior|ASIGNADA|
|estadoAnterior|EN_PROCESO|
|estadoAnterior|RESUELTA|
|estadoAnterior|CERRADA|
|estadoNuevo|ABIERTA|
|estadoNuevo|ASIGNADA|
|estadoNuevo|EN_PROCESO|
|estadoNuevo|RESUELTA|
|estadoNuevo|CERRADA|

<aside class="warning">
To perform this operation, you must be authenticated by means of one of the following methods:
BearerAuth
</aside>

# Schemas

<h2 id="tocS_ActualizarTicketRequestDto">ActualizarTicketRequestDto</h2>
<!-- backwards compatibility -->
<a id="schemaactualizarticketrequestdto"></a>
<a id="schema_ActualizarTicketRequestDto"></a>
<a id="tocSactualizarticketrequestdto"></a>
<a id="tocsactualizarticketrequestdto"></a>

```json
{
  "titulo": "No enciende el monitor",
  "descripcion": "El monitor de la oficina 204 no muestra imagen desde esta mañana",
  "categoria": "HARDWARE",
  "prioridad": "ALTA"
}

```

Datos para actualizar un ticket existente

### Properties

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|titulo|string|true|none|Título breve del problema|
|descripcion|string|true|none|Descripción detallada del problema|
|categoria|string|true|none|Categoría del ticket|
|prioridad|string|true|none|Prioridad del ticket|

#### Enumerated Values

|Property|Value|
|---|---|
|categoria|HARDWARE|
|categoria|SOFTWARE|
|categoria|REDES|
|categoria|ACCESOS|
|categoria|OTROS|
|prioridad|BAJA|
|prioridad|MEDIA|
|prioridad|ALTA|
|prioridad|CRITICA|

<h2 id="tocS_TicketResponseDto">TicketResponseDto</h2>
<!-- backwards compatibility -->
<a id="schematicketresponsedto"></a>
<a id="schema_TicketResponseDto"></a>
<a id="tocSticketresponsedto"></a>
<a id="tocsticketresponsedto"></a>

```json
{
  "id": 10,
  "titulo": "No enciende el monitor",
  "descripcion": "El monitor de la oficina 204 no muestra imagen",
  "categoria": "HARDWARE",
  "prioridad": "ALTA",
  "estado": "ABIERTA",
  "usuarioSolicitanteId": 3,
  "nombreSolicitante": "Ana Pérez",
  "tecnicoAsignadoId": 5,
  "nombreTecnico": "Carlos Gómez",
  "fechaResolucion": "2026-11-28T14:00:00",
  "fechaCreacion": "2026-11-28T10:00:00",
  "fechaActualizacion": "2026-11-28T12:30:00"
}

```

Información completa de un ticket de soporte

### Properties

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|id|integer(int64)|false|none|ID del ticket|
|titulo|string|false|none|Título del ticket|
|descripcion|string|false|none|Descripción del problema|
|categoria|string|false|none|Categoría del ticket|
|prioridad|string|false|none|Prioridad del ticket|
|estado|string|false|none|Estado actual del ticket|
|usuarioSolicitanteId|integer(int64)|false|none|ID del usuario que creó el ticket|
|nombreSolicitante|string|false|none|Nombre del usuario solicitante|
|tecnicoAsignadoId|integer,null(int64)|false|none|ID del técnico asignado (null si no hay técnico)|
|nombreTecnico|string,null|false|none|Nombre del técnico asignado (null si no hay técnico)|
|fechaResolucion|string,null(date-time)|false|none|Fecha y hora de resolución del ticket (null si aún no ha sido resuelto)|
|fechaCreacion|string(date-time)|false|none|Fecha y hora de creación del ticket|
|fechaActualizacion|string(date-time)|false|none|Fecha y hora de la última modificación|

#### Enumerated Values

|Property|Value|
|---|---|
|categoria|HARDWARE|
|categoria|SOFTWARE|
|categoria|REDES|
|categoria|ACCESOS|
|categoria|OTROS|
|prioridad|BAJA|
|prioridad|MEDIA|
|prioridad|ALTA|
|prioridad|CRITICA|
|estado|ABIERTA|
|estado|ASIGNADA|
|estado|EN_PROCESO|
|estado|RESUELTA|
|estado|CERRADA|

<h2 id="tocS_CrearUsuarioAdminRequestDto">CrearUsuarioAdminRequestDto</h2>
<!-- backwards compatibility -->
<a id="schemacrearusuarioadminrequestdto"></a>
<a id="schema_CrearUsuarioAdminRequestDto"></a>
<a id="tocScrearusuarioadminrequestdto"></a>
<a id="tocscrearusuarioadminrequestdto"></a>

```json
{
  "nombre": "Carlos Gómez",
  "email": "carlos@technova.com",
  "password": "Password123!",
  "rol": "TECHNICIAN"
}

```

Datos para que un administrador cree un nuevo usuario con rol específico

### Properties

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|nombre|string|true|none|Nombre completo del usuario|
|email|string(email)|true|none|Correo electrónico único|
|password|string|true|none|Contraseña inicial de acceso|
|rol|string|true|none|Rol asignado al usuario|

#### Enumerated Values

|Property|Value|
|---|---|
|rol|ADMIN|
|rol|TECHNICIAN|
|rol|USER|

<h2 id="tocS_UserResponseDto">UserResponseDto</h2>
<!-- backwards compatibility -->
<a id="schemauserresponsedto"></a>
<a id="schema_UserResponseDto"></a>
<a id="tocSuserresponsedto"></a>
<a id="tocsuserresponsedto"></a>

```json
{
  "id": 3,
  "nombre": "Ana Pérez",
  "email": "ana.perez@technova.com",
  "rol": "USER",
  "active": true,
  "createdAt": "2026-12-01T10:00:00"
}

```

Información pública de un usuario

### Properties

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|id|integer(int64)|false|read-only|ID del usuario|
|nombre|string|false|none|Nombre completo del usuario|
|email|string(email)|false|none|Correo electrónico del usuario|
|rol|string|false|none|Rol del usuario en el sistema|
|active|boolean|false|none|Indica si el usuario está activo|
|createdAt|string(date-time)|false|none|Fecha y hora de creación de la cuenta|

#### Enumerated Values

|Property|Value|
|---|---|
|rol|ADMIN|
|rol|TECHNICIAN|
|rol|USER|

<h2 id="tocS_CrearTicketRequestDto">CrearTicketRequestDto</h2>
<!-- backwards compatibility -->
<a id="schemacrearticketrequestdto"></a>
<a id="schema_CrearTicketRequestDto"></a>
<a id="tocScrearticketrequestdto"></a>
<a id="tocscrearticketrequestdto"></a>

```json
{
  "titulo": "No enciende el monitor",
  "descripcion": "El monitor de la oficina 204 no muestra imagen desde esta mañana",
  "categoria": "HARDWARE",
  "prioridad": "ALTA"
}

```

Datos para crear un ticket de soporte

### Properties

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|titulo|string|true|none|Título breve del problema|
|descripcion|string|true|none|Descripción detallada del problema|
|categoria|string|true|none|Categoría del ticket|
|prioridad|string|true|none|Prioridad del ticket|

#### Enumerated Values

|Property|Value|
|---|---|
|categoria|HARDWARE|
|categoria|SOFTWARE|
|categoria|REDES|
|categoria|ACCESOS|
|categoria|OTROS|
|prioridad|BAJA|
|prioridad|MEDIA|
|prioridad|ALTA|
|prioridad|CRITICA|

<h2 id="tocS_CommentRequestDto">CommentRequestDto</h2>
<!-- backwards compatibility -->
<a id="schemacommentrequestdto"></a>
<a id="schema_CommentRequestDto"></a>
<a id="tocScommentrequestdto"></a>
<a id="tocscommentrequestdto"></a>

```json
{
  "contenido": "Se reemplazó el cable de red"
}

```

Datos para crear un comentario en un ticket

### Properties

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|contenido|string|true|none|Texto del comentario|

<h2 id="tocS_CommentResponseDto">CommentResponseDto</h2>
<!-- backwards compatibility -->
<a id="schemacommentresponsedto"></a>
<a id="schema_CommentResponseDto"></a>
<a id="tocScommentresponsedto"></a>
<a id="tocscommentresponsedto"></a>

```json
{
  "id": 1,
  "contenido": "Se reemplazó el cable de red",
  "ticketId": 10,
  "autorId": 3,
  "autorNombre": "Ana Pérez",
  "fechaCreacion": "2026-11-28T10:15:30"
}

```

Comentario registrado en un ticket

### Properties

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|id|integer(int64)|false|read-only|ID del comentario|
|contenido|string|false|none|Texto del comentario|
|ticketId|integer(int64)|false|none|ID del ticket al que pertenece|
|autorId|integer(int64)|false|none|ID del usuario que escribió el comentario|
|autorNombre|string|false|none|Nombre del autor del comentario|
|fechaCreacion|string(date-time)|false|read-only|Fecha y hora de creación del comentario|

<h2 id="tocS_RegisterRequestDto">RegisterRequestDto</h2>
<!-- backwards compatibility -->
<a id="schemaregisterrequestdto"></a>
<a id="schema_RegisterRequestDto"></a>
<a id="tocSregisterrequestdto"></a>
<a id="tocsregisterrequestdto"></a>

```json
{
  "nombre": "Claire Redfield",
  "email": "claire@technova.com",
  "password": "Password123!"
}

```

Datos para registrar un nuevo usuario con rol USER

### Properties

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|nombre|string|true|none|Nombre completo del usuario|
|email|string(email)|true|none|Correo electrónico único|
|password|string|true|none|Contraseña de acceso. Debe incluir al menos una mayúscula, una minúscula, un número y un símbolo.|

<h2 id="tocS_LoginRequestDto">LoginRequestDto</h2>
<!-- backwards compatibility -->
<a id="schemaloginrequestdto"></a>
<a id="schema_LoginRequestDto"></a>
<a id="tocSloginrequestdto"></a>
<a id="tocsloginrequestdto"></a>

```json
{
  "email": "usuario@technova.com",
  "password": "Password123!"
}

```

Credenciales para iniciar sesión

### Properties

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|email|string(email)|true|none|Correo electrónico registrado|
|password|string|true|none|Contraseña del usuario|

<h2 id="tocS_AuthResponseDto">AuthResponseDto</h2>
<!-- backwards compatibility -->
<a id="schemaauthresponsedto"></a>
<a id="schema_AuthResponseDto"></a>
<a id="tocSauthresponsedto"></a>
<a id="tocsauthresponsedto"></a>

```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9...",
  "tokenType": "Bearer",
  "id": 3,
  "nombre": "Claire Redfield",
  "email": "claire@technova.com",
  "rol": "USER"
}

```

Respuesta de autenticación con token JWT y datos del usuario

### Properties

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|token|string|false|none|Token JWT para autenticar las siguientes peticiones|
|tokenType|string|false|none|Tipo de token|
|id|integer(int64)|false|none|ID del usuario autenticado|
|nombre|string|false|none|Nombre completo del usuario|
|email|string(email)|false|none|Correo electrónico del usuario|
|rol|string|false|none|Rol del usuario en el sistema|

#### Enumerated Values

|Property|Value|
|---|---|
|rol|ADMIN|
|rol|TECHNICIAN|
|rol|USER|

<h2 id="tocS_CambiarEstadoUsuarioRequestDto">CambiarEstadoUsuarioRequestDto</h2>
<!-- backwards compatibility -->
<a id="schemacambiarestadousuariorequestdto"></a>
<a id="schema_CambiarEstadoUsuarioRequestDto"></a>
<a id="tocScambiarestadousuariorequestdto"></a>
<a id="tocscambiarestadousuariorequestdto"></a>

```json
{
  "active": false
}

```

Datos para activar o desactivar la cuenta de un usuario

### Properties

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|active|boolean|true|none|Nuevo estado de la cuenta (true = activa, false = desactivada)|

<h2 id="tocS_CambiarRolRequestDto">CambiarRolRequestDto</h2>
<!-- backwards compatibility -->
<a id="schemacambiarrolrequestdto"></a>
<a id="schema_CambiarRolRequestDto"></a>
<a id="tocScambiarrolrequestdto"></a>
<a id="tocscambiarrolrequestdto"></a>

```json
{
  "rol": "TECHNICIAN"
}

```

Datos para actualizar el rol de un usuario

### Properties

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|rol|string|true|none|Nuevo rol a asignar|

#### Enumerated Values

|Property|Value|
|---|---|
|rol|ADMIN|
|rol|TECHNICIAN|
|rol|USER|

<h2 id="tocS_CambiarEstadoRequestDto">CambiarEstadoRequestDto</h2>
<!-- backwards compatibility -->
<a id="schemacambiarestadorequestdto"></a>
<a id="schema_CambiarEstadoRequestDto"></a>
<a id="tocScambiarestadorequestdto"></a>
<a id="tocscambiarestadorequestdto"></a>

```json
{
  "estado": "EN_PROCESO"
}

```

Datos para cambiar el estado de un ticket

### Properties

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|estado|string|true|none|Nuevo estado del ticket|

#### Enumerated Values

|Property|Value|
|---|---|
|estado|ABIERTA|
|estado|ASIGNADA|
|estado|EN_PROCESO|
|estado|RESUELTA|
|estado|CERRADA|

<h2 id="tocS_AsignarTecnicoRequestDto">AsignarTecnicoRequestDto</h2>
<!-- backwards compatibility -->
<a id="schemaasignartecnicorequestdto"></a>
<a id="schema_AsignarTecnicoRequestDto"></a>
<a id="tocSasignartecnicorequestdto"></a>
<a id="tocsasignartecnicorequestdto"></a>

```json
{
  "tecnicoId": 5
}

```

Datos para asignar un técnico a un ticket

### Properties

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|tecnicoId|integer(int64)|true|none|ID del usuario con rol TECHNICIAN que atenderá el ticket|

<h2 id="tocS_PaginaResponseDtoTicketResponseDto">PaginaResponseDtoTicketResponseDto</h2>
<!-- backwards compatibility -->
<a id="schemapaginaresponsedtoticketresponsedto"></a>
<a id="schema_PaginaResponseDtoTicketResponseDto"></a>
<a id="tocSpaginaresponsedtoticketresponsedto"></a>
<a id="tocspaginaresponsedtoticketresponsedto"></a>

```json
{
  "contenido": [
    {
      "id": 10,
      "titulo": "No enciende el monitor",
      "descripcion": "El monitor de la oficina 204 no muestra imagen",
      "categoria": "HARDWARE",
      "prioridad": "ALTA",
      "estado": "ABIERTA",
      "usuarioSolicitanteId": 3,
      "nombreSolicitante": "Ana Pérez",
      "tecnicoAsignadoId": 5,
      "nombreTecnico": "Carlos Gómez",
      "fechaResolucion": "2026-11-28T14:00:00",
      "fechaCreacion": "2026-11-28T10:00:00",
      "fechaActualizacion": "2026-11-28T12:30:00"
    }
  ],
  "pagina": 0,
  "tamanio": 10,
  "totalElementos": 25,
  "totalPaginas": 3
}

```

Contenedor genérico para respuestas paginadas

### Properties

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|contenido|[[TicketResponseDto](#schematicketresponsedto)]|false|none|Elementos de la página actual|
|pagina|integer(int32)|false|none|Número de página actual (base 0)|
|tamanio|integer(int32)|false|none|Cantidad de elementos por página|
|totalElementos|integer(int64)|false|none|Total de registros encontrados|
|totalPaginas|integer(int32)|false|none|Total de páginas disponibles|

<h2 id="tocS_HistorialCambioResponseDto">HistorialCambioResponseDto</h2>
<!-- backwards compatibility -->
<a id="schemahistorialcambioresponsedto"></a>
<a id="schema_HistorialCambioResponseDto"></a>
<a id="tocShistorialcambioresponsedto"></a>
<a id="tocshistorialcambioresponsedto"></a>

```json
{
  "id": 1,
  "estadoAnterior": "ABIERTA",
  "estadoNuevo": "ASIGNADA",
  "nombreResponsable": "Carlos Gómez",
  "fechaCambio": "2026-11-28T11:00:00"
}

```

Registro de un cambio de estado de un ticket

### Properties

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|id|integer(int64)|false|none|ID del registro de historial|
|estadoAnterior|string|false|none|Estado del ticket antes del cambio|
|estadoNuevo|string|false|none|Estado del ticket después del cambio|
|nombreResponsable|string|false|none|Nombre del usuario que realizó el cambio|
|fechaCambio|string(date-time)|false|none|Fecha y hora del cambio|

#### Enumerated Values

|Property|Value|
|---|---|
|estadoAnterior|ABIERTA|
|estadoAnterior|ASIGNADA|
|estadoAnterior|EN_PROCESO|
|estadoAnterior|RESUELTA|
|estadoAnterior|CERRADA|
|estadoNuevo|ABIERTA|
|estadoNuevo|ASIGNADA|
|estadoNuevo|EN_PROCESO|
|estadoNuevo|RESUELTA|
|estadoNuevo|CERRADA|

<h2 id="tocS_ResumenDashboardResponseDto">ResumenDashboardResponseDto</h2>
<!-- backwards compatibility -->
<a id="schemaresumendashboardresponsedto"></a>
<a id="schema_ResumenDashboardResponseDto"></a>
<a id="tocSresumendashboardresponsedto"></a>
<a id="tocsresumendashboardresponsedto"></a>

```json
{
  "fechaInicio": "2026-12-01",
  "fechaFin": "2026-12-05",
  "totalTickets": 25,
  "ticketsAbiertos": 5,
  "ticketsAsignados": 4,
  "ticketsEnProceso": 6,
  "ticketsResueltos": 3,
  "ticketsCerrados": 7
}

```

Resumen de indicadores de tickets para el dashboard

### Properties

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|fechaInicio|string,null(date)|false|none|Fecha inicial del rango aplicado (null si es histórico completo)|
|fechaFin|string,null(date)|false|none|Fecha final del rango aplicado (null si es histórico completo)|
|totalTickets|integer(int64)|false|none|Total de tickets visibles para el rol|
|ticketsAbiertos|integer(int64)|false|none|Cantidad en estado ABIERTA|
|ticketsAsignados|integer(int64)|false|none|Cantidad en estado ASIGNADA|
|ticketsEnProceso|integer(int64)|false|none|Cantidad en estado EN_PROCESO|
|ticketsResueltos|integer(int64)|false|none|Cantidad en estado RESUELTA|
|ticketsCerrados|integer(int64)|false|none|Cantidad en estado CERRADA|

<h2 id="tocS_EstadisticaTecnicoResponseDto">EstadisticaTecnicoResponseDto</h2>
<!-- backwards compatibility -->
<a id="schemaestadisticatecnicoresponsedto"></a>
<a id="schema_EstadisticaTecnicoResponseDto"></a>
<a id="tocSestadisticatecnicoresponsedto"></a>
<a id="tocsestadisticatecnicoresponsedto"></a>

```json
{
  "tecnicoId": 2,
  "nombreTecnico": "Carlos Méndez",
  "cantidadAsignados": 8,
  "cantidadResueltos": 6,
  "promedioHorasResolucion": 5.25
}

```

Métricas de desempeño individual por técnico

### Properties

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|tecnicoId|integer(int64)|false|none|ID del técnico|
|nombreTecnico|string|false|none|Nombre del técnico|
|cantidadAsignados|integer(int64)|false|none|Total de tickets asignados|
|cantidadResueltos|integer(int64)|false|none|Total de tickets resueltos o cerrados|
|promedioHorasResolucion|number(double)|false|none|Tiempo promedio de resolución en horas del técnico|

<h2 id="tocS_ReporteAvanzadoResponseDto">ReporteAvanzadoResponseDto</h2>
<!-- backwards compatibility -->
<a id="schemareporteavanzadoresponsedto"></a>
<a id="schema_ReporteAvanzadoResponseDto"></a>
<a id="tocSreporteavanzadoresponsedto"></a>
<a id="tocsreporteavanzadoresponsedto"></a>

```json
{
  "fechaInicio": "2026-12-01",
  "fechaFin": "2026-12-05",
  "promedioHorasResolucion": 4.5,
  "ticketsPorTecnico": [
    {
      "tecnicoId": 2,
      "nombreTecnico": "Carlos Méndez",
      "cantidadAsignados": 8,
      "cantidadResueltos": 6,
      "promedioHorasResolucion": 5.25
    }
  ],
  "resolucionSemanal": [
    {
      "dia": "Lun",
      "horas": 4.5
    }
  ]
}

```

Estadísticas avanzadas de resolución y carga por técnico

### Properties

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|fechaInicio|string,null(date)|false|none|Fecha inicial del rango aplicado (null si es histórico completo)|
|fechaFin|string,null(date)|false|none|Fecha final del rango aplicado (null si es histórico completo)|
|promedioHorasResolucion|number(double)|false|none|Tiempo promedio global de resolución en horas|
|ticketsPorTecnico|[[EstadisticaTecnicoResponseDto](#schemaestadisticatecnicoresponsedto)]|false|none|Desglose de tickets atendidos por cada técnico|
|resolucionSemanal|[[ResolucionDiariaResponseDto](#schemaresoluciondiariaresponsedto)]|false|none|Promedio de resolución por día de la semana actual (Lun-Dom)|

<h2 id="tocS_ResolucionDiariaResponseDto">ResolucionDiariaResponseDto</h2>
<!-- backwards compatibility -->
<a id="schemaresoluciondiariaresponsedto"></a>
<a id="schema_ResolucionDiariaResponseDto"></a>
<a id="tocSresoluciondiariaresponsedto"></a>
<a id="tocsresoluciondiariaresponsedto"></a>

```json
{
  "dia": "Lun",
  "horas": 4.5
}

```

Promedio de horas de resolución para un día de la semana

### Properties

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|dia|string|false|none|Día de la semana abreviado|
|horas|number(double)|false|none|Tiempo promedio de resolución en horas|

<h2 id="tocS_PaginaResponseDtoRegistroAuditoriaResponseDto">PaginaResponseDtoRegistroAuditoriaResponseDto</h2>
<!-- backwards compatibility -->
<a id="schemapaginaresponsedtoregistroauditoriaresponsedto"></a>
<a id="schema_PaginaResponseDtoRegistroAuditoriaResponseDto"></a>
<a id="tocSpaginaresponsedtoregistroauditoriaresponsedto"></a>
<a id="tocspaginaresponsedtoregistroauditoriaresponsedto"></a>

```json
{
  "contenido": [
    {
      "id": 1,
      "accion": "TICKET_ASIGNADO",
      "tipoEntidad": "TICKET",
      "entidadId": 10,
      "detalles": "Asignado a técnico: Carlos Méndez",
      "nombreResponsable": "Administrador Flusso",
      "fechaRegistro": "2019-08-24T14:15:22Z"
    }
  ],
  "pagina": 0,
  "tamanio": 10,
  "totalElementos": 25,
  "totalPaginas": 3
}

```

Contenedor genérico para respuestas paginadas

### Properties

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|contenido|[[RegistroAuditoriaResponseDto](#schemaregistroauditoriaresponsedto)]|false|none|Elementos de la página actual|
|pagina|integer(int32)|false|none|Número de página actual (base 0)|
|tamanio|integer(int32)|false|none|Cantidad de elementos por página|
|totalElementos|integer(int64)|false|none|Total de registros encontrados|
|totalPaginas|integer(int32)|false|none|Total de páginas disponibles|

<h2 id="tocS_RegistroAuditoriaResponseDto">RegistroAuditoriaResponseDto</h2>
<!-- backwards compatibility -->
<a id="schemaregistroauditoriaresponsedto"></a>
<a id="schema_RegistroAuditoriaResponseDto"></a>
<a id="tocSregistroauditoriaresponsedto"></a>
<a id="tocsregistroauditoriaresponsedto"></a>

```json
{
  "id": 1,
  "accion": "TICKET_ASIGNADO",
  "tipoEntidad": "TICKET",
  "entidadId": 10,
  "detalles": "Asignado a técnico: Carlos Méndez",
  "nombreResponsable": "Administrador Flusso",
  "fechaRegistro": "2019-08-24T14:15:22Z"
}

```

Registro de auditoría administrativa

### Properties

|Name|Type|Required|Restrictions|Description|
|---|---|---|---|---|
|id|integer(int64)|false|none|ID del registro de auditoría|
|accion|string|false|none|Acción ejecutada|
|tipoEntidad|string|false|none|Tipo de entidad afectada|
|entidadId|integer(int64)|false|none|ID de la entidad afectada|
|detalles|string|false|none|Detalle descriptivo de la operación|
|nombreResponsable|string|false|none|Usuario responsable de la operación|
|fechaRegistro|string(date-time)|false|none|Fecha y hora de la operación|

