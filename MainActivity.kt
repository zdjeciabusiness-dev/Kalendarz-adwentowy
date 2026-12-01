package pl.weekend.adwentowy

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.json.JSONObject
import org.json.JSONArray
import java.time.LocalDate

private val Forest = Color(0xFF174B3A)
private val Pine = Color(0xFF23634A)
private val Cream = Color(0xFFFFF8E9)
private val Gold = Color(0xFFE0B65A)
private val Red = Color(0xFFB63D3D)
private val Ink = Color(0xFF24332D)

private val tasks = listOf(
        "Uśmiechnij się życzliwie do trzech osób, z którymi naturalnie skrzyżują się Twoje drogi. Bez oczekiwania na reakcję.",
        "Zamień z kimś z klasy lub pracy dwa zdania poza absolutnym minimum. Wystarczy zwykłe „jak minął dzień?”.",
        "Zapytaj koleżankę lub znajomą o jedną rzecz związaną z lekcjami, pracą albo wspólnym tematem.",
        "Przećwicz na kartce trzy naturalne sposoby rozpoczęcia rozmowy: o miejscu, sytuacji i wspólnym zainteresowaniu.",
        "Przez jedną krótką rozmowę skup się na słuchaniu: nie przerywaj i zadaj jedno pytanie uzupełniające.",
        "Napisz w notatkach przykładową pierwszą wiadomość do osoby, która Ci się podoba. Ma być krótka, konkretna i bez presji.",
        "Powiedz komuś szczery, niewielki komplement dotyczący umiejętności, pomysłu lub wyboru. Nie komentuj ciała.",
        "Zadaj komuś otwarte pytanie, na które nie da się odpowiedzieć wyłącznie „tak” lub „nie”.",
        "Zainicjuj krótką rozmowę z osobą, z którą zwykle tylko się mijasz. Wystarczy jedno pytanie i odpowiedź.",
        "Przygotuj trzy tematy awaryjne do rozmowy: film/serial, muzyka i plany na najbliższy weekend.",
        "Przez cały dzień ćwicz kontakt wzrokowy w naturalnych momentach rozmowy. Nie wpatruj się i nie wymuszaj go.",
        "Zamiast odpowiadać tylko „spoko”, rozwiń jedną odpowiedź o dodatkowe zdanie i szczegół.",
        "Zapytaj kogoś o polecenie: piosenkę, film, książkę, miejsce albo aplikację. Potem dopytaj, dlaczego ją poleca.",
        "Przećwicz na głos 30-sekundowe przedstawienie siebie: czym się interesujesz i co ostatnio Cię wciągnęło.",
        "Jeśli pojawi się naturalna okazja, dołącz do rozmowy grupowej jednym komentarzem lub pytaniem. Nie musisz przejmować rozmowy.",
        "Napisz dwie wersje wiadomości po poznaniu kogoś: jedną zbyt sztywną, drugą naturalną. Wybierz tę drugą i wyjaśnij dlaczego.",
        "Zauważ dziś jedną okazję do rozmowy i skorzystaj z niej, zamiast automatycznie sięgać po telefon.",
        "Zapytaj znajomą osobę, jak minęło jej ostatnie ważne wydarzenie, o którym wcześniej wspominała.",
        "Przećwicz przyjmowanie komplementu: odpowiedz po prostu „dzięki, miło mi”, bez umniejszania sobie.",
        "Zrób mały trening asertywności: wyraź własną opinię w rozmowie, nawet jeśli jest inna niż zdanie rozmówcy.",
        "Opowiedz komuś krótką, zabawną lub ciekawą historię z ostatnich dni. Nie musi być idealnie opowiedziana.",
        "Przygotuj odpowiedź na pytanie „co lubisz robić po szkole/pracy?” tak, żeby pokazywała Twoje zainteresowania.",
        "Zapytaj kogoś o zdanie w drobnej sprawie, a potem naprawdę wysłuchaj odpowiedzi.",
        "Przećwicz zakończenie rozmowy w miły sposób: „dobra, lecę, miło było pogadać”.",
        "Zrób listę pięciu cech, które cenisz w drugiej osobie, i pięciu, które sam chcesz wnosić do relacji.",
        "Przez jedną rozmowę nie próbuj imponować. Bądź ciekawy drugiej osoby i pozwól rozmowie płynąć.",
        "Zacznij rozmowę od komentarza o wspólnej sytuacji, np. „ale dziś zimno” albo „sporo się dzieje”.",
        "Jeśli ktoś opowie Ci o swoim zainteresowaniu, poproś o wyjaśnienie czegoś, czego nie znasz.",
        "Ułóż krótką, naturalną wiadomość z zaproszeniem do wspólnej aktywności, bez nacisku i z przestrzenią na odmowę.",
        "Przećwicz reakcję na odmowę: „jasne, nie ma sprawy” — spokojnie, bez przekonywania i obrażania się.",
        "Powiedz „cześć” jako pierwszy osobie, którą znasz, ale zwykle czekasz, aż ona przywita się pierwsza.",
        "Zadaj dwa pytania w rozmowie, ale zadbaj, żeby nie brzmiało to jak przesłuchanie. Podziel się też czymś od siebie.",
        "Opowiedz o jednym ze swoich zainteresowań w maksymalnie trzech zdaniach.",
        "Zauważ, kiedy ktoś chce zakończyć rozmowę, i pozwól mu odejść bez przeciągania jej na siłę.",
        "Przygotuj w notatkach pięć pytań, które pomagają poznać czyjeś pasje, wartości i sposób spędzania czasu.",
        "Zamień jedną rozmowę tekstową w krótką rozmowę na żywo, jeśli okoliczności same temu sprzyjają.",
        "Przećwicz zadawanie pytań pogłębiających: „co Ci się w tym najbardziej podoba?” albo „jak na to wpadłaś/wpadłeś?”.",
        "Zrób dziś coś, co pokazuje Twoją samodzielność: podejmij drobną decyzję bez pytania innych o potwierdzenie.",
        "Zapisz trzy rzeczy, które sprawiają, że rozmowa z Tobą może być przyjemna — konkretne zachowania, nie przechwałki.",
        "Jeśli rozmawiasz z kimś nowym, zapamiętaj jego imię i użyj go naturalnie raz w rozmowie.",
        "Powiedz komuś „dzięki” za konkretną pomoc i dodaj, co Ci to ułatwiło.",
        "Zadaj komuś pytanie o opinię na temat filmu, muzyki, podróży lub hobby.",
        "Przećwicz krótką rozmowę w sytuacji codziennej, np. w sklepie, bibliotece lub na przerwie — uprzejmie i bez przedłużania.",
        "Przygotuj trzy przykłady tego, jak można okazać zainteresowanie rozmową bez zasypywania drugiej osoby wiadomościami.",
        "Zrób mały krok poza rutynę: usiądź w innym zwyczajowym miejscu lub zagadaj do osoby, z którą rzadziej rozmawiasz.",
        "Zapytaj kogoś, co ostatnio sprawiło mu przyjemność. Daj mu chwilę, żeby opowiedział.",
        "Przećwicz mówienie o swoich granicach: napisz jedno zdanie, którym grzecznie odmówisz czegoś, na co nie masz ochoty.",
        "Ułóż wiadomość po ciekawej rozmowie: nawiąż do konkretu, który padł, zamiast wysyłać samo „hej”.",
        "Zrób krótką analizę: po czym poznajesz, że druga osoba też chce rozmawiać? Wypisz trzy sygnały i pamiętaj, że nie są gwarancją.",
        "Zainicjuj rozmowę o czymś, co naprawdę Cię ciekawi, zamiast wybierać temat tylko po to, by wypaść dobrze.",
        "Przećwicz przedstawienie swojej opinii bez przepraszania za samo jej posiadanie.",
        "Jeśli ktoś zapyta Cię o coś, odpowiedz pełnym zdaniem i dodaj pytanie zwrotne.",
        "Przygotuj spokojną odpowiedź na niezręczną ciszę: możesz nawiązać do otoczenia albo po prostu pozwolić jej chwilę potrwać.",
        "Zapisz, jakie zachowania świadczą o wzajemnym szacunku w relacji — minimum pięć przykładów.",
        "Przećwicz zaproszenie na neutralną aktywność, np. wspólną przerwę lub spacer po szkole, z jasną możliwością odmowy.",
        "Powiedz komuś coś miłego, co dotyczy jego działania: „dobrze to wyjaśniłaś/wyjaśniłeś” albo „fajny pomysł”.",
        "Zadaj pytanie, a potem nie planuj w głowie kolejnej wypowiedzi — skup się na odpowiedzi.",
        "Przygotuj dwie wersje odpowiedzi na wiadomość: jedną przesadnie długą i jedną prostą. Wybierz prostą.",
        "Przez jedną rozmowę postaraj się mówić odrobinę wolniej i wyraźniej, bez udawania kogoś innego.",
        "Zapisz trzy rzeczy, których nie musisz robić, żeby zasługiwać na czyjeś zainteresowanie.",
        "Zauważ, czy rozmowa jest wzajemna. Jeśli tylko Ty zadajesz pytania, daj drugiej osobie przestrzeń albo zakończ rozmowę.",
        "Przećwicz powiedzenie „nie wiem, opowiedz mi” zamiast udawać, że znasz temat.",
        "Zrób krótką notatkę: jaka jest różnica między byciem miłym a flirtowaniem? Podaj po dwa przykłady.",
        "Jeśli masz naturalną okazję, zaproponuj komuś wymianę poleceń: Ty polecisz coś, a ta osoba coś Tobie.",
        "Przygotuj wiadomość, w której jasno i uprzejmie okazujesz zainteresowanie poznaniem kogoś — bez deklaracji i presji.",
        "Zapisz, jak chciałbyś reagować, gdy ktoś nie odwzajemnia zainteresowania. Wybierz szacunek dla siebie i tej osoby.",
        "Podsumuj miesiąc: wypisz trzy sytuacje, w których było Ci łatwiej rozmawiać, i jedną rzecz, którą chcesz dalej ćwiczyć.",
        "Zrób dziś jeden mały krok społeczny, który sam wybierzesz — ma być realny, uprzejmy i komfortowy.",
        "Przećwicz rozmowę, w której nie zgadzasz się z kimś: uznaj jego punkt widzenia i spokojnie przedstaw swój.",
        "Zapisz, jak wyglądałaby relacja, w której obie osoby czują się swobodnie, bezpiecznie i mogą być sobą."
)

