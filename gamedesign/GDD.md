# Kotva

Game Design Document pro semestrální textovou adventuru, 4IT107.

Příkazy a názvy míst, věcí a postav se píší **bez diakritiky**. Texty, které hra vypisuje, diakritiku mají. Výjimka: v řádcích `Na zemi leží:`, `Neseš:` a `Východy:` hra píše názvy věcí a míst přesně tak, jak se zadávají v příkazech, tedy bez diakritiky, aby hráč viděl, co má napsat. Na velikosti písmen nezáleží.

## 1. Námět a cíl hry

Hráč je pilot malého záchranného člunu. V 03:10 mu ze stanice Kotva přijde automatické SOS: „Únik. Dok 2. Neotevírej laboratoř.“ Než doletí, signál spadne. Dok 2 je otevřený, posádka rádio nebere, stanice svítí jen nouzově.

**Cíl:** zjistit, že poplach z laboratoře je falešný, donést důkaz technikovi Markovi a odletět s ním.

**Začátek:** hráč sedí ve svém člunu, přisátém k doku 2. Inventář je prázdný. Dveře laboratoře jsou zavřené. Karanténní svorka drží člun u stanice, takže odletět hned nejde. Marek je v dílně za zavřenými dveřmi a hráč k němu do místnosti nikdy nevejde.

**Výhra:** hráč vytáhne záznam z rozbitého čidla, dá ho Markovi a na člunu zadá `odlet`. Marek přijde servisní šachtou, dveře dílny zůstanou zavřené. Oba odletí.

**Prohra, dva způsoby:**

1. Hráč otevře vzorkovou schránku v laboratoři. Únik je pak skutečný a hra skončí.
2. Hráč má záznam z čidla u sebe, Markovi ho nedal a zadá `odlet`. Svorka povolí, ale Marek zůstane na stanici.

`konec` hru jen vypne. Není to výhra ani prohra.

Hra nemá časový limit. Dokud hráč neprohraje, pořád se dá dojít k výhře. Záznam, karta a nářadí se při správném použití nezničí tak, aby další krok zmizel. Jediná věc, která z inventáře odejde natrvalo, je záznam předaný Markovi, a to už je krok k výhře.

## 2. Mapa

Šest míst. Mapa je nakreslená v obrázku `mapa.png`, který leží ve stejné složce jako tento dokument:

![Mapa stanice Kotva](mapa.png)

Zjednodušeně:

```
                 kajuty
                   |
clun —— dok —— prstenec —— dilna
                   |
              laborator
         (na začátku zavřeno, chce kartu)
```

| Odkud | Kam | Na začátku |
| --- | --- | --- |
| clun | dok | otevřeno |
| dok | clun, prstenec | otevřeno |
| prstenec | dok, kajuty, dilna | otevřeno |
| prstenec | laborator | zavřeno, otevře karta, pak už zůstane otevřeno |
| kajuty | prstenec | otevřeno |
| dilna | prstenec | otevřeno |
| laborator | prstenec | otevřeno, jakmile se do ní dá vejít |

Zpátky se chodí stejnými průlezy. Žádná chodba se uprostřed hry nově neobjeví. To, co Marek na konci odemkne, není další místnost. Je to karanténní svorka, která drží člun. Hráč celou dobu může přecházet mezi člunem, dokem, prstencem, kajutami a dílnou.

Do dílny hráč vejde. Dveře, za kterými stojí Marek, jsou vnitřní dveře té místnosti a nedají se projít. Servisní šachta, kterou Marek na konci přijde do člunu, také není místnost. Hráč ji neprochází.

## 3. Lokality

### Clun

Start. Kabina záchranného člunu, přisátá k doku 2. Na panelu je poslední SOS, čte se příkazem `precist sos`. Jediný východ je dok. Tady se zadává `odlet`. Žádná přenosná věc tu na začátku není. **Pro postup povinná:** odtud se odlétá.

### Dok

Prázdný přistávací modul. Záchranný člun posádky chybí, na podlaze jsou jen odřené kolejnice. Na začátku tu leží karta. U stěny je roztržený štítek, ten se jen čte. Východy: clun a prstenec. **Pro postup povinná:** bez karty se laboratoř neotevře.

