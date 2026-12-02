# Kotva

Zadání semestrální textové adventury, 4IT107. Podle tohoto dokumentu má jít hru naprogramovat bez domýšlení.

Příkazy a názvy míst, věcí a postav se píší **bez diakritiky**. Texty, které hra vypisuje, diakritiku mají. V řádcích `Na zemi leží:` a `Neseš:` hra píše názvy přesně tak, jak se zadávají, tedy bez diakritiky. Na velikosti písmen nezáleží. `Jdi Dok` je totéž jako `jdi dok`. `jdi laboratoř` platné místo není a vypíše `Tam se odsud nedá jít.`

Složka `kotva prototyp` je jen školní nástřel chůze. Tohle zadání popisuje hru, která se podle něj teprve naprogramuje. Prototyp se tímto dokumentem nemění.

## 1. Téma a zadání hry

### Příběh

Hráč je pilot malého záchranného člunu. V 03:10 mu ze stanice Kotva přijde automatické SOS: „Únik. Dok 2. Neotevírej laboratoř.“ Než doletí, signál spadne. Dok 2 je otevřený, člun posádky chybí, stanice svítí jen nouzově.

Poplach je falešný. Únik hlásí jediné rozbité čidlo. Vzorek ve schránce je v pořádku, dokud schránka zůstane zavřená. Většina posádky odletěla. Na stanici zůstali dva lidé. Technik Marek se zavřel v dílně a nikomu neotevře, dokud neuvidí záznam z čidla. Zdravotnice Eva zůstala v ošetřovně. Do jejich místností hráč vejde, k Markovi za vnitřní dveře ne.

Karanténní svorka drží člun u stanice. Servisní šachta, kterou Marek na konci přijde do člunu, není místnost a hráč ji neprochází.

### Výhra

Hráč donese Markovi záznam z čidla, v komoře zadá kód svorky a na člunu zadá `odlet`. Marek přijde šachtou. Oba odletí.

`konec` hru jen vypne. Není to výhra ani prohra.

### Prohra

Jsou přesně dva způsoby. Oba hru hned ukončí.

1. `otevri schranka` v laboratoři. Únik je pak skutečný.
2. Hráč má záznam u sebe, Markovi ho nedal a na člunu zadá `odlet`. Svorka záznam přijme jako důkaz a člun odletí. Marek zůstane v dílně.

Dokud hráč neprohraje, pořád se dá dojít k výhře. Jediná věc, která z batohu zmizí natrvalo dřív než kvůli postupu, se nesmí ztratit omylem: klíč zůstane v zámku zásuvky a pojistka v panelu, obojí je krok kupředu a nejde vrátit, protože zásuvka už je otevřená a proud už jde. Záznam odejde jen předáním Markovi, a to je taky krok k výhře. Karta, nářadí, rukavice a hadr se nezničí.

Hra nemá časový limit.

### Prostory

Dvanáct míst. Mapa je v `mapa.png` ve stejné složce.

| Příkaz | Nadpis | Východy v tomto pořadí | Na začátku |
| --- | --- | --- | --- |
| clun | ČLUN | dok | otevřeno, start i výhra |
| dok | DOK 2 | clun, prstenec | otevřeno |
| prstenec | PRSTENEC | dok, kajuty, dilna, velin, sklad, laborator | do laboratoře zavřeno |
| kajuty | KAJUTY | prstenec, osetrovna | otevřeno |
| osetrovna | OŠETŘOVNA | kajuty | otevřeno |
| dilna | DÍLNA | prstenec | otevřeno, vnitřní dveře se neprocházejí |
| velin | VELÍN | prstenec, strojovna, komora | do komory zavřeno |
| strojovna | STROJOVNA | velin | otevřeno |
| sklad | SKLAD | prstenec, sklenik | otevřeno |
| sklenik | SKLENÍK | sklad | otevřeno |
| komora | KOMORA | velin | vstup zavřený, chce proud |
| laborator | LABORATOŘ | prstenec | vstup zavřený, chce proud a kartu |

Zpátky se chodí stejnou chodbou. Žádná nová chodba se uprostřed hry neobjeví. Odemčený přechod zůstane otevřený.

Zamčené přechody:

- `jdi laborator` z prstence, dokud nejde proud: `Dveře laboratoře jsou bez proudu.` Hráč zůstane v prstenci.
- `jdi laborator` z prstence, proud už jde a karta ještě nebyla použita: `Dveře laboratoře jsou na kartu.` Hráč zůstane.
- Po `pouzij karta` v prstenci už `jdi laborator` vejde a později i zpátky.
- `jdi komora` z velína, dokud nejde proud: `Dveře komory jsou bez proudu.` Hráč zůstane ve velínu.
- Po proudu už `jdi komora` vejde a později i zpátky.

Laboratoř se ve výpisu východů prstence píše i zavřená. Komora se ve výpisu velína píše i zavřená.

`jdi` bez parametru: `Zadej, kam mám jít.` Cesta, která neexistuje: `Tam se odsud nedá jít.`

Po vstupu, po `prozkoumej` bez parametru, po startu nové hry a po úspěšném `nacti` hra vypíše místo v tomto pořadí, bez prázdných řádků mezi nimi:

1. nadpis,
2. jeden řádek popisu podle stavu,
3. `Na zemi leží: … .` (s tečkou na konci) jen když tu leží přenosná věc, více věcí odděleno čárkou v pořadí, v jakém tu přibyly,
4. `Východy: …` (bez tečky na konci) v pořadí z tabulky.

Popisy. Přenosné věci v nich nejsou, ty jdou jen do řádku `Na zemi leží`.

- clun: `Sedíš v kabině člunu, přisátého k doku 2. Na panelu svítí poslední SOS.`
- dok: `Přistávací modul je prázdný. Člun posádky chybí. U stěny je roztržený štítek.`
- prstenec, dveře zavřené: `Kruhová chodba. Na zdi je nouzové schéma. Dveře laboratoře jsou zavřené.`
- prstenec, dveře otevřené: poslední věta se změní na `Dveře laboratoře jsou otevřené.`
- kajuty, zásuvka zavřená: `Dvě kóje, otevřené skříňky a nedopitý hrnek. V jedné kóji je zamčená zásuvka.`
- kajuty, zásuvka otevřená: poslední věta se změní na `V jedné kóji je otevřená zásuvka. V ní leží deník.`
- osetrovna: `Převržené lehátko a skříň s obvazy. U stěny stojí Eva.`
- dilna, dokud Marek záznam nedostal: `Ponk a vnitřní dveře. Zpoza nich je slyšet Marek.`
- dilna po předání: `Ponk a vnitřní dveře. Zpoza nich Marek odpovídá a čeká, až odletíš. Dveře zůstávají zavřené.`
- velin, bez proudu: `Tmavý pult. Obrazovky jsou mrtvé. Uprostřed je rozvodný panel. Dveře komory jsou bez proudu.`
- velin, s proudem: `Pult svítí nouzově. Rozvodný panel drží pojistku. Dveře komory jsou otevřené.`
- strojovna: `Generátor běží naprázdno. Na zdi je rozvaděč s odklopenými dvířky.`
- sklad, truhla zavřená: `Regály a zelená truhla u zdi. Na víku je číselník.`
- sklad, truhla otevřená: `Regály a otevřená zelená truhla. Číselník je klidný.`
- sklenik: `Vypnuté lampy a suché truhlíky.`
- komora, svorka drží: `Úzká přechodová komora. Na stěně je svorková konzole. Světlo na ní je červené.`
- komora, svorka volná: poslední věta se změní na `Světlo na ní je zelené.`
- laborator: `Nouzové světlo, čidlo s červenou kontrolkou a displej. U zdi je zavřená schránka s nápisem NEOTEVÍRAT.` Popis se po sundání krytu nemění.

