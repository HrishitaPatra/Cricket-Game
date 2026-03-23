# Cricket Game API

A Spring Boot application that simulates cricket matches with teams and players. This API allows you to create teams, players, matches, and simulate complete cricket games.

## Prerequisites

- Java 17 or higher
- MongoDB running on `localhost:27017`
- Postman (for testing)

## Running the Application

1. Make sure MongoDB is running on `localhost:27017`
2. Navigate to the `demo` directory
3. Run the application:
   ```bash
   ./gradlew bootRun
   ```
4. The application will start on `http://localhost:8080`

## Testing with Postman

### Step 1: Create a Team with Players

**Endpoint:** `POST http://localhost:8080/team/createWithPlayers`

**Headers:**
- `Content-Type: application/json`

**Body (JSON) - India:**
```json
{
  "teamName": "India",
  "players": [
    {"playerName": "Virat Kohli", "role": "batsman"},
    {"playerName": "Rohit Sharma", "role": "batsman"},
    {"playerName": "KL Rahul", "role": "batsman"},
    {"playerName": "Hardik Pandya", "role": "batsman"},
    {"playerName": "Ravindra Jadeja", "role": "bowler"},
    {"playerName": "Jasprit Bumrah", "role": "bowler"},
    {"playerName": "Mohammed Shami", "role": "bowler"},
    {"playerName": "Rishabh Pant", "role": "batsman"},
    {"playerName": "Shubman Gill", "role": "batsman"},
    {"playerName": "Kuldeep Yadav", "role": "bowler"},
    {"playerName": "Mohammed Siraj", "role": "bowler"}
  ]
}
```

**Body (JSON) - Australia:**
```json
{
  "teamName": "Australia",
  "players": [
    {"playerName": "David Warner", "role": "batsman"},
    {"playerName": "Steve Smith", "role": "batsman"},
    {"playerName": "Pat Cummins", "role": "bowler"},
    {"playerName": "Mitchell Starc", "role": "bowler"},
    {"playerName": "Glenn Maxwell", "role": "batsman"},
    {"playerName": "Alex Carey", "role": "batsman"},
    {"playerName": "Josh Hazlewood", "role": "bowler"},
    {"playerName": "Marnus Labuschagne", "role": "batsman"},
    {"playerName": "Travis Head", "role": "batsman"},
    {"playerName": "Adam Zampa", "role": "bowler"},
    {"playerName": "Marcus Stoinis", "role": "batsman"}
  ]
}
```

**Response:** You'll get the team ID as a string. **Save this ID!**

**Create both teams** (India and Australia) and save both `teamId` values.

---

### Step 2: Create a Match

**Endpoint:** `POST http://localhost:8080/match/create`

**Headers:**
- `Content-Type: application/json`

**Body (JSON):**
```json
{
  "teamAId": "YOUR_TEAM_A_ID_HERE",
  "teamBId": "YOUR_TEAM_B_ID_HERE",
  "overs": 20
}
```

Replace `YOUR_TEAM_A_ID_HERE` and `YOUR_TEAM_B_ID_HERE` with the actual team IDs from Step 1.

**Response:** You'll get a `matchId` string. **Save this ID!**

---

### Step 3: Play the Match

**Endpoint:** `POST http://localhost:8080/match/play/{matchId}`

Replace `{matchId}` with the actual match ID from Step 2.

**Example:** `POST http://localhost:8080/match/play/65f8a1b2c3d4e5f6a7b8c9d0`

**No body required for this request.**

This will simulate the entire match (both innings) and update player career statistics.

---

### Step 4: Get the Scorecard

**Endpoint:** `GET http://localhost:8080/match/{matchId}/scorecard`

Replace `{matchId}` with the actual match ID.

**Example:** `GET http://localhost:8080/match/65f8a1b2c3d4e5f6a7b8c9d0/scorecard`

**Response:** You'll get a detailed scorecard showing:
- Innings 1 and Innings 2 details
- Player-wise runs, balls faced, fours, sixes
- Team totals
- Match winner

---

## Additional Endpoints

### Get All Teams
**Endpoint:** `GET http://localhost:8080/team/all`

Returns a list of all teams in the database.

---

### Get Player by ID
**Endpoint:** `GET http://localhost:8080/players/get/{playerId}`

Replace `{playerId}` with the actual player ID.

---

### Create Individual Player
**Endpoint:** `POST http://localhost:8080/players/create`

**Body (JSON):**
```json
{
  "playerName": "MS Dhoni",
  "role": "batsman"
}
```

---

### Create Multiple Players
**Endpoint:** `POST http://localhost:8080/players/createMany`

**Body (JSON):**
```json
[
  {"playerName": "Player 1", "role": "batsman"},
  {"playerName": "Player 2", "role": "bowler"}
]
```

---

## Player Roles

Valid roles for players:
- `batsman`
- `bowler`
- `allRounder`

---

## Complete Workflow Example

1. **Create Team A** → Save `teamAId`
2. **Create Team B** → Save `teamBId`
3. **Create Match** using both team IDs → Save `matchId`
4. **Play Match** using `matchId`
5. **Get Scorecard** using `matchId` to see results

---

## Notes

- Each team must have exactly 11 players
- Match overs can be customized (e.g., 20 for T20, 50 for ODI)
- Once a match is played, it cannot be played again (status changes to completed)
- Player statistics are updated after each match

---

## Troubleshooting

- **MongoDB Connection Error:** Ensure MongoDB is running on `localhost:27017`
- **Match Already Ended Error:** You're trying to play a match that's already completed
- **Team/Player Not Found:** Verify the IDs you're using are correct