### Prstenec

Chodba mezi dokem, kajutami, dílnou a laboratoří. Na zdi je nouzové schéma stanice, jen ke čtení. Dveře laboratoře jsou zavřené, dokud hráč v téhle chodbě nepoužije kartu. Žádná přenosná věc tu na začátku není. **Pro postup povinná:** tudy se chodí a tady se kartou otvírá laboratoř.

### Kajuty

Dvě kóje, otevřené skříňky, nedopitý hrnek. Na stole leží deník, jen ke čtení. Z deníku je poznat, že poplach hlásilo jediné čidlo a že kapitán nechtěl laboratoř otevírat. Východ je jen prstenec. Nic se tu neodnáší. **Pro postup nepovinná:** deník je nápověda, výhra jde i bez něj.

### Dilna

Ponk, na začátku na něm leží nářadí, a vnitřní dveře. Za nimi je Marek a ven nechce. Nářadí se dá sebrat. Dveře se nedají otevřít ani kartou. Východ je jen prstenec. **Pro postup povinná:** je tu nářadí a Marek.

### Laborator

Příkaz pro vstup je `jdi laborator`. Vstup jen z prstence a jen po použití karty. Uvnitř je rozbité čidlo, displej a zavřená schránka se vzorkem. Vejít dovnitř je bezpečné. Nebezpečné je až otevření schránky. Záznam z čidla tu na začátku neleží. Objeví se na zemi laboratoře, až hráč nářadím sundá kryt. Východ je prstenec. **Pro postup povinná:** tady vznikne záznam.

## 4. Předměty

Hráč unese nejvýš **4 věci**. V celé hře existují jen tři přenosné, takže limit sám o sobě výhru nezablokuje.

| Věc | Začátek | Dá se nést | K čemu je | Po použití | Nutná k výhře | Tvar v textech hry |
| --- | --- | --- | --- | --- | --- | --- |
| karta | podlaha v doku | ano | v prstenci odemkne laboratoř | zůstane hráči, dveře zůstanou otevřené | ano | kartu |
| naradi | ponk v dílně | ano | v laboratoři sundá kryt čidla | zůstane hráči | ano | nářadí |
| zaznam | není, vznikne pod krytem čidla | ano | důkaz pro Marka, nebo sobecký odlet | když ho dostane Marek, zmizí z hry | ano | záznam |

Sloupec „Tvar v textech hry“ se používá ve větách `Sebral jsi …` a `Položil jsi …`.

Pevné věci, nejdou sebrat ani položit: sos, stitek, schema, denik, displej, cidlo, schranka, dvere v dílně.

`prozkoumej` u přenosných věcí, když je hráč má u sebe nebo je vidí:

- karta: bílá servisní karta, na rubu je ručně laboratoř
- naradi: šroubovák a malý klíč na kryt čidla
- zaznam: čip z čidla 2, pořád stejná hodnota úniku, vedle ruční značka, že schránka drží tlak

Když hráč kartu nebo nářadí položí, může je znovu sebrat. Když položí záznam, taky. Předání Markovi je jediný způsob, jak o záznam přijít, a pak už ho k výhře nepotřebuje.

## 5. Postavy

### Marek, dilna

Technik. Celou hru stojí za vnitřními dveřmi dílny. Do místnosti hráče nepustí a sám jí neprojde. Na konci odejde servisní šachtou rovnou do člunu, mimo mapu.

`mluv marek` jen v dílně. Jinde: `Marek tu není.`

Dokud nedostal záznam, a hráč ho u sebe nemá:

`Zpoza dveří: „Jestli jsi záchrana, laboratoř neotvírej. Čidlo řve od tří. Já odsud nevylezu, dokud neuvidím záznam z čidla. Pode dveře. Nikam nejdu.“`

Když hráč záznam u sebe má a Marek ho ještě nedostal:

`„Slyším, že něco neseš. Dej mi ten záznam pode dveře.“`

`dej zaznam marek` v dílně, hráč záznam má, Marek ho ještě nemá: záznam zmizí z inventáře. Marek řekne:

