# NBA Strijelci

Android aplikacija (Kotlin + Jetpack Compose) koja s javnog REST API-ja dohvaća
listu najboljih NBA strijelaca i prikazuje detalje za pojedinog igrača.

## Korišteni REST API

* **Repozitorij:** https://github.com/JonathanElazar/NBA-Players-API
* **Bazni URL:** `https://nba-players-api.vercel.app/`
* **HTTPS:** da
* **Autentifikacija / API ključ:** ne (API je javan)
* **Korišteni endpoint (GET):** `GET /players/top/pts/{amount}`
  – vraća JSON polje igrača poredanih po prosjeku poena silazno.

Primjer jednog objekta iz odgovora:

```json
{
  "Player_ID": 893,
  "Name": "Michael Jordan",
  "Position": "['Guard', 'Forward']",
  "Debut": 1985,
  "Final": 2003,
  "Height": 78,
  "Weight": 198.0,
  "Birthday": "February 17, 1963",
  "School": "['UNC']",
  "HOF": true,
  "Active": false,
  "G": 1072,
  "PTS": 30.1,
  "TRB": 6.2,
  "AST": 5.3,
  "FG%": 49.7,
  "FG3%": 32.7,
  "FT%": 83.5,
  "eFG%": 50.9,
  "PER": 27.9,
  "WS": 214.0,
  "Image_URL": "https://cdn.nba.com/headshots/nba/latest/1040x760/893.png"
}
```

## Ekrani

1. **Popis igrača** (`PlayersScreen`) – `LazyColumn` s karticama; svaka kartica
   prikazuje **ime** i **prosjek poena po utakmici**. Dodir otvara detalje.
2. **Detalji igrača** (`PlayerDetailScreen`) – prikazuje **sve** atribute
   dohvaćene za odabranog igrača. Ima gumb *Natrag na popis*, strelicu u gornjoj
   traci i podržava sistemski gumb Natrag.