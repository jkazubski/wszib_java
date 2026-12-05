# Zarządzanie klientami

Prosta aplikacja w Spring Boot do dodawania, wyświetlania, edycji i usuwania klientów. Dane zapisują się w bazie H2 przez Spring Data JPA. Baza działa w pamięci, więc dane znikają po zatrzymaniu aplikacji.

## Uruchomienie

Projekt korzysta z JDK 21. Poniższa komenda uruchamia aplikację z katalogu projektu.

```bash
./mvnw spring-boot:run
```

Po starcie aplikacja działa pod adresem `http://localhost:8080`.

## Przykładowe zapytania

### GET - lista klientów

```bash
curl -i http://localhost:8080/clients
```

Na świeżej bazie odpowiedź to `200 OK` i pusta lista `[]`.

### POST - dodanie klienta

```bash
curl -i -X POST http://localhost:8080/clients \
  --json '{"firstName":"Ola","lastName":"Kowalska","email":"ola@example.com"}'
```

Odpowiedź to `201 Created` i dane nowego klienta z nadanym `id`. W następnych przykładach jest to `1`. Jeśli dostaniesz inne `id`, wpisz je w adresie.

### PUT - zmiana danych klienta

```bash
curl -i -X PUT http://localhost:8080/clients/1 \
  --json '{"firstName":"Ola","lastName":"Nowak","email":"ola.nowak@example.com"}'
```

Odpowiedź to `200 OK` i dane klienta po zmianie.

### DELETE - usunięcie klienta

```bash
curl -i -X DELETE http://localhost:8080/clients/1
```

Odpowiedź to `204 No Content`. Po ponownym `GET /clients` klienta nie będzie już na liście.

Jeśli klient o podanym `id` nie istnieje, `PUT` i `DELETE` zwracają `404 Not Found`.