`„Stejná hodnota pořád dokola. Schránka držela. Čidlo je mrtvé. Pouštím karanténní svorku. Do člunu vlezu servisní šachtou, dveře dílny nechám zavřené. Až budeš ready, odleť.“`

Od té chvíle svorka člun pouští a `mluv marek` v dílně vypíše: `„Svorka je volná. Běž na člun a odleť, já tam budu.“` Dveře dílny zůstávají zavřené.

`dej karta marek` nebo `dej naradi marek`: `„To si nevezmu. Chci záznam z čidla.“` Věc zůstane hráči.

Jinde než v dílně `dej` Markovi: `Marek tu není.`

U `dej` se kontroluje v tomto pořadí a vypíše se první hláška, která platí:

1. Postava není `marek`, například `dej karta kapitan`: `Takovou postavu tu nevidíš.`
2. Hráč není v dílně: `Marek tu není.`
3. Hráč věc nemá v inventáři, například `dej zaznam marek` bez záznamu: `To u sebe nemáš.`
4. Věc není záznam: `„To si nevezmu. Chci záznam z čidla.“`
5. Jinak se záznam předá, jak je popsáno výše.

U `mluv` platí totéž: jiná postava než `marek` vypíše `Takovou postavu tu nevidíš.`, mimo dílnu `Marek tu není.`

Marek nic jiného nepřijímá, s hráčem nebojuje a po stanici ho hráč nevodí.

## 6. Herní mechaniky

### Pohyb

`jdi` a název sousedního místa, například `jdi dok`.

- Cesta neexistuje: `Tam se odsud nedá jít.` Hráč zůstane.
- `jdi laborator` z prstence, dokud jsou dveře zavřené: `Dveře laboratoře jsou na kartu.` Hráč zůstane v prstenci.
- Po odemčení už `jdi laborator` vejde a později i zpátky.
- Po vstupu hra vypíše název místa, statický popis, řádek s přenosnými věcmi, které tu právě leží, a východy.

Výpis místa má vždy tyto řádky v tomto pořadí, bez prázdných řádků mezi nimi:

1. nadpis velkými písmeny podle tabulky níže,
2. statický popis jako jeden řádek,
3. `Na zemi leží: …`, jen když tu nějaká přenosná věc leží,
4. `Východy: …` v pořadí podle tabulky. Laboratoř se v prstenci vypisuje i tehdy, když je zavřená.

| Místo v příkazu | Nadpis | Východy v tomto pořadí |
| --- | --- | --- |
| clun | ČLUN | dok |
| dok | DOK 2 | clun, prstenec |
| prstenec | PRSTENEC | dok, kajuty, dilna, laborator |
| kajuty | KAJUTY | prstenec |
| dilna | DÍLNA | prstenec |
| laborator | LABORATOŘ | prstenec |

Stejný výpis se objeví po spuštění nové hry (hráč je na člunu), po `prozkoumej` bez parametru a po úspěšném `nacti`.

Statický popis přenosné věci neobsahuje. Když v místnosti aspoň jedna leží, hra pod popis přidá `Na zemi leží: karta.` Více věcí oddělí čárkou, v pořadí, v jakém tu přibyly. Když tu žádná není, ten řádek se nevypíše. Pevné věci zůstávají ve statickém popisu, protože se neodnášejí. Položí-li hráč nářadí v kajutách, statický text kajut se nezmění a přibude `Na zemi leží: naradi.`

Statické popisy:

- clun: `Sedíš v kabině člunu, přisátého k doku 2. Na panelu svítí poslední SOS.`
- dok: `Přistávací modul je prázdný. Člun posádky chybí. U stěny je roztržený štítek.`
- prstenec: `Kruhová chodba. Na zdi je nouzové schéma. Dveře laboratoře jsou zavřené.` Po odemčení se poslední věta změní na `Dveře laboratoře jsou otevřené.`
- kajuty: `Otevřené skříňky a nedopitý hrnek. Na stole leží deník.`
- dilna, dokud Marek záznam nedostal: `Ponk a vnitřní dveře. Zpoza nich je slyšet Marek.`
- dilna po předání záznamu: `Ponk a vnitřní dveře. Zpoza nich Marek odpovídá a čeká, až odletíš. Dveře zůstávají zavřené.`
- laborator: `Nouzové světlo, čidlo s červenou kontrolkou a displej. U zdi je zavřená schránka s nápisem NEOTEVÍRAT.` Po sundání krytu se tento popis nemění.