private val reflections = listOf(
    "Trochę stresująco, ale dałem radę.",
    "Całkiem naturalnie — lepiej, niż się spodziewałem.",
    "Było niezręcznie, ale to normalne.",
    "Dobrze! Mam ochotę spróbować ponownie.",
    "Niekomfortowo. Następnym razem zrobię mniejszy krok.",
    "Neutralnie — po prostu kolejne doświadczenie."
)

private fun purpose(task: String): String {
    val lower = task.lowercase()
    return when {
        "słuch" in lower || "pytan" in lower || "wysłuch" in lower ->
            "To ćwiczenie rozwija uważne słuchanie i ciekawość drugiej osoby. Dobra rozmowa nie polega na wygłoszeniu idealnej kwestii, ale na wymianie uwagi. Jedno sensowne pytanie często wystarczy, żeby rozmowa potoczyła się dalej."
        "wiadomo" in lower || "sms" in lower || "napisz" in lower ->
            "To ćwiczenie pomaga komunikować zainteresowanie jasno i bez nadmiernego analizowania każdego słowa. Naturalna wiadomość odnosi się do konkretu i zostawia drugiej osobie przestrzeń. Nie chodzi o znalezienie magicznego tekstu, tylko o autentyczność."
        "odmow" in lower || "gran" in lower || "nie zgadz" in lower ->
            "To ćwiczenie buduje asertywność i szacunek do własnych oraz cudzych granic. Dobra relacja nie wymaga zgadzania się na wszystko. Spokojna, życzliwa komunikacja jest ważniejsza niż próba przypodobania się za wszelką cenę."
        "rozmow" in lower || "zagad" in lower || "przedstaw" in lower || "opowiedz" in lower ->
            "To ćwiczenie oswaja inicjowanie kontaktu i pokazuje, że rozmowa nie musi być długa ani błyskotliwa. Liczy się mały, realny krok, a nie perfekcyjny występ. Każda próba daje Ci doświadczenie, niezależnie od reakcji drugiej osoby."
        else ->
            "To ćwiczenie pomaga lepiej rozumieć siebie i budować swobodę w kontaktach z ludźmi. Umiejętności społeczne rozwijają się przez małe, powtarzalne próby. Nie musisz nikomu niczego udowadniać — chodzi o praktykę, nie perfekcję."
    }
}

