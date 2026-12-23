package nl.infi.aoc;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;

/**
 * <h1><a href="https://aoc.infi.nl/2023">Een veelzijdige oplossing</a></h1>
 * <p/>
 * In 2023 is het beeld van de Kerstman die in een kleine slee stapt <br/>
 * om cadeautjes te bezorgen een beetje achterhaald. De slee lijkt <br/>
 * inmiddels meer op een Boeing 737. Er wordt door de elven dag en<br/>
 * nacht hard doorgewerkt om deze te beladen. Misschien wel te hard,<br/>
 * want er sneuvelen altijd veel cadeautjes bij het inladen. Gelukkig<br/>
 * heeft de Kerstman een idee om beteuterde kinderen te voorkomen:<br/>
 * Hij wil de cadeautjes inpakken in ballonnen, zodat ze beschermd<br/>
 * worden door een laagje lucht. Hij heeft jou de taak gegeven om uit<br/>
 * te zoeken hoe vol de ballonnen precies moeten zijn om de pakjes<br/>
 * goed te beschermen.
 * <p/>
 * Je zit in een slecht verlicht kamertje aan een gammel bureau. Je<br/>
 * wacht al een tijdje op de hoofdelf, met wie je een afspraak hebt,<br/>
 * zodat ze je kan vertellen hoe het inpakken en inladen in zijn werk<br/>
 * gaat. Of nou ja, je hád een afpraak met haar, want inmiddels is ze<br/>
 * al meer dan 10 minuten te laat. Je vraagt je net af of ze nog op<br/>
 * zal komen dagen, als de deur openknalt en er op hoog tempo een elf<br/>
 * binnenloopt en een stapel papier op de tafel neergooit. "Hé...<br/>
 * sorry, noodgeval... inpakmachine in hal 15 kapot..." hijgt de elf,<br/>
 * terwijl ze je met een bezweet gezicht aankijkt. Je geeft haar<br/>
 * een paar tellen om op adem te komen en probeert meelevend te zijn.<br/>
 * "Vervelend! Maar gelukkig dat je er bent! Wat zijn di-". Je krijgt<br/>
 * de kans niet om je vraag af te maken. "Sorry, ik moet er weer<br/>
 * vandoor" zegt de elf terwijl ze de deur alweer uit loopt.
 * <p/>
 * Je zucht en vraagt je af of dit nou inderdaad de hoofdelf was.
 * <h2>Instructies</h2>
 * Je kijkt eens naar de stapel papier op het bureau voor je. Op elk<br/>
 * vel lijkt een veelhoek te staan. Je kijkt eens wat beter naar het<br/>
 * bovenste vel papier. Er staat een serie coördinaten:<br/>
 * <p/>
 * <code>(0, 4), (3, -2), (-1, -2), (-2, 0)</code>
 * <p/>
 * Daaronder staat een diagram:
 * <pre>
 *          (0,4)
 *            o
 *           / \
 *          /   \
 *         /     \
 * (-2,0) o   +   \
 *         \       \
 *          o———————o
 *       (-1,-2)  (3,-2)
 * </pre>
 * Je weet van eerdere jaren dat de pakjes in de slee twee-<br/>
 * dimensionaal zijn, en herkent dit diagram gelijk als de omtrek van<br/>
 * een pakje. De coördinaten zijn dus de hoekpunten van een pakje. In<br/>
 * het midden, op de coördinaten (0, 0) staat een kruisje. Je gaat<br/>
 * ervan uit dat het middelpunt van de ballon hier aan het cadeau<br/>
 * wordt vastgemaakt.
 * <p/>
 * Als we een cirkel met straal 4 tekenen om het middelpunt, zien we<br/>
 * dat alle hoekpunten zich in of op de cirkel bevinden. Het punt op<br/>
 * (0, 4) bevindt zich op de rand van de cirkel. Dat betekent dat als<br/>
 * we de cirkel kleiner zouden maken, dit punt buiten de cirkel zou<br/>
 * vallen. In dit geval heeft de kleinste ballon die alle punten<br/>
 * bevat dus straal 4.
 * <p/>
 * Je input bestaat uit een aantal regels. Elke regel beschrijft een<br/>
 * pakje. Een regel bevat de coördinaten (x, y) van de hoekpunten van<br/>
 * het pakje. De coördinaten zijn gescheiden door komma's. Voor elk<br/>
 * pakje moet je de radius van de kleinste ballon berekenen, zodat elk<br/>
 * hoekpunt in de ballon past wanneer de ballon het middelpunt op<br/>
 * het kruisje op (0, 0) heeft.
 * <p/>
 * Voor elk pakje in de lijst, <b>vind de straal van de kleinste ballon<br/>
 * met middelpunt (0, 0) zodat het pakje geheel in de ballon past. Je<br/>
 * antwoord op deel 1 is de som van deze getallen, afgerond naar beneden<br/>
 * naar een geheel getal</b>.
 * <h1>Deel 2</h1>
 * Zo, opgelost! Dat was sneller dan verwacht, de Kerstman heeft je<br/>
 * verteld dat hij dacht dat je er wel een dagje zoet mee zou zijn.<br/>
 * Je hebt de elven bij de inpakmachine zelf maar uitgelegd wat de<br/>
 * bedoeling is, en besluit de rest van de dag maar wat te spelen op<br/>
 * je telefoon. Je spelletje Candy Crush wordt bruut verstoord als de<br/>
 * deur voor de tweede keer vandaag openzwaait. De elf waarvan je<br/>
 * vermoedt dat het de hoofdelf is blijft deze keer in de deuropening<br/>
 * staan. Ze kijkt niet blij.
 * <p/>
 * "Waar ben jij mee bezig?" zegt de elf. Je was net met level 47<br/>
 * begonnen, maar houdt dat maar even voor je. "Deze ballonnen<br/>
 * zijn veel te ver opgeblazen". De elf laat eindelijk een stilte vallen,<br/>
 * waarin je een weerwoord zou kunnen geven, als je dat gehad zou<br/>
 * hebben. De elf vindt je blijkbaar een beetje zielig, of misschien<br/>
 * beseft ze dat ze wel erg aanvallend doet, want ze slaat een iets<br/>
 * mildere toon aan. "Nou, kijk er nog eens naar." zegt ze terwijl ze<br/>
 * een stapel papier op tafel legt. "Ik hoop dat je een betere<br/>
 * oplossing kan vinden." zegt ze voordat ze wegloopt.
 * <p/>
 * Je zucht en laat wat er zojuist gebeurde even op je inwerken. Je<br/>
 * stopt je telefoon in je zak en kijkt met tegenzin naar de stapel.
 * <h2>Instructies</h2>
 * Je herkent het bovenste velletje en concludeert dat dit hetzelfde<br/>
 * diagram als eerder is.
 * <pre>
 *          (0,4)
 *            o
 *           / \
 *          /   \
 *         /     \
 * (-2,0) o   +   \
 *         \       \
 *          o———————o
 *       (-1,-2)  (3,-2)
 * </pre>
 * Over dit diagram heen is met pen een cirkel getekend, waarvan het<br/>
 * middelpunt niet op het kruisje ligt. Bij het middelpunt van de<br/>
 * cirkel staan de coördinaten (1, 0.75), en de straal √11.5625 =<br/>
 * 3.400367... staat genoteerd.
 * <p/>
 * Je aanname dat de ballon middelpunt (0, 0) moet hebben was dus<br/>
 * onjuist. De ballon kan elk middelpunt hebben. Dit maakt het een<br/>
 * stuk moeilijker om de kleinste ballon waarin alle punten passen te<br/>
 * vinden. Voor het eerste voorbeeld is de straal van de kleinste<br/>
 * ballon dus √11.5625 = 3.400367...
 * <p/>
 * Op het volgende vel papier staan de volgende coördinaten:
 * <p/>
 * <code>(-1, 0), (1, 4), (1, -4)</code>
 * <p/>
 * Het diagram van dit pakje ziet er als volgt uit:
 * <pre>
 *            (1,4)
 *             o
 *            /|
 *           / |
 *          /  |
 * (-1, 0) o   |
 *          \  |
 *           \ |
 *            \|
 *             o
 *          (1,-4)
 * </pre>
 * In dit geval blijkt de kleinste cirkel die alle hoekpunten bevat<br/>
 * middelpunt (1, 0) en straal 4 te hebben. De punten (1, 4) en (1,<br/>
 * -4) liggen op de rand van de cirkel en het punt (-1, 0) ligt<br/>
 * binnen de cirkel.
 * <p/>
 * Voor elk pakje in de lijst: <b>vind de straal van de kleinste ballon<br/>
 * zodat het pakje geheel in de ballon past. Deze keer moet je het<br/>
 * middelpunt van de ballon zo kiezen dat de straal minimaal is. Neem<br/>
 * de som van de stralen van de ballonnen en rond naar beneden af<br/>
 * naar een geheel getal. Dit getal is je antwoord op deel 2</b>.
 * <p/>
 * <i>In het eerste voorbeeld liggen er drie punten op de rand van<br/>
 * de ballon. Voor 3 punten A, B, C is er een unieke cirkel die de<br/>
 * drie punten snijdt, namelijk de omgeschreven cirkel van driehoek<br/>
 * ABC.</i>
 * <p/>
 * <i>In het tweede voorbeeld liggen er twee hoekpunten op de rand van<br/>
 * de ballon en ligt het middelpunt van de ballon precies in het<br/>
 * midden van deze twee hoekpunten.</i>
 * <p/>
 * <i>Als je een ballon hebt waar alle hoekpunten in passen, is deze<br/>
 * altijd van één van deze twee categorieën. Kan je met deze<br/>
 * informatie voor elk pakje een aantal "kandidaat ballonnen"<br/>
 * genereren en op basis hiervan de kleinste ballon waar alle<br/>
 * hoekpunten in passen?</i>
 */