### Čtení

`precist` a název. Text se jen vypíše, stav světa se nezmění. Číst jde jen v místnosti, kde věc je.

- `precist sos` na člunu: `„Únik. Dok 2. Neotevírej laboratoř.“ Pod tím je čas 03:10 a pak už nic. Signál spadl.`
- `precist stitek` v doku: `Laboratoř. Vzorek 4. Neotevírat schránku. Zbytek je utržený.`
- `precist schema` v prstenci: `Dok, prstenec, kajuty, dílna, laboratoř. Laboratoř je na schématu označená jako karanténa.`
- `precist denik` v kajutách: `03:02 Čidlo v laboratoři hlásí únik. Jen to jedno. 03:04 Kapitán: laboratoř neotvírat, jedeme záchranným modulem. 03:06 Marek nejde. Zavřel se v dílně a nikomu neotevře, dokud neuvidí důkaz.`
- `precist displej` v laboratoři: `Čidlo 2: ÚNIK. Pořád stejná hodnota, žádný nárůst. Pod displejem je tužkou: schránka drží, čidlo lže.`

Jinde nebo u špatného názvu: `To se tady číst nedá.`

### Inventář

`inventar` vypíše dva řádky. První je `Neseš: karta, naradi` (věci oddělené čárkou, v pořadí, v jakém je hráč sebral), nebo `Nemáš u sebe nic.` Druhý je `Obsazeno: X/4`, kde X je počet nesených věcí.

`seber karta` přesune věc z místa do inventáře a vypíše `Sebral jsi kartu.` (tvar věci podle tabulky v kapitole 4). Selže, když tu není (`To tady není.`), když už ji hráč nese (`To už máš u sebe.`), když je pevná (`To neuneseš.`) nebo když už jsou 4 věci (`Víc toho neuneseš. Maximum jsou 4 věci.`).

`poloz karta` položí věc na zem aktuálního místa a vypíše `Položil jsi kartu.` Věc přibude na konec řádku `Na zemi leží`. Bez ní: `To u sebe nemáš.`

### Použití věcí, pořadí kontrol

Použít jde jen věc, kterou hráč nese. Věc ležící na zemi ani neznámá věc (`pouzij banan`) použít nejde: `To u sebe nemáš.`

U každého `pouzij` se kontroluje v tomto pořadí a vypíše se první hláška, která platí:

1. Hráč věc nemá v inventáři: `To u sebe nemáš.`
2. Zadaný cíl se k věci nehodí (platí v jakémkoli místě): `Karta se na to nehodí.`, `Nářadí se na to nehodí.`, u záznamu jeho vlastní hláška, jinak `To se na to nehodí.`
3. Chybí cíl, který věc potřebuje, nebo tu žádný není: `Na co chceš nářadí použít?`, `Tady nejsou dveře, ke kterým by se karta hodila.` nebo `Tady žádné čidlo není.`
4. Akce už byla provedena: `Dveře laboratoře už jsou otevřené.` nebo `Kryt už je dole a záznam jsi vytáhl.`
5. Jinak se akce provede.

### Karta a laboratoř

`pouzij karta` v prstenci, hráč kartu má, dveře jsou zavřené: dveře se odemknou a zůstanou otevřené. Karta zůstane v inventáři. Text: `Zámek laboratoře cvakne. Dveře zůstávají otevřené.`

Už otevřené: `Dveře laboratoře už jsou otevřené.`

Jinde než v prstenci: `Tady nejsou dveře, ke kterým by se karta hodila.`

Bez karty: `To u sebe nemáš.`

`otevri` na dveře laboratoře nebo na dveře dílny kartu nenahrazuje. V prstenci `otevri dvere` napíše `Dveře laboratoře se otvírají kartou.` V dílně `otevri dvere` napíše `Marek je drží zevnitř. Tudy neprojdeš.`

### Čidlo