private fun roast(task: String, day: Int): String {
    val options = listOf(
        "No cóż… plan był ambitny, wykonanie najwyraźniej poszło na urlop. Jutro spróbujmy bez składania wypowiedzenia z życia społecznego.",
        "Czyli zadanie pokonało Cię samą obecnością w aplikacji? Spokojnie, jutro nie gryzie. Chyba że znowu je ominiesz.",
        "Miał być mały krok, a wyszła ucieczka w trybie ekspresowym. Nawet kalendarz adwentowy nie przewidział takiego uniku.",
        "Raport brzmi: zadanie czekało, Ty też czekałeś… i obaj doczekaliście końca dnia. Jutro czas przerwać tę znajomość.",
        "Nie wykonane? Trudno. Ale jeśli dalej będziesz trenować wyłącznie wymyślanie wymówek, to w tej konkurencji zdobędziesz mistrzostwo.",
        "Dziś wygrała strefa komfortu. Gratulacje dla niej — jutro spróbuj odebrać jej puchar.",
        "To zadanie miało być krótkie, nie miało wymagać wyprawy na Everest. Następnym razem spróbuj wersji mini, zamiast znikać."
    )
    val index = ((day * 7 + task.length) % options.size)
    return options[index]
}

private data class AppState(
    var points: Int = 105,
    val assigned: MutableMap<Int, Int> = mutableMapOf(),
    val results: MutableMap<Int, Boolean> = mutableMapOf(),
    val feelings: MutableMap<Int, String> = mutableMapOf(),
    val reviewed: MutableSet<Int> = mutableSetOf()
) {
    fun toJson(): String {
        val root = JSONObject()
        root.put("points", points)
        val a = JSONObject(); assigned.forEach { (k,v) -> a.put(k.toString(), v) }; root.put("assigned", a)
        val r = JSONObject(); results.forEach { (k,v) -> r.put(k.toString(), v) }; root.put("results", r)
        val f = JSONObject(); feelings.forEach { (k,v) -> f.put(k.toString(), v) }; root.put("feelings", f)
        val rv = JSONArray(); reviewed.forEach { rv.put(it) }; root.put("reviewed", rv)
        return root.toString()
    }
    companion object {
        fun fromJson(raw: String?): AppState {
            if (raw.isNullOrBlank()) return AppState()
            return try {
                val root = JSONObject(raw); val s = AppState(points = root.optInt("points",105))
                val a = root.optJSONObject("assigned") ?: JSONObject()
                a.keys().forEach { k -> s.assigned[k.toInt()] = a.getInt(k) }
                val r = root.optJSONObject("results") ?: JSONObject()
                r.keys().forEach { k -> s.results[k.toInt()] = r.getBoolean(k) }
                val f = root.optJSONObject("feelings") ?: JSONObject()
                f.keys().forEach { k -> s.feelings[k.toInt()] = f.getString(k) }
                val rv = root.optJSONArray("reviewed") ?: JSONArray()
                for (i in 0 until rv.length()) s.reviewed.add(rv.getInt(i))
                s
            } catch (_: Exception) { AppState() }
        }
    }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = getSharedPreferences("adwent", Context.MODE_PRIVATE)
        val initial = AppState.fromJson(prefs.getString("state", null))
        setContent {
            MaterialTheme(colorScheme = lightColorScheme(primary = Forest, secondary = Gold, background = Cream, surface = Color.White)) {
                AdventApp(initial) { state -> prefs.edit().putString("state", state.toJson()).apply() }
            }
        }
    }
}