public class AoC2023 extends AocBase {

    private final List<String> input;

    protected AoC2023(final boolean debug, final List<String> input) {
        super(debug);
        this.input = input;
    }

    public static AoC2023 createDebug(final List<String> input) {
        return new AoC2023(true, input);
    }

    public static AoC2023 create(final List<String> input) {
        return new AoC2023(false, input);
    }

    @Override
    public Integer solvePart1() {
        return solve(Manier.MANIER_1);
    }

    @Override
    public Integer solvePart2() {
        return solve(Manier.MANIER_2);
    }

    private Integer solve(final Manier manier) {
        return (int)
                input.stream()
                        .map(Pakje::fromString)
                        .mapToDouble(manier::minimumBallonGrootte)
                        .sum();
    }

    public static void main(final String[] args) throws Exception {
        assert createDebug(TEST1).solvePart1() == 4;
        assert createDebug(TEST1).solvePart2() == 3;
        assert createDebug(TEST2).solvePart2() == 4;

        final Path path = Paths.get(AoC2023.class.getResource("AoC2023.txt").toURI());
        final List<String> lines = Files.readAllLines(path);
        lap("Part 1", () -> create(lines).solvePart1());
        lap("Part 2", () -> create(lines).solvePart2());
    }

    private static final List<String> TEST1 = List.of("(0, 4), (3, -2), (-1, -2), (-2, 0)");
    private static final List<String> TEST2 = List.of("(-1, 0), (1, 4), (1, -4)");

