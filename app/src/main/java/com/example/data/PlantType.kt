package com.example.data

class PlantType(
    val key: String,
    val displayName: String,
    val scientificName: String,
    val icon: String,
    val primaryColor: Long, // hex value for Jetpack Compose
    val secondaryColor: Long,
    val realWaterDays: Int,       // watering frequency in days in real-life tracking
    val simDurationSeconds: Int,  // watering frequency in seconds in simulation mode
    val description: String,
    val careTip: String,
    val category: String          // Category added for categorization
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is PlantType) return false
        return key == other.key
    }

    override fun hashCode(): Int = key.hashCode()

    fun getTranslatedName(language: String): String {
        if (language == "EN") return displayName
        when (key) {
            "PEACE_LILY" -> return "Lopatkovec"
            "SNAKE_PLANT" -> return "Svokrin jazyk"
            "SUCCULENT" -> return "Eševéria (Sukulent)"
            "MONSTERA" -> return "Monstera skvostná"
            "FIDDLE_LEAF_FIG" -> return "Figovník lýralistý"
            "SUNFLOWER" -> return "Mini slnečnica"
            "ORCHID" -> return "Mora (Orchidea)"
            "VENUS_FLYTRAP" -> return "Mucholapka podivná"
            "BONSAI" -> return "Borievkový bonsaj"
            "IVY" -> return "Brečtan popínavý"
            "RED_ROSE" -> return "Červená ruža"
            "LAVENDER" -> return "Levanduľa lekárska"
            "GERANIUM" -> return "Muškát krúžkovaný"
            "DANDELION" -> return "Púpava lekárska"
            "DAISY" -> return "Sedmokráska obyčajná"
            "MARIGOLD" -> return "Nechtík lekársky"
            "NETTLE" -> return "Pŕhľava dvojdomá"
            "SNOWDROP" -> return "Snežienka jarná"
            "CHAMOMILE" -> return "Rumanček kamilkový"
            "POPPY" -> return "Mak vlčí"
            "CORNFLOWER" -> return "Nevädza poľná"
            "EDELWEISS" -> return "Plesnivec alpínsky"
            "LILY_OF_THE_VALLEY" -> return "Konvalinka voňavá"
            "CALTHA" -> return "Záružlie močiarne"
            "VIOLET" -> return "Fialka voňavá"
            "PRIMROSE" -> return "Prvosienka jarná"
            "CHICORY" -> return "Čakanka obyčajná"
            "YARROW" -> return "Rebríček obyčajný"
            "LINDEN" -> return "Lipa malolistá"
            "SWEET_BASIL" -> return "Bazalka pravá"
            "FORGET_ME_NOT" -> return "Nezábudka močiarna"
            "PERIWINKLE" -> return "Zimozeleň menšia"
            "LUNGWORT" -> return "Pľúcnik lekársky"
            "POTOSOVNIK" -> return "Potosovec (Divý Jano)"
            "DRACENA" -> return "Dracéna"
            "ZAMIOKULKAS" -> return "Zamiokulkas"
            "ALOE_VERA" -> return "Aloa pravá"
            "TUC_NOLIST" -> return "Tučnolist"
            "VIANOCNY_KAKTUS" -> return "Vianočný kaktus"
            "KALANCHOA" -> return "Kalanchoa"
            "FIALKA_AFRICKA" -> return "Africká fialka"
            "ZELENEC" -> return "Zelenec chochlatý"
            "FIKUS_BENZAMIN" -> return "Fikus benjamín"
        }
        val parts = displayName.split(" ")
        if (parts.size >= 2) {
            val descPart = parts.subList(0, parts.size - 1).joinToString(" ")
            val genPart = parts.last()
            
            val transDesc = when (descPart) {
                "High Tatra" -> "Vysokotatranský"
                "Danube Blue" -> "Dunajský modrý"
                "Karpaten Crest" -> "Karpatský"
                "Spis Gold" -> "Spišský zlatý"
                "Hron Meadow" -> "Hronský"
                "Bystrica Bloom" -> "Bystrický"
                "Fatran Green" -> "Fatranský zelený"
                "Liptov Dew" -> "Liptovský"
                "Orava Velvet" -> "Oravský zamatový"
                "Devin Sun" -> "Devínsky slnečný"
                "Tatra Crest" -> "Tatranský hrebeň"
                "Strečno Star" -> "Strečnianska hviezda"
                "Krivan Peak" -> "Krivánsky"
                "Gemer Gem" -> "Gemerský drahokam"
                "Tokaj Golden" -> "Tokajský zlatý"
                "Poloniny Shade" -> "Poloninský tieň"
                "Zemplin Sun" -> "Zemplínsky slnečný"
                "Muran Rose" -> "Muránska ruža"
                "Vratna Dew" -> "Vrátňanská rosa"
                "Spis Forest" -> "Spišský lesný"
                "Zobor Bloom" -> "Zoborský kvet"
                "Slovak Paradise" -> "Slovenský raj"
                "Levoča Silver" -> "Levočský strieborný"
                "Sitno Mist" -> "Sitnianska hmla"
                "Bojnice Tale" -> "Bojnická rozprávka"
                "Zilina Green" -> "Žilinský zelený"
                "Trencin Crown" -> "Trenčianska koruna"
                "Bardejov Pearl" -> "Bardejovská perla"
                "Nitra Slopes" -> "Nitriansky svah"
                "Dunajec Ribbon" -> "Dunajecká stuha"
                "Silver Satin" -> "Strieborný satén"
                "Golden Glory" -> "Zlatá sláva"
                "Pink Princess" -> "Ružová princezná"
                "Midnight Velvet" -> "Polnočný zamat"
                "Neon Shimmer" -> "Neónový lesk"
                "Emerald Star" -> "Smaragdová hviezda"
                "Copper Crest" -> "Medený hrebeň"
                "Ruby Red" -> "Rubínová červená"
                "Variegated Glow" -> "Pestrá žiara"
                "Lemon Ice" -> "Citrónový ľad"
                "Snowy Peak" -> "Snežný vrchol"
                "Tropic Sun" -> "Tropické slnko"
                "Desert Pearl" -> "Púštna perla"
                "Misty Meadow" -> "Hmlistá lúka"
                "Forest Green" -> "Lesná zelená"
                "Sunset Aura" -> "Aura západu slnka"
                "Royal Velvet" -> "Kráľovský zamat"
                "Spotted Marble" -> "Škvrnitý mramor"
                "Striated Flame" -> "Pruhovaný plameň"
                "Gilded Lace" -> "Pozlátená čipka"
                "Silver Spire" -> "Strieborná veža"
                "Greenhouse Queen" -> "Kráľovná skleníka"
                "Noble King" -> "Vznešený kráľ"
                "Imperial Brocade" -> "Cársky brokát"
                "Feather Crest" -> "Páperový hrebeň"
                "Misty Cascade" -> "Hmlistá kaskáda"
                "Golden Freesia" -> "Zlatá frézia"
                "Morning Zephyr" -> "Ranný vánok"
                "Prime Meridian" -> "Hlavný poludník"
                "Summer Solstice" -> "Letný slnovrat"
                "Autumn Equinox" -> "Jesenná rovnodennosť"
                "Cosmic Nebula" -> "Vesmírna hmlovina"
                "Aura Lumina" -> "Svetelná aura"
                "Pink Opal" -> "Ružový opál"
                "Velvet Plume" -> "Zamatové perie"
                "Emerald Frond" -> "Smaragdový list"
                "Green Sprout" -> "Zelený výhonok"
                "Lace Ruffle" -> "Čipkovaný volán"
                "Sweet Feather" -> "Sladké pierko"
                "Dragon Claw" -> "Dračí pazúr"
                "Herbal Shield" -> "Bylinný štít"
                "Brave Crown" -> "Odvážna koruna"
                "Crimson Dagger" -> "Karmínová dýka"
                "Bright Sword" -> "Jasný meč"
                "Trio Arrow" -> "Trojitý šíp"
                "Sweet Heart" -> "Sladké srdce"
                "Foliage Medallion" -> "Listový medailón"
                "Mint Rosette" -> "Mätová ružica"
                "Sage Button" -> "Šalviový gombík"
                "Dewy Ribbon" -> "Rosná stuha"
                else -> descPart
            }
            
            val transGen = when (genPart) {
                "Philodendron" -> "Filodendron"
                "Anthurium" -> "Antúria"
                "Calathea" -> "Kalatea"
                "Alocasia" -> "Alokázia"
                "Syngonium" -> "Syngónium"
                "Peperomia" -> "Pieprovec"
                "Aglaonema" -> "Aglaonéma"
                "Maranta" -> "Maranta"
                "Pilea" -> "Pilea"
                "Dieffenbachia" -> "Difenbachia"
                "Echeveria" -> "Eševéria"
                "Haworthia" -> "Havortia"
                "Aloe" -> "Aloe"
                "Sedum" -> "Rozchodník"
                "Crassula" -> "Tučnolist"
                "Kalanchoe" -> "Kalanchoa"
                "Sempervivum" -> "Skalnica"
                "Euphorbia" -> "Prýštec"
                "Mammillaria" -> "Mamilária"
                "Opuntia" -> "Opuncia"
                "Rosa" -> "Ruža"
                "Orchis" -> "Orchidea"
                "Tulipa" -> "Tulipán"
                "Begonia" -> "Begónia"
                "Jasminum" -> "Jazmín"
                "Gardenia" -> "Gardénia"
                "Hibiscus" -> "Ibištek"
                "Chrysanthemum" -> "Chryzantéma"
                "Hydrangea" -> "Hortenzia"
                "Lavandula" -> "Levanduľa"
                "Mentha" -> "Mäta"
                "Ocimum" -> "Bazalka"
                "Rosmarinus" -> "Rozmarín"
                "Thymus" -> "Tymian"
                "Salvia" -> "Šalvia"
                "Origanum" -> "Oregano"
                "Coriandrum" -> "Koriander"
                "Petroselinum" -> "Petržlen"
                "Melissa" -> "Medovka"
                "Anethum" -> "Kôpor"
                "Adiantum" -> "Netík"
                "Asplenium" -> "Slezinník"
                "Nephrolepis" -> "Nefrolepka"
                "Platycerium" -> "Parohovec"
                "Polystichum" -> "Papraď"
                "Davallia" -> "Davália"
                "Cyathea" -> "Cyatea"
                "Pellaea" -> "Pelea"
                "Rumohra" -> "Rumora"
                "Selaginella" -> "Selaginela"
                "Dracaena" -> "Dracéna"
                "Spathiphyllum" -> "Lopatkovec"
                "Chlorophytum" -> "Zelenec"
                "Epipremnum" -> "Potovec"
                "Hedera" -> "Brečtan"
                "Chamaedorea" -> "Chamedorea"
                "Sansevieria" -> "Sansevieria"
                "Ficus" -> "Fikus"
                "Fittonia" -> "Fitónia"
                "Zamioculcas" -> "Zamiokulkas"
                "Phalaenopsis" -> "Mora"
                "Cymbidium" -> "Cymbidium"
                "Dendrobium" -> "Dendróbium"
                "Guzmania" -> "Guzmánia"
                "Tillandsia" -> "Tilandsia"
                "Vriesea" -> "Vriesea"
                "Neoregelia" -> "Neoregélia"
                "Aeollanthus" -> "Aeollanthus"
                "Billbergia" -> "Bilbergia"
                "Catasetum" -> "Catasetum"
                "Nepenthes" -> "Krčiažnik"
                "Dionaea" -> "Mucholapka"
                "Drosera" -> "Rosička"
                "Sarracenia" -> "Saracénia"
                "Pinguicula" -> "Tučnica"
                "Utricularia" -> "Bublinatka"
                "Heliamphora" -> "Heliamfora"
                "Darlingtonia" -> "Darlingtonia"
                "Cephalotus" -> "Cefalotus"
                "Aldrovanda" -> "Aldrovandka"
                "Juniperus" -> "Borievka"
                "Acer" -> "Javor"
                "Pinus" -> "Borovica"
                "Ulmus" -> "Brest"
                "Carmona" -> "Karmona"
                "Podocarpus" -> "Podokarpus"
                "Schefflera" -> "Šeflera"
                "Adenium" -> "Adenium"
                "Zanthoxylum" -> "Zanthoxylum"
                "Clematis" -> "Plamienok"
                "Passiflora" -> "Mučenka"
                "Thunbergia" -> "Tunbergia"
                "Parthenocissus" -> "Prísavník"
                "Wisteria" -> "Vistéria"
                "Bougainvillea" -> "Bugénvilea"
                else -> genPart
            }
            return if (language == "SK") "$transGen „$transDesc“" else displayName
        }
        return displayName
    }
       fun getTranslatedDescription(language: String): String {
        if (language == "EN") return description
        when (key) {
            "PEACE_LILY" -> return "Veľmi expresívna tropická rastlina, ktorá viditeľne vädne, keď potrebuje vodu, čo z nej robí fantastického spoločníka pre začiatočníkov."
            "SNAKE_PLANT" -> return "Takmer nezničiteľná stálezelená rastlina so vzpriamenými architektonickými listami. Vynikajúca na čistenie vzduchu a do prostredia s nízkym osvetlením."
            "SUCCULENT" -> return "Očarujúci púštny sukulent tvoriaci ružice, ktorý si ukladá veľké množstvo vody vo svojich hrubých, dužinatých modrozelených listoch."
            "MONSTERA" -> return "Známa aj ako rastlina so švajčiarskym syrom, preslávená veľkolepými listami a dramatickými otvormi. Prináša nádherný výraz skleníka."
            "FIDDLE_LEAF_FIG" -> return "Vznešený izbový strom pýšiacing sa mohutnými, lesklými listami v tvare gitary. Známy tým, že je pomerne náročný a majestátny."
            "SUNFLOWER" -> return "Veselá, jasne kvitnúca jednoročná rastlina, ktorá sleduje pohyb slnka a rýchlo absorbuje svetlo a vlhkosť."
            "ORCHID" -> return "Elegantná a jemná orchidea s prekrásne tvarovanými kvetmi, ktoré vyžarujú luxusnú atmosféru."
            "VENUS_FLYTRAP" -> return "Fascinujúca mäsožravá rastlina s pascami, ktoré sa pri stimulácii rýchlo zatvoria, aby chytili hmyz."
            "BONSAI" -> return "Miniatúrny umelecký stromček s ihličím a pôsobivým kmeňom, vyžarujúci prastarý pokoj zenových záhrad."
            "IVY" -> return "Rýchlo rastúca popínavá rastlina s klasickými laločnatými listami, ideálna na čistenie vzduchu a vertikálnu zeleň."
            "RED_ROSE" -> return "Kultový kvitnúci ker pýšiaci sa voňavými červenými kvetmi, ktoré prinášajú romantický nádych do skleníka."
            "LAVENDER" -> return "Aromatický stredomorský poloker s upokojujúcimi fialovými kvetmi a prenikavou relaxačnou vôňou."
            "GERANIUM" -> return "Tradičný obľúbený balkónový kvet s prekrásnymi pestrými kvetenstvami a okrúhlymi listami."
            "DANDELION" -> return "Húževnatá divoká bylina so žiarivými žltými kvetmi, ktoré sa menia na páperové guľôčky."
            "DAISY" -> return "Očarujúca nízka trvalka s bielymi okvetnými lístkami a výrazným zlatým stredom."
            "MARIGOLD" -> return "Známa liečivá bylina s výraznými oranžovými kvetmi, často využívaná v slovenskom ľudovom liečiteľstve."
            "NETTLE" -> return "Známa divoká slovenská bylina plná železa a vitamínov, známa svojím obranným pŕhlením."
            "SNOWDROP" -> return "Tradičný posol slovenskej jari, ktorý prerastá cez roztápajúci sa sneh čistými bielymi zvončekmi."
            "CHAMOMILE" -> return "Tradičná liečivá bylina s upokojujúcimi bielymi kvietkami a nezameniteľnou príjemnou vôňou, najobľúbenejší čaj v slovenských domácnostiach."
            "POPPY" -> return "Nádherný divoký kvet našich lúk so žiarivo červenými okvetnými lístkami, symbol krásy slovenskej prírody."
            "CORNFLOWER" -> return "Nádherný sýtomodrý poľný kvet, ktorý tradične zdobí slovenské pšeničné polia spolu s divými makmi."
            "EDELWEISS" -> return "Vzácny horský klenot slovenských Tatier s plstnatými hviezdicovými bielymi kvetmi, chránený symbol hôr."
            "LILY_OF_THE_VALLEY" -> return "Elegantná lesná krásavica s voňavými bielymi zvončekmi, ktoré prinášajú vôňu májového lesa."
            "CALTHA" -> return "Pôvabný jarný močiarny kvet so sýtožltými lesklými kvetmi, skrášľujúci brehy slovenských potokov."
            "VIOLET" -> return "Drobné posolstvo jarného lesa s fialovými lupienkami a prenikavo sladkou, podmanivou vôňou."
            "PRIMROSE" -> return "Hneď prvá jarná trvalka so svetložltými hlávkami, ohlasujúca príchod hrejivých lúčov na slovenské stráne."
            "CHICORY" -> return "Odolná lúčna bylina s prekrásnymi bledomodrými kvetmi, známa aj v ľudovom liečiteľstve."
            "YARROW" -> return "Húževnatá slovenská lúčna bylina s drobnými bielymi súkvetiami, vysoko cenená pre svoje liečivé účinky."
            "LINDEN" -> return "Náš posvätný slovanský strom s nesmierne voňavými žltými kvetmi, z ktorých sa pripravuje najlepší medový čaj."
            "SWEET_BASIL" -> return "Obľúbená aromatická kulinárska bylinka so sviežimi zelenými listami, ktorá prevonia každú kuchyňu a záhradku."
            "FORGET_ME_NOT" -> return "Romantická modrooká kráska vlhkých lúk a potokov, symbol úprimnej a vernej lásky."
            "PERIWINKLE" -> return "Húževnatá poliehavá trvalka so stálezelenými kožovitými listami a jasnomodrými hviezdicovými kvetmi."
            "LUNGWORT" -> return "Skorá lesná bylina s kvetmi meniacimi farbu od ružovej po fialovomodrú, cenená pri liečbe pľúcnych neduhov."
            "POTOSOVNIK" -> return "Super prispôsobivá ťahavá liana s prekrásnymi panašovanými srdcovitými listami. Mimoriadne obľúbená v slovenských obývačkách."
            "DRACENA" -> return "Rastlina podobná malej palme s elegantnými úzkymi listami. Častá ozdoba slovenských chodieb, kancelárií aj školských tried."
            "ZAMIOKULKAS" -> return "Extrémne odolná izbovka s tmavozelenými voskovými lístkami rastúcimi z mohutných hľúz. Takmer nezničiteľná."
            "ALOE_VERA" -> return "Známy liečivý sukulent s hrubými ostnatými listami plnými chladivého gélu, ktorý slovenské babičky radi používají na popáleniny."
            "TUC_NOLIST" -> return "Ikonický stromček šťastia s mäsitými okrúhlymi listami v tvare mincí. Podľa ľudovej tradície prináša do domu rodinné bohatstvo."
            "VIANOCNY_KAKTUS" -> return "Unikátny článkovitý kaktus, ktorý zakvitá nádhernými visiacimi kvetmi presne počas slovenskej zimy a vianočných sviatkov."
            "KALANCHOA" -> return "Drobná robustná kvitnúca izbovka s bohatými strapcami sýtočervených, ružových alebo žltých kvietkov. Veľmi častý darček."
            "FIALKA_AFRICKA" -> return "Tradičná drobná izbovka so zamatovými chlpatými lístkami a pestrými kvietkami, milujúca slovenské kuchynské parapety."
            "ZELENEC" -> return "Nenáročný čistič vzduchu s dlhými prevísajúcimi zeleno-bielymi listami a malými dcérskymi ružicami na šľahúňoch."
            "FIKUS_BENZAMIN" -> return "Elegantný menší izbový stromček s lesklými zašpicatenými listami a prepletaným kmeňom, pýcha slovenskej haly."
        }
        val skCategory = when (category) {
            "Tropical Foliage" -> "tropické listy"
            "Succulents & Cacti" -> "sukulenty a kaktusy"
            "Flowering Plants" -> "kvitnúce rastliny"
            "Herbs & Edibles" -> "bylinky a plodiny"
            "Ferns & Mosses" -> "paprade a machy"
            "Air Purifiers" -> "čističe vzduchu"
            "Orchids & Bromeliads" -> "orchidey a bromélie"
            "Carnivorous Plants" -> "msožravé rastliny"
            "Bonsai & Trees" -> "bonzaje a stromy"
            "Climbing & Vines" -> "popínavé rastliny"
            else -> category
        }
        val parts = displayName.split(" ")
        val genPart = if (parts.isNotEmpty()) parts.last() else "neznámeho"
        val skGen = when (genPart) {
            "Philodendron" -> "Filodendron"
            "Anthurium" -> "Antúria"
            "Calathea" -> "Kalatea"
            "Alocasia" -> "Alokázia"
            "Syngonium" -> "Syngónium"
            "Peperomia" -> "Pieprovec"
            "Aglaonema" -> "Aglaonéma"
            "Maranta" -> "Maranta"
            "Pilea" -> "Pilea"
            "Dieffenbachia" -> "Difenbachia"
            "Echeveria" -> "Eševéria"
            "Haworthia" -> "Havortia"
            "Aloe" -> "Aloe"
            "Sedum" -> "Rozchodník"
            "Crassula" -> "Tučnolist"
            "Kalanchoe" -> "Kalanchoa"
            "Sempervivum" -> "Skalnica"
            "Euphorbia" -> "Prýštec"
            "Mammillaria" -> "Mamilária"
            "Opuntia" -> "Opuncia"
            "Rosa" -> "Ruža"
            "Orchis" -> "Orchidea"
            "Tulipa" -> "Tulipán"
            "Begonia" -> "Begónia"
            "Jasminum" -> "Jazmín"
            "Gardenia" -> "Gardénia"
            "Hibiscus" -> "Ibištek"
            "Chrysanthemum" -> "Chryzantéma"
            "Hydrangea" -> "Hortenzia"
            "Lavandula" -> "Levanduľa"
            "Mentha" -> "Mäta"
            "Ocimum" -> "Bazalka"
            "Rosmarinus" -> "Rozmarín"
            "Thymus" -> "Tymian"
            "Salvia" -> "Šalvia"
            "Origanum" -> "Oregano"
            "Coriandrum" -> "Koriander"
            "Petroselinum" -> "Petržlen"
            "Melissa" -> "Medovka"
            "Anethum" -> "Kôpor"
            "Adiantum" -> "Netík"
            "Asplenium" -> "Slezinník"
            "Nephrolepis" -> "Nefrolepka"
            "Platycerium" -> "Parohovec"
            "Polystichum" -> "Papraď"
            "Davallia" -> "Davália"
            "Cyathea" -> "Cyatea"
            "Pellaea" -> "Pelea"
            "Rumohra" -> "Rumora"
            "Selaginella" -> "Selaginela"
            "Dracaena" -> "Dracéna"
            "Spathiphyllum" -> "Lopatkovec"
            "Chlorophytum" -> "Zelenec"
            "Epipremnum" -> "Potovec"
            "Hedera" -> "Brečtan"
            "Chamaedorea" -> "Chamedorea"
            "Sansevieria" -> "Sansevieria"
            "Ficus" -> "Fikus"
            "Fittonia" -> "Fitónia"
            "Zamioculcas" -> "Zamiokulkas"
            "Phalaenopsis" -> "Mora"
            "Cymbidium" -> "Cymbidium"
            "Dendrobium" -> "Dendróbium"
            "Guzmania" -> "Guzmánia"
            "Tillandsia" -> "Tilandsia"
            "Vriesea" -> "Vriesea"
            "Neoregelia" -> "Neoregélia"
            "Aeollanthus" -> "Aeollanthus"
            "Billbergia" -> "Bilbergia"
            "Catasetum" -> "Catasetum"
            "Nepenthes" -> "Krčiažnik"
            "Dionaea" -> "Mucholapka"
            "Drosera" -> "Rosička"
            "Sarracenia" -> "Saracénia"
            "Pinguicula" -> "Tučnica"
            "Utricularia" -> "Bublinatka"
            "Heliamphora" -> "Heliamfora"
            "Darlingtonia" -> "Darlingtonia"
            "Cephalotus" -> "Cefalotus"
            "Aldrovanda" -> "Aldrovandka"
            "Juniperus" -> "Borievka"
            "Acer" -> "Javor"
            "Pinus" -> "Borovica"
            "Ulmus" -> "Brest"
            "Carmona" -> "Karmona"
            "Podocarpus" -> "Podokarpus"
            "Schefflera" -> "Šeflera"
            "Adenium" -> "Adenium"
            "Zanthoxylum" -> "Zanthoxylum"
            "Clematis" -> "Plamienok"
            "Passiflora" -> "Mučenka"
            "Thunbergia" -> "Tunbergia"
            "Parthenocissus" -> "Prísavník"
            "Wisteria" -> "Vistéria"
            "Bougainvillea" -> "Bugénvilea"
            else -> genPart
        }
        return "Vynikajúci zástupca kategórie $skCategory, predvádzajúci prekrásne vlastnosti a vzory rodu $skGen."
    }

    fun getTranslatedCareTip(language: String): String {
        if (language == "EN") return careTip
        when (key) {
            "PEACE_LILY" -> return "Udržiavajte v polotieni a zalejte vždy, keď listy začnú vykazovať mierne zvädnutie."
            "SNAKE_PLANT" -> return "Mimoriadne odolná voči suchu. Pred ďalším zalievaním sa uistite, že substrát je úplne suchý."
            "SUCCULENT" -> return "Darí sa jej na priamom slnku. Zalievať striedmo; jej najväčším nepriateľom je hniloba koreňov."
            "MONSTERA" -> return "Miluje jasné nepriame svetlo a vysokú vlhkosť vzduchu. Ocení aj utieranie prachu z listov."
            "FIDDLE_LEAF_FIG" -> return "Vyhnite sa prievanu a častému premiestňovaniu. Dodržiavajte veľmi konzistentný plán zalievania."
            "SUNFLOWER" -> return "Vyžaduje intenzívne priame slnečné svetlo. Pôda rýchlo vysychá, preto ju udržiavajte rovnomerne vlhkú."
            "ORCHID" -> return "Umožnite koreňom dýchať; zalievajte len vtedy, keď je substrát suchý. Potrebuje filtrované nepriame svetlo."
            "VENUS_FLYTRAP" -> return "Používajte iba destilovanú alebo dažďovú vodu. Udržiavajte pôdu neustále mokrú a nikdy nehnojte."
            "BONSAI" -> return "Občas obľubuje čerstvý vonkajší vzduch. Dôkladne zalejte, keď začne byť vrchná vrstva pôdy suchá."
            "IVY" -> return "Uchovávajte na chladnejších miestach s miernym nepriamym svetlom. Medzi zalievaním nechajte pôdu mierne preschnúť."
            "RED_ROSE" -> return "Vyžaduje hodiny priameho slnečného svetla. Pravidelne zalievajte od koreňa, aby ste chránili listy pred vlhnutím."
            "LAVENDER" -> return "Vyžaduje mimoriadne dobre priepustnú pôdu a priame neclonené svetlo. Zalievajte len vtedy, keď je úplne suchá."
            "GERANIUM" -> return "Darí sa jej na slnečných miestach (okná, balkóny). Odstraňovanie odkvitnutých kvetov podporí ďalšie kvitnutie."
            "DANDELION" -> return "Nenáročná rastlina, potrebuje priame slnko a občasné zaliatie. Veľmi odolná."
            "DAISY" -> return "Udržiavajte na slnečnom alebo polotienistom stanovišti. Znesie aj chladnejšie počasie a potrebuje miernu vlhkosť."
            "MARIGOLD" -> return "Miluje plné slnko. Pravidelne zalievajte, ale nepremáčajte pôdu. Má prirodzené repelentné účinky."
            "NETTLE" -> return "Rastie takmer všade. Vyžaduje dostatok dusíka v pôde a mierne vlhké prostredie."
            "SNOWDROP" -> return "Má rada chladnejšie a vlhké prostredie, ideálne polotieň. Zalieva sa skoro na jar."
            "CHAMOMILE" -> return "Vyžaduje slnečné stanovište a dobre priepustnú pôdu. Zalievajte striedmo, nepremáčajte."
            "POPPY" -> return "Miluje priame slnko a ľahkú pôdu. Po zakorenení nepotrebuje takmer žiadnu starostlivosť navyše."
            "CORNFLOWER" -> return "Potrebuje plné slnko a dostatok miesta. Zalievajte pravidelne, no mierne."
            "EDELWEISS" -> return "Vyžaduje extrémne priepustnú piesočnatú/kamennú pôdu. Odolná voči suchu aj silným mrazom."
            "LILY_OF_THE_VALLEY" -> return "Najlepšie sa jej darí vo vlhkom lesnom tieni. Pozor, celá rastlina je silne jedovatá!"
            "CALTHA" -> return "Umiestnite na slnečné alebo polotienisté miesto, ktoré je neustále mokré alebo priamo vo vode."
            "VIOLET" -> return "Obľubuje humóznu lesnú pôdu, čiastočný tieň a primeranú, stabilnú vlhkosť substrátu."
            "PRIMROSE" -> return "Udržiavajte substrát mierne vlhký, ale nie premokrený. Vyhovuje jej chladnejší polotieň."
            "CHICORY" -> return "Má rada slnečné suché miesta a chudobnejšie pôdy. Veľmi nenáročná na pestovanie."
            "YARROW" -> return "Rastie v takmer každej dobre priepustnej pôde pod plným slnkom. Veľmi dobre toleruje sucho."
            "LINDEN" -> return "Poskytnite hlbokú humóznu pôdu a plné slnko pre rozvoj bohatého kvetenstva. Mladé stromčeky zalievajte pravidelne."
            "SWEET_BASIL" -> return "Potrebuje veľa teplého slnka a pravidelnú, no primeranú zálievku priamo ku koreňom."
            "FORGET_ME_NOT" -> return "Preferuje vlhké, tienisté miesta. Často sa samovýsevom rozrastá v záhradných záhonoch."
            "PERIWINKLE" -> return "Rastie v tieni stromov alebo kríkov. Velvet dobre drží vlhkosť pôdy."
            "LUNGWORT" -> return "Dobre sa jej darí v polotieni a tieni pod korunami stromov s dostatkom vlhkosti."
            "POTOSOVNIK" -> return "Toleruje tmavšie kúty aj nepravidelnú zálievku. Medzi polievaním nechajte substrát čiastočne preschnúť."
            "DRACENA" -> return "Umiestnite na svetlé miesto bez priameho slnka. Zalievajte striedmo, neznáša premokrené korene."
            "ZAMIOKULKAS" -> return "Znesie úplný tieň aj týždne sucha. Zalejte až vtedy, keď je pôda v kvetináči kompletne vyschnutá."
            "ALOE_VERA" -> return "Vyžaduje veľa svetla a slnečné stanovište. Vodu ukladá v listoch, preto zálievku minimalizujte."
            "TUC_NOLIST" -> return "Doprajte mu dostatok tepla a slnečných lúčov. Pred preliatím nechajte koreňový krčok dobre vyschnúť."
            "VIANOCNY_KAKTUS" -> return "Na rozdiel od iných kaktusov potrebuje chladnejšie miesto a stabilnú, miernu vlhkosť bez premokrenia."
            "KALANCHOA" -> return "Potrebuje svetlo a striedme zalievanie. Odkvitnuté súkvetia pravidelne odstrihávajte pre nové puky."
            "FIALKA_AFRICKA" -> return "Zalievajte výhradne do podmisky, aby ste nepoleptali jemné chlpaté lístky vodou. Má rada stabilné teplo."
            "ZELENEC" -> return "Mimoriadne prispôsobivý, prežije aj v suchšom vzduchu. V zhrubnutých koreňoch si uchováva rezervnú vodu."
            "FIKUS_BENZAMIN" -> return "Neznáša prievan a náhle zmeny miesta či teploty, inak rýchlo zhadzuje listy. Polievajte s mierou."
        }
        val skCategory = when (category) {
            "Tropical Foliage" -> "tropické listy"
            "Succulents & Cacti" -> "sukulenty a kaktusy"
            "Flowering Plants" -> "kvitnúce rastliny"
            "Herbs & Edibles" -> "bylinky a plodiny"
            "Ferns & Mosses" -> "paprade a machy"
            "Air Purifiers" -> "čističe vzduchu"
            "Orchids & Bromeliads" -> "orchidey a bromélie"
            "Carnivorous Plants" -> "mäsožravé rastliny"
            "Bonsai & Trees" -> "bonzaje a stromy"
            "Climbing & Vines" -> "popínavé rastliny"
            else -> category
        }
        val waterDays = realWaterDays
        val dayWord = when (waterDays) {
            1 -> "deň"
            in 2..4 -> "dni"
            else -> "dní"
        }
        return if (language == "SK") "Zabezpečte vhodné osvetlenie pre kategóriu $skCategory. Zalievajte približne raz za $waterDays $dayWord." else careTip
    }

    companion object {
        val PEACE_LILY = PlantType(
            key = "PEACE_LILY",
            displayName = "Peace Lily",
            scientificName = "Spathiphyllum",
            icon = "🌱",
            primaryColor = 0xFF4ADE80, // green-400
            secondaryColor = 0xFFDCFCE7, // green-100
            realWaterDays = 3,
            simDurationSeconds = 45,
            description = "Highly expressive tropical plant that visibly droops when it requires water, making it a fantastic beginner's companion.",
            careTip = "Keep in partial shade and water when the leaves start showing slight relaxation.",
            category = "Tropical Foliage"
        )
        val SNAKE_PLANT = PlantType(
            key = "SNAKE_PLANT",
            displayName = "Snake Plant",
            scientificName = "Sansevieria trifasciata",
            icon = "🌿",
            primaryColor = 0xFF059669, // emerald-600
            secondaryColor = 0xFFD1FAE5, // emerald-100
            realWaterDays = 21,
            simDurationSeconds = 240,
            description = "Near-indestructible evergreen plant with upright architectural leaves. Excellent for purification and low-light environments.",
            careTip = "Extremely drought-tolerant. Ensure substrate is perfectly dry before watering again.",
            category = "Air Purifiers"
        )
        val SUCCULENT = PlantType(
            key = "SUCCULENT",
            displayName = "Echeveria Succulent",
            scientificName = "Echeveria elegans",
            icon = "🌵",
            primaryColor = 0xFF14B8A6, // teal-500
            secondaryColor = 0xFFCCFBF1, // teal-100
            realWaterDays = 14,
            simDurationSeconds = 180,
            description = "Charming rosette-forming desert succulent that stores copious water in its thick, plump blue-green leaves.",
            careTip = "Thrives in direct bright sunlight. Water sparingly; root rot is its primary enemy.",
            category = "Succulents & Cacti"
        )
        val MONSTERA = PlantType(
            key = "MONSTERA",
            displayName = "Monstera Deliciosa",
            scientificName = "Monstera deliciosa",
            icon = "🍀",
            primaryColor = 0xFF15803D, // green-700
            secondaryColor = 0xFFDCFCE7, // green-100
            realWaterDays = 7,
            simDurationSeconds = 90,
            description = "The Swiss Cheese plant, famous for its magnificent leaves and dramatic holes. Brings a gorgeous greenhouse statement.",
            careTip = "Loves bright indirect light and high relative humidity. Appreciates leaf wiping.",
            category = "Tropical Foliage"
        )
        val FIDDLE_LEAF_FIG = PlantType(
            key = "FIDDLE_LEAF_FIG",
            displayName = "Fiddle Leaf Fig",
            scientificName = "Ficus lyrata",
            icon = "🌳",
            primaryColor = 0xFF854D0E, // yellow-800
            secondaryColor = 0xFFFEF9C3, // yellow-100
            realWaterDays = 8,
            simDurationSeconds = 100,
            description = "Stately indoor tree sporting massive, glossy guitar-shaped leaves. Known for being quite particular and majestic.",
            careTip = "Avoid drafty currents and moving it around. Stick to a highly consistent schedule.",
            category = "Air Purifiers"
        )
        val SUNFLOWER = PlantType(
            key = "SUNFLOWER",
            displayName = "Mini Sunflower",
            scientificName = "Helianthus annuus",
            icon = "🌻",
            primaryColor = 0xFFEAB308, // amber-500
            secondaryColor = 0xFFFEF9C3, // yellow-100
            realWaterDays = 2,
            simDurationSeconds = 30,
            description = "Cheerfully bright flowering annual that tracks the movement of the sun and drinks light and moisture quickly.",
            careTip = "Demands intense direct sunlight. Dries out rapid-fire; keep soil evenly moist.",
            category = "Flowering Plants"
        )
        val ORCHID = PlantType(
            key = "ORCHID",
            displayName = "Phalaenopsis Orchid",
            scientificName = "Phalaenopsis amabilis",
            icon = "🌸",
            primaryColor = 0xFFEC4899, // pink-500
            secondaryColor = 0xFFFCE7F3, // pink-100
            realWaterDays = 10,
            simDurationSeconds = 120,
            description = "Elegant and delicate orchid displaying stunning, wing-like blossoms that flutter with majestic beauty.",
            careTip = "Allow roots to breathe; water only when potting media is dry. Needs filtered indirect light.",
            category = "Orchids & Bromeliads"
        )
        val VENUS_FLYTRAP = PlantType(
            key = "VENUS_FLYTRAP",
            displayName = "Venus Flytrap",
            scientificName = "Dionaea muscipula",
            icon = "🪤",
            primaryColor = 0xFFE11D48, // rose-600
            secondaryColor = 0xFFFFE4E6, // rose-100
            realWaterDays = 3,
            simDurationSeconds = 45,
            description = "Fascinating carnivorous plant sporting physical traps that instantly snap shut on unsuspecting prey.",
            careTip = "Use only distilled or rainwater. Keep soil constantly wet and never fertilize.",
            category = "Carnivorous Plants"
        )
        val BONSAI = PlantType(
            key = "BONSAI",
            displayName = "Juniper Bonsai",
            scientificName = "Juniperus procumbens",
            icon = "🌲",
            primaryColor = 0xFF0D9488, // teal-600
            secondaryColor = 0xFFF5F5F5, // neutral-100
            realWaterDays = 5,
            simDurationSeconds = 75,
            description = "Artistic miniature tree showcasing dense evergreen foliage and an aged, wind-swept wooden trunk of profound serenity.",
            careTip = "Prefers outdoor fresh air occasionally. Water thoroughly when topsoil begins to feel slightly dry.",
            category = "Bonsai & Trees"
        )
        val IVY = PlantType(
            key = "IVY",
            displayName = "English Ivy",
            scientificName = "Hedera helix",
            icon = "🌿",
            primaryColor = 0xFF16A34A, // green-600
            secondaryColor = 0xFFF0FDF4, // green-50
            realWaterDays = 6,
            simDurationSeconds = 80,
            description = "Vigorously climbing evergreen vine with glossy, lobed leaves. Celebrated for strong air-purifying abilities.",
            careTip = "Keep in cool areas with medium indirect light. Allow soil to dry slightly between waterings.",
            category = "Climbing & Vines"
        )
        val RED_ROSE = PlantType(
            key = "RED_ROSE",
            displayName = "Red Rose Bush",
            scientificName = "Rosa rubiginosa",
            icon = "🌹",
            primaryColor = 0xFFDC2626, // red-600
            secondaryColor = 0xFFFEE2E2, // red-100
            realWaterDays = 4,
            simDurationSeconds = 60,
            description = "Classic heavily-flowering garden shrub adorned with exquisitely fragrant crimson blossoms.",
            careTip = "Requires hours of direct sunlight. Water deep from the base of the stem to protect delicate foliage.",
            category = "Flowering Plants"
        )
        val LAVENDER = PlantType(
            key = "LAVENDER",
            displayName = "French Lavender",
            scientificName = "Lavandula dentata",
            icon = "🪻",
            primaryColor = 0xFF8B5CF6, // violet-500
            secondaryColor = 0xFFEDE9FE, // violet-100
            realWaterDays = 7,
            simDurationSeconds = 90,
            description = "Highly aromatic Mediterranean beauty featuring rich lavender-colored spikes emitting a soothing, stress-relieving scent.",
            careTip = "Requires extremely well-drained soil and direct unshaded light. Water only when fully dry.",
            category = "Herbs & Edibles"
        )

        val GERANIUM = PlantType(
            key = "GERANIUM",
            displayName = "Garden Geranium",
            scientificName = "Pelargonium zonale",
            icon = "🌺",
            primaryColor = 0xFFEF4444, // red-500
            secondaryColor = 0xFFFEE2E2, // red-100
            realWaterDays = 5,
            simDurationSeconds = 70,
            description = "Traditional Slovak balcony flowering favorite, sporting beautiful circular leaf bands and dense clusters of colorful blooms.",
            careTip = "Thrives in sunny locations (windows, balconies). Deadheading old flowers encourages continuous blooming.",
            category = "Flowering Plants"
        )

        val DANDELION = PlantType(
            key = "DANDELION",
            displayName = "Common Dandelion",
            scientificName = "Taraxacum officinale",
            icon = "🌼",
            primaryColor = 0xFFFBBF24, // amber-400
            secondaryColor = 0xFFFEF3C7, // amber-100
            realWaterDays = 4,
            simDurationSeconds = 60,
            description = "A rugged wild herb with bright sunny flower heads that later transform into spherical clocks of airborne seeds.",
            careTip = "Extremely hardy, needs direct sun and occasional watering. Loves open air.",
            category = "Herbs & Edibles"
        )

        val DAISY = PlantType(
            key = "DAISY",
            displayName = "English Daisy",
            scientificName = "Bellis perennis",
            icon = "💮",
            primaryColor = 0xFFF3F4F6, // gray-100
            secondaryColor = 0xFFFEF3C7, // yellow-100
            realWaterDays = 6,
            simDurationSeconds = 80,
            description = "Charming short perennial with white spoon-shaped ray florets surrounding a golden central disc.",
            careTip = "Keep in a sunny or partially shaded spot. tolerates cooler weather and needs moderate moisture.",
            category = "Flowering Plants"
        )

        val MARIGOLD = PlantType(
            key = "MARIGOLD",
            displayName = "Pot Marigold",
            scientificName = "Calendula officinalis",
            icon = "🏵️",
            primaryColor = 0xFFF59E0B, // amber-500
            secondaryColor = 0xFFFFF7ED, // orange-50
            realWaterDays = 5,
            simDurationSeconds = 75,
            description = "A well-known healing herb with bright orange flower petals utilized in Slovak folk cosmetics and teas.",
            careTip = "Loves full sun. Water regularly but do not waterlog the soil. Has natural pest-repellent benefits.",
            category = "Herbs & Edibles"
        )

        val NETTLE = PlantType(
            key = "NETTLE",
            displayName = "Stinging Nettle",
            scientificName = "Urtica dioica",
            icon = "🌿",
            primaryColor = 0xFF22C55E, // green-500
            secondaryColor = 0xFFDCFCE7, // green-100
            realWaterDays = 4,
            simDurationSeconds = 60,
            description = "Famous wild Slovak herb packed with iron and vitamins. Known for its healthy defensive sting.",
            careTip = "Grows almost anywhere. Requires decent nitrogen in the soil and moderately damp conditions.",
            category = "Herbs & Edibles"
        )

        val SNOWDROP = PlantType(
            key = "SNOWDROP",
            displayName = "Common Snowdrop",
            scientificName = "Galanthus nivalis",
            icon = "🤍",
            primaryColor = 0xFF9CA3AF, // gray-400
            secondaryColor = 0xFFF3F4F6, // gray-100
            realWaterDays = 5,
            simDurationSeconds = 75,
            description = "The absolute herald of Slovak spring, pushing through melting snow blanks with pure white nodding flower bells.",
            careTip = "Enjoys cool and moist conditions, ideally partial shade. Water early in spring.",
            category = "Flowering Plants"
        )

        val CHAMOMILE = PlantType(
            key = "CHAMOMILE",
            displayName = "German Chamomile",
            scientificName = "Matricaria chamomilla",
            icon = "🌼",
            primaryColor = 0xFFEAB308,
            secondaryColor = 0xFFFEF9C3,
            realWaterDays = 6,
            simDurationSeconds = 90,
            description = "Classic Slovak herbal medicine chest flower with golden-white sweet buttons.",
            careTip = "Enjoys sunny days. Water moderately and avoid heavy clay pooling.",
            category = "Herbs & Edibles"
        )

        val POPPY = PlantType(
            key = "POPPY",
            displayName = "Wild Poppy",
            scientificName = "Papaver rhoeas",
            icon = "🌺",
            primaryColor = 0xFFEF4444,
            secondaryColor = 0xFFFEE2E2,
            realWaterDays = 4,
            simDurationSeconds = 60,
            description = "A breathtaking scarlet wildflower dotting Slovak corn fields every early summer.",
            careTip = "Loves full radiant sun and light loam. Needs very sparse water once rooted.",
            category = "Flowering Plants"
        )

        val CORNFLOWER = PlantType(
            key = "CORNFLOWER",
            displayName = "Common Cornflower",
            scientificName = "Centaurea cyanus",
            icon = "🪻",
            primaryColor = 0xFF3B82F6,
            secondaryColor = 0xFFDBEAFE,
            realWaterDays = 5,
            simDurationSeconds = 75,
            description = "Beautiful intensely blue meadow wildflower matching poppy carpets perfectly.",
            careTip = "Likes abundant sun and open winds. Water moderately as soil drains.",
            category = "Flowering Plants"
        )

        val EDELWEISS = PlantType(
            key = "EDELWEISS",
            displayName = "Alpine Edelweiss",
            scientificName = "Leontopodium nivale",
            icon = "🤍",
            primaryColor = 0xFFD1D5DB,
            secondaryColor = 0xFFF3F4F6,
            realWaterDays = 8,
            simDurationSeconds = 120,
            description = "Sought-after velvet-white star flower crowning the jagged peaks of High Tatras.",
            careTip = "Needs gravelly soil and scarce watering. Exceptionally winter-hardy.",
            category = "Flowering Plants"
        )

        val LILY_OF_THE_VALLEY = PlantType(
            key = "LILY_OF_THE_VALLEY",
            displayName = "Lily of the Valley",
            scientificName = "Convallaria majalis",
            icon = "🔔",
            primaryColor = 0xFF10B981,
            secondaryColor = 0xFFD1FAE5,
            realWaterDays = 5,
            simDurationSeconds = 75,
            description = "Exquisite forest bell flower with deep green foliage wrapping fragrant white nodding nodes.",
            careTip = "Prefers moist damp shade under woodland canopies.",
            category = "Flowering Plants"
        )

        val CALTHA = PlantType(
            key = "CALTHA",
            displayName = "Marsh Marigold",
            scientificName = "Caltha palustris",
            icon = "💛",
            primaryColor = 0xFFFBBF24,
            secondaryColor = 0xFFFEF3C7,
            realWaterDays = 3,
            simDurationSeconds = 45,
            description = "Splendid waxy golden flower decorating wet damp banks of cold Slovak brooks.",
            careTip = "Keep substrate thoroughly damp. Outstandingly happy in waterlogged zones.",
            category = "Flowering Plants"
        )

        val VIOLET = PlantType(
            key = "VIOLET",
            displayName = "Sweet Violet",
            scientificName = "Viola odorata",
            icon = "💜",
            primaryColor = 0xFF8B5CF6,
            secondaryColor = 0xFFEDE9FE,
            realWaterDays = 5,
            simDurationSeconds = 75,
            description = "A tiny early spring gem carpetting shaded woodlands with rich purple blooms.",
            careTip = "Provide moderate indirect filter light and consistently cool soil.",
            category = "Flowering Plants"
        )

        val PRIMROSE = PlantType(
            key = "PRIMROSE",
            displayName = "Common Primrose",
            scientificName = "Primula vulgaris",
            icon = "💛",
            primaryColor = 0xFFFDE047,
            secondaryColor = 0xFFFEF9C3,
            realWaterDays = 5,
            simDurationSeconds = 75,
            description = "Sunny yellow greeting of spring across subalpine meadows.",
            careTip = "Keep cool and damp. Avoid letting root bounds go fully dry.",
            category = "Flowering Plants"
        )

        val CHICORY = PlantType(
            key = "CHICORY",
            displayName = "Common Chicory",
            scientificName = "Cichorium intybus",
            icon = "🩵",
            primaryColor = 0xFF60A5FA,
            secondaryColor = 0xFFEFF6FF,
            realWaterDays = 7,
            simDurationSeconds = 100,
            description = "Resilient sky-blue wildflower common and prized for herbal root drinks.",
            careTip = "Thrives in dry hot margins. Extremely zero-hassle.",
            category = "Herbs & Edibles"
        )

        val YARROW = PlantType(
            key = "YARROW",
            displayName = "Common Yarrow",
            scientificName = "Achillea millefolium",
            icon = "💮",
            primaryColor = 0xFFF3F4F6,
            secondaryColor = 0xFFF9FAFB,
            realWaterDays = 6,
            simDurationSeconds = 85,
            description = "Finely feathered medical herb with dense umbrella heads of white lace.",
            careTip = "grows in near any draining slot under full sun. Good drought resistance.",
            category = "Herbs & Edibles"
        )

        val LINDEN = PlantType(
            key = "LINDEN",
            displayName = "Littleleaf Linden",
            scientificName = "Tilia cordata",
            icon = "🌳",
            primaryColor = 0xFF84CC16,
            secondaryColor = 0xFFECFCCB,
            realWaterDays = 10,
            simDurationSeconds = 150,
            description = "The highly spiritual national Slovak tree, giving intensely sweet flowers for honey teas.",
            careTip = "Prefers deep warm soils. Give ample root room.",
            category = "Bonsai & Trees"
        )

        val SWEET_BASIL = PlantType(
            key = "SWEET_BASIL",
            displayName = "Sweet Basil",
            scientificName = "Ocimum basilicum",
            icon = "🌱",
            primaryColor = 0xFF22C55E,
            secondaryColor = 0xFFDCFCE7,
            realWaterDays = 4,
            simDurationSeconds = 60,
            description = "Highly fragrant culinary foliage herb beloved in summer garden patches.",
            careTip = "Needs radiant heat and watering directly only near soil level.",
            category = "Herbs & Edibles"
        )

        val FORGET_ME_NOT = PlantType(
            key = "FORGET_ME_NOT",
            displayName = "Forget-Me-Not",
            scientificName = "Myosotis scorpioides",
            icon = "💙",
            primaryColor = 0xFF60A5FA,
            secondaryColor = 0xFFEFF6FF,
            realWaterDays = 4,
            simDurationSeconds = 65,
            description = "Beloved blue-eyed brook flower signifying eternal affection and devotion.",
            careTip = "Thrives in marshy borders or damp light shade environments.",
            category = "Flowering Plants"
        )

        val PERIWINKLE = PlantType(
            key = "PERIWINKLE",
            displayName = "Lesser Periwinkle",
            scientificName = "Vinca minor",
            icon = "🔹",
            primaryColor = 0xFF6366F1,
            secondaryColor = 0xFFEEF2FF,
            realWaterDays = 6,
            simDurationSeconds = 90,
            description = "Creeping evergreen ground cover displaying deep blue pinwheel summer flowers.",
            careTip = "Adapts flawlessly to deep shade spots or under larger bushes.",
            category = "Climbing & Vines"
        )

        val LUNGWORT = PlantType(
            key = "LUNGWORT",
            displayName = "Common Lungwort",
            scientificName = "Pulmonaria officinalis",
            icon = "💮",
            primaryColor = 0xFFEC4899,
            secondaryColor = 0xFFFFE4E6,
            realWaterDays = 5,
            simDurationSeconds = 75,
            description = "Unique damp forest herb matching pink and indigo blossoms on single nodes.",
            careTip = "Enjoys cool humid soils and full shaded backdrops.",
            category = "Herbs & Edibles"
        )

        val POTOSOVNIK = PlantType(
            key = "POTOSOVNIK",
            displayName = "Golden Pothos",
            scientificName = "Epipremnum aureum",
            icon = "🪴",
            primaryColor = 0xFF22C55E,
            secondaryColor = 0xFFDCFCE7,
            realWaterDays = 6,
            simDurationSeconds = 85,
            description = "Super adaptive trailing vine with beautiful golden-variegated heart leaves. Found in nearly every Slovak living room for its hardiness.",
            careTip = "Can tolerate low light and irregular watering. Let soil dry out slightly between waterings.",
            category = "Climbing & Vines"
        )

        val DRACENA = PlantType(
            key = "DRACENA",
            displayName = "Dragon Tree",
            scientificName = "Dracaena marginata",
            icon = "🎋",
            primaryColor = 0xFF16A34A,
            secondaryColor = 0xFFF0FDF4,
            realWaterDays = 10,
            simDurationSeconds = 140,
            description = "Spiky palm-like shrub with architectural ribbon leaves. Extremely popular in Slovak corridors, offices, and schools.",
            careTip = "Prefers bright, indirect light but will tolerate semi-shade. Do not overwater.",
            category = "Air Purifiers"
        )

        val ZAMIOKULKAS = PlantType(
            key = "ZAMIOKULKAS",
            displayName = "Zanzibar Gem",
            scientificName = "Zamioculcas zamiifolia",
            icon = "🌿",
            primaryColor = 0xFF14532D,
            secondaryColor = 0xFFD1FAE5,
            realWaterDays = 20,
            simDurationSeconds = 250,
            description = "Ultra-leathery, glossy compound leaves growing elegantly from thick underground rhizomes. Virtually indestructible.",
            careTip = "Survives deep shade and months of drought. Water only when soil is 100% dry; root rot is fatal.",
            category = "Succulents & Cacti"
        )

        val ALOE_VERA = PlantType(
            key = "ALOE_VERA",
            displayName = "Aloe Vera",
            scientificName = "Aloe vera",
            icon = "🩹",
            primaryColor = 0xFF0D9488,
            secondaryColor = 0xFFCCFBF1,
            realWaterDays = 14,
            simDurationSeconds = 180,
            description = "Famous healing succulent with thick prickly leaves filled with therapeutic, cooling gel used for burns by Slovak grandmothers.",
            careTip = "Requires intense bright light or direct sun. Drought-resistant, water very minimally.",
            category = "Succulents & Cacti"
        )

        val TUC_NOLIST = PlantType(
            key = "TUC_NOLIST",
            displayName = "Jade Plant",
            scientificName = "Crassula ovata",
            icon = "🌳",
            primaryColor = 0xFF15803D,
            secondaryColor = 0xFFE9F5EC,
            realWaterDays = 12,
            simDurationSeconds = 160,
            description = "Thick woody stems and plump coin-shaped emerald list segments. Slovaks associate it with good luck and financial wealth.",
            careTip = "Provide plenty of warmth and bright sun. Let root base dry completely before soaking again.",
            category = "Succulents & Cacti"
        )

        val VIANOCNY_KAKTUS = PlantType(
            key = "VIANOCNY_KAKTUS",
            displayName = "Christmas Cactus",
            scientificName = "Schlumbergera",
            icon = "💮",
            primaryColor = 0xFFDB2777,
            secondaryColor = 0xFFFCE7F3,
            realWaterDays = 7,
            simDurationSeconds = 95,
            description = "Unique segmented jungle cactus that blooms with breathtaking pendant flowers precisely during Slovak Christmas winter holidays.",
            careTip = "Unlike desert cacti, appreciates cool environments and consistent moderate moisture in well-aerated soils.",
            category = "Flowering Plants"
        )

        val KALANCHOA = PlantType(
            key = "KALANCHOA",
            displayName = "Kalanchoe",
            scientificName = "Kalanchoe blossfeldiana",
            icon = "🌺",
            primaryColor = 0xFFE11D48,
            secondaryColor = 0xFFFFE4E6,
            realWaterDays = 9,
            simDurationSeconds = 115,
            description = "Sturdier succulent featuring compact clusters of vivid red, pink, or yellow perpetual florets. A classic gift in Slovakia.",
            careTip = "Provide abundant sunlight and water striedmo. Cut off finished bloom stalks to encourage reblooming.",
            category = "Flowering Plants"
        )

        val FIALKA_AFRICKA = PlantType(
            key = "FIALKA_AFRICKA",
            displayName = "African Violet",
            scientificName = "Saintpaulia ionantha",
            icon = "💜",
            primaryColor = 0xFF7C3AED,
            secondaryColor = 0xFFEDE9FE,
            realWaterDays = 5,
            simDurationSeconds = 75,
            description = "Charming miniature house plant with velvet fuzzy leaves and stunning clusters of rich violet, pink, or white petals.",
            careTip = "Water always from bottom to avoid spotting fuzzy foliage. Keep in warm filtered kitchen windows.",
            category = "Flowering Plants"
        )

        val ZELENEC = PlantType(
            key = "ZELENEC",
            displayName = "Spider Plant",
            scientificName = "Chlorophytum comosum",
            icon = "🌾",
            primaryColor = 0xFF16A34A,
            secondaryColor = 0xFFDCFCE7,
            realWaterDays = 6,
            simDurationSeconds = 80,
            description = "Graceful arching ribbon leaves of bright green and cream stripes. Throws out long runner stalks decorated with cute plantlets.",
            careTip = "Saves excess water in thick tuberous underground roots. Very tolerant of general care slip-ups.",
            category = "Air Purifiers"
        )

        val FIKUS_BENZAMIN = PlantType(
            key = "FIKUS_BENZAMIN",
            displayName = "Weeping Fig",
            scientificName = "Ficus benjamina",
            icon = "🌳",
            primaryColor = 0xFF0F766E,
            secondaryColor = 0xFFCCFBF1,
            realWaterDays = 8,
            simDurationSeconds = 110,
            description = "Elegant indoor tree with glossy, pointed teardrop leaves and beautiful braided trunks. A massive focal piece in Slovak apartments.",
            careTip = "Hates relocations and sudden temperature swings, which will trigger leaf drop. Water when top soil dry.",
            category = "Air Purifiers"
        )

        val entries: List<PlantType> = buildList {
            // Add hand-crafted starter favorites
            add(PEACE_LILY)
            add(SNAKE_PLANT)
            add(SUCCULENT)
            add(MONSTERA)
            add(FIDDLE_LEAF_FIG)
            add(SUNFLOWER)
            add(ORCHID)
            add(VENUS_FLYTRAP)
            add(BONSAI)
            add(IVY)
            add(RED_ROSE)
            add(LAVENDER)
            add(GERANIUM)
            add(DANDELION)
            add(DAISY)
            add(MARIGOLD)
            add(NETTLE)
            add(SNOWDROP)
            add(CHAMOMILE)
            add(POPPY)
            add(CORNFLOWER)
            add(EDELWEISS)
            add(LILY_OF_THE_VALLEY)
            add(CALTHA)
            add(VIOLET)
            add(PRIMROSE)
            add(CHICORY)
            add(YARROW)
            add(LINDEN)
            add(SWEET_BASIL)
            add(FORGET_ME_NOT)
            add(PERIWINKLE)
            add(LUNGWORT)
            add(POTOSOVNIK)
            add(DRACENA)
            add(ZAMIOKULKAS)
            add(ALOE_VERA)
            add(TUC_NOLIST)
            add(VIANOCNY_KAKTUS)
            add(KALANCHOA)
            add(FIALKA_AFRICKA)
            add(ZELENEC)
            add(FIKUS_BENZAMIN)

            val categories = listOf(
                "Tropical Foliage",
                "Succulents & Cacti",
                "Flowering Plants",
                "Herbs & Edibles",
                "Ferns & Mosses",
                "Air Purifiers",
                "Orchids & Bromeliads",
                "Carnivorous Plants",
                "Bonsai & Trees",
                "Climbing & Vines"
            )

            val generaMap = mapOf(
                "Tropical Foliage" to listOf("Philodendron", "Anthurium", "Calathea", "Alocasia", "Syngonium", "Peperomia", "Aglaonema", "Maranta", "Pilea", "Dieffenbachia"),
                "Succulents & Cacti" to listOf("Echeveria", "Haworthia", "Aloe", "Sedum", "Crassula", "Kalanchoe", "Sempervivum", "Euphorbia", "Mammillaria", "Opuntia"),
                "Flowering Plants" to listOf("Rosa", "Orchis", "Tulipa", "Begonia", "Jasminum", "Gardenia", "Hibiscus", "Chrysanthemum", "Hydrangea", "Lavandula"),
                "Herbs & Edibles" to listOf("Mentha", "Ocimum", "Rosmarinus", "Thymus", "Salvia", "Origanum", "Coriandrum", "Petroselinum", "Melissa", "Anethum"),
                "Ferns & Mosses" to listOf("Adiantum", "Asplenium", "Nephrolepis", "Platycerium", "Polystichum", "Davallia", "Cyathea", "Pellaea", "Rumohra", "Selaginella"),
                "Air Purifiers" to listOf("Dracaena", "Spathiphyllum", "Chlorophytum", "Epipremnum", "Hedera", "Chamaedorea", "Sansevieria", "Ficus", "Fittonia", "Zamioculcas"),
                "Orchids & Bromeliads" to listOf("Phalaenopsis", "Cymbidium", "Dendrobium", "Guzmania", "Tillandsia", "Vriesea", "Neoregelia", "Aeollanthus", "Billbergia", "Catasetum"),
                "Carnivorous Plants" to listOf("Nepenthes", "Dionaea", "Drosera", "Sarracenia", "Pinguicula", "Utricularia", "Heliamphora", "Darlingtonia", "Cephalotus", "Aldrovanda"),
                "Bonsai & Trees" to listOf("Ficus", "Juniperus", "Acer", "Pinus", "Ulmus", "Carmona", "Podocarpus", "Schefflera", "Adenium", "Zanthoxylum"),
                "Climbing & Vines" to listOf("Epipremnum", "Hedera", "Clematis", "Passiflora", "Jasminum", "Thunbergia", "Monstera", "Parthenocissus", "Wisteria", "Bougainvillea")
            )

            val descriptors = listOf(
                "High Tatra", "Danube Blue", "Karpaten Crest", "Spis Gold", "Hron Meadow",
                "Bystrica Bloom", "Fatran Green", "Liptov Dew", "Orava Velvet", "Devin Sun",
                "Tatra Crest", "Strečno Star", "Krivan Peak", "Gemer Gem", "Tokaj Golden",
                "Poloniny Shade", "Zemplin Sun", "Muran Rose", "Vratna Dew", "Spis Forest",
                "Zobor Bloom", "Slovak Paradise", "Levoča Silver", "Sitno Mist", "Bojnice Tale",
                "Zilina Green", "Trencin Crown", "Bardejov Pearl", "Nitra Slopes", "Dunajec Ribbon",
                "Silver Satin", "Golden Glory", "Pink Princess", "Midnight Velvet", "Neon Shimmer",
                "Emerald Star", "Copper Crest", "Ruby Red", "Variegated Glow", "Lemon Ice",
                "Snowy Peak", "Tropic Sun", "Desert Pearl", "Misty Meadow", "Forest Green",
                "Sunset Aura", "Royal Velvet", "Spotted Marble", "Striated Flame", "Gilded Lace",
                "Silver Spire", "Greenhouse Queen", "Noble King", "Imperial Brocade", "Feather Crest",
                "Misty Cascade", "Golden Freesia", "Morning Zephyr", "Prime Meridian", "Summer Solstice",
                "Autumn Equinox", "Cosmic Nebula", "Aura Lumina", "Pink Opal", "Velvet Plume",
                "Emerald Frond", "Green Sprout", "Lace Ruffle", "Sweet Feather", "Dragon Claw",
                "Herbal Shield", "Brave Crown", "Crimson Dagger", "Bright Sword", "Trio Arrow",
                "Sweet Heart", "Foliage Medallion", "Mint Rosette", "Sage Button", "Dewy Ribbon"
            )

            val colorsMap = mapOf(
                "Tropical Foliage" to Pair(0xFF15803D, 0xFFDCFCE7),
                "Succulents & Cacti" to Pair(0xFF14B8A6, 0xFFCCFBF1),
                "Flowering Plants" to Pair(0xFFBA1A1A, 0xFFFBF1F1),
                "Herbs & Edibles" to Pair(0xFF059669, 0xFFD1FAE5),
                "Ferns & Mosses" to Pair(0xFF3A6931, 0xFFF2F5ED),
                "Air Purifiers" to Pair(0xFF424940, 0xFFE1E4DC),
                "Orchids & Bromeliads" to Pair(0xFFC084FC, 0xFFFAE8FF),
                "Carnivorous Plants" to Pair(0xFFEF4444, 0xFFFEE2E2),
                "Bonsai & Trees" to Pair(0xFFB45309, 0xFFFEF3C7),
                "Climbing & Vines" to Pair(0xFF10B981, 0xFFD1FAE5)
            )

            val emojisMap = mapOf(
                "Tropical Foliage" to listOf("🌿", "☘️", "🌴", "🍀", "🪴"),
                "Succulents & Cacti" to listOf("🌵", "🏜️", "🪨"),
                "Flowering Plants" to listOf("🌸", "🌺", "🌹", "🌻", "🌼", "🌷", "🥀"),
                "Herbs & Edibles" to listOf("🌱", "🌿", "🍃"),
                "Ferns & Mosses" to listOf("🌿", "☘️", "🌾"),
                "Air Purifiers" to listOf("🎋", "🍃", "🪴"),
                "Orchids & Bromeliads" to listOf("🌸", "🌺", "🌷", "💮"),
                "Carnivorous Plants" to listOf("🦟", "🌱", "🪴"),
                "Bonsai & Trees" to listOf("🌳", "🌲", "🪴"),
                "Climbing & Vines" to listOf("🌿", "🍇", "🍃")
            )

            var generatedCount = 0

            // Generate beautifully customized botanical species combinatorially
            for (cat in categories) {
                val genera = generaMap[cat] ?: continue
                val emojis = emojisMap[cat] ?: listOf("🌱")
                val colors = colorsMap[cat] ?: Pair(0xFF3A6931, 0xFFF2F5ED)
                val baseDays = when (cat) {
                    "Succulents & Cacti" -> 18
                    "Tropical Foliage" -> 7
                    "Flowering Plants" -> 4
                    "Herbs & Edibles" -> 3
                    "Ferns & Mosses" -> 5
                    "Orchids & Bromeliads" -> 9
                    "Carnivorous Plants" -> 6
                    "Bonsai & Trees" -> 12
                    "Climbing & Vines" -> 8
                    else -> 10
                }

                for (gen in genera) {
                    for (desc in descriptors) {
                        val suffix = cat.uppercase().replace(" ", "_").replace("&", "AND")
                        val pKey = "GEN_${suffix}_${gen.uppercase()}_${desc.uppercase().replace(" ", "_")}"
                        val dName = "$desc $gen"
                        val sName = "$gen \"$desc\""
                        val emoji = emojis[generatedCount % emojis.size]
                        val waterDays = (baseDays + (generatedCount % 7)).coerceIn(1, 28)

                        add(
                            PlantType(
                                key = pKey,
                                displayName = dName,
                                scientificName = sName,
                                icon = emoji,
                                primaryColor = colors.first,
                                secondaryColor = colors.second,
                                realWaterDays = waterDays,
                                simDurationSeconds = waterDays * 12,
                                description = "An excellent representative of the $cat category, showcasing beautiful patterns of the $gen genus.",
                                careTip = "Provide appropriate illumination for $cat. Water approximately once every $waterDays days.",
                                category = cat
                            )
                        )
                        generatedCount++
                    }
                }
            }
        }

        fun getByKey(key: String): PlantType {
            return entries.find { it.key == key } ?: PEACE_LILY
        }
    }
}