@Composable
private fun AdventApp(initial: AppState, persist: (AppState) -> Unit) {
    val state = remember { mutableStateOf(initial) }
    var screen by remember { mutableStateOf("home") }
    var reviewStep by remember { mutableIntStateOf(0) }
    var feeling by remember { mutableStateOf(reflections[0]) }
    var showPicker by remember { mutableStateOf(false) }
    var showConfirm by remember { mutableStateOf(false) }
    var pendingTask by remember { mutableIntStateOf(-1) }
    var replacing by remember { mutableStateOf(false) }
    var loading by remember { mutableStateOf(false) }
    var selectedDay by remember { mutableIntStateOf(todayDay()) }

    fun save() { persist(state.value) }
    fun usedIds(): Set<Int> = state.value.assigned.values.toSet()
    fun availableIds(): List<Int> = tasks.indices.filter { it !in usedIds() }
    fun assign(index: Int, replace: Boolean) {
        val s = state.value
        if (replace) {
            if (s.points < 35) return
            s.points -= 35
        }
        s.assigned[selectedDay] = index
        save()
        showPicker = false
        replacing = false
        loading = true
        screen = "loading"
    }

    LaunchedEffect(loading) {
        if (loading) {
            kotlinx.coroutines.delay(1700)
            loading = false
            screen = "task"
        }
    }

    val yesterday = selectedDay - 1
    val hasYesterday = yesterday in 2..27 && state.value.assigned.containsKey(yesterday) && yesterday !in state.value.reviewed
    val currentTask = state.value.assigned[selectedDay]

    Scaffold(containerColor = Cream, topBar = {
        Column(Modifier.fillMaxWidth().background(Forest).padding(horizontal = 20.dp, vertical = 16.dp)) {
            Text("🎄 ADWENTOWY TRENING", color = Color.White, fontWeight = FontWeight.Black, fontSize = 19.sp)
            Text("26 dni małych kroków • 2–27 grudnia", color = Color(0xFFDCEBDD), fontSize = 12.sp)
        }
    }) { padding ->
        when (screen) {
            "home" -> {
                LazyColumn(Modifier.fillMaxSize().padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    item {
                        Card(colors = CardDefaults.cardColors(containerColor = Forest), shape = RoundedCornerShape(22.dp)) {
                            Column(Modifier.padding(18.dp)) {
                                Text("Twój grudniowy trening", color = Color.White, fontSize = 21.sp, fontWeight = FontWeight.Bold)
                                Spacer(Modifier.height(6.dp))
                                Text("Nie chodzi o zdobywanie czyjejś uwagi za wszelką cenę. Ćwiczysz swobodę, życzliwość, słuchanie i odwagę do małych rozmów — z szacunkiem do granic obu stron.", color = Color.White, fontSize = 14.sp)
                                Spacer(Modifier.height(14.dp))
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Column(Modifier.weight(1f)) {
                                        Text("Twoje punkty", color = Color(0xFFDCEBDD), fontSize = 12.sp)
                                        Text("${state.value.points} pkt", color = Gold, fontWeight = FontWeight.ExtraBold, fontSize = 27.sp)
                                    }
                                    Column(horizontalAlignment = Alignment.End) {
                                        Text("Przydzielone zadania", color = Color(0xFFDCEBDD), fontSize = 12.sp)
                                        Text("${state.value.assigned.size}/26", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 22.sp)
                                    }
                                }
                            }
                        }
                    }
                    item {
                        Button(onClick = {
                            selectedDay = todayDay()
                            if (hasYesterday) { screen = "review"; reviewStep = 0 }
                            else if (state.value.assigned[selectedDay] != null) screen = "task"
                            else { screen = "choose" }
                        }, modifier = Modifier.fillMaxWidth().height(54.dp), shape = RoundedCornerShape(16.dp)) {
                            Text("Rozpocznij dzień", fontSize = 17.sp, fontWeight = FontWeight.Bold)
                        }
                        Text("Dzień ${todayDay()} grudnia • zadania można wykonać w swoim tempie.", color = Ink.copy(alpha = .7f), fontSize = 12.sp, modifier = Modifier.padding(top = 6.dp))
                    }
                    item { Text("Kalendarz wyzwań", color = Forest, fontWeight = FontWeight.Bold, fontSize = 18.sp) }
                    itemsIndexed((2..27).toList()) { _, day ->
                        val idx = state.value.assigned[day]
                        val done = state.value.results[day]
                        Row(Modifier.fillMaxWidth().background(Color.White, RoundedCornerShape(13.dp)).padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Box(Modifier.size(42.dp).background(if (idx != null) Pine else Color(0xFFEFE7D8), CircleShape), contentAlignment = Alignment.Center) {
                                Text(day.toString(), color = if (idx != null) Color.White else Forest, fontWeight = FontWeight.Bold)
                            }
                            Column(Modifier.weight(1f).padding(start = 12.dp)) {
                                Text(if (idx == null) "Płatek śniegu czeka" else "Zadanie przydzielone", fontWeight = FontWeight.SemiBold, color = Ink)
                                Text(if (done == true) "Ukończone • +5 pkt" else if (done == false) "Nieukończone • 0 pkt" else if (idx != null) "W trakcie / do podsumowania" else "Jeszcze nie wybrane", fontSize = 12.sp, color = Ink.copy(alpha = .65f))
                            }
                            if (done == true) Icon(Icons.Default.CheckCircle, null, tint = Pine)
                            else if (idx == null) Icon(Icons.Default.Lock, null, tint = Color.LightGray)
                        }
                    }
                    item {
                        Text("Zasady: startujesz ze 105 pkt. Losowanie jest darmowe, zakup zadania kosztuje 20–30 pkt, a zmiana przydzielonego zadania 35 pkt. Za wykonanie dostajesz +5 pkt.", color = Ink.copy(alpha = .7f), fontSize = 12.sp)
                    }
                }
            }
            "review" -> {
                Column(Modifier.fillMaxSize().padding(padding).padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    Text("Wczoraj — ${yesterday} grudnia", fontSize = 23.sp, fontWeight = FontWeight.Bold, color = Forest)
                    val oldTask = state.value.assigned[yesterday] ?: 0
                    Text(tasks[oldTask], color = Ink)
                    when (reviewStep) {
                        0 -> {
                            Text("1. Czy wczorajsze wyzwanie się udało?", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                            Button(onClick = { state.value.results[yesterday] = true; state.value.points += 5; reviewStep = 1; save() }, modifier = Modifier.fillMaxWidth()) { Text("Tak, udało się  ✓") }
                            OutlinedButton(onClick = { state.value.results[yesterday] = false; reviewStep = 1; save() }, modifier = Modifier.fillMaxWidth()) { Text("Nie tym razem") }
                        }
                        1 -> {
                            Text("2. Jak się po tym czułeś?", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                            reflections.forEach { item ->
                                Row(Modifier.fillMaxWidth().clickable { feeling = item }.background(if (feeling == item) Color(0xFFE4EFE6) else Color.White, RoundedCornerShape(12.dp)).padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                                    RadioButton(selected = feeling == item, onClick = { feeling = item })
                                    Text(item, color = Ink, fontSize = 14.sp)
                                }
                            }
                            Button(onClick = { state.value.feelings[yesterday] = feeling; state.value.reviewed.add(yesterday); save(); screen = if (currentTask == null) "choose" else "task" }, modifier = Modifier.fillMaxWidth()) { Text("Zapisz i przejdź dalej") }
                        }
                    }
                }
            }
            "choose" -> {
                Column(Modifier.fillMaxSize().padding(padding).padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    Text("Dzień ${selectedDay} grudnia", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Forest)
                    Text("Wybierz zadanie na dziś. Możesz kupić konkretne wyzwanie z listy albo wylosować jedno za darmo.", color = Ink)
                    Card(colors = CardDefaults.cardColors(containerColor = Color.White)) {
                        Column(Modifier.padding(16.dp)) {
                            Text("🎁 Darmowe losowanie", fontWeight = FontWeight.Bold, fontSize = 17.sp, color = Forest)
                            Text("Losuje jedno z zadań, które nie były jeszcze przydzielone. Nie tracisz punktów.", fontSize = 13.sp, color = Ink)
                            Button(onClick = {
                                val available = availableIds()
                                if (available.isNotEmpty()) { pendingTask = available.random(); replacing = false; showConfirm = true }
                            }, modifier = Modifier.fillMaxWidth(), enabled = availableIds().isNotEmpty()) { Text("Przydziel losowe zadanie") }
                        }
                    }
                    Text("Lista 70 zadań", fontWeight = FontWeight.Bold, color = Forest, fontSize = 18.sp)
                    LazyColumn(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        itemsIndexed(tasks) { index, task ->
                            val used = index in usedIds()
                            val cost = 20 + (index % 11)
                            Row(Modifier.fillMaxWidth().background(if (used) Color(0xFFEDEAE2) else Color.White, RoundedCornerShape(12.dp)).padding(11.dp), verticalAlignment = Alignment.CenterVertically) {
                                Text("${index+1}.", color = Pine, fontWeight = FontWeight.Bold, modifier = Modifier.width(30.dp))
                                Text(task, Modifier.weight(1f), fontSize = 13.sp, color = if (used) Color.Gray else Ink, textDecoration = if (used) TextDecoration.LineThrough else TextDecoration.None)
                                if (used) Text("✓", color = Pine, fontWeight = FontWeight.Bold)
                                else TextButton(onClick = { pendingTask = index; replacing = false; showConfirm = true }, enabled = state.value.points >= cost) { Text("$cost pkt", fontSize = 12.sp) }
                            }
                        }
                    }
                }
            }
            "loading" -> Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    CircularProgressIndicator(color = Pine, strokeWidth = 5.dp, modifier = Modifier.size(58.dp))
                    Spacer(Modifier.height(18.dp))
                    Text("Pakujemy dla Ciebie dzisiejsze wyzwanie…", color = Forest, fontWeight = FontWeight.SemiBold)
                }
            }
            "task" -> {
                val taskId = state.value.assigned[selectedDay]
                Column(Modifier.fillMaxSize().padding(padding).padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    Text("🎄 TWOJE ZADANIE", color = Pine, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    Text("${selectedDay} grudnia", color = Forest, fontSize = 28.sp, fontWeight = FontWeight.ExtraBold)
                    Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(22.dp)) {
                        Column(Modifier.padding(20.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.CheckCircle, null, tint = Color(0xFF26834A), modifier = Modifier.size(27.dp))
                                Text("  PRZYDZIELONO", color = Color(0xFF26834A), fontWeight = FontWeight.Bold, fontSize = 13.sp)
                            }
                            Spacer(Modifier.height(12.dp))
                            Text(taskId?.let { tasks[it] } ?: "Brak przydzielonego zadania", color = Ink, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                            Spacer(Modifier.height(14.dp))
                            Text("Pamiętaj: nie naciskaj na nikogo, szanuj odmowę i nie traktuj reakcji drugiej osoby jako oceny swojej wartości.", color = Ink.copy(alpha = .7f), fontSize = 13.sp)
                        }
                    }
                    if (state.value.results[selectedDay] == null) {
                        Text("Po wykonaniu wróć tutaj i oznacz wynik. Możesz też zrobić to jutro podczas porannego podsumowania.", color = Ink.copy(alpha = .7f), fontSize = 13.sp)
                        Button(onClick = {
                            state.value.results[selectedDay] = true
                            state.value.points += 5
                            save()
                        }, modifier = Modifier.fillMaxWidth(), enabled = taskId != null) { Text("Wykonane! +5 pkt") }
                        OutlinedButton(onClick = {
                            state.value.results[selectedDay] = false
                            save()
                        }, modifier = Modifier.fillMaxWidth(), enabled = taskId != null) { Text("Nie udało się — 0 pkt") }
                    } else {
                        Text(if (state.value.results[selectedDay] == true) "Świetna robota — zapisano +5 pkt! 🌟" else "Zapisano 0 pkt. Jutro kolejna okazja.", color = Forest, fontWeight = FontWeight.Bold)
                    }
                    OutlinedButton(onClick = { replacing = true; showPicker = true }, modifier = Modifier.fillMaxWidth(), enabled = state.value.points >= 35 && state.value.results[selectedDay] == null) {
                        Icon(Icons.Default.Refresh, null); Text("  Zmień zadanie — 35 pkt")
                    }
                    TextButton(onClick = { screen = "home" }, modifier = Modifier.align(Alignment.CenterHorizontally)) { Text("Wróć do kalendarza") }
                }
            }
        }
    }

    if (showConfirm) {
        val cost = 20 + (pendingTask % 11)
        AlertDialog(
            onDismissRequest = { showConfirm = false },
            title = { Text("Przydzielić zadanie?") },
            text = { Text("${tasks[pendingTask]}\n\nKoszt: $cost pkt. Po przydzieleniu zadanie zostanie oznaczone na liście i nie wylosuje się ponownie.") },
            confirmButton = { TextButton(onClick = {
                if (state.value.points >= cost) { state.value.points -= cost; assign(pendingTask, false) }
                showConfirm = false
            }) { Text("Przydziel") } },
            dismissButton = { TextButton(onClick = { showConfirm = false }) { Text("Wróć") } }
        )
    }

    if (showPicker) {
        AlertDialog(
            onDismissRequest = { showPicker = false },
            title = { Text("Wybierz nowe zadanie") },
            text = {
                Column {
                    Text("Zmiana kosztuje 35 pkt. Poprzednie zadanie pozostaje oznaczone jako wykorzystane.")
                    LazyColumn(Modifier.heightIn(max = 420.dp)) {
                        itemsIndexed(tasks) { index, task ->
                            if (index !in usedIds()) {
                                TextButton(onClick = { pendingTask = index; showPicker = false; showConfirm = true }) {
                                    Text("${index+1}. $task", color = Ink)
                                }
                            }
                        }
                    }
                }
            },
            confirmButton = { TextButton(onClick = { showPicker = false }) { Text("Anuluj") } }
        )
    }
}

private fun todayDay(): Int {
    val now = LocalDate.now()
    return if (now.monthValue == 12) now.dayOfMonth.coerceIn(2, 27) else 2
}
