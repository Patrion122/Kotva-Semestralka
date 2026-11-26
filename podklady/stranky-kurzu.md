

# Zaměření kurzu a cíle učení (id 810878)

Zaměření kurzu
Předmět Programování v Javě je koncipován jako kombinace e-learningu, diskuzí a týmové práce. Primárně se zaměřuje na osvojení základních i pokročilých konceptů jazyka Java, které jsou nezbytné pro vývoj moderních softwarových aplikací. Důraz je kladen nejen na samotné psaní kódu, ale i na osvojení správných programovacích technik a postupů.
Kurz pokrývá široké spektrum témat od syntaxe a základních řídicích struktur přes klíčové principy objektově orientovaného programování (OOP) až po pokročilejší techniky, jako jsou lambda výrazy a Stream API. Nedílnou součástí výuky je také praktické využití nástrojů pro správu verzí (Git), sestavení projektů (Maven nebo Gradle) a metodiky testování a ladění aplikací, což studenty připravuje na reálnou praxi.
Cíle a výsledky učení
Po úspěšném absolvování kurzu získají studenti následující klíčové dovednosti a kompetence:

Základy jazyka a běhové prostředí:

Schopnost vysvětlit fungování Java Virtual Machine (JVM) a proces kompilace.
Praktické používání základních prvků jazyka (proměnné, podmínky, cykly, metody) pro tvorbu jednoduchých aplikací.
Porozumění rozdílům mezi statickým a dynamickým typováním.

Objektově orientované programování (OOP):

Návrh a implementace tříd a objektů s využitím zapouzdření, dědičnosti a polymorfismu.
Rozlišení a správné použití instančních a statických atributů či metod.
Pochopení významu OOP pro organizaci, čitelnost a testovatelnost kódu.

Práce s daty a kolekcemi:

Efektivní práce s datovými strukturami (pole, seznamy, mapy, množiny).
Využití Stream API a lambda výrazů pro deklarativní zpracování dat (filtrování, mapování).
Čtení a zápis dat ve strukturovaných formátech (XML, JSON, YAML) a práce se soubory.

Kvalita kódu a nástroje:

Rozpoznávání a ošetřování výjimek (try/catch/finally) včetně hierarchie výjimek.
Psaní základních jednotkových testů (např. pomocí JUnit) a ladění aplikací v IDE.
Práce se systémem správy verzí Git (commit, branch, merge) a repozitáři.
Konfigurace projektů pomocí nástrojů pro sestavení, jako jsou Maven nebo Gradle.

Sylabus předmětu
Sylabus předmětu 4IT107 - Programování v Javě.