### Věci

Hráč unese nejvýš **3 věci**. Váha se nepoužívá.

| Věc | Začátek | Dá se nést | K čemu je | Po použití | Nutná k výhře | Tvar ve větě Sebral/Položil |
| --- | --- | --- | --- | --- | --- | --- |
| karta | dok, na zemi | ano | v prstenci otevře laboratoř, ale až když jde proud | zůstane hráči | ano | kartu |
| klic | není, vznikne v ošetřovně po `mluv eva` | ano | v kajutách otevře zásuvku s deníkem | zmizí, zůstane v zámku | ano | klíč |
| rukavice | sklenik, na zemi | ano | k ničemu, ve vítězném scénáři se pokládají | zůstane | ne | rukavice |
| hadr | sklenik, na zemi, hned za rukavicemi | ano | k ničemu | zůstane | ne | hadr |
| naradi | není, vypadne z truhly po `otevri truhla` | ano | v laboratoři sundá kryt čidla | zůstane hráči | ano | nářadí |
| pojistka | není, objeví se ve strojovně po `prozkoumej rozvadec` | ano | ve velínu zapne proud | zmizí, zůstane v panelu | ano | pojistku |
| zaznam | není, vypadne z čidla po `pouzij naradi cidlo` | ano | důkaz pro Marka, nebo sobecký odlet | když ho dostane Marek, zmizí | ano | záznam |

Na začátku leží ve skleníku dvě věci, v doku jedna. V ostatních místnostech na začátku na zemi nic není.

Nepřenosné (pevné) věci — nejdou sebrat ani položit:

| Věc | Prostor | Dá se nést | K čemu je |
| --- | --- | --- | --- |
| sos | clun | ne | text posledního nouzového volání (`precist sos`) |
| stitek | dok | ne | utržený štítek se zmínkou o vzorku a schránce (`precist stitek`) |
| schema | prstenec | ne | nouzové schéma rozložení stanice (`precist schema`) |
| zasuvka | kajuty | ne | zamčená zásuvka, odemyká se klíčem (`pouzij klic zasuvka`) |
| denik | kajuty | ne | deník v zásuvce; po odemčení a `precist denik` odemkne truhlu |
| rozvadec | strojovna | ne | rozšiřující prvek; `prozkoumej rozvadec` uvolní pojistku na zem |
| panel | velin | ne | rozvodný panel; `pouzij pojistka panel` zapne proud |
| truhla | sklad | ne | rozšiřující prvek (kontejner); `otevri truhla` po deníku uvolní nářadí |
| konzole | komora | ne | svorková konzole; `zadej 0310` po předání záznamu uvolní svorku |
| cidlo | laborator | ne | rozbité čidlo; `pouzij naradi cidlo` sundá kryt a uvolní záznam |
| displej | laborator | ne | displej u čidla s poznámkou tužkou (`precist displej`) |
| schranka | laborator | ne | rozšiřující prvek (kontejner); `otevri schranka` okamžitě prohraje hru |
| dvere | prstenec, velin, dilna | ne | dveře laboratoře (prstenec), komory (velín) a vnitřní dveře k Markovi (dílna) |

Postavy (`eva`, `marek`) rovněž nejdou sebrat ani položit.

`seber` kontroluje podmínky v tomto pořadí (platí první):

1. Bez parametru: `Co mám sebrat?`
2. Hráč věc už nese: `To už máš u sebe.`
3. V aktuálním místě leží přenosná věc s tímto názvem: je-li batoh plný (3/3), vypíše `Víc toho neuneseš. Maximum jsou 3 věci.`; jinak ji sebere, vypíše `Sebral jsi <tvar>.` (podle tabulky) a hned pod tím dva řádky batohu.
4. V aktuálním místě se nachází pevná věc nebo postava s tímto názvem: `To neuneseš.`
5. Jinak: `To tady není.`

`poloz` bez parametru: `Co mám položit?` Věc u sebe není: `To u sebe nemáš.` Úspěch: `Položil jsi <tvar>.` Věc přibude na konec řádku `Na zemi leží` v aktuálním místě a hned pod tím se vypíšou dva řádky batohu.

Řádky batohu se vypisují jen po `seber`, po `poloz` a po `prozkoumej batoh`. První je `Neseš: karta, naradi.` v pořadí sebrání (s tečkou na konci), nebo `Nemáš u sebe nic.` Druhý je `Obsazeno: X/3.` (s tečkou na konci).

`prozkoumej` u přenosné věci, když ji hráč nese nebo leží v místnosti:

- karta: `Bílá servisní karta. Na rubu je tužkou laboratoř.`
- klic: `Malý klíč od zásuvky v kajutách.`
- rukavice: `Pracovní rukavice. Na zámek ani na čidlo nestačí.`
- hadr: `Ušpiněný hadr. K ničemu.`
- naradi: `Šroubovák a malý klíč na kryt čidla.`
- pojistka: `Nožová pojistka do rozvodu ve velínu.`
- zaznam: `Čip z čidla 2. Pořád stejná hodnota úniku a tužkou: schránka drží.`

### Rozšiřující prvky

Pět (dvě postavy, dva kontejnery a jeden vlastní prvek — už samotné čtyři standardní prvky splňují požadavek minimálně tří rozšiřujících prvků; rozvaděč jako jiný prvek bude odsouhlasen s cvičícím). Každý prvek má v kapitole 6 přesně jednoho autora.

#### Eva, postava, osetrovna

`mluv eva` jen v ošetřovně. Mimo ošetřovnu: `Eva tu není.`

Dokud klíč ještě nevznikl:

`„Jsem Eva, ošetřovna. Klíč od zásuvky v kajutách mám u sebe. Kapitán řekl, ať deník nikomu nedávám, ale vy jste záchrana. Nechám ho na zemi.“`

Klíč se objeví na zemi ošetřovny. Když už na zemi je nebo ho hráč nese: `„Klíč už máš. Deník je v kajutách, v zásuvce.“` Když už je zásuvka otevřená: `„Zásuvka je otevřená. Já odsud nejdu, dokud neuvidím, že poplach byl falešný.“`

`dej` Evě čehokoli, co hráč nese: `„To si nech. Já nic nepotřebuju.“` Věc zůstane hráči. Eva nikam nechodí.

`prozkoumej eva` v ošetřovně: `Eva z ošetřovny. Stojí u zdi a čeká, až na ni někdo promluví.`

Bez `mluv eva` klíč nevznikne, zásuvka zůstane zavřená a hra nejde vyhrát.

#### Marek, postava, dilna

Celou hru stojí za vnitřními dveřmi. Do místnosti hráče nepustí a sám jí neprojde. Na konci odejde šachtou do člunu.

`mluv marek` jen v dílně. Jinde: `Marek tu není.`

Dokud záznam nedostal a hráč ho u sebe nemá:

`Zpoza dveří: „Jestli jsi záchrana, laboratoř neotvírej. Čidlo řve od tří. Já odsud nevylezu, dokud neuvidím záznam z čidla. Pode dveře. Nikam nejdu.“`

Když hráč záznam u sebe má:

`„Slyším, že něco neseš. Dej mi ten záznam pode dveře.“`

Když záznam už má a svorka ještě drží:

`„Záznam sedí. Čidlo lže. Svorku ti pustím, ale kód musíš zadat ty. V komoře, 0310. Dveře dílny nechám zavřené.“`

Když je svorka volná:

`„Svorka je volná. Běž na člun a odleť, já tam budu.“`

`prozkoumej marek` v dílně: `Marek je za vnitřními dveřmi. Ven nechce.`

`dej zaznam marek` v dílně, hráč záznam má a Marek ho ještě nemá: záznam zmizí. Marek řekne:

`„Stejná hodnota pořád dokola. Schránka držela. Čidlo je mrtvé. Svorku ti pustím, ale kód zadáš ty. V komoře, 0310. Do člunu vlezu servisní šachtou, dveře dílny nechám zavřené.“`

Od té chvíle konzole v komoře smí svorku pustit. Dveře dílny zůstávají zavřené. `dej` jiné věci: `„To si nevezmu. Chci záznam z čidla.“` Věc zůstane hráči.

Bez předání záznamu svorka nepovolí a `odlet` se záznamem v batohu je prohra.

#### Truhla, kontejner, sklad

Na začátku zavřená. Nářadí v ní není vidět a na zemi neleží.

`otevri truhla` ve skladu, deník ještě nebyl přečten: `Na číselníku je kód. Neznáš ho.` Truhla zůstane zavřená.

`otevri truhla` ve skladu po úspěšném `precist denik`: `Číselník cvakne. V truhle je nářadí. Vypadlo na zem.` Nářadí přibude na zem skladu. Znovu: `Truhla už je otevřená.`

Hráč číslice nepíše. Kód 4402 je v textu deníku, ale zámek se otevře příkazem `otevri truhla` až podle toho, že deník už byl přečten. `prozkoumej truhla` před čtením: `Zelená truhla. Na číselníku je kód, který neznáš.` Po čtení: `Zelená truhla. Kód z deníku je 4402. Otevře se příkazem otevri truhla.` Po otevření: `Truhla je otevřená a prázdná.`

Mimo sklad: `Tady žádná truhla není.`

Bez `otevri truhla` nářadí nevznikne a hra nejde vyhrát.

#### Schránka, kontejner, laborator

`prozkoumej schranka`: `Kovová schránka, těsnění celé. Nápis: NEOTEVÍRAT. Vzorek je stabilní, dokud je schránka zavřená.`

`otevri schranka` v laboratoři hru prohraje. Mimo laboratoř: `Tady žádná schránka není.`

#### Rozvaděč, jiný prvek, strojovna

Pojistka na začátku hry neexistuje. `prozkoumej rozvadec` ve strojovně, dokud pojistka nevznikla: `V rozvaděči chybí pojistka. Leží pod ním na zemi.` Pojistka přibude na zem strojovny. Podruhé, ať už leží na zemi, je v batohu nebo je spotřebovaná: `Rozvaděč je prázdný. Pojistka už v něm není.`

Bez tohoto prozkoumání pojistka nevznikne, proud nenaskočí a hra nejde vyhrát.

### Příkazy

Hráč píše do konzole. Hra po každém příkazu vypíše výsledek a čeká. Prázdný řádek: `Napiš nějaký příkaz.` Neznámý příkaz, nebo víc slov, než příkaz bere: `Tomu nerozumím. Napiš pomoc.` `prosim otevri dvere` je neznámý příkaz. Volným větám hra nerozumí.

Základ, který do osmi nových příkazů nepatří: `jdi`, `seber`, `poloz`, `konec`, `pomoc`, `napoveda`.

Nové příkazy, každý je ve vítězném scénáři a bez něj hra nejde vyhrát: `prozkoumej`, `precist`, `pouzij`, `otevri`, `mluv`, `dej`, `zadej`, `odlet`.

`uloz` a `nacti` hra mít musí. Do osmi nových příkazů se nepočítají a k výhře nutné nejsou.

| Příkaz | Parametry | Co udělá |
| --- | --- | --- |
| jdi | přesně jedno místo | přechod, nebo hláška zamčených dveří |
| seber | přesně jedna věc | do batohu |
| poloz | přesně jedna věc | na zem |
| prozkoumej | nic, nebo jedno slovo | místo, batoh, věc, nebo rozvaděč |
| precist | přesně jedno slovo | text, deník navíc odemkne truhlu |
| pouzij | věc a nejvýš jeden cíl | klíč, pojistka, karta, nářadí |
| otevri | přesně jedno slovo | truhla, nebo prohra na schránce |
| mluv | přesně jedna postava | Eva nebo Marek |
| dej | přesně věc a postava | předání záznamu Markovi |
| zadej | přesně jeden kód | svorka v komoře |
| odlet | žádné | jen na člunu |
| napoveda | žádné | jedna věta, stav nemění |
| pomoc | žádné | seznam příkazů, stav nemění |
| uloz | žádné | přepis save.txt |
| nacti | žádné | načtení save.txt |
| konec | žádné | konec bez uložení |

`konec` vypíše `Hra ukončena. Nic se neukládá.` a program skončí.

#### prozkoumej

Bez parametru znovu vypíše aktuální místo. `prozkoumej batoh` kdekoli vypíše dva řádky batohu a nic nemění.

S parametrem se bere první, co platí:

1. Přenosná věc je v batohu nebo leží tady: její popis.
2. `rozvadec` ve strojovně: text výše a při prvním použití vznik pojistky.
3. Pevná věc nebo postava, která v místnosti je: její popis.
4. Jinak: `To tady nevidíš.`

Další texty pevných věcí:

- cidlo, kryt nahoře: `Kryt čidla je přišroubovaný nakřivo. Kontrolka bliká červeně.`
- cidlo, kryt dole: `Kryt je dole. Uvnitř byla jen záznamová karta, žádná trhlina.`
- denik v kajutách, zásuvka zavřená: `Deník je v zamčené zásuvce.`
- denik v kajutách (zásuvka otevřená), sos, stitek, schema, displej: `To se čte příkazem precist.`
- zasuvka, zavřená: `Zásuvka v kóji. Otevře se klíčem.`
- zasuvka, otevřená: `Zásuvka je otevřená. Uvnitř leží deník.`
- dvere v dílně: `Vnitřní dveře. Drží je Marek. Nejdou otevřít.`
- dvere v prstenci, bez proudu: `Dveře laboratoře. Zámek je bez proudu.`
- dvere v prstenci, proud je, ještě zavřené: `Dveře laboratoře. Otevřou se kartou.`
- dvere v prstenci, otevřené: `Dveře laboratoře jsou otevřené.`
- dvere ve velínu, bez proudu: `Dveře komory. Jsou bez proudu.`
- dvere ve velínu, s proudem: `Dveře komory jsou otevřené.`
- panel, bez proudu: `Rozvodný panel. Chybí v něm pojistka.`
- panel, s proudem: `Rozvodný panel drží pojistku. Proud jde.`
- konzole, svorka drží: `Svorková konzole. Červená kontrolka. Čeká na kód.`
- konzole, svorka volná: `Svorková konzole. Zelená kontrolka. Svorka je volná.`

#### precist

Číst jde jen věc, která je v místnosti. Stav nemění, kromě deníku.

