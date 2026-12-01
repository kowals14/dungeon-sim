
# DungeonSim

A dungeon crawler simulator built on Spring Boot and PostgreSQL, with a Godot client. Users authenticate through GitHub OAuth using the Device Flow.

This is a hobby project I built to learn Spring. Some architectural choices were made for learning rather than practicality, but it gave me hands-on experience with the framework's core concepts.

> **Status:** Work in progress. This repo is a snapshot of what I've built so far.

## Features

**Authentication**
- Stateless authentication using GitHub access tokens obtained through OAuth Device Flow, which suits a desktop game client with no browser redirect
- A custom Spring Security filter validates each bearer token against the GitHub API
- Users are created automatically on first login

**Turn-based tactical combat**
- Grid-based rooms where the player and NPCs act in turn order
- Three actions: move, attack, and pass
- Opposed-roll combat: weapon hit die + Strength against a d20 + Defense, with a separate damage die on a hit
- Weapon types (melee, ranged, magic) with different attack ranges
- Line-of-sight checks using Bresenham's line algorithm, so obstacles block both movement and attacks
- Speed-limited movement with path validation

**Enemy AI**
- NPCs attack when adjacent to the player
- They chase the player when within sight range and unobstructed
- Otherwise they wander randomly, or pass if boxed in

**Procedural dungeon generation**
- Five dungeon tiers (Novice to Legendary), each with its own room count range and weighted mix of room difficulties
- Six room tiers (Tutorial to Boss) with scaling room dimensions
- A spawn table maps room difficulty to enemy tiers (Easy to Boss), with weighted placement of enemies in the room
- Enemies are built from database-stored character templates, so content is data-driven

**Server-side design**
- Server-authoritative game logic: turn order, actor ownership, and positions are validated on every action
- Dungeon, room, round, and character state persisted with JPA/Hibernate on PostgreSQL
- Room population is rebuilt from tile data when a dungeon is loaded
- DTOs and mappers keep the API separate from the entities
- Each response includes an action log so the client can replay what happened
- Database seeder for weapons (~20) and enemy templates across several species and classes

## Tech Stack

- **Language:** Java 25
- **Framework:** Spring Boot 4.0.3 (Spring Web, Spring Security, Spring Data JPA)
- **Database:** PostgreSQL
- **Authentication:** GitHub OAuth (Device Flow)
- **Client:** Godot

## How It Works

1. The client signs the user in with GitHub using Device Flow and receives an access token.
2. The client sends that token as a bearer token with every request.
3. The backend verifies the token against the GitHub API and creates the user on first login.
4. The client creates a dungeon and submits actions (move, attack, pass).
5. The server validates each action, resolves it, runs the NPC turns, and returns the updated dungeon state along with a log of what happened.

## Roadmap

- Use the authenticated user instead of passing `userId` in requests
- Player classes and progression
- Tile surface effects (wet, on fire)
- Automated tests