Podmínky užití obsahu kurzu
Na všechny materiály (včetně fotografií,

# Vyučující kurzu a konzultační hodiny (id 810879)

Jan Buriánek
Vyučující
Konzultační hodiny viz InSIS.
Filip Vencovský
Garant předmětu
Konzultační hodiny viz InSIS.

# Popis tématu Úvod: Syntaxe, proměnné, metody (id 810884)

Obsah výukového dne
Tento úvodní blok slouží k seznámení se s jazykem Java a nastavení vývojářského prostředí. Většinu teoretických základů (syntaxe, proměnné, cykly) jste již načerpali v rámci domácí přípravy na DataCampu. Na výuce se proto zaměříme na praktické procvičování, srovnání Javy s jinými jazyky a psaní prvních funkčních programů formou párového programování.
Hlavní témata:

Úvod do předmětu a fungování Java Virtual Machine (JVM).
Základní datové typy a operátory.
Řízení toku programu (podmínky, cykly).
Metody a modularizace kódu.

Získané kompetence
Po absolvování tohoto bloku a splnění souvisejících úkolů budete schopni:

Pochopit platformu: Vysvětlit, jak funguje Java, JVM a proces kompilace programu.
Tvořit základní kód: Napsat a spustit jednoduchý program v Javě.
Pracovat s daty: Používat základní datové typy (int, double, boolean, String) a vysvětlit rozdíl mezi deklarací a inicializací proměnných.
Řídit tok programu: Zapsat a efektivně využívat podmínky (if/else, switch) a cykly (for, while).
Modularizovat: Definovat vlastní metody, správně používat parametry a návratové hodnoty a organicky rozdělit program do menších celků.
Ladit: Použít jednoduché techniky ladění (výpisy do konzole, krokování).

 Organizační pokyny
1. Před výukou (Povinná příprava)
Abychom mohli ve výuce rovnou programovat, je nutné před příchodem na cvičení splnit následující:

Absolvovat online kurzy na DataCampu:

Introduction to Java
Intermediate Java

Nainstalovat vývojové prostředí (IDE): Doporučujeme IntelliJ IDEA (Community nebo Ulitmate Edition).
Vyplnit reflexní otázku: Krátký dotazník v Moodle zaměřený na to, co pro vás bylo v e-learningu nejtěžší.

2. Průběh výuky
Výuka probíhá prezenčně a je interaktivní.

Začneme warm-up kvízem pro ověření znalostí z přípravy.
Následuje diskuze a kontextové doplnění látky (např. srovnání Javy s Pythonem/C++).
Hlavní část tvoří Pair programming (párové programování) – ve dvojicích budete řešit úlohy jako je kalkulačka, hádání čísla nebo textové menu.

3. Po výuce (Samostudium)

Domácí úloha: Po skončení bloku bude zadána samostatná domácí úloha (vytvoření jednoduchého programu), na kterou je vyhrazeno cca 180 minut práce.

# Instalace Javy a IDE (id 810889)

Pro absolvování předmětu je nezbytné mít na svém počítači nainstalovanou Javu (JDK) a vývojové prostředí (IDE) IntelliJ IDEA. Věnujte prosím pozornost následujícím krokům, abyste byli připraveni na první blok výuky.
1. Výběr verze Javy
Než začnete stahovat, je dobré vědět, co vlastně instalujete. Ve světě Javy se často setkáte s pojmy LTS a různými názvy distribucí.
Co je to LTS (Long Term Support)?
Java vychází v nových verzích každých 6 měsíců. Většina těchto verzí má jen krátkou podporu.

LTS verze (Long Term Support): Jednou za pár let vyjde verze s dlouhodobou podporou (např. Java 8, 11, 17, 21, 25). Tyto verze jsou průmyslovým standardem pro stabilitu.
Pro tento kurz: Doporučujeme používat Java 25 LTS, která je stabilní a plně kompatibilní s materiály kurzu.

Jaký je rozdíl mezi binárními distribucemi?
Samotný zdrojový kód Javy (OpenJDK) je open-source. Různé společnosti jej berou, zkompilují a zabalí do instalátoru. Funkčně jsou pro naše potřeby téměř totožné.

Oracle JDK: Oficiální verze od Oracle (pozor na licenční podmínky v komerční sféře).
Eclipse Adoptium (Temurin): Komunitou podporovaná, plně open-source verze. Tuto verzi doporučujeme pro instalaci.
Amazon Corretto, Microsoft Build of OpenJDK: Další kvalitní alternativy.

Návod na instalaci Java JDK
Jako doporučenou distribuci volíme Eclipse Adoptium (Temurin). Stahujte verzi JDK 25 (LTS).

📥 Odkaz ke stažení: https://adoptium.net/

Windows

Na webu Adoptium stáhněte instalátor .msi pro Windows (x64).
Spusťte instalaci.
⚠️ DŮLEŽITÉ: V průběhu instalace nezapomeňte v nabídce funkcí vybrat možnost "Set JAVA_HOME variable" a "Add to PATH" (bývá označena červeným křížkem, změňte ji na "Will be installed on local hard drive").

Poznámka: Nastavení PATH je klíčové, aby váš systém (a příkazový řádek) věděl, kde Javu najít.

Dokončete instalaci. Ověření: Otevřete příkazový řádek (cmd) a napište java -version.

Mac OS

Na webu Adoptium vyberte verzi pro Mac OS.

Pokud máte procesor Intel: stáhněte verzi x64.
Pokud máte procesor Apple Silicon (M1, M2, M3...): stáhněte verzi aarch64.

Stáhněte .pkg soubor a proklikejte instalační proces.
Alternativně, pokud používáte Homebrew, zadejte do terminálu: brew inst

# Popis tématu OOP základy: Třídy, objekty, zapouzdření (id 810893)

Obsah výukového dne
V tomto bloku opustíme procedurální styl psaní kódu (vše v jedné metodě main) a vstoupíme do světa Objektově Orientovaného Programování (OOP). Naučíme se modelovat reálné problémy pomocí tříd a objektů, což je nezbytné pro tvorbu větších a udržovatelných aplikací.
Kromě teoretických základů a praktického procvičování proběhne v tomto bloku zadání týmového semestrálního projektu, na kterém budete pracovat ve zbytku semestru.
Hlavní témata:

Rozdíl mezi třídou (šablona) a objektem (instance).
Stav (atributy) a chování (metody) objektů.
Konstruktory a klíčové slovo this.
Zapouzdření (Encapsulation) a modifikátory přístupu (private, public).
Rozdíl mezi statickými (static) a instančními prvky.

Získané kompetence
Po absolvování tohoto bloku a splnění souvisejících úkolů budete schopni:

Vysvětlit koncepty: Definovat, co je objekt, třída, stav a chování, a chápat význam OOP pro organizaci a testovatelnost kódu.
Navrhovat třídy: Vytvořit třídu s atributy a metodami, která reprezentuje reálný prvek (doménový model).
Pracovat s instancemi: Vytvářet objekty pomocí konstruktorů a manipulovat s jejich vnitřním stavem.
Chránit data: Uplatnit princip zapouzdření pomocí private atributů a veřejných metod (getters/setters).
Rozlišovat kontext: Správně rozhodnout, kdy použít statickou metodu/proměnnou a kdy instanční.
Číst návrhy: Zorientovat se v jednoduchém UML class diagramu.
Vyhnout se chybám: Rozpoznat nevhodný návrh typu "God Object" (třída, která dělá všechno).

Organizační pokyny
1. Před výukou (Povinná příprava)
Pro tento blok je vyžadována rozsáhlejší příprava, abychom se na cvičení mohli věnovat návrhu aplikací a diskuzi.

Absolvovat online kurz na DataCampu:

Introduction to Object-Oriented Programming in Java

Samostudium literatury: Přečíst kapitoly týkající se tříd a objektů v knize Head First Java (cca 2 hodiny čtení).
Vyplnit reflexní otázku: Krátký dotazník v Moodle zaměřený na nejasnosti z přípravy.

2. Průběh výuky

Warm-up kvíz: Ověření základních znalostí OOP z domácí přípravy.
Kontrola úkolů: Prezentace a diskuze nad řešením domácí úlohy z 1. bloku.
Kontextový výklad: Diskuze na téma "Vztah OOP k praxi" – proč to děláme a jak to pomáhá

# Úvod do objektově orientovaného programování (OOP) (id 810896)

v nadcházejícím bloku kurzu 4IT107 – Programování v Javě přejdeme od základní syntaxe k samotnému jádru jazyka Java – k objektově orientovanému programování (OOP). Abychom se na cvičeních mohli efektivně věnovat praktickému návrhu tříd a řešení reálných problémů, je nezbytné, abyste si předem osvojili klíčové teoretické koncepty.
Jako studijní materiál využijeme knihu Head First Java, která je známá svým unikátním přístupem k výuce. Místo suchých definic využívá vizualizaci a kognitivní poznatky k tomu, aby se vám nové koncepty lépe vryly do paměti.
📚 Zadání povinné četby
V rámci samostudia (časová dotace cca 2 hodiny) si prosím nastudujte následující tři kapitoly. Tyto pasáže pokrývají kompetence vyžadované pro druhý blok výuky.
1. Kapitola 2: A Trip to Objectville (Cesta do Objektova)
Tato kapitola vás provede zásadní změnou myšlení z procedurálního na objektové.

Klíčová témata: Pochopíte fundamentální rozdíl mezi třídou (class – plán/šablona) a objektem (object – konkrétní instance). Zjistíte, jakým způsobem objekty v programu žijí a interagují.
Cíl: Být schopen vysvětlit, proč v Javě opouštíme metodu main() a tvoříme samostatné objekty.

2. Kapitola 3: Know Your Variables (Poznej své proměnné)
Jedna z technicky nejdůležitějších kapitol pro pochopení fungování paměti v Javě.

Klíčová témata: Rozlišení mezi primitivními typy a referenčními proměnnými. Naučíte se, že proměnná objektu není objekt samotný, ale spíše "dálkové ovládání" k němu. Kapitola také uvádí práci s poli jako s objekty.
Cíl: Správně chápat práci s pamětí (Heap) a životní cyklus objektů, což je kritické pro prevenci chyb typu NullPointerException.

3. Kapitola 4: How Objects Behave (Jak se objekty chovají)
Zde se zaměříme na to, jak objekty definují své chování a chrání svá data.

Klíčová témata: Definice metod, předávání parametrů a návratové hodnoty. Především však tato kapitola zavádí koncept zapouzdření (encapsulation) – princip skrývání dat (private) a jejich zpřístupňování přes metody (public getters/setters).
Cíl: Umět navrhnout bezpečnou třídu, která chrání svůj vnitřní stav před nekorektním zásahem zvenčí.

💡 Proč číst právě tyto kapitoly?
Pochopení těchto tří kapitol je prerekvizi

# Popis tématu Kolekce, výjimky, Streams a lambdy (id 810900)

Obsah výukového dne
Třetí blok je zaměřen na práci s daty. Naučíme se, jak v Javě efektivně ukládat a spravovat skupiny objektů pomocí Collections Frameworku (seznamy, množiny, mapy) a jak s nimi pracovat moderním, deklarativním způsobem pomocí Lambda výrazů a Stream API. Tento přístup nám umožní psát stručnější a čitelnější kód pro filtrování či transformaci dat.
Zároveň se budeme věnovat stabilitě aplikací – naučíme se předvídat a ošetřovat chybové stavy (Exceptions) a pracovat se souborovými vstupy a výstupy (načítání/ukládání dat).
Hlavní témata:

Práce s kolekcemi (List, Set, Map) a rozdíly mezi jejich implementacemi (ArrayList vs LinkedList, HashSet, HashMap).
Ošetřování výjimek (try-catch-finally, throws) a hierarchie výjimek.
Funkcionální styl programování: Lambda výrazy a Stream API.
Práce se soubory a serializace dat (úvod do formátů jako XML, JSON).

Získané kompetence
Po absolvování tohoto bloku a splnění souvisejících úkolů budete schopni:

Vybírat datové struktury: Rozhodnout, kdy použít List, Set nebo Map a vysvětlit rozdíly mezi jejich implementacemi (např. unikátnost prvků v Set vs. indexování v List).
Iterovat a zpracovávat: Procházet kolekce pomocí cyklu for-each i iterátorů.
Programovat funkcionálně: Využívat lambda výrazy a Stream API pro operace jako je filtrování (filter), mapování (map) nebo redukce dat (collect, reduce).
Rozlišit styly: Vysvětlit rozdíl mezi imperativním (jak to udělat) a deklarativním (co chci získat) stylem zápisu kódu.
Řešit chyby: Správně ošetřovat výjimky, používat bloky try/catch/finally a rozlišovat mezi kontrolovanými (checked) a nekontrolovanými (unchecked) výjimkami.
Pracovat se soubory: Aplikovat získané znalosti kolekcí a streamů na načítání a zpracování dat ze souborů.

Organizační pokyny
1. Před výukou (Povinná příprava)
Příprava na tento blok je intenzivní a pokrývá dvě klíčové oblasti Javy.

Absolvovat online kurzy na DataCampu:

Data Types and Exceptions in Java (zaměřeno na kolekce a výjimky),.
Input/Output and Streams in Java (zaměřeno na práci se soubory a Stream API),.

Vyplnit reflexní otázku: Krátký dotazník v Moodle.

2. Průběh výuky

Warm-up kvíz: Ověření znalostí pokročilých témat z domácí přípr

# Popis tématu Testování, Git, Maven/Gradle (id 810907)

Obsah výukového dne
V závěrečném výukovém bloku se zaměříme na nástroje a postupy, které odlišují "psaní kódu" od profesionálního softwarového inženýrství. Naučíme se, jak ověřit správnost našeho kódu pomocí automatizovaných testů (JUnit) a jak efektivně spolupracovat v týmu pomocí verzovacího systému Git. Představíme si také nástroje pro řízení projektu a závislostí (Maven nebo Gradle).
Kromě nové látky bude tento blok věnován finalizaci týmových projektů, jejich nahrání do repozitáře a přípravě na závěrečný test.
Hlavní témata:

Unit testování (JUnit) a metodika TDD (Test Driven Development).
Verzování kódu (Git): Práce s větvemi, řešení konfliktů, GitHub/GitLab.
Automatizace sestavení projektu a správa závislostí (Maven, Gradle).

Získané kompetence
Po absolvování tohoto bloku a splnění souvisejících úkolů budete schopni:

Testovat kód: Psát základní jednotkové testy pomocí frameworku JUnit a využívat strukturu Arrange–Act–Assert.
Navrhovat pro testování: Vytvářet testovatelný návrh aplikace (malé metody, nízká provázanost).
Verzovat: Používat Git pro správu verzí (příkazy commit, branch, merge) a chápat význam historie změn.
Spolupracovat: Pracovat se vzdálenými repozitáři (GitHub/GitLab) a řešit konflikty při slučování kódu.
Automatizovat build: Vysvětlit účel buildovacích nástrojů (Maven/Gradle) a nakonfigurovat jednoduchý projekt se závislostmi (např. v pom.xml).

Organizační pokyny
1. Před výukou (Povinná příprava)
Příprava je zaměřena na osvojení nástrojů, které budeme ve výuce prakticky používat.

Absolvovat online kurzy na DataCampu:

Introduction to Testing in Java (3 hodiny) – základy JUnit a Mockito.
Introduction to Git (2 hodiny) – základy repozitářů a commitování.
Intermediate Git (2 hodiny) – práce s větvemi (branches) a vzdálenými repozitáři.

Instalace: Ujistěte se, že máte nainstalovaného klienta Git.
Vyplnit reflexní otázku: Krátký dotazník v Moodle.

2. Průběh výuky

Warm-up kvíz: Ověření znalostí testování a Gitu.
Kontextový výklad: Diskuze o významu testování v praxi (proč testujeme, kdy testujeme) a úvod do ekosystému Maven/Gradle.
Pair programming:

Psaní JUnit testů pro vybrané části vašich projektů nebo připravené úlohy.
Praktická uká

# Literatura, online zdroje (id 810917)

Literatura
Základní literatura:

Sierra, K., Bates, B., & Gee, T. (2022). Head First Java (3rd ed.). O'Reilly Media, Inc.

Třetí vydání této legendární knihy pokrývá moderní verze Javy. Kniha je známá svým vizuálním a interaktivním stylem výuky, který pomáhá pochopit složité koncepty (jako je paměť, OOP nebo vlákna) zábavnou formou.

Online kurzy DataCamp
Následující kurzy slouží jako povinná příprava na jednotlivé výukové bloky.
1. Úvod do jazyka Java

Introduction to Java (4 hodiny)

Základní syntaxe jazyka, spouštění programů a práce s daty.
Témata: Proměnné, datové typy (čísla, text, boolean), aritmetické a porovnávací operátory.

Intermediate Java (4 hodiny)

Rozšíření znalostí o psaní znovupoužitelného kódu a řízení toku programu.
Témata: Definice metod, parametry a návratové hodnoty, podmínky (if, else), cykly (for, while) a práce s poli.

2. Objektově orientované programování (OOP)

Introduction to Object-Oriented Programming in Java (4 hodiny)

Klíčové principy OOP pro modelování reálných systémů.
Témata: Třídy a objekty, konstruktory, zapouzdření (přístupová práva), dědičnost, abstraktní třídy, rozhraní a polymorfismus.

3. Práce s daty, výjimkami a soubory

Data Types and Exceptions in Java (4 hodiny)

Pokročilejší práce s daty a ošetřování chyb.
Témata: POJO objekty, Collections Framework (List, Set, Map), ošetřování výjimek (try-catch), logování.

Input/Output and Streams in Java (4 hodiny)

Práce se souborovým systémem a efektivní zpracování kolekcí.
Témata: Čtení a zápis textových souborů, správa adresářů, transformace dat v kolekcích, práce s datem a časem, výčtové typy (Enum).

4. Testování a verzování kódu

Introduction to Testing in Java (3 hodiny)

Základy zajištění kvality kódu a automatizovaného testování.
Témata: Unit testování pomocí frameworku JUnit, simulace chování pomocí Mockito, základy TDD (Test Driven Development).

Introduction to Git (2 hodiny)

Základy verzovacího systému pro správu historie projektu.
Témata: Vytváření repozitářů, sledování souborů, commit, zobrazení historie (log, diff) a vracení změn.

Intermediate Git (2 hodiny)

Pokročilejší techniky pro týmovou spolupráci.
Témata: Práce s větvemi (branches), řešení konflikt

# Informace k zakončení kurzu - forma, organizace a hodnocení (id 810918)

Zakončení kurzu a zkouška
Předmět 4IT107 - Programování v Javě je ukončen zkouškovým testem. Celkové hodnocení se skládá z aktivity na cvičeních, semestrální práce a závěrečného testu. Pro úspěšné absolvování je nutné získat celkově alespoň 60 % bodů (známka 3) a zároveň splnit minimální bodové hranice u klíčových částí.
1. Závěrečný test (30 %)

Forma: Písemný test zaměřený na teoretické znalosti i praktické dovednosti (čtení a psaní kódu).
Termín: Test probíhá prezenčně po skončení výukových bloků. Konkrétní termíny jsou vypsány v InSIS, kde je nutné se přihlásit.
Podmínky: Pro úspěšné splnění této části je nutné získat minimálně 10 bodů.
Obsah testu:

Otázky pokrývají témata probíraná v kurzu a v povinných e-learningových materiálech (DataCamp).
Příklady okruhů: Vysvětlení principů OOP (zapouzdření, dědičnost, polymorfismus), práce s poli a kolekcemi (List, Map), zpracování výjimek (try-catch), základy práce se soubory a streamy.

2. Obhajoba semestrální práce (30 %)

Odevzdání: Kód projektu musí být nahrán do Git repozitáře před termínem obhajoby.
Průběh obhajoby: Student (resp. tým) musí práci osobně odprezentovat cvičícímu.
Hodnocení: Body jsou uděleny až po úspěšné obhajobě. Hodnotí se funkčnost aplikace, čistota kódu (OOP principy) a schopnost reagovat na dotazy k implementaci.
Minimum: Pro splnění této části je nutné získat alespoň 10 bodů.

3. Aktivita na cvičeních (40 %)

Zahrnuje body získané během semestru za warm-up kvízy, pair programming a domácí přípravu.
Tyto body se započítávají do celkové známky, ale nemají stanovené samostatné minimum pro zápočet (nicméně jsou klíčové pro dosažení celkových 60 %).

Ukázka okruhů pro závěrečný test
Pro přípravu na test si zopakujte např. následující klíčové koncepty:

Základy: Rozdíly mezi primitivními a referenčními typy, operátory, řízení toku programu (cykly, podmínky).
OOP: Jak funguje dědičnost a interface, přetěžování vs. překrývání metod, použití klíčového slova static a final.
Kolekce: Kdy použít ArrayList vs. HashMap, jak iterovat prvky.
Exceptions: Rozdíl mezi checked a unchecked výjimkami, blok finally.

Zpětná vazba
Váš názor je pro nás důležitý a pomáhá nám kurz dále zlepšovat. Prosíme o vyplnění

# Výpočet rychlosti (čtvrtek) (id 855986)

Hotovo: Zobrazit
                                
                    
            

                        Vytvořte program v Javě, který vypočte rychlost. Musí obsahovat dvě proměnné:

distance - vzdálenost v kilometrech [km]
time - čas v hodinách [h]

A z hodnot v těchto dvou proměnných vypočítá rychlost v kilometrech za hodinu [km/h] a vypíše ji na obrazovku.
Například pokud bude distance=100 a time=1, bude rychlost 100 km/h.

# Rent a car (čtvrtek) (id 855987)

Hotovo: Zobrazit
                                
                    
            

                        Doplňte nebo upravte následující program:
import java.util.Scanner;
public class Main {    public static void
    main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] cars = {"Toyota Yaris", "Skoda Octavia", "Tesla Model
    3"};        double[] pricePerKm = {4.5, 6.0, 8.5};
        for (int i = 0; i < cars.length; i++) {   
            System.out.println((i + 1) + " - " + cars[i]       
                + " (" + pricePerKm[i] + " CZK/km)");       
    }
        System.out.print("Choose a car: ");        int
    car = sc.nextInt() - 1;
        System.out.print("Distance in km: ");       
    double distance = sc.nextDouble();
        System.out.println("1 - Normal ride");       
    System.out.println("2 - Night ride");       
    System.out.println("3 - Weekend ride");
        System.out.print("Ride type: ");        int
    rideType = sc.nextInt();
        double price = distance * pricePerKm[car];
        // YOUR CODE HERE
        System.out.println("Final price: " + price + "
    CZK");    }}
Tak, aby:

Night ride připočetl příplatek 20 %.
Weekend ride má příplatek 10 %.
Pokud je cesta delší než 100 km, zákazník získá slevu 15 %.
Pokud uživatel zadá jiný typ jízdy než 1-3, vypište Unknown ride type.
Pokud uživatel zadá jiný typ vstupu špatně (číslo auta, nebo zápornou vzdálenost), vypíše Invalid input

Vaše řešení otestujte například na těchto příkladech:

car
distance
rideType
Expected output

1
20
1
Final price: 90.0 CZK

2
50
1
Final price: 300.0 CZK

3
10
1
Final price: 85.0 CZK

1
20
2
Final price: 108.0 CZK

2
50
3
Final price: 330.0 CZK

1
120
1
Final price: 459.0 CZK

2
150
2
Final price: 918.0 CZK

3
200
3
Final price: 1589.5 CZK

# Procvičování metod (id 856776)

Hotovo: Zobrazit
                                
                    
            

                        1. Vytvořte metodu:
static char[] createCharArray(int length, char fillChar)

Metoda vytvoří pole zadané délky a všechny jeho prvky nastaví na fillChar.
Například:
createCharArray(5, '_')

vytvoří pole:
_ _ _ _ _

2. Výpis pole
Vytvořte metodu:
static void printChars(char[] chars)

Metoda vypíše všechny prvky pole oddělené mezerou.
Například:
_ A _ A _

3. Odhalení znaku
Vytvořte metodu:
static boolean revealChar(String text, char[] result, char searched)

Metoda najde všechny výskyty znaku searched v řetězci text a zapíše je na stejné pozice do pole result.
Vrátí true, pokud znak nalezla alespoň jednou, jinak false.
Příklad:
text:    KOKOS
result:  _ _ _ _ _
searched: O

Po zavolání metody:
_ O _ O _

4. Hledání v poli
Vytvořte metodu:
static boolean containsChar(char[] chars, char searched)

Metoda vrátí true, pokud se znak searched v poli nachází, jinak false.
Jakmile znak najdete, není nutné pole dále procházet.

5. Robot
V programu máte připravené pole ROBOT, které obsahuje jednotlivé fáze obrázku robota.
Vytvořte metodu:
static void drawRobot(int level)

Metoda vypíše fázi robota odpovídající hodnotě level.
drawRobot(3);

vykreslí fázi s indexem 3.
Hodnota 0 představuje počáteční stav robota. Každá chyba hráče později zvýší úroveň o jedna.
robot s anténou

 

 

static String[] ROBOT = {
    """
    
    
    
    
    
    
    """,

    """
           |
           *
    
    
    
    
    """,

    """
           |
           *
        .-----.
    
    
    
    
    """,

    """
           |
           *
        .-----.
       | 0   0 |
       |   -   |
        '-----'
    
    
    """,

    """
           |
           *
        .-----.
       | 0   0 |
       |   -   |
        '-----'
         [###]
         [###]
    """,

    """
           |
           *
        .-----.
       | 0   0 |
       |   -   |
        '-----'
      -- [###] --
         [###]
    """,

    """
           |
           *
        .-----.
       | 0   0 |
       |   -   |
        '-----'
      -- [###] --
         [###]
          /
    """,

    """
           |
     

# Akvárium (čtvrtek) (id 860166)

Hotovo: Zobrazit
                                
                    
            

                        Akvárium
Vytvořte jednoduchý program pro správu akvária. Každý druh ryby má určité nároky na prostředí, a proto nemůže žít v libovolném akváriu.
1. Třída Interval
Vytvořte třídu reprezentující číselný interval určený dolní a horní mezí.

Umožněte zjistit, zda zadaná hodnota patří do intervalu (včetně obou mezí).
Zajistěte, aby dolní mez nebyla větší než horní.

2. Třída Ryba
Každá ryba má:

název (např. neonka, klaun očkatý),
rozsah vhodných teplot vody ve °C,
rozsah vhodných hodnot pH,
typ vody, ve které může žít: sladká, mořská nebo brakická.

Pro oba rozsahy využijte třídu Interval.
3. Třída Akvarium
Akvárium má:

teplotu vody,
hodnotu pH,
typ vody (sladká, mořská nebo brakická),
maximální počet ryb (kapacitu),
pole pro uložení ryb a informaci o jejich aktuálním počtu.

Do akvária lze přidat rybu pouze tehdy, pokud:

je v akváriu volné místo,
teplota vody vyhovuje dané rybě,
hodnota pH vyhovuje dané rybě,
typ vody odpovídá požadavkům ryby.

Pokud některá podmínka není splněna, ryba do akvária přidána nebude.
Umožněte také vypsat informace o akváriu a rybách, které v něm žijí.
4. Vyzkoušejte svůj program
Vytvořte několik různých ryb s odlišnými nároky na prostředí a alespoň dvě akvária.
Ověřte, že:

vhodnou rybu lze do akvária přidat,
nevhodnou rybu přidat nelze,
do plného akvária již nelze vložit další rybu,
program správně eviduje aktuální počet ryb.

Při návrhu programu přemýšlejte, která třída má za jednotlivé činnosti odpovídat. Samotné třídy by neměly komunikovat s uživatelem prostřednictvím konzole.
Bonus – Změna podmínek v akváriu
Umožněte změnit teplotu a pH vody v akváriu.
Změna smí proběhnout pouze v případě, že nové podmínky budou vyhovovat všem rybám, které již v akváriu žijí.
Pokud by změna ohrozila alespoň jednu rybu, původní hodnoty zůstanou zachovány.

# RESOURCE 861828
final https://moodle.vse.cz/mod/resource/view.php?id=861828
type text/html; charset=utf-8
len 21014