- `precist sos` na člunu: `„Únik. Dok 2. Neotevírej laboratoř.“ Pod tím je čas 03:10 a pak už nic. Signál spadl.`
- `precist stitek` v doku: `Laboratoř. Vzorek 4. Neotevírat schránku. Zbytek je utržený.`
- `precist schema` v prstenci: `Dok, prstenec, kajuty, ošetřovna, dílna, velín, strojovna, sklad, skleník, komora, laboratoř. Laboratoř je na schématu označená jako karanténa.`
- `precist denik` v kajutách, zásuvka zavřená: `Deník je v zamčené zásuvce.` Deník se nepřečte a truhla zůstane zamčená.
- `precist denik` v kajutách, zásuvka otevřená: `03:02 Čidlo v laboratoři hlásí únik. Jen to jedno. 03:04 Kapitán: laboratoř neotvírat, jedeme záchranným modulem. 03:06 Marek nejde. Zavřel se v dílně a nikomu neotevře, dokud neuvidí důkaz. 03:08 Kód truhly ve skladu: 4402.` Od této chvíle je deník přečtený, i když hráč příkaz zopakuje.
- `precist displej` v laboratoři: `Čidlo 2: ÚNIK. Pořád stejná hodnota, žádný nárůst. Pod displejem je tužkou: schránka drží, čidlo lže.`

Jinde nebo u špatného názvu: `To se tady číst nedá.` Bez parametru: `Co mám přečíst?`

Bez úspěšného `precist denik` truhla nejde otevřít a hra nejde vyhrát. Čtení SOS, štítku, schématu ani displeje truhlu neodemkne.

#### pouzij

Použít jde jen věc z batohu. Kontrola v tomto pořadí, platí první hláška:

1. Věc není v batohu, nebo `pouzij` bez věci: `To u sebe nemáš.` když věc byla zadaná a hráč ji nemá. Bez věci: `Co mám použít?`
2. Cíl k věci nepatří: `Klíč se na to nehodí.` `Pojistka se na to nehodí.` `Karta se na to nehodí.` `Nářadí se na to nehodí.` U záznamu platí jeho vlastní věta níž. U rukavic a hadru (s cílem i bez něj): `To se na to nehodí.`
3. Chybí cíl, nebo tu takový cíl není.
4. Akce už proběhla.
5. Akce se provede.

Klíč. Cíl musí být `zasuvka`. Bez cíle: `Na co chceš klíč použít?` Mimo kajuty: `Tady žádná zásuvka není.` V kajutách, zásuvka zavřená: `Klíč se v zámku otočí a zůstane v něm. Zásuvka je otevřená.` Klíč zmizí z batohu. Zásuvka už otevřená: `Zásuvka už je otevřená.`

Pojistka. Cíl musí být `panel`. Bez cíle: `Na co chceš pojistku použít?` Mimo velín: `Tady žádný panel není.` Ve velínu, proud ještě nejde: `Pojistku zasuneš. Rozvod naskočí. Dveře laboratoře a komory dostanou proud.` Pojistka zmizí. Proud už jde: `Proud už jde.`

Karta. `pouzij karta` a `pouzij karta dvere` jsou totéž. Jiný cíl: `Karta se na to nehodí.` Mimo prstenec: `Tady nejsou dveře, ke kterým by se karta hodila.` V prstenci bez proudu: `Zámek laboratoře je bez proudu.` V prstenci, proud jde, dveře zavřené: `Zámek laboratoře cvakne. Dveře zůstávají otevřené.` Karta zůstane. Už otevřené: `Dveře laboratoře už jsou otevřené.`

Nářadí. Cíl musí být `cidlo`. Bez cíle: `Na co chceš nářadí použít?` Mimo laboratoř: `Tady žádné čidlo není.` V laboratoři, kryt nahoře: `Odšroubuješ kryt. Uvnitř není trhlina ani pěna, jen záznamová karta čidla. Vypadla na zem.` Záznam přibude na zem laboratoře. Nářadí zůstane. Kryt už dole: `Kryt už je dole a záznam jsi vytáhl.`

Záznam, s cílem i bez něj: `Záznam se nepoužívá takhle. Dej ho Markovi. Když s ním odletíš ty, necháš ho tam.`

Bez `pouzij` se neotevře zásuvka, nenaskočí proud, neotevře se laboratoř a nevznikne záznam. Hra nejde vyhrát.

#### otevri

Bez parametru: `Co mám otevřít?`

- `otevri truhla` podle odstavce o truhle.
- `otevri schranka` v laboratoři: `Těsnění sykne. To, co mělo zůstat ve schránce, je v místnosti. Prohra.` Program skončí.
- `otevri schranka` jinde: `Tady žádná schránka není.`
- `otevri zasuvka`: `Zásuvka se otvírá klíčem.`
- `otevri dvere` v prstenci bez proudu: `Dveře laboratoře jsou bez proudu.` S proudem a ještě zavřené: `Dveře laboratoře se otvírají kartou.` Otevřené: `Dveře laboratoře už jsou otevřené.`
- `otevri dvere` v dílně: `Marek je drží zevnitř. Tudy neprojdeš.`
- `otevri dvere` ve velínu bez proudu: `Dveře komory jsou bez proudu.` S proudem: `Dveře komory už jsou otevřené.`
- `otevri dvere` jinde: `Tady žádné takové dveře nejsou.`
- Cokoli jiného, třeba `otevri denik`: `To otevřít nejde.`

#### mluv

Bez parametru: `S kým mám mluvit?` Jiné jméno než `eva` nebo `marek`: `Takovou postavu tu nevidíš.`

#### dej

Bez věci: `Co mám dát?` Věc je, postava chybí: `Komu to mám dát?`

Pořadí, platí první:

1. Postava není `eva` ani `marek`: `Takovou postavu tu nevidíš.`
2. Eva a hráč není v ošetřovně, nebo Marek a hráč není v dílně: `Eva tu není.` nebo `Marek tu není.`
3. Hráč věc nemá: `To u sebe nemáš.`
4. Eva, věc u sebe: `„To si nech. Já nic nepotřebuju.“`
5. Marek a věc není záznam: `„To si nevezmu. Chci záznam z čidla.“`
6. Jinak se záznam předá, jak je u Marka.

#### zadej

Bez kódu: `Jaký kód mám zadat?` Mimo komoru: `Kód se zadává na konzoli v komoře.`

V komoře:

- cokoli jiného než `0310`: `Konzole kód odmítne.`
- `0310`, Marek záznam ještě nemá: `Konzole kód zná, ale svorka zůstane zamčená. Nejdřív musí záznam vidět Marek.` Svorka dál drží.
- `0310`, Marek záznam má a svorka ještě drží: `Konzole pípne. Karanténní svorka povolí. Člun už nic nedrží.`
- svorka už je volná: `Svorka už je volná.`

Bez `zadej 0310` po předání záznamu člun zůstane přichycený a `odlet` není výhra.

#### odlet

Mimo člun: `Odletět můžeš jen ze svého člunu.`

Na člunu:

- Hráč má záznam u sebe a Marek ho nemá: `Přiložíš záznam ke svorce a ta povolí. Odlepíš se od Kotvy. Marek zůstane v dílně. Prohra.` Program skončí. Tohle nastane i tehdy, když svorka ještě drží.
- Marek záznam nemá a hráč ho u sebe nemá: `Karanténní svorka člun drží. Poplach z laboratoře pořád běží.` Hra pokračuje. Není to prohra, ani když záznam leží na zemi.
- Marek záznam má a svorka ještě drží: `Marek už záznam má, ale svorka pořád drží. Kód se zadává v komoře.` Hra pokračuje.
- Svorka je volná: `Svorka je volná. Než se odlepíš, v přechodové komoře cvakne poklop a Marek si sedne na sedačku. Nic neříká. Vyhrál jsi.` Program skončí.

Svorka je volná jen po `zadej 0310` v situaci, kdy Marek záznam už má. Výhra tedy nejde bez předání a bez kódu. Sobecký odlet nejde na začátku hry. Jde až ve chvíli, kdy hráč záznam nese a místo Markovi ho přiloží ke svorce.

#### napoveda

