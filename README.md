# League of Legends Champions API

This project is a simple **Spring Boot REST API** designed to manage League of Legends champions.  
It demonstrates fundamental CRUD operations — Create, Read, Update, and Delete — using Java collections as a mock database.

---

## Overview

The **Champions API** allows users to:
- Retrieve all champions or a specific one by ID.
- Add one or multiple champions.
- Fully or partially update existing champions.
- Delete champions by ID.

Each champion contains the following attributes:
- **id** – Auto-generated unique identifier.  
- **name** – Champion’s name (e.g., “Ahri”).  
- **role** – Main role (e.g., “Assassin”, “Tank”, “Marksman”).  
- **difficulty** – Difficulty level (e.g., “Easy”, “Moderate”, “Hard”).  
- **region** – Origin region (e.g., “Ionia”, “Demacia”, “Noxus”).

---

## Technologies Used
- Java 17+
- Spring Boot
- Spring Web
- Postman (for testing)

---

## Endpoints

### 1. Get all champions
**GET** `/champions`  
Returns a list of all stored champions.

**Response example:**
```json
[
  {
    "id": "1",
    "name": "Ahri",
    "role": "Mage",
    "difficulty": "Moderate",
    "region": "Ionia"
  }
]
```

---

### 2. Get champion by ID
**GET** `/champions/{id}`

If the ID exists, returns the champion data.  
If not, returns:
```json
{
  "Status_Code": "204",
  "Name_Code": "No Content",
  "Message": "This champion ID does not exist"
}
```

---

### 3. Create a single champion
**POST** `/champions`

**Request body:**
```json
{
  "name": "Rengar",
  "role": "Assassin",
  "difficulty": "Hard",
  "region": "Ixtal"
}
```

**Response:**
```json
{
  "id": "1",
  "name": "Rengar",
  "role": "Assassin",
  "difficulty": "Hard",
  "region": "Ixtal"
}
```

---

### 4. Create multiple champions
**POST** `/championsList`

**Request body:**
```json
[
  {
    "name": "Yasuo",
    "role": "Fighter",
    "difficulty": "Moderate",
    "region": "Ionia"
  },
  {
    "name": "Garen",
    "role": "Tank",
    "difficulty": "Easy",
    "region": "Demacia"
  }
]
```

**Response example:**
```json
[
  {
    "id": "1",
    "name": "Yasuo",
    "role": "Fighter",
    "difficulty": "Moderate",
    "region": "Ionia"
  },
  {
    "id": "2",
    "name": "Garen",
    "role": "Tank",
    "difficulty": "Easy",
    "region": "Demacia"
  }
]
```

---

### 5. Update a champion (PUT)
**PUT** `/champions/{id}`  
Replaces all champion fields with new values.

**Request body:**
```json
{
  "name": "Ahri",
  "role": "Mage",
  "difficulty": "Moderate",
  "region": "Ionia"
}
```

---

### 6. Partially update a champion (PATCH)
**PATCH** `/champions/{id}`  
Allows updating specific fields without affecting others.

**Example request:**
```json
{
  "role": "Assassin"
}
```

---

### 7. Delete a champion
**DELETE** `/champions/{id}`

If the ID exists:
```json
{
  "Status_Code": "200",
  "Name_Code": "OK",
  "Message": "Champion successfully deleted"
}
```

If the ID does not exist:
```json
{
  "Status_Code": "204",
  "Name_Code": "No Content",
  "Message": "This champion ID does not exist"
}
```

---

## Testing with Postman

1. Run the Spring Boot application.  
2. Open **Postman**.  
3. Use the available endpoints (`/champions`, `/champions/{id}`, `/championsList`) to send requests.  
4. Make sure to set request type (GET, POST, PUT, PATCH, DELETE) and select **Body → raw → JSON** for POST/PUT/PATCH requests.

---

## Author
Developed by **Mateo**, for educational purposes in Spring Boot REST APIs.