    private record Positie(double x, double y) {

        public static final Positie P00 = new Positie(0, 0);

        public static Positie fromString(final String string) {
            final String[] splits = string.split(", ");
            return new Positie(Integer.parseInt(splits[0]), Integer.parseInt(splits[1]));
        }

        public double afstand(final Positie tot) {
            final double dx = this.x - tot.x;
            final double dy = this.y - tot.y;
            return Math.sqrt(dx * dx + dy * dy);
        }
    }

    private enum Manier {
        MANIER_1,
        MANIER_2;

        public double minimumBallonGrootte(final Pakje pakje) {
            return switch (this) {
                case MANIER_1 -> pakje.minimumBallonGrootte1();
                case MANIER_2 -> pakje.minimumBallonGrootte2();
            };
        }
    }

    private record Pakje(List<Positie> hoekpunten) {

        private record Cirkel(Positie middelpunt, double straal) {

            private boolean omvat(final Positie punt) {
                return middelpunt.afstand(punt) <= straal;
            }

            private static Cirkel omgeschrevenCirkel(
                    final Positie a, final Positie b, final Positie c) {
                final double d = 2 * (a.x * (b.y - c.y) + b.x * (c.y - a.y) + c.x * (a.y - b.y));
                final double x =
                        (a.x * a.x + a.y * a.y) * (b.y - c.y)
                                + (b.x * b.x + b.y * b.y) * (c.y - a.y)
                                + (c.x * c.x + c.y * c.y) * (a.y - b.y);
                final double y =
                        (a.x * a.x + a.y * a.y) * (c.x - b.x)
                                + (b.x * b.x + b.y * b.y) * (a.x - c.x)
                                + (c.x * c.x + c.y * c.y) * (b.x - a.x);
                final Positie middelpunt = new Positie(x / d, y / d);
                final double straal = middelpunt.afstand(a);
                assert Math.abs(straal - middelpunt.afstand(b)) < 1e-12d;
                assert Math.abs(straal - middelpunt.afstand(c)) < 1e-12d;
                return new Cirkel(middelpunt, straal);
            }

            private static Cirkel minimaleCirkel(final Positie a, final Positie b) {
                final double x = Math.min(a.x, b.x) + (Math.max(a.x, b.x) - Math.min(a.x, b.x)) / 2;
                final double y = Math.min(a.y, b.y) + (Math.max(a.y, b.y) - Math.min(a.y, b.y)) / 2;
                final double straal = a.afstand(b) / 2;
                return new Cirkel(new Positie(x, y), straal);
            }
        }

        public static Pakje fromString(final String string) {
            final String[] splits = string.substring(1, string.length() - 1).split("\\), \\(");
            return new Pakje(Arrays.stream(splits).map(Positie::fromString).toList());
        }

        public double minimumBallonGrootte1() {
            return hoekpunten.stream().mapToDouble(p -> p.afstand(Positie.P00)).max().getAsDouble();
        }

        public double minimumBallonGrootte2() {
            double ans = Double.MAX_VALUE;
            for (int i = 0; i < hoekpunten.size(); i++) {
                final Positie pi = hoekpunten.get(i);
                for (int j = i + 1; j < hoekpunten.size(); j++) {
                    final Positie pj = hoekpunten.get(j);
                    for (int k = j + 1; k < hoekpunten.size(); k++) {
                        final Positie pk = hoekpunten.get(k);
                        for (final Cirkel cirkel :
                                List.of(
                                        Cirkel.omgeschrevenCirkel(pi, pj, pk),
                                        Cirkel.minimaleCirkel(pi, pj),
                                        Cirkel.minimaleCirkel(pi, pk),
                                        Cirkel.minimaleCirkel(pj, pk))) {
                            if (hoekpunten.stream().allMatch(cirkel::omvat)) {
                                ans = Math.min(ans, cirkel.straal());
                            }
                        }
                    }
                }
            }
            return ans;
        }
    }
}
