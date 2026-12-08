# PieceKeeper

Internal warehouse and production system (LIA project).

## Structure
- `frontend/` - React + Vite
- `gateway/` - API Gateway (Spring Boot)
- `services/inventory/` - Inventory Service (Spring Boot)

## Prerequisites
- [Git](https://git-scm.com/) (or download the repository as a ZIP from GitHub)
- [Docker Desktop](https://www.docker.com/products/docker-desktop/), running

The commands below work in any terminal (Git Bash, PowerShell, cmd or macOS/Linux terminal) unless noted.

## Getting started
1. Clone the repository and open a terminal in the project folder:
    `git clone https://github.com/ClassicWorks/PieceKeeper.git`
2. Create your own `.env` file from the example, then fill in the values:
    - Git Bash / macOS / Linux: `cp .env.example .env`
    - PowerShell: `Copy-Item .env.example .env`
    - cmd: `copy .env.example .env`
3. Start the database: `docker compose up -d`
4. Check that it is running: `docker compose ps` (status should be "healthy)

More instructions will be added as the services are set up.

## Useful commands
- Stop the database: `docker compose down` (data is kept)
- Reset the database: `docker compose down -v` (deletes all data)
- Show database logs: `docker compose logs inventory-db`