`pouzij naradi cidlo` jen v laboratoři, s nářadím v inventáři, dokud záznam nevznikl: kryt spadne, na zemi laboratoře se objeví zaznam, nářadí zůstane hráči. Text: `Odšroubuješ kryt. Uvnitř není trhlina ani pěna, jen záznamová karta čidla. Vypadla na zem.`

Podruhé: `Kryt už je dole a záznam jsi vytáhl.`

Bez nářadí: `To u sebe nemáš.`

Mimo laboratoř: `Tady žádné čidlo není.`

`pouzij naradi` bez cíle: `Na co chceš nářadí použít?`

`pouzij karta dvere` v prstenci je totéž jako `pouzij karta`. Jiný cíl u karty, třeba `pouzij karta cidlo`: `Karta se na to nehodí.` Stav se nezmění.

`pouzij naradi` na cokoliv jiného než `cidlo`, třeba `pouzij naradi schranka`: `Nářadí se na to nehodí.`

`pouzij zaznam` na cokoliv: `Záznam se nepoužívá takhle. Dej ho Markovi, nebo s ním odleť z člunu.`

Jakákoliv jiná dvojice věci a cíle: `To se na to nehodí.`

### Prozkoumání

`prozkoumej` u pevné věci, která je v místnosti:

- schranka: `Kovová schránka, těsnění celé. Nápis: NEOTEVÍRAT. Vzorek je stabilní, dokud je schránka zavřená.`
- cidlo, dokud je kryt nahoře: `Kryt čidla je přišroubovaný nakřivo. Kontrolka bliká červeně.`
- cidlo po sundání krytu: `Kryt je dole. Uvnitř byla jen záznamová karta, žádná trhlina.`
- denik, sos, stitek, schema, displej: `To se čte příkazem precist.` Text samotný `prozkoumej` nevypíše.
- dvere v dílně: `Vnitřní dveře. Drží je Marek. Nejdou otevřít.`
- dvere v prstenci, dokud jsou zavřené: `Dveře laboratoře. Otevřou se kartou.`
- dvere v prstenci po odemčení: `Dveře laboratoře jsou otevřené.`

### Schránka a otevírání

`otevri schranka` v laboratoři: schránka se otevře, hra vypíše prohru a skončí. `Těsnění sykne. To, co mělo zůstat ve schránce, je v místnosti. Prohra.`

Mimo laboratoř: `Tady žádná schránka není.`

`otevri dvere` v prstenci: `Dveře laboratoře se otvírají kartou.` V dílně: `Marek je drží zevnitř. Tudy neprojdeš.` Jinde: `Tady žádné takové dveře nejsou.`

Jiné `otevri`, třeba `otevri denik`: `To otevřít nejde.` Čtení je `precist`, ne `otevri`.

### Odlet

`odlet` jen na člunu. Jinde: `Odletět můžeš jen ze svého člunu.`

- Marek ještě nedostal záznam a hráč ho nemá u sebe: `Karanténní svorka člun drží. Poplach z laboratoře pořád běží.` Hra pokračuje. Tohle není prohra, ani když záznam leží někde na zemi.
- Hráč má záznam u sebe a Marek ho nedostal: svorka povolí, hra skončí prohrou. `Přiložíš záznam ke svorce a ta povolí. Odlepíš se od Kotvy. Marek zůstane v dílně. Prohra.`
- Marek záznam dostal: výhra, i když hráč už záznam u sebe nemá. `Svorka je volná. Než se odlepíš, v přechodové komoře cvakne poklop a Marek si sedne na sedačku. Nic neříká. Vyhrál jsi.`

Sobecký odlet tedy nejde omylem na začátku. Jde až ve chvíli, kdy hráč důkaz má a místo Markovi ho použije na svorku.

### Nápověda a pomoc

`pomoc` vždy vypíše seznam příkazů z kapitoly 9. Stav hry nemění.

`napoveda` vypíše jednu větu podle prvního bodu, který ještě není hotový:

- hráč nemá kartu a laboratoř je zavřená: `Karta od laboratoře leží v doku.`
- laboratoř je zavřená a hráč kartu má: `Kartu použij v prstenci.`
- záznam ještě nevznikl a hráč nemá nářadí: `Nářadí je na ponku v dílně.`
- záznam ještě nevznikl a hráč nářadí má: `Nářadím sundej v laboratoři kryt čidla.`
- záznam existuje a Marek ho nemá: `Záznam z čidla dej Markovi v dílně. Když s ním odletíš ty, necháš ho tam.`
- Marek záznam má: `Vrať se na člun a zadej odlet. Schránku v laboratoři neotvírej.`