Vypíše první větu, která ještě platí. Stav nemění.

1. Klíč ještě nevznikl: `V ošetřovně je Eva. Promluv s ní.`
2. Klíč leží na zemi: `Klíč leží na zemi. Seber ho a použij ho na zásuvku v kajutách.`
3. Klíč je v batohu a zásuvka je zavřená: `Klíč použij na zásuvku v kajutách.`
4. Zásuvka je otevřená a deník nebyl přečten: `Přečti deník v kajutách.`
5. Deník byl přečten a truhla je zavřená: `Truhla ve skladu se teď dá otevřít.`
6. Truhla je otevřená, kryt čidla je ještě nahoře a nářadí není v batohu: `Nářadí musíš mít u sebe. Z truhly vypadlo na zem skladu.`
7. Pojistka ještě nevznikla: `Ve strojovně prozkoumej rozvaděč.`
8. Pojistka už vznikla, není spotřebovaná a není v batohu: `Pojistku musíš sebrat a použít ji na panel ve velínu.`
9. Pojistka je v batohu: `Pojistku použij na panel ve velínu.`
10. Proud jde, laboratoř je zavřená a karta není v batohu: `Kartu od laboratoře musíš mít u sebe. Na začátku leží v doku.`
11. Proud jde, laboratoř je zavřená a karta je v batohu: `Kartu použij v prstenci.`
12. Laboratoř je otevřená, kryt je nahoře a nářadí je v batohu: `Nářadím sundej v laboratoři kryt čidla.`
13. Záznam už vznikl a Marek ho nemá: `Záznam z čidla dej Markovi v dílně. Když s ním odletíš ty, necháš ho tam.` Když ho hráč zrovna nenese, stejná věta platí pořád. Má ho jít sebrat.
14. Marek záznam má a svorka drží: `V komoře zadej 0310.`
15. Svorka je volná: `Vrať se na člun a zadej odlet. Schránku v laboratoři neotvírej.`

#### pomoc

Vždy, beze změny stavu, přesně tyto dva řádky. Pořadí příkazů je dané, nesmí záviset na tom, v jakém pořadí je drží mapa v paměti.

```
Příkazy: jdi, seber, poloz, prozkoumej, precist, pouzij, otevri, mluv, dej, zadej, odlet, napoveda, pomoc, uloz, nacti, konec.
Příkazy se píšou bez diakritiky. Na velikosti písmen nezáleží.
```

#### uloz a nacti

`uloz` zapíše `save.txt` do složky, odkud se hra spouští, a starý soubor přepíše. Vypíše `Hra uložena do save.txt.`

`nacti`, když soubor není: `Žádná uložená hra.` Rozehraná hra se nezmění.

`nacti`, když soubor nejde přečíst, chybí v něm údaj, nebo porušuje pravidla níž: `Uložená hra je poškozená.` Rozehraná hra se nezmění.

`nacti`, když je soubor v pořádku: `Hra načtena.` a pod tím výpis místa, kde hráč stojí.

Výchozí podoba světa (prostory, východy, pevné věci, popisy, dialogy a výchozí rozmístění přenosných věcí) se nemění a inicializuje se při spuštění nové hry. Soubor `save.txt` ukládá výhradně proměnlivý stav rozehrané hry: pozici hráče, obsah batohu, aktuální věci na zemi v jednotlivých prostorech a stav všech zámků, rozšiřujících prvků a událostí.

Soubor je text UTF-8, jeden údaj na řádek. Ukázka platného uloženého souboru:

```
misto clun
inventar karta,naradi,pojistka
zem sklenik:rukavice,hadr
klic spotrebovan
pojistka inventar
zasuvka otevrena
denik precten
proud ne
truhla otevrena
laborator zavrena
kryt nahore
zaznam neni
svorka drzi
```

Povolené hodnoty klíčů:

- `misto`: název jednoho z 12 prostorů (např. `clun`),
- `inventar`: `prazdny`, nebo 1 až 3 názvy přenosných věcí oddělené čárkou v pořadí sebrání,
- `zem`: `zem <prostor>:<vec1>,<vec2>,...` — píše se pro každý prostor, ve kterém aktuálně leží alespoň jedna přenosná věc (0 až 7 řádků; na začátku nové hry jsou tedy dva řádky: `zem dok:karta` a `zem sklenik:rukavice,hadr`), věci v pořadí výpisu,
- `klic`: `neni`, `zeme`, `inventar`, nebo `spotrebovan`,
- `pojistka`: `neni`, `zeme`, `inventar`, nebo `spotrebovan`,
- `zasuvka`: `zavrena`, nebo `otevrena`,
- `denik`: `neprecten`, nebo `precten`,
- `proud`: `ne`, nebo `ano`,
- `truhla`: `zavrena`, nebo `otevrena`,
- `laborator`: `zavrena`, nebo `otevrena`,
- `kryt`: `nahore`, nebo `dole`,
- `zaznam`: `neni`, `zeme`, `inventar`, nebo `marek`,
- `svorka`: `drzi`, nebo `volna`.

Když má `klic`, `pojistka` nebo `zaznam` hodnotu `zeme`, konkrétní prostor je určen tím, na kterém řádku `zem` daná věc leží.

Soubor je poškozený, když neplatí všechna tato pravidla:

- obsahuje všech 12 povinných klíčových řádků (`misto`, `inventar`, `klic`, `pojistka`, `zasuvka`, `denik`, `proud`, `truhla`, `laborator`, `kryt`, `zaznam`, `svorka`) každý právě jednou a 0 až 7 řádků `zem` (každý pro jiný známý prostor a s neprázdným seznamem věcí); žádné jiné ani neznámé řádky,
- všechny uvedené prostory, věci a hodnoty klíčů jsou platné,
- batoh nemá víc než 3 věci a žádná přenosná věc se neobjevuje více než jednou celkem (napříč batohem a všemi řádky `zem`),
- `karta`, `rukavice` a `hadr` jsou každá právě jednou (v `inventar` nebo na některém `zem`),
- při `truhla zavrena` věc `naradi` neexistuje (není v `inventar` ani na `zem`); při `truhla otevrena` je `naradi` právě jednou (v `inventar` nebo na některém `zem`),
- `klic`: hodnota `inventar` znamená, že `klic` je v batohu; `zeme`, že leží na některém `zem`; `neni` nebo `spotrebovan`, že není ani v batohu ani na `zem`; `zasuvka otevrena` platí právě tehdy, když je `klic spotrebovan`,
- `pojistka`: hodnota `inventar` znamená, že `pojistka` je v batohu; `zeme`, že leží na některém `zem`; `neni` nebo `spotrebovan`, že není ani v batohu ani na `zem`; `proud ano` platí právě tehdy, když je `pojistka spotrebovan`,
- `zaznam`: hodnota `inventar` znamená, že `zaznam` je v batohu; `zeme`, že leží na některém `zem`; `neni` nebo `marek`, že není ani v batohu ani na `zem`; `kryt nahore` platí právě tehdy, když je `zaznam neni`, a `kryt dole` právě tehdy, když je `zaznam` jedna z hodnot `zeme`, `inventar`, `marek`,
- `denik precten` vyžaduje `zasuvka otevrena`; `truhla otevrena` vyžaduje `denik precten`,
- `laborator otevrena` vyžaduje `proud ano`,
- `kryt dole` vyžaduje `laborator otevrena` a `truhla otevrena`,
- `svorka volna` vyžaduje `zaznam marek` a `proud ano`,
- `misto` nesmí být `laborator` při `laborator zavrena` ani `komora` při `proud ne`.

