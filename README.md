# OpenAQ Air Quality Monitor - Android Client

Tämä on edistyneen mobiiliohjelmointikurssin harjoitustyö, joka toimii asiakassovelluksena itse rakennetulle ilmanlaatua seuraavalle taustajärjestelmälle (FastAPI + MySQL). Sovelluksen avulla käyttäjä voi tarkastella ajantasaisia ilmanlaatumittauksia valituilta mittausasemilta.

Tekoälyä on käytetty sovelluksen teknisen toteutuksen suunnittelussa ja kansiorakenteen muotoilussa. Tekoälyä on myös käytetty tämän README:n suunnittelussa.

---

## Ominaisuudet

* Ulkoisen datan hyödyntäminen: Sovellus tekee HTTP GET -pyyntöjä paikalliseen FastAPI-rajapintaan ja hakee sieltä ilmanlaatudataa.
* Datan jalostaminen & suodatus: Sovellus ei kuormita käyttäjää pitkillä raakadata-listoilla. Se ryhmittelee mittaukset parametreittain (esim. PM10, NO2) ja suodattaa näkyviin vain kaikkein tuoreimman mittausarvon kullekin saasteelle dynaamisesti.
* Dynaaminen paikannus: Sovellus kääntää taustajärjestelmän numeeriset mittauspisteiden tunnukset (ID:t) selkeiksi kaupunkien nimiksi ja näyttää ne käyttöliittymän otsikossa.
* Kustomoidut komponentit: Käyttöliittymä on rakennettu Jetpack Composella. Mittaustiedot näytetään kustomoiduissa korteissa, joissa on dynaaminen, saastekohtainen värikoodaus.
* Virheidenhallinta: Sovellus tunnistaa verkkoyhteysvirheet sekä tyhjät vastaukset ja näyttää käyttäjälle selkeät virheilmoitukset kaatumisen sijaan.
* Asynkroninen toiminta: Verkkokyselyt ajetaan asynkronisesti taustalla Kotlin Coroutines -kirjaston avulla, mikä pitää käyttöliittymän sulavana.

---

## Tekninen pino & kirjastot

Sovelluksessa käytetään modernia Android-kehityksen teknologiapinoa:

* Jetpack Compose: Järjestelmän käyttöliittymä.
* Retrofit & OkHttp: HTTP-tietoliikenne ja API-integraatio.
* Gson Converter: JSON-datan automaattinen deserialisointi Kotlin-tietoluokiksi.
* Dagger Hilt: Dependency Injection, joka helpottaa testaamista ja parantaa modulaarisuutta.
* Kotlin Coroutines (Flow/State): Asynkroninen ohjelmointi ja tilanhallinta.
* MVVM (Model-View-ViewModel): Arkkitehtuuri- ja tilanhallintamalli.

---

## Arkkitehtuuri

Sovelluksen koodi on jaettu selkeisiin moduuleihin ja kerroksiin parhaan testattavuuden ja ylläpidettävyyden takaamiseksi.

---

## Käyttöönotto

### 1. Backendin käynnistys
Varmista, että FastAPI-backendisi ja MySQL-tietokantasi pyörivät taustalla osoitteessa:
`http://localhost:8000`

### 2. Android-emulaattorin verkkoasetukset
Koska Android-emulaattori pyörii omassa virtuaaliympäristössään, se viittaa tietokoneen localhostiin osoitteella `10.0.2.2`. Tämä on valmiiksi konfiguroitu sovelluksen AirQualityApi.kt -tiedostoon.

### 3. Avaa projekti Android Studiossa
Synkronoi Gradle-tiedostot ja valitse haluamasi emulaattori. 