Když záznam leží v nějaké místnosti a není u hráče ani u Marka, třetí a čtvrtá věta se přeskočí a pátá platí pořád. Hráč ho má jít sebrat.

### Uložení a načtení

`uloz` zapíše stav do `save.txt` ve složce, odkud se hra spouští, a starý soubor přepíše. `Hra uložena do save.txt.`

`nacti` ho načte, vypíše `Hra načtena.` a pod tím výpis místa, kde hráč stojí. Když soubor není: `Žádná uložená hra.` Když soubor je, ale nejde přečíst nebo mu chybí uložený stav: `Uložená hra je poškozená.` V obou případech se rozehraná hra v paměti nezmění.

Soubor je poškozený i tehdy, když v něm chybí některý údaj z kapitoly 8, obsahuje neznámé místo nebo věc, inventář má víc než 4 věci nebo je záznam zároveň u hráče i u Marka.

`konec` neukládá. Vypíše `Hra ukončena. Nic se neukládá.` a program skončí.

Výhra a prohra se neukládají. Hra v tu chvíli vypíše text výhry nebo prohry a program skončí. Další spuštění začne novou hru, dokud hráč nezadá `nacti`.

## 7. Data načtená při spuštění

Nová hra si svět vezme z dat hry, ne z uložené pozice. Nové místo nebo nový text má přibýt do těchto dat, ne do chování příkazů.

Načítá se:

- místa: název v příkazu, nadpis, statický popis, východy v pořadí pro výpis, které východy jsou na začátku zavřené; prstenec má dva popisy (zavřené a otevřené dveře laboratoře), dílna také dva (před předáním záznamu a po něm)
- přenosné věci: název, popis, tvar v textech hry (kartu, nářadí, záznam), počáteční místo, nebo že záznam ještě neexistuje
- pevné věci ke čtení: kde jsou a jaký text `precist` vypíše
- Marek: místo, tři fáze řeči (bez záznamu, záznam u hráče, záznam předaný)
- schránka a čidlo: kde jsou a v jakém stavu začínají (schránka zavřená, kryt čidla nahoře)
- svorka: není to věc v místnosti, jen stav „drží člun“ na začátku hry
- stálé texty výhry, obou proher a chyb, kapacita 4, soubor `save.txt`

Popisy míst a Marekova řeč se do uložené hry znovu nezapisují.

## 8. Uložení rozehrané hry

Do `save.txt` patří jen to, co se během hraní změnilo.

- aktuální místo hráče
- obsah inventáře v pořadí, v jakém věci přibývaly
- kde leží karta a nářadí, nebo že je hráč nese; když leží víc věcí v jedné místnosti, i jejich pořadí (podle něj se vypisuje `Na zemi leží`)
- jestli už záznam vznikl, kde leží, jestli je v inventáři, nebo jestli ho má Marek
- jestli jsou dveře laboratoře odemčené
- jestli už byl sundán kryt čidla

Když je `save.txt` poškozený nebo nečitelný, `nacti` vypíše `Uložená hra je poškozená.` a aktuální hra se nezmění.

Příklad. Hráč sundal kryt, záznam má v kapse, stojí v prstenci a dveře laboratoře jsou otevřené. Po načtení nesmí kryt být zpátky, záznam nesmí ležet znovu na zemi laboratoře a laboratoř nesmí být zavřená. Marek pořád čeká na předání, protože záznam ještě nedostal.

## 9. Ovládání

Hráč píše příkazy do konzole. Hra po každém vypíše výsledek a čeká. `Jdi Dok` je totéž jako `jdi dok`. `jdi laboratoř` s diakritikou není platné místo, takže vypíše `Tam se odsud nedá jít.` Platí `laborator`.