Výhra a prohra se neukládají. Program v tu chvíli skončí. Další spuštění začne novou hru, dokud hráč nezadá `nacti`.

### Proč bez nového příkazu nejde vyhrát

- `prozkoumej`: pojistka vznikne jen prozkoumáním rozvaděče. Bez proudu nejdou dveře laboratoře ani komory.
- `precist`: truhla se otevře až po přečtení deníku. SOS ani jiné texty nestačí.
- `pouzij`: bez něj zůstane zavřená zásuvka, mrtvý proud, zavřená laboratoř a kryt čidla.
- `otevri`: nářadí je jen v truhle.
- `mluv`: klíč vznikne jen rozhovorem s Evou.
- `dej`: konzole svorku pustí až když má záznam Marek. Odlet se záznamem v batohu je prohra.
- `zadej`: po předání záznamu člun pořád drží svorka, dokud v komoře není `0310`.
- `odlet`: výhra se nestane žádným jiným příkazem.

`poloz` ve vítězném scénáři je, protože batoh má tři místa a scénář rukavice sebere. Hráč, který rukavice nevezme, může vyhrát i bez položení. Rukavice k výhře nejsou. `jdi` a `seber` jsou základní příkazy a scénář je používá.

## 2. Mapa

![Mapa stanice Kotva](mapa.png)

Zeleně je člun. Tam hra začíná a tam se zadává `odlet`. Čárkovaně jsou dva přechody zavřené na začátku: laboratoř (nejdřív proud, potom karta) a komora (proud). Plná čára je od začátku průchozí.

```
                           osetrovna
                               |
                dilna       kajuty       laborator (zamčeno: proud, pak karta)
                  \            |          /
clun —— dok ——————————— prstenec ——————————— sklad —— sklenik
                               |
              strojovna —— velin - - komora (zamčeno: proud)
```

| Odkud | Kam | Na začátku |
| --- | --- | --- |
| clun | dok | otevřeno |
| dok | clun, prstenec | otevřeno |
| prstenec | dok, kajuty, dilna, velin, sklad | otevřeno |
| prstenec | laborator | zavřeno, nejdřív proud z pojistky, pak karta |
| kajuty | prstenec, osetrovna | otevřeno |
| osetrovna | kajuty | otevřeno |
| dilna | prstenec | otevřeno |
| velin | prstenec, strojovna | otevřeno |
| velin | komora | zavřeno, chce proud |
| strojovna | velin | otevřeno |
| sklad | prstenec, sklenik | otevřeno |
| sklenik | sklad | otevřeno |
| komora | velin | otevřeno, jakmile se do ní dá vejít |
| laborator | prstenec | otevřeno, jakmile se do ní dá vejít |

Na mapě jsou i věci a prvky: karta v doku, Eva v ošetřovně, deník v kajutách, Marek v dílně, truhla ve skladu, rukavice a hadr ve skleníku, rozvaděč ve strojovně, panel ve velínu, konzole v komoře, čidlo a schránka v laboratoři. Šachta na mapě není.

## 3. Vítězný scénář

Čtyřicet čtyři kroků od nové hry až po výhru. Sloupec Batoh uvádí aktuální obsah batohu po provedení kroku.

| # | Příkaz | Prostor potom | Batoh | Co se změnilo |
| --- | --- | --- | --- | --- |
| 1 | precist sos | clun | prázdný | nic, jen text SOS |
| 2 | jdi dok | dok | prázdný | hráč je v doku, na zemi je karta |
| 3 | seber karta | dok | karta | karta už neleží v doku |
| 4 | jdi prstenec | prstenec | karta | hráč je v prstenci |
| 5 | jdi kajuty | kajuty | karta | hráč je v kajutách, zásuvka zavřená |
| 6 | jdi osetrovna | osetrovna | karta | hráč je u Evy |
| 7 | mluv eva | osetrovna | karta | na zemi ošetřovny vznikl klic |
| 8 | seber klic | osetrovna | karta, klic | klíč už neleží na zemi |
| 9 | jdi kajuty | kajuty | karta, klic | hráč je u zavřené zásuvky |
| 10 | pouzij klic zasuvka | kajuty | karta | klíč zmizel, zásuvka je otevřená |
| 11 | precist denik | kajuty | karta | deník je přečtený, truhla se smí otevřít |
| 12 | jdi prstenec | prstenec | karta | hráč je v prstenci |
| 13 | jdi sklad | sklad | karta | hráč je u zavřené truhly |
| 14 | jdi sklenik | sklenik | karta | na zemi jsou rukavice a hadr |
| 15 | seber rukavice | sklenik | karta, rukavice | rukavice už neleží ve skleníku, hadr ano |
| 16 | jdi sklad | sklad | karta, rukavice | hráč je u truhly |
| 17 | otevri truhla | sklad | karta, rukavice | truhla je otevřená, na zemi je naradi |
| 18 | seber naradi | sklad | karta, rukavice, naradi | nářadí už neleží na zemi, batoh je plný |
| 19 | jdi prstenec | prstenec | karta, rukavice, naradi | hráč je v prstenci |
| 20 | jdi velin | velin | karta, rukavice, naradi | hráč je ve velínu, proud nejde |
| 21 | jdi strojovna | strojovna | karta, rukavice, naradi | pojistka ještě neexistuje |
| 22 | prozkoumej rozvadec | strojovna | karta, rukavice, naradi | na zemi vznikla pojistka |
| 23 | poloz rukavice | strojovna | karta, naradi | rukavice leží ve strojovně |
| 24 | seber pojistka | strojovna | karta, naradi, pojistka | pojistka už neleží na zemi |
| 25 | jdi velin | velin | karta, naradi, pojistka | hráč je u panelu |
| 26 | pouzij pojistka panel | velin | karta, naradi | pojistka zmizela, proud jde, komora je otevřená |
| 27 | jdi prstenec | prstenec | karta, naradi | laboratoř je pořád na kartu |
| 28 | pouzij karta | prstenec | karta, naradi | dveře laboratoře zůstávají otevřené |
| 29 | jdi laborator | laborator | karta, naradi | hráč je v laboratoři, kryt je nahoře |
| 30 | pouzij naradi cidlo | laborator | karta, naradi | kryt je dole, na zemi je zaznam |
| 31 | seber zaznam | laborator | karta, naradi, zaznam | záznam už neleží na zemi |
| 32 | jdi prstenec | prstenec | karta, naradi, zaznam | hráč je v prstenci |
| 33 | jdi dilna | dilna | karta, naradi, zaznam | hráč je u Markových dveří |
| 34 | mluv marek | dilna | karta, naradi, zaznam | Marek chce záznam, stav zámků se nemění |
| 35 | dej zaznam marek | dilna | karta, naradi | záznam má Marek, konzole smí pustit svorku |
| 36 | jdi prstenec | prstenec | karta, naradi | hráč je v prstenci |
| 37 | jdi velin | velin | karta, naradi | komora je otevřená |
| 38 | jdi komora | komora | karta, naradi | hráč je u konzole, světlo je červené |
| 39 | zadej 0310 | komora | karta, naradi | svorka povolí |
| 40 | jdi velin | velin | karta, naradi | hráč je ve velínu |
| 41 | jdi prstenec | prstenec | karta, naradi | hráč je v prstenci |
| 42 | jdi dok | dok | karta, naradi | hráč je v doku |
| 43 | jdi clun | clun | karta, naradi | hráč je na člunu |
| 44 | odlet | clun | karta, naradi | výhra, Marek nastoupí, program skončí |

### Kde se příkaz použije poprvé

