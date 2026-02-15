# Weather App

Simppeli sääsovellus, joka hakee tämänhetkiset säätiedot OpenWeatherMapin API:sta.

### Mitä Retrofit tekee?

Retrofit on kirjasto joka helpottaa HTTP-kutsujen tekemistä. Tässä tapauksessa Retrofittiä käytetään API-kutsujen lähettämiseksi OpenWeatherille, kuin myös niiden vastaanottamiseksi. Retrofit palauttaa/muuntaa kutsut automaattisesti Kotlin-interfaceen sopiviksi.

### Miten JSON muutetaan dataluokiksi?

GSON:ia käytetään muuntamaan API:n lähettämä JSON dataluokaksi. GSON hoitaa tämän automaattisesti taustalla, kunhan dataluokka on määritelty oikein (eli dataluokan kentät vastaavat JSON:n avaimia).

### Miten coroutines toimii sovelluksessa?

Coroutinen avulla voidaan lähettää API-kutsuja ja vastaanottaa dataa, siten, että käyttöliittymä ei jäädy. Sovelluksessa coroutine näkyy viewModelScope.launch{}:ssa, josta lähetetään API-kutsut.

### Miten UI-tila toimii?

ViewModel hoitaa sovelluksen UI-tilan, Compose taas kuuntelee mahdollisia tilan muutoksia ja päivittyy vain tilan muuttuessa.

### Miten API-avain on tallennettu?

API-avain tallennetaan turvallisesti local.properties-tiedostoon, joka ei päädy GitHubiin. build.gradle.kts lukee avaimen ja luo BuildConfig-vakion avaimesta, jolloin koodi voi käyttää API-avainta. 

[Linkki videoon](https://youtube.com/shorts/8n9hkS1cQCA?feature=share)
