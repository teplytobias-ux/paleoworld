# Paleoworld – prehistorický Overworld (Fabric 1.21.1)

Mod přepíše generování celého Overworldu na prehistorický svět. Funguje jen v **nově vytvořených světech**.

## Co je uvnitř
- **Karbonský les** – vlhký mlžný les s obřími stromy, kapradinami, popadanými kmeny, houbami (obrázek 1)
- **Křídový břeh** – cykasy, araukárie a kapradiny kolem vody, balvany (obrázek 2)
- **Sopečná pláň** – vzácný biom (cca 3–5 % světa) s **kuželovitými sopkami**, kráterem plným lávy a kouřem, popelem a řídkou vegetací (obrázek 3)
- **Pravěké moře** – místo oceánů
- 5 druhů stromů: Lepidodendron, Sigillaria, kapradina stromová, cykas, araukárie. Každý biom má 3 z nich a hra je v něm náhodně rozmisťuje.
- Ke každému stromu jsou **kmen, listí a sazenice** (sazenice vyrostou do stejného stromu, jaký je ve světě). Najdeš je v kreativní záložce „Prehistorický svět“.
- Z kmenů se v craftingu dělají prkna (4 ks dubových prken).

## Jak z toho udělat hotový mod (.jar) – bez instalace čehokoliv
1. Zaregistruj se zdarma na https://github.com a vytvoř **New repository** (název třeba `paleoworld`, Public).
2. V repozitáři dej **Add file → Upload files** a přetáhni dovnitř **obsah** rozbalené složky (ne samotnou složku). Pozor, musí se nahrát i skrytá složka `.github`. Pokud se nenahraje, vytvoř soubor ručně: **Add file → Create new file**, do názvu napiš `.github/workflows/build.yml` a vlož obsah souboru ze zipu. Potom dej **Commit changes**.
3. Otevři záložku **Actions**. Sestavení se spustí samo (trvá 3–6 minut). Když je u něj zelená fajfka, otevři ho a dole v části **Artifacts** stáhni `paleoworld-mod`.
4. Rozbal stažený zip. Uvnitř je `paleoworld-1.0.0.jar`, to je tvůj mod.

## Instalace v CurseForge
1. V CurseForge appce vytvoř **nový profil: Minecraft 1.21.1, loader Fabric**.
2. Přidej do profilu mod **Fabric API** (vyhledat v appce) a mody s prehistorickými zvířaty, které musí být taky pro **Fabric 1.21.1**.
3. U profilu klikni na tři tečky → **Open Folder** → složka `mods` a vlož tam `paleoworld-1.0.0.jar`.
4. Spusť hru, **Create New World**. Výchozí typ světa (Default) už je prehistorický.

## Textury
Textury jsou jen provizorní (generované). Nahraď je svými PNG 16×16 v `src/main/resources/assets/paleoworld/textures/block/` (stejné názvy souborů), pak nahraj změny na GitHub a stáhni nový build.
- `*_log.png` kmen (bok), `*_log_top.png` kmen (řez), `*_leaves.png` listí, `*_sapling.png` sazenice

## Když něco nejde
- **Sestavení na GitHubu selže (červený křížek):** otevři to sestavení, zkopíruj posledních ~30 řádků chyby a pošli mi je. Pokud tam stojí, že nenašlo Fabric API verzi, otevři `gradle.properties` a změň `fabric_version` na aktuální verzi pro 1.21.1 z https://modrinth.com/mod/fabric-api/versions.
- **Hra spadne při vytváření světa:** pošli mi soubor `logs/latest.log` z profilu.
- Běžné pravidlo: napoprvé se objeví nějaká chyba, protože kód nešel ověřit v samotné hře. Oprava je rychlá.

## Co mod zatím nemá
Vesnice a jiné vanilla struktury kromě dolů, pevností a zřícených portálů; vlastní moby (ty doplníš z CurseForge). Jestli mody se zvířaty nespawnují v našich biomech, pošli mi jejich názvy.