| Příkaz | Parametry | Co udělá |
| --- | --- | --- |
| jdi | název místa | přechod |
| seber | název věci | do inventáře |
| poloz | název věci | na zem |
| inventar | žádné | výpis inventáře |
| prozkoumej | nic, nebo věc | popis místa nebo věci |
| precist | sos, stitek, schema, denik, displej | vypíše text |
| pouzij | věc, někdy i cíl | karta otevře dveře, naradi cidlo sundá kryt, jiná dvojice se odmítne |
| otevri | schranka nebo dvere | schránka je prohra, dveře se podle místa odmítnou |
| mluv | marek | řeč podle fáze |
| dej | věc a marek | předání |
| napoveda | žádné | jedna nápověda |
| pomoc | žádné | seznam příkazů |
| uloz | žádné | zápis save.txt |
| nacti | žádné | načtení save.txt |
| odlet | žádné | jen na člunu, výhra nebo prohra nebo odmítnutí |
| konec | žádné | konec bez uložení |

Neznámý příkaz: `Tomu nerozumím. Napiš pomoc.`

Chybí parametr u `jdi`: `Zadej, kam mám jít.` U `seber`: `Co mám sebrat?` U `poloz`: `Co mám položit?` U `precist`: `Co mám přečíst?` U `pouzij`: `Co mám použít?` U `dej` bez věci: `Co mám dát?` U `dej` bez postavy: `Komu to mám dát?` U `mluv`: `S kým mám mluvit?` U `otevri`: `Co mám otevřít?`

`prosim otevri dvere` je neznámý příkaz. Hra volným větám nerozumí.

Víc slov, než kolik parametrů příkaz v tabulce má, je také neznámý příkaz, například `jdi dok rychle` nebo `inventar vsechno`: `Tomu nerozumím. Napiš pomoc.` Příkazy bez parametrů (`inventar`, `napoveda`, `pomoc`, `uloz`, `nacti`, `odlet`, `konec`) žádné slovo navíc nepřijímají. `pouzij` přijme věc a nejvýš jeden cíl, `dej` přesně věc a postavu, ostatní nejvýš jedno slovo.

`prozkoumej` bez parametru znovu vypíše aktuální místo. `prozkoumej` na věc, která tu není a není v inventáři: `To tady nevidíš.`

## 10. Ukázka průběhu

```
ČLUN
Sedíš v kabině člunu, přisátého k doku 2. Na panelu svítí poslední SOS.
Východy: dok

> precist sos
„Únik. Dok 2. Neotevírej laboratoř.“ Pod tím je čas 03:10 a pak už nic. Signál spadl.

> odlet
Karanténní svorka člun drží. Poplach z laboratoře pořád běží.

> jdi dok
DOK 2
Přistávací modul je prázdný. Člun posádky chybí. U stěny je roztržený štítek.
Na zemi leží: karta.
Východy: clun, prstenec

> seber karta
Sebral jsi kartu.

> jdi prstenec
PRSTENEC
Kruhová chodba. Na zdi je nouzové schéma. Dveře laboratoře jsou zavřené.
Východy: dok, kajuty, dilna, laborator

> jdi laborator
Dveře laboratoře jsou na kartu.

> pouzij karta
Zámek laboratoře cvakne. Dveře zůstávají otevřené.
```

### Vítězná cesta

Od nové hry:

1. `jdi dok`
2. `seber karta`
3. `jdi prstenec`
4. `jdi dilna`
5. `seber naradi`
6. `jdi prstenec`
7. `pouzij karta`
8. `jdi laborator`
9. `pouzij naradi cidlo`
10. `seber zaznam`
11. `jdi prstenec`
12. `jdi dilna`
13. `dej zaznam marek`
14. `jdi prstenec`
15. `jdi dok`
16. `jdi clun`
17. `odlet`

Po kroku 17 hra vypíše text výhry z kapitoly 6 a skončí. Deník, štítek, schéma a displej k výhře nejsou potřeba. Jsou tam proto, aby hráč poznal, že laboratoř otevřít smí a schránku ne.

### Prohrávající cesty

V laboratoři `otevri schranka`. Hra skončí textem o syknutí těsnění.

Nebo po `seber zaznam`, bez `dej zaznam marek`, dojít na člun a zadat `odlet`. Hra skončí textem o tom, že Marek zůstal v dílně.