| Příkaz | První krok | Proč bez něj nejde vyhrát |
| --- | --- | --- |
| precist | 1 | Truhla zůstane zavřená, dokud není přečtený deník. To je krok 11. |
| jdi | 2 | Základní příkaz. Bez chůze hráč nedojde k věcem ani na člun. |
| seber | 3 | Základní příkaz. Karta, klíč, nářadí, pojistka a záznam se musí nést. |
| mluv | 7 | Bez Evy nevznikne klíč a deník zůstane v zásuvce. |
| pouzij | 10 | Bez klíče, pojistky, karty a nářadí se zásuvka, proud, laboratoř a čidlo nepohnou. |
| otevri | 17 | Nářadí je jen uvnitř truhly. |
| prozkoumej | 22 | Pojistka vznikne jen v rozvaděči. Bez ní nejde proud. |
| poloz | 23 | Základní příkaz. Ve scénáři uvolní třetí místo v batohu. K výhře nutný není, když hráč rukavice nevezme. |
| dej | 35 | Bez předání Markovi konzole svorku nepustí a odlet se záznamem je prohra. |
| zadej | 39 | Po předání záznamu člun pořád drží svorka. |
| odlet | 44 | Výhra se jiným příkazem nestane. |

`napoveda`, `pomoc`, `uloz`, `nacti` a `konec` ve scénáři nejsou. Jsou to systémové příkazy.

### Prohrávající scénáře

Z nové hry nejde prohrát hned. Schránka je až v laboratoři a záznam vznikne až pod krytem čidla.

#### Prohra 1: Otevření schránky

Navazuje na krok 29 vítězného scénáře (hráč stojí v otevřené laboratoři; na obsahu batohu nezáleží):

| # | Příkaz | Prostor potom | Batoh | Co se změnilo |
| --- | --- | --- | --- | --- |
| 1–29 | *(kroky 1 až 29 vítězného scénáře)* | laborator | karta, naradi | hráč je v laboratoři |
| 30 | `otevri schranka` | laborator | karta, naradi | prohra (únik vzorku), hra končí |

#### Prohra 2: Sobecký odlet bez Marka

Navazuje na krok 31 vítězného scénáře (hráč má záznam v batohu a nepředal ho Markovi):

| # | Příkaz | Prostor potom | Batoh | Co se změnilo |
| --- | --- | --- | --- | --- |
| 1–31 | *(kroky 1 až 31 vítězného scénáře)* | laborator | karta, naradi, zaznam | hráč má záznam u sebe |
| 32 | `jdi prstenec` | prstenec | karta, naradi, zaznam | hráč je v prstenci |
| 33 | `jdi dok` | dok | karta, naradi, zaznam | hráč je v doku |
| 34 | `jdi clun` | clun | karta, naradi, zaznam | hráč je na člunu |
| 35 | `odlet` | clun | karta, naradi, zaznam | prohra (odlet bez Marka), hra končí |

## 4. Texty, které hra vypíše

### Úvod

Po spuštění nové hry, před prvním příkazem:

```
Stanice Kotva. 03:10, automatické SOS: „Únik. Dok 2. Neotevírej laboratoř.“
Než jsi doletěl, signál spadl. Jsi přisátý k doku 2. Napiš pomoc.

ČLUN
Sedíš v kabině člunu, přisátého k doku 2. Na panelu svítí poslední SOS.
Východy: dok
```

### Kroky 1 až 44

Přesný text po příkazu. Výpis místa je celý, včetně řádků, které v tom kroku jsou.

1. `„Únik. Dok 2. Neotevírej laboratoř.“ Pod tím je čas 03:10 a pak už nic. Signál spadl.`

2.

```
DOK 2
Přistávací modul je prázdný. Člun posádky chybí. U stěny je roztržený štítek.
Na zemi leží: karta.
Východy: clun, prstenec
```

3.

```
Sebral jsi kartu.
Neseš: karta.
Obsazeno: 1/3.
```

4.

```
PRSTENEC
Kruhová chodba. Na zdi je nouzové schéma. Dveře laboratoře jsou zavřené.
Východy: dok, kajuty, dilna, velin, sklad, laborator
```

5.

```
KAJUTY
Dvě kóje, otevřené skříňky a nedopitý hrnek. V jedné kóji je zamčená zásuvka.
Východy: prstenec, osetrovna
```

6.

```
OŠETŘOVNA
Převržené lehátko a skříň s obvazy. U stěny stojí Eva.
Východy: kajuty
```

7. `„Jsem Eva, ošetřovna. Klíč od zásuvky v kajutách mám u sebe. Kapitán řekl, ať deník nikomu nedávám, ale vy jste záchrana. Nechám ho na zemi.“`

8.

```
Sebral jsi klíč.
Neseš: karta, klic.
Obsazeno: 2/3.
```

9. Stejný výpis kajut jako v kroku 5.

10. `Klíč se v zámku otočí a zůstane v něm. Zásuvka je otevřená.`

11. `03:02 Čidlo v laboratoři hlásí únik. Jen to jedno. 03:04 Kapitán: laboratoř neotvírat, jedeme záchranným modulem. 03:06 Marek nejde. Zavřel se v dílně a nikomu neotevře, dokud neuvidí důkaz. 03:08 Kód truhly ve skladu: 4402.`

12. Stejný výpis prstence jako v kroku 4.

13.

```
SKLAD
Regály a zelená truhla u zdi. Na víku je číselník.
Východy: prstenec, sklenik
```

14.

```
SKLENÍK
Vypnuté lampy a suché truhlíky.
Na zemi leží: rukavice, hadr.
Východy: sklad
```

15.

```
Sebral jsi rukavice.
Neseš: karta, rukavice.
Obsazeno: 2/3.
```

16. Stejný výpis skladu jako v kroku 13.

17. `Číselník cvakne. V truhle je nářadí. Vypadlo na zem.`

18.

```
Sebral jsi nářadí.
Neseš: karta, rukavice, naradi.
Obsazeno: 3/3.
```

19. Stejný výpis prstence jako v kroku 4.

20.

```
VELÍN
Tmavý pult. Obrazovky jsou mrtvé. Uprostřed je rozvodný panel. Dveře komory jsou bez proudu.
Východy: prstenec, strojovna, komora
```

21.

```
STROJOVNA
Generátor běží naprázdno. Na zdi je rozvaděč s odklopenými dvířky.
Východy: velin
```

22. `V rozvaděči chybí pojistka. Leží pod ním na zemi.`

23.

```
Položil jsi rukavice.
Neseš: karta, naradi.
Obsazeno: 2/3.
```

24.

```
Sebral jsi pojistku.
Neseš: karta, naradi, pojistka.
Obsazeno: 3/3.
```

25. Stejný výpis velína jako v kroku 20.

26. `Pojistku zasuneš. Rozvod naskočí. Dveře laboratoře a komory dostanou proud.`

27. Stejný výpis prstence jako v kroku 4. Dveře se v popisu otevřou až kartou, ne proudem.

28. `Zámek laboratoře cvakne. Dveře zůstávají otevřené.`

29.

```
LABORATOŘ
Nouzové světlo, čidlo s červenou kontrolkou a displej. U zdi je zavřená schránka s nápisem NEOTEVÍRAT.
Východy: prstenec
```

30. `Odšroubuješ kryt. Uvnitř není trhlina ani pěna, jen záznamová karta čidla. Vypadla na zem.`

31.

```
Sebral jsi záznam.
Neseš: karta, naradi, zaznam.
Obsazeno: 3/3.
```

32.

```
PRSTENEC
Kruhová chodba. Na zdi je nouzové schéma. Dveře laboratoře jsou otevřené.
Východy: dok, kajuty, dilna, velin, sklad, laborator
```

