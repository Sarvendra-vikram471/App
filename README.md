# Java MySQL Employee Manager

A Java command-line app for adding and viewing employees in MySQL.

## Run

```powershell
docker compose up -d mysql
docker compose run --rm javaapp
```

The app can add employees, list employees, and exit. Data persists in the `mysql_data` Docker volume.

## Stop

```powershell
docker compose down
```

Use `docker compose down -v` to also delete saved database data.