33.

```
DÍLNA
Ponk a vnitřní dveře. Zpoza nich je slyšet Marek.
Východy: prstenec
```

34. `„Slyším, že něco neseš. Dej mi ten záznam pode dveře.“`

35. `„Stejná hodnota pořád dokola. Schránka držela. Čidlo je mrtvé. Svorku ti pustím, ale kód zadáš ty. V komoře, 0310. Do člunu vlezu servisní šachtou, dveře dílny nechám zavřené.“`

36. Stejný výpis prstence jako v kroku 32.

37.

```
VELÍN
Pult svítí nouzově. Rozvodný panel drží pojistku. Dveře komory jsou otevřené.
Východy: prstenec, strojovna, komora
```

38.

```
KOMORA
Úzká přechodová komora. Na stěně je svorková konzole. Světlo na ní je červené.
Východy: velin
```

39. `Konzole pípne. Karanténní svorka povolí. Člun už nic nedrží.`

40. Stejný výpis velína jako v kroku 37.

41. Stejný výpis prstence jako v kroku 32.

42.

```
DOK 2
Přistávací modul je prázdný. Člun posádky chybí. U stěny je roztržený štítek.
Východy: clun, prstenec
```

43.

```
ČLUN
Sedíš v kabině člunu, přisátého k doku 2. Na panelu svítí poslední SOS.
Východy: dok
```

44. `Svorka je volná. Než se odlepíš, v přechodové komoře cvakne poklop a Marek si sedne na sedačku. Nic neříká. Vyhrál jsi.`

### Výhra a prohry

Výhra je text kroku 44.

Prohra schránkou: `Těsnění sykne. To, co mělo zůstat ve schránce, je v místnosti. Prohra.`

Prohra odletem: `Přiložíš záznam ke svorce a ta povolí. Odlepíš se od Kotvy. Marek zůstane v dílně. Prohra.`

### Chyby

Neznámý příkaz: `Tomu nerozumím. Napiš pomoc.`

Prázdný řádek: `Napiš nějaký příkaz.`

Chybí parametr: `Zadej, kam mám jít.` `Co mám sebrat?` `Co mám položit?` `Co mám přečíst?` `Co mám použít?` `Co mám otevřít?` `S kým mám mluvit?` `Co mám dát?` `Komu to mám dát?` `Jaký kód mám zadat?`

Plný batoh: `Víc toho neuneseš. Maximum jsou 3 věci.`

Nepřenosná věc: `To neuneseš.`

Špatná cesta: `Tam se odsud nedá jít.`

Zamčený přechod: `Dveře laboratoře jsou bez proudu.` `Dveře laboratoře jsou na kartu.` `Dveře komory jsou bez proudu.`

Načtení: `Žádná uložená hra.` `Uložená hra je poškozená.`

Ostatní věty u věcí, postav a použití jsou v kapitole 1 a platí i tady. Programátor nemá dopsat vlastní znění.

### pomoc a napoveda

Text `pomoc` je přesně ten ze sekce pomoc v kapitole 1.

`napoveda` vypíše právě jednu z patnácti vět ze sekce napoveda v kapitole 1, podle prvního bodu, který platí. Na začátku nové hry je to `V ošetřovně je Eva. Promluv s ní.`

## 5. Uživatelská příručka

Kotva je textová hra v konzoli. Hraje se psaním příkazů.

### Spuštění

Hra se spouští jako spustitelný soubor `.jar` (po sestavení projektu příkazem `mvn package` vznikne v adresáři `target/`):

```
java -jar target/kotva.jar
```

Pokud máš přímo samotný soubor `kotva.jar`, spusť jej ve složce, kde leží:

```
java -jar kotva.jar
```

Objeví se krátký úvod a místnost, ve které stojíš. Za `>` píšeš příkaz a potvrdíš ho entrem.

### O co jde

Jsi pilot záchranného člunu. Ze stanice Kotva přišlo SOS o úniku a o tom, že se nemá otevírat laboratoř. Signál spadl dřív, než jsi doletěl. Zjisti, co se na stanici stalo, a dostaň se z ní pryč i s tím, kdo tu ještě zůstal.

Hra se dá vyhrát a dá se prohrát. Jak, to příručka neříká. Když nevíš, kam dál, napiš `napoveda`.

### Příkazy

Píšou se bez diakritiky. Na velikosti nezáleží. Každý příkaz je jedno slovo a za ním jen tolik údajů, kolik je tady uvedeno.

| Napíšeš | Co se stane |
| --- | --- |
| jdi mistnost | jdeš do sousedního místa, jehož název hra ukáže ve východech |
| seber vec | vezmeš věc z místa, když ji uneseš a vejde se do batohu |
| poloz vec | položíš věc na zem |
| prozkoumej | znovu vypíšeš místnost |
| prozkoumej batoh | vypíšeš, co neseš |
| prozkoumej vec | podíváš se na věc, která tu je nebo kterou neseš |
| precist text | přečteš text, který na místě je |
| pouzij vec cil | použiješ věc z batohu, někdy na konkrétní cíl |
| otevri vec | otevřeš to, co otevřít jde |
| mluv postava | promluvíš s člověkem, který tu je |
| dej vec postava | podáš věc člověku |
| zadej kod | zadáš kód tam, kde na něj konzole čeká |
| odlet | zkusíš odletět, jen ze svého člunu |
| napoveda | jedna nápověda k tomu, co ještě chybí |
| pomoc | seznam příkazů |
| uloz | uložíš rozehranou hru |
| nacti | načteš uloženou hru |
| konec | skončíš bez uložení |

Slova mistnost, vec, cil, postava a kod v tabulce nejsou skutečné názvy. Skutečné názvy vypisuje hra ve východech, u věcí na zemi a v nápovědě. Batoh má tři místa. Po sebrání a položení hra sama vypíše, co neseš.

### Uložení

`uloz` zapíše hru do souboru `save.txt` ve složce, ze které jsi hru spustil. Stejný soubor se dalším uložením přepíše. `nacti` tě vrátí do uložené místnosti, s uloženým batohem a s uloženým stavem stanice. Když soubor chybí nebo je poškozený, rozehraná hra zůstane, jak je, a hra napíše proč. `konec`, výhra a prohra hru samy neuloží.

## 6. Členové týmu

Každý člen má dva nové příkazy. Každý příkaz a každý rozšiřující prvek má jednoho autora. `uloz` a `nacti` nejsou mezi osmi novými příkazy. Příjmení a `xname` zbylých tří členů doplní tým před odevzdáním, rozdělení příkazů zůstává zachováno.

| Jméno a příjmení | Uživatelské jméno (xname) | Navržené příkazy | Navržené rozšiřující prvky | Další podíl na návrhu |
| --- | --- | --- | --- | --- |
| Patrik Plaňanský | plap04 | prozkoumej, precist | rozvaděč | mapa, texty místností a věcí |
| Kryštof Kubový | *(doplnit)* | pouzij, zadej | — *(implementuje `uloz` a `nacti`)* | proud, karta, čidlo, svorka |
| Tomáš Kotrlík | *(doplnit)* | otevri, odlet | truhla, schránka | výhra a obě prohry |
| Marek Kučera | *(doplnit)* | mluv, dej | Eva, Marek | dialogy |

Základ `jdi`, `seber`, `poloz`, `konec`, `pomoc` a `napoveda` není přiřazený jednomu člověku. `uloz` a `nacti` navrhuje ten, kdo má `pouzij` a `zadej`, protože ukládají proud a kód svorky spolu s ostatním stavem.