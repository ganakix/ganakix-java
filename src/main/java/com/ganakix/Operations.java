// GENERATED from the Ganakix OpenAPI file, openapi.public.v1.json
// (API 0.6.0, spec fe6c875212091c5b). Do not edit by hand: it is regenerated when the API changes.

package com.ganakix;

import java.util.LinkedHashMap;
import java.util.Map;

/** Every route of the API, one method each. {@link GanakixClient} supplies {@code call}. */
public abstract class Operations {
    protected abstract Map<String, Object> call(String method, String path, Map<String, String> pathParams,
            Map<String, Object> query, Object body, String requestId);

    private static <V> Map<String, V> map(Object... kv) {
        Map<String, V> m = new LinkedHashMap<>();
        for (int i = 0; i < kv.length; i += 2) {
            @SuppressWarnings("unchecked") V v = (V) kv[i + 1];
            m.put((String) kv[i], v);
        }
        return m;
    }

    /** POST /ascendant, scope charts:read. */
    public Map<String, Object> ascendant(Map<String, ?> body, String requestId) {
        return call("POST", "/ascendant", null, null, body, requestId);
    }

    /** POST /ascendant, scope charts:read. */
    public Map<String, Object> ascendant(Map<String, ?> body) {
        return ascendant(body, null);
    }

    /** POST /ashtakavarga, scope strength:read. */
    public Map<String, Object> ashtakavarga(Map<String, ?> body, String requestId) {
        return call("POST", "/ashtakavarga", null, null, body, requestId);
    }

    /** POST /ashtakavarga, scope strength:read. */
    public Map<String, Object> ashtakavarga(Map<String, ?> body) {
        return ashtakavarga(body, null);
    }

    /** POST /ashtakavarga-prastara, scope strength:read. */
    public Map<String, Object> ashtakavargaPrastara(Map<String, ?> body, String requestId) {
        return call("POST", "/ashtakavarga-prastara", null, null, body, requestId);
    }

    /** POST /ashtakavarga-prastara, scope strength:read. */
    public Map<String, Object> ashtakavargaPrastara(Map<String, ?> body) {
        return ashtakavargaPrastara(body, null);
    }

    /** The year that begins at the Lichun of `lichun_year`, its pillar and the twelve animals' rows; `animal` keeps that animal's row only. POST /bazi/animal-year, scope bazi:read. */
    public Map<String, Object> baziAnimalYear(Map<String, ?> body, String requestId) {
        return call("POST", "/bazi/animal-year", null, null, body, requestId);
    }

    /** The year that begins at the Lichun of `lichun_year`, its pillar and the twelve animals' rows; `animal` keeps that animal's row only. POST /bazi/animal-year, scope bazi:read. */
    public Map<String, Object> baziAnimalYear(Map<String, ?> body) {
        return baziAnimalYear(body, null);
    }

    /** The pillars, stems and branches, the day master, element counts, relations and luck pillars, read on the birth's local clock in true solar time. POST /bazi/chart, scope bazi:read. */
    public Map<String, Object> baziChart(Map<String, ?> body, String requestId) {
        return call("POST", "/bazi/chart", null, null, body, requestId);
    }

    /** The pillars, stems and branches, the day master, element counts, relations and luck pillars, read on the birth's local clock in true solar time. POST /bazi/chart, scope bazi:read. */
    public Map<String, Object> baziChart(Map<String, ?> body) {
        return baziChart(body, null);
    }

    /** The day's pillar, its hours with the noble helper's marked, and tomorrow's day pillar with the chart's pillars it clashes with. POST /bazi/day, scope bazi:read. */
    public Map<String, Object> baziDay(Map<String, ?> body, String requestId) {
        return call("POST", "/bazi/day", null, null, body, requestId);
    }

    /** The day's pillar, its hours with the noble helper's marked, and tomorrow's day pillar with the chart's pillars it clashes with. POST /bazi/day, scope bazi:read. */
    public Map<String, Object> baziDay(Map<String, ?> body) {
        return baziDay(body, null);
    }

    /** The lunar New Year that falls in the civil `year`, and each lunar month that holds a day of it: its lunar year's stem and branch, its number, whether it is a leap month, its first day (China Standard Time) and its length in days. POST /bazi/lunar-calendar, scope bazi:read. */
    public Map<String, Object> baziLunarCalendar(Map<String, ?> body, String requestId) {
        return call("POST", "/bazi/lunar-calendar", null, null, body, requestId);
    }

    /** The lunar New Year that falls in the civil `year`, and each lunar month that holds a day of it: its lunar year's stem and branch, its number, whether it is a leap month, its first day (China Standard Time) and its length in days. POST /bazi/lunar-calendar, scope bazi:read. */
    public Map<String, Object> baziLunarCalendar(Map<String, ?> body) {
        return baziLunarCalendar(body, null);
    }

    /** Each side's day master and the relations between the two charts' pillars. POST /bazi/match, scope bazi:read. */
    public Map<String, Object> baziMatch(Map<String, ?> body, String requestId) {
        return call("POST", "/bazi/match", null, null, body, requestId);
    }

    /** Each side's day master and the relations between the two charts' pillars. POST /bazi/match, scope bazi:read. */
    public Map<String, Object> baziMatch(Map<String, ?> body) {
        return baziMatch(body, null);
    }

    /** The month pillars of the Chinese year that holds `at`, each with its relations to the chart. POST /bazi/months, scope bazi:read. */
    public Map<String, Object> baziMonths(Map<String, ?> body, String requestId) {
        return call("POST", "/bazi/months", null, null, body, requestId);
    }

    /** The month pillars of the Chinese year that holds `at`, each with its relations to the chart. POST /bazi/months, scope bazi:read. */
    public Map<String, Object> baziMonths(Map<String, ?> body) {
        return baziMonths(body, null);
    }

    /** The year, month, day and hour pillars of the moment `at` (default the moment of the request), with their relations to the chart. POST /bazi/now, scope bazi:read. */
    public Map<String, Object> baziNow(Map<String, ?> body, String requestId) {
        return call("POST", "/bazi/now", null, null, body, requestId);
    }

    /** The year, month, day and hour pillars of the moment `at` (default the moment of the request), with their relations to the chart. POST /bazi/now, scope bazi:read. */
    public Map<String, Object> baziNow(Map<String, ?> body) {
        return baziNow(body, null);
    }

    /** The 24 terms whose instant falls in the civil `year` on the clock of `timezone`, in time order. POST /bazi/solar-terms, scope bazi:read. */
    public Map<String, Object> baziSolarTerms(Map<String, ?> body, String requestId) {
        return call("POST", "/bazi/solar-terms", null, null, body, requestId);
    }

    /** The 24 terms whose instant falls in the civil `year` on the clock of `timezone`, in time order. POST /bazi/solar-terms, scope bazi:read. */
    public Map<String, Object> baziSolarTerms(Map<String, ?> body) {
        return baziSolarTerms(body, null);
    }

    /** The Chinese year that holds `at` and its pillar's relations to the chart's pillars. POST /bazi/year, scope bazi:read. */
    public Map<String, Object> baziYear(Map<String, ?> body, String requestId) {
        return call("POST", "/bazi/year", null, null, body, requestId);
    }

    /** The Chinese year that holds `at` and its pillar's relations to the chart's pillars. POST /bazi/year, scope bazi:read. */
    public Map<String, Object> baziYear(Map<String, ?> body) {
        return baziYear(body, null);
    }

    /** Each house's strength in virupas and rupas, by its method; `notes` are codes. POST /bhava-bala, scope strength:read. */
    public Map<String, Object> bhavaBala(Map<String, ?> body, String requestId) {
        return call("POST", "/bhava-bala", null, null, body, requestId);
    }

    /** Each house's strength in virupas and rupas, by its method; `notes` are codes. POST /bhava-bala, scope strength:read. */
    public Map<String, Object> bhavaBala(Map<String, ?> body) {
        return bhavaBala(body, null);
    }

    /** The twelve bhavas by Sripati's midpoints, each with its sign and the grahas it holds. POST /bhava-chalit, scope charts:read. */
    public Map<String, Object> bhavaChalit(Map<String, ?> body, String requestId) {
        return call("POST", "/bhava-chalit", null, null, body, requestId);
    }

    /** The twelve bhavas by Sripati's midpoints, each with its sign and the grahas it holds. POST /bhava-chalit, scope charts:read. */
    public Map<String, Object> bhavaChalit(Map<String, ?> body) {
        return bhavaChalit(body, null);
    }

    /** Each house's span, its sign and occupants, and the grahas that sit in another house by the Chalit. POST /bhava-spans, scope charts:read. */
    public Map<String, Object> bhavaSpans(Map<String, ?> body, String requestId) {
        return call("POST", "/bhava-spans", null, null, body, requestId);
    }

    /** Each house's span, its sign and occupants, and the grahas that sit in another house by the Chalit. POST /bhava-spans, scope charts:read. */
    public Map<String, Object> bhavaSpans(Map<String, ?> body) {
        return bhavaSpans(body, null);
    }

    /** POST /birth-chart, scope charts:read. */
    public Map<String, Object> birthChart(Map<String, ?> body, String requestId) {
        return call("POST", "/birth-chart", null, null, body, requestId);
    }

    /** POST /birth-chart, scope charts:read. */
    public Map<String, Object> birthChart(Map<String, ?> body) {
        return birthChart(body, null);
    }

    /** The routes of this version with their methods and credit prices. GET /catalog, scope meta:read. Pass null for an optional value. */
    public Map<String, Object> catalog(String requestId) {
        return call("GET", "/catalog", null, null, null, requestId);
    }

    /** For each sign, its Argala lines and whether a reverse Argala applies; and the Pachakadi roles, by their ids. POST /chart-overlays, scope charts:read. */
    public Map<String, Object> chartOverlays(Map<String, ?> body, String requestId) {
        return call("POST", "/chart-overlays", null, null, body, requestId);
    }

    /** For each sign, its Argala lines and whether a reverse Argala applies; and the Pachakadi roles, by their ids. POST /chart-overlays, scope charts:read. */
    public Map<String, Object> chartOverlays(Map<String, ?> body) {
        return chartOverlays(body, null);
    }

    /** The eight kootas of two births, each with its score and the total out of 36, read from both Moons. POST /compatibility, scope compatibility:read. */
    public Map<String, Object> compatibility(Map<String, ?> body, String requestId) {
        return call("POST", "/compatibility", null, null, body, requestId);
    }

    /** The eight kootas of two births, each with its score and the total out of 36, read from both Moons. POST /compatibility, scope compatibility:read. */
    public Map<String, Object> compatibility(Map<String, ?> body) {
        return compatibility(body, null);
    }

    /** POST /dasha, scope dasha:read. */
    public Map<String, Object> dasha(Map<String, ?> body, String requestId) {
        return call("POST", "/dasha", null, null, body, requestId);
    }

    /** POST /dasha, scope dasha:read. */
    public Map<String, Object> dasha(Map<String, ?> body) {
        return dasha(body, null);
    }

    /** The Mahadashas of the dasha named by `system`, from birth: lord or sign, years, start and end; `applies` is false where the system's own condition is not met. POST /dasha-system, scope dasha:read. */
    public Map<String, Object> dashaSystem(Map<String, ?> body, String requestId) {
        return call("POST", "/dasha-system", null, null, body, requestId);
    }

    /** The Mahadashas of the dasha named by `system`, from birth: lord or sign, years, start and end; `applies` is false where the system's own condition is not met. POST /dasha-system, scope dasha:read. */
    public Map<String, Object> dashaSystem(Map<String, ?> body) {
        return dashaSystem(body, null);
    }

    /** Each day from `from` for `days` days at the place, read for each birth. POST /day-range, scope panchanga:read. */
    public Map<String, Object> dayRange(Map<String, ?> body, String requestId) {
        return call("POST", "/day-range", null, null, body, requestId);
    }

    /** Each day from `from` for `days` days at the place, read for each birth. POST /day-range, scope panchanga:read. */
    public Map<String, Object> dayRange(Map<String, ?> body) {
        return dayRange(body, null);
    }

    /** Each period of `date` (today without one) at the place, with its start and end on the place's clock. POST /day-timings, scope panchanga:read. */
    public Map<String, Object> dayTimings(Map<String, ?> body, String requestId) {
        return call("POST", "/day-timings", null, null, body, requestId);
    }

    /** Each period of `date` (today without one) at the place, with its start and end on the place's clock. POST /day-timings, scope panchanga:read. */
    public Map<String, Object> dayTimings(Map<String, ?> body) {
        return dayTimings(body, null);
    }

    /** The moments in `days` days from `from` when `graha` reaches `degree`, on the reader's clock. POST /degree-search, scope transit:read. */
    public Map<String, Object> degreeSearch(Map<String, ?> body, String requestId) {
        return call("POST", "/degree-search", null, null, body, requestId);
    }

    /** The moments in `days` days from `from` when `graha` reaches `degree`, on the reader's clock. POST /degree-search, scope transit:read. */
    public Map<String, Object> degreeSearch(Map<String, ?> body) {
        return degreeSearch(body, null);
    }

    /** POST /divisional-chart, scope charts:read. */
    public Map<String, Object> divisionalChart(Map<String, ?> body, String requestId) {
        return call("POST", "/divisional-chart", null, null, body, requestId);
    }

    /** POST /divisional-chart, scope charts:read. */
    public Map<String, Object> divisionalChart(Map<String, ?> body) {
        return divisionalChart(body, null);
    }

    /** The next or previous eclipse, or every eclipse within a window, with its type, its greatest instant and its magnitudes. POST /eclipses, scope panchanga:read. */
    public Map<String, Object> eclipses(Map<String, ?> body, String requestId) {
        return call("POST", "/eclipses", null, null, body, requestId);
    }

    /** The next or previous eclipse, or every eclipse within a window, with its type, its greatest instant and its magnitudes. POST /eclipses, scope panchanga:read. */
    public Map<String, Object> eclipses(Map<String, ?> body) {
        return eclipses(body, null);
    }

    /** Store one rating of a route, with optional text, for the key's account. POST /feedback, scope meta:read. */
    public Map<String, Object> feedback(Map<String, ?> body, String requestId) {
        return call("POST", "/feedback", null, null, body, requestId);
    }

    /** Store one rating of a route, with optional text, for the key's account. POST /feedback, scope meta:read. */
    public Map<String, Object> feedback(Map<String, ?> body) {
        return feedback(body, null);
    }

    /** The Lagna and the nine grahas in each of the finer vargas, by sign. POST /fine-vargas, scope charts:read. */
    public Map<String, Object> fineVargas(Map<String, ?> body, String requestId) {
        return call("POST", "/fine-vargas", null, null, body, requestId);
    }

    /** The Lagna and the nine grahas in each of the finer vargas, by sign. POST /fine-vargas, scope charts:read. */
    public Map<String, Object> fineVargas(Map<String, ?> body) {
        return fineVargas(body, null);
    }

    /** The Ghatak table row for the natal Moon sign, and the favourable signs with their lords and days. POST /ghatak-favorable, scope charts:read. */
    public Map<String, Object> ghatakFavorable(Map<String, ?> body, String requestId) {
        return call("POST", "/ghatak-favorable", null, null, body, requestId);
    }

    /** The Ghatak table row for the natal Moon sign, and the favourable signs with their lords and days. POST /ghatak-favorable, scope charts:read. */
    public Map<String, Object> ghatakFavorable(Map<String, ?> body) {
        return ghatakFavorable(body, null);
    }

    /** Each requested Lot's longitude and sign under the ruleset, reversed by sect where the ruleset says so. POST /hellenistic/lots/calculate, scope hellenistic:read. */
    public Map<String, Object> hellenisticLotsCalculate(Map<String, ?> body, String requestId) {
        return call("POST", "/hellenistic/lots/calculate", null, null, body, requestId);
    }

    /** Each requested Lot's longitude and sign under the ruleset, reversed by sect where the ruleset says so. POST /hellenistic/lots/calculate, scope hellenistic:read. */
    public Map<String, Object> hellenisticLotsCalculate(Map<String, ?> body) {
        return hellenisticLotsCalculate(body, null);
    }

    /** The profected sign and its lord, the lord of the year, for the year of life the target instant falls in. POST /hellenistic/profections/annual, scope hellenistic:read. */
    public Map<String, Object> hellenisticProfectionsAnnual(Map<String, ?> body, String requestId) {
        return call("POST", "/hellenistic/profections/annual", null, null, body, requestId);
    }

    /** The profected sign and its lord, the lord of the year, for the year of life the target instant falls in. POST /hellenistic/profections/annual, scope hellenistic:read. */
    public Map<String, Object> hellenisticProfectionsAnnual(Map<String, ?> body) {
        return hellenisticProfectionsAnnual(body, null);
    }

    /** One profected sign and lord of the year per year of life, from `start_age` to `end_age`. POST /hellenistic/profections/timeline, scope hellenistic:read. */
    public Map<String, Object> hellenisticProfectionsTimeline(Map<String, ?> body, String requestId) {
        return call("POST", "/hellenistic/profections/timeline", null, null, body, requestId);
    }

    /** One profected sign and lord of the year per year of life, from `start_age` to `end_age`. POST /hellenistic/profections/timeline, scope hellenistic:read. */
    public Map<String, Object> hellenisticProfectionsTimeline(Map<String, ?> body) {
        return hellenisticProfectionsTimeline(body, null);
    }

    /** Sect, lots, the annual profection and zodiacal releasing at `at` (each technique on request), on the whole-sign chart. POST /hellenistic/reading, scope hellenistic:read. */
    public Map<String, Object> hellenisticReading(Map<String, ?> body, String requestId) {
        return call("POST", "/hellenistic/reading", null, null, body, requestId);
    }

    /** Sect, lots, the annual profection and zodiacal releasing at `at` (each technique on request), on the whole-sign chart. POST /hellenistic/reading, scope hellenistic:read. */
    public Map<String, Object> hellenisticReading(Map<String, ?> body) {
        return hellenisticReading(body, null);
    }

    /** The birth's and the partner's whole-sign charts, sect and lots, side by side. POST /hellenistic/relationship, scope hellenistic:read. */
    public Map<String, Object> hellenisticRelationship(Map<String, ?> body, String requestId) {
        return call("POST", "/hellenistic/relationship", null, null, body, requestId);
    }

    /** The birth's and the partner's whole-sign charts, sect and lots, side by side. POST /hellenistic/relationship, scope hellenistic:read. */
    public Map<String, Object> hellenisticRelationship(Map<String, ?> body) {
        return hellenisticRelationship(body, null);
    }

    /** Each ruleset id the Hellenistic routes take, shipped, reserved or rejected. GET /hellenistic/rulesets, scope hellenistic:read. Pass null for an optional value. */
    public Map<String, Object> hellenisticRulesets(String requestId) {
        return call("GET", "/hellenistic/rulesets", null, null, null, requestId);
    }

    /** The chart's sect and the sect light. POST /hellenistic/sect, scope hellenistic:read. */
    public Map<String, Object> hellenisticSect(Map<String, ?> body, String requestId) {
        return call("POST", "/hellenistic/sect", null, null, body, requestId);
    }

    /** The chart's sect and the sect light. POST /hellenistic/sect, scope hellenistic:read. */
    public Map<String, Object> hellenisticSect(Map<String, ?> body) {
        return hellenisticSect(body, null);
    }

    /** The period at each level, down to `through_level`, that the target instant falls in, released from the Lot asked. POST /hellenistic/zodiacal-releasing/active, scope hellenistic:read. */
    public Map<String, Object> hellenisticZodiacalReleasingActive(Map<String, ?> body, String requestId) {
        return call("POST", "/hellenistic/zodiacal-releasing/active", null, null, body, requestId);
    }

    /** The period at each level, down to `through_level`, that the target instant falls in, released from the Lot asked. POST /hellenistic/zodiacal-releasing/active, scope hellenistic:read. */
    public Map<String, Object> hellenisticZodiacalReleasingActive(Map<String, ?> body) {
        return hellenisticZodiacalReleasingActive(body, null);
    }

    /** The periods down to `through_level` from `start_days` to `end_days` after birth, released from the Lot asked, at most `max_periods` of them. POST /hellenistic/zodiacal-releasing/timeline, scope hellenistic:read. */
    public Map<String, Object> hellenisticZodiacalReleasingTimeline(Map<String, ?> body, String requestId) {
        return call("POST", "/hellenistic/zodiacal-releasing/timeline", null, null, body, requestId);
    }

    /** The periods down to `through_level` from `start_days` to `end_days` after birth, released from the Lot asked, at most `max_periods` of them. POST /hellenistic/zodiacal-releasing/timeline, scope hellenistic:read. */
    public Map<String, Object> hellenisticZodiacalReleasingTimeline(Map<String, ?> body) {
        return hellenisticZodiacalReleasingTimeline(body, null);
    }

    /** The KP horary (prashna) chart for a number from the querent, cast for the moment and place asked. POST /horary, scope kp:read. */
    public Map<String, Object> horary(Map<String, ?> body, String requestId) {
        return call("POST", "/horary", null, null, body, requestId);
    }

    /** The KP horary (prashna) chart for a number from the querent, cast for the moment and place asked. POST /horary, scope kp:read. */
    public Map<String, Object> horary(Map<String, ?> body) {
        return horary(body, null);
    }

    /** POST /houses, scope charts:read. */
    public Map<String, Object> houses(Map<String, ?> body, String requestId) {
        return call("POST", "/houses", null, null, body, requestId);
    }

    /** POST /houses, scope charts:read. */
    public Map<String, Object> houses(Map<String, ?> body) {
        return houses(body, null);
    }

    /** The Indu Lagna's sign and lord, with the Lagna's and the Moon's signs and the ninth signs it is counted from. POST /indu-lagna, scope charts:read. */
    public Map<String, Object> induLagna(Map<String, ?> body, String requestId) {
        return call("POST", "/indu-lagna", null, null, body, requestId);
    }

    /** The Indu Lagna's sign and lord, with the Lagna's and the Moon's signs and the ninth signs it is counted from. POST /indu-lagna, scope charts:read. */
    public Map<String, Object> induLagna(Map<String, ?> body) {
        return induLagna(body, null);
    }

    /** The Karakamsha and the twelfth from it, and the graha the Ishta devata is read from, by their ids. POST /ishta-devata, scope jaimini:read. */
    public Map<String, Object> ishtaDevata(Map<String, ?> body, String requestId) {
        return call("POST", "/ishta-devata", null, null, body, requestId);
    }

    /** The Karakamsha and the twelfth from it, and the graha the Ishta devata is read from, by their ids. POST /ishta-devata, scope jaimini:read. */
    public Map<String, Object> ishtaDevata(Map<String, ?> body) {
        return ishtaDevata(body, null);
    }

    /** Each graha's Ishta and Kashta phala in virupas, from its exaltation and Chesta rays. POST /ishta-kashta, scope strength:read. */
    public Map<String, Object> ishtaKashta(Map<String, ?> body, String requestId) {
        return call("POST", "/ishta-kashta", null, null, body, requestId);
    }

    /** Each graha's Ishta and Kashta phala in virupas, from its exaltation and Chesta rays. POST /ishta-kashta, scope strength:read. */
    public Map<String, Object> ishtaKashta(Map<String, ?> body) {
        return ishtaKashta(body, null);
    }

    /** The Varnada Lagna, each graha's pada and the Pranapada; the Pranapada is null when `birth_time_exact` is false. POST /jaimini-points, scope jaimini:read. */
    public Map<String, Object> jaiminiPoints(Map<String, ?> body, String requestId) {
        return call("POST", "/jaimini-points", null, null, body, requestId);
    }

    /** The Varnada Lagna, each graha's pada and the Pranapada; the Pranapada is null when `birth_time_exact` is false. POST /jaimini-points, scope jaimini:read. */
    public Map<String, Object> jaiminiPoints(Map<String, ?> body) {
        return jaiminiPoints(body, null);
    }

    /** `present`, the rule it was read by, the direction, and Rahu's and Ketu's signs. POST /kaal-sarp, scope yoga:read. */
    public Map<String, Object> kaalSarp(Map<String, ?> body, String requestId) {
        return call("POST", "/kaal-sarp", null, null, body, requestId);
    }

    /** `present`, the rule it was read by, the direction, and Rahu's and Ketu's signs. POST /kaal-sarp, scope yoga:read. */
    public Map<String, Object> kaalSarp(Map<String, ?> body) {
        return kaalSarp(body, null);
    }

    /** The chakra's places and the grahas in each on `date`, against the birth chart. POST /kalanala, scope charts:read. */
    public Map<String, Object> kalanala(Map<String, ?> body, String requestId) {
        return call("POST", "/kalanala", null, null, body, requestId);
    }

    /** The chakra's places and the grahas in each on `date`, against the birth chart. POST /kalanala, scope charts:read. */
    public Map<String, Object> kalanala(Map<String, ?> body) {
        return kalanala(body, null);
    }

    /** The Krishnamurti Paddhati chart of a birth: the cusps and planets with their star and sub lords. POST /kp, scope kp:read. */
    public Map<String, Object> kp(Map<String, ?> body, String requestId) {
        return call("POST", "/kp", null, null, body, requestId);
    }

    /** The Krishnamurti Paddhati chart of a birth: the cusps and planets with their star and sub lords. POST /kp, scope kp:read. */
    public Map<String, Object> kp(Map<String, ?> body) {
        return kp(body, null);
    }

    /** The KP Vimshottari periods of a birth, from the Moon's position in the KP frame. POST /kp-dasha, scope kp:read. */
    public Map<String, Object> kpDasha(Map<String, ?> body, String requestId) {
        return call("POST", "/kp-dasha", null, null, body, requestId);
    }

    /** The KP Vimshottari periods of a birth, from the Moon's position in the KP frame. POST /kp-dasha, scope kp:read. */
    public Map<String, Object> kpDasha(Map<String, ?> body) {
        return kpDasha(body, null);
    }

    /** The ruling planets at the moment (now without one), by their ids. POST /kp-moment, scope kp:read. */
    public Map<String, Object> kpMoment(Map<String, ?> body, String requestId) {
        return call("POST", "/kp-moment", null, null, body, requestId);
    }

    /** The ruling planets at the moment (now without one), by their ids. POST /kp-moment, scope kp:read. */
    public Map<String, Object> kpMoment(Map<String, ?> body) {
        return kpMoment(body, null);
    }

    /** The houses Rahu and Ketu signify by KP rules: their own placement, their star lord, their sign lord and the planets they conjoin or are aspected by. POST /kp-node-signification, scope kp:read. */
    public Map<String, Object> kpNodeSignification(Map<String, ?> body, String requestId) {
        return call("POST", "/kp-node-signification", null, null, body, requestId);
    }

    /** The houses Rahu and Ketu signify by KP rules: their own placement, their star lord, their sign lord and the planets they conjoin or are aspected by. POST /kp-node-signification, scope kp:read. */
    public Map<String, Object> kpNodeSignification(Map<String, ?> body) {
        return kpNodeSignification(body, null);
    }

    /** For each sidereal longitude, its sign lord, star lord, sub lord and sub-sub lord. POST /kp-position, scope kp:read. */
    public Map<String, Object> kpPosition(Map<String, ?> body, String requestId) {
        return call("POST", "/kp-position", null, null, body, requestId);
    }

    /** For each sidereal longitude, its sign lord, star lord, sub lord and sub-sub lord. POST /kp-position, scope kp:read. */
    public Map<String, Object> kpPosition(Map<String, ?> body) {
        return kpPosition(body, null);
    }

    /** Each requested body's sidereal longitude at one instant with its KP sign, star, sub and sub-sub lords. POST /kp-transit, scope kp:read. */
    public Map<String, Object> kpTransit(Map<String, ?> body, String requestId) {
        return call("POST", "/kp-transit", null, null, body, requestId);
    }

    /** Each requested body's sidereal longitude at one instant with its KP sign, star, sub and sub-sub lords. POST /kp-transit, scope kp:read. */
    public Map<String, Object> kpTransit(Map<String, ?> body) {
        return kpTransit(body, null);
    }

    /** The Lal Kitab chart (houses and planets). POST /lalkitab/chart, scope lalkitab:read. */
    public Map<String, Object> lalkitabChart(Map<String, ?> body, String requestId) {
        return call("POST", "/lalkitab/chart", null, null, body, requestId);
    }

    /** The Lal Kitab chart (houses and planets). POST /lalkitab/chart, scope lalkitab:read. */
    public Map<String, Object> lalkitabChart(Map<String, ?> body) {
        return lalkitabChart(body, null);
    }

    /** A Lal Kitab chart from each of the nine planets placed by house. POST /lalkitab/chart-by-houses, scope lalkitab:read. */
    public Map<String, Object> lalkitabChartByHouses(Map<String, ?> body, String requestId) {
        return call("POST", "/lalkitab/chart-by-houses", null, null, body, requestId);
    }

    /** A Lal Kitab chart from each of the nine planets placed by house. POST /lalkitab/chart-by-houses, scope lalkitab:read. */
    public Map<String, Object> lalkitabChartByHouses(Map<String, ?> body) {
        return lalkitabChartByHouses(body, null);
    }

    /** The Lal Kitab year chart (varshphal) for the year of life running on `at` (35-year cycle; Saturn at year 1). POST /lalkitab/varshphal, scope lalkitab:read. */
    public Map<String, Object> lalkitabVarshphal(Map<String, ?> body, String requestId) {
        return call("POST", "/lalkitab/varshphal", null, null, body, requestId);
    }

    /** The Lal Kitab year chart (varshphal) for the year of life running on `at` (35-year cycle; Saturn at year 1). POST /lalkitab/varshphal, scope lalkitab:read. */
    public Map<String, Object> lalkitabVarshphal(Map<String, ?> body) {
        return lalkitabVarshphal(body, null);
    }

    /** Place suggestions as the user types, proxied to the private Location service. GET /location/autocomplete, scope location:read. Pass null for an optional value. */
    public Map<String, Object> locationAutocomplete(Object q, Object limit, Object country, String requestId) {
        return call("GET", "/location/autocomplete", null, map("q", q, "limit", limit, "country", country), null, requestId);
    }

    /** The place an earlier answer's `id` names (`geonames:&lt;digits&gt;`, or the bare digits), proxied to the private Location service. GET /location/places, scope location:read. Pass null for an optional value. */
    public Map<String, Object> locationPlaces(Object placeId, String requestId) {
        return call("GET", "/location/places", null, map("place_id", placeId), null, requestId);
    }

    /** Coordinate to the nearest settlements, proxied to the private Location service; `distanceMeters` is to each settlement's centre, not to a street address. GET /location/reverse, scope location:read. Pass null for an optional value. */
    public Map<String, Object> locationReverse(Object latitude, Object longitude, Object limit, Object radiusM, String requestId) {
        return call("GET", "/location/reverse", null, map("latitude", latitude, "longitude", longitude, "limit", limit, "radius_m", radiusM), null, requestId);
    }

    /** Forward place search, proxied to the private Location service. GET /location/search, scope location:read. Pass null for an optional value. */
    public Map<String, Object> locationSearch(Object q, Object limit, Object country, String requestId) {
        return call("GET", "/location/search", null, map("q", q, "limit", limit, "country", country), null, requestId);
    }

    /** Coordinate to IANA zone, proxied to the private Location service. GET /location/timezone, scope location:read. Pass null for an optional value. */
    public Map<String, Object> locationTimezone(Object latitude, Object longitude, String requestId) {
        return call("GET", "/location/timezone", null, map("latitude", latitude, "longitude", longitude), null, requestId);
    }

    /** Each pair of grahas' relation, by their ids. POST /maitri-table, scope charts:read. */
    public Map<String, Object> maitriTable(Map<String, ?> body, String requestId) {
        return call("POST", "/maitri-table", null, null, body, requestId);
    }

    /** Each pair of grahas' relation, by their ids. POST /maitri-table, scope charts:read. */
    public Map<String, Object> maitriTable(Map<String, ?> body) {
        return maitriTable(body, null);
    }

    /** Whether Mars forms Mangal dosha in one chart, and the cancellation rules the chosen profile applies. POST /manglik, scope compatibility:read. */
    public Map<String, Object> manglik(Map<String, ?> body, String requestId) {
        return call("POST", "/manglik", null, null, body, requestId);
    }

    /** Whether Mars forms Mangal dosha in one chart, and the cancellation rules the chosen profile applies. POST /manglik, scope compatibility:read. */
    public Map<String, Object> manglik(Map<String, ?> body) {
        return manglik(body, null);
    }

    /** POST /moon-phases, scope panchanga:read. */
    public Map<String, Object> moonPhases(Map<String, ?> body, String requestId) {
        return call("POST", "/moon-phases", null, null, body, requestId);
    }

    /** POST /moon-phases, scope panchanga:read. */
    public Map<String, Object> moonPhases(Map<String, ?> body) {
        return moonPhases(body, null);
    }

    /** The Koota facts that two Moon signs alone give. POST /moon-sign-matching, scope compatibility:read. */
    public Map<String, Object> moonSignMatching(Map<String, ?> body, String requestId) {
        return call("POST", "/moon-sign-matching", null, null, body, requestId);
    }

    /** The Koota facts that two Moon signs alone give. POST /moon-sign-matching, scope compatibility:read. */
    public Map<String, Object> moonSignMatching(Map<String, ?> body) {
        return moonSignMatching(body, null);
    }

    /** Rahu kalam, yamaganda, gulika kalam, abhijit, brahma, vijaya and nishita kala for the civil day of the instant at the place. POST /muhurta, scope muhurta:read. */
    public Map<String, Object> muhurta(Map<String, ?> body, String requestId) {
        return call("POST", "/muhurta", null, null, body, requestId);
    }

    /** Rahu kalam, yamaganda, gulika kalam, abhijit, brahma, vijaya and nishita kala for the civil day of the instant at the place. POST /muhurta, scope muhurta:read. */
    public Map<String, Object> muhurta(Map<String, ?> body) {
        return muhurta(body, null);
    }

    /** The dates in the next `days` days on which `act` is classically allowed at the place. POST /muhurta-act-dates, scope muhurta:read. */
    public Map<String, Object> muhurtaActDates(Map<String, ?> body, String requestId) {
        return call("POST", "/muhurta-act-dates", null, null, body, requestId);
    }

    /** The dates in the next `days` days on which `act` is classically allowed at the place. POST /muhurta-act-dates, scope muhurta:read. */
    public Map<String, Object> muhurtaActDates(Map<String, ?> body) {
        return muhurtaActDates(body, null);
    }

    /** The dates and windows for `activity` from `from`, checked against the people the occasion names (bride and groom, householder, traveller or child). POST /muhurta-dates, scope muhurta:read. */
    public Map<String, Object> muhurtaDates(Map<String, ?> body, String requestId) {
        return call("POST", "/muhurta-dates", null, null, body, requestId);
    }

    /** The dates and windows for `activity` from `from`, checked against the people the occasion names (bride and groom, householder, traveller or child). POST /muhurta-dates, scope muhurta:read. */
    public Map<String, Object> muhurtaDates(Map<String, ?> body) {
        return muhurtaDates(body, null);
    }

    /** Each occurrence of the named muhurta from the instant onward, within the window, at the place. POST /muhurta-search, scope muhurta:read. */
    public Map<String, Object> muhurtaSearch(Map<String, ?> body, String requestId) {
        return call("POST", "/muhurta-search", null, null, body, requestId);
    }

    /** Each occurrence of the named muhurta from the instant onward, within the window, at the place. POST /muhurta-search, scope muhurta:read. */
    public Map<String, Object> muhurtaSearch(Map<String, ?> body) {
        return muhurtaSearch(body, null);
    }

    /** The chart's grahas by nakshatra, by their ids. POST /nakshatra-matrix, scope charts:read. */
    public Map<String, Object> nakshatraMatrix(Map<String, ?> body, String requestId) {
        return call("POST", "/nakshatra-matrix", null, null, body, requestId);
    }

    /** The chart's grahas by nakshatra, by their ids. POST /nakshatra-matrix, scope charts:read. */
    public Map<String, Object> nakshatraMatrix(Map<String, ?> body) {
        return nakshatraMatrix(body, null);
    }

    /** The Koota facts that the nakshatra padas of two names' first sounds give. POST /name-matching, scope compatibility:read. */
    public Map<String, Object> nameMatching(Map<String, ?> body, String requestId) {
        return call("POST", "/name-matching", null, null, body, requestId);
    }

    /** The Koota facts that the nakshatra padas of two names' first sounds give. POST /name-matching, scope compatibility:read. */
    public Map<String, Object> nameMatching(Map<String, ?> body) {
        return nameMatching(body, null);
    }

    /** Exactly one of: the one sound it opens with, the sounds the table leaves open, or none. POST /name-read, scope compatibility:read. */
    public Map<String, Object> nameRead(Map<String, ?> body, String requestId) {
        return call("POST", "/name-read", null, null, body, requestId);
    }

    /** Exactly one of: the one sound it opens with, the sounds the table leaves open, or none. POST /name-read, scope compatibility:read. */
    public Map<String, Object> nameRead(Map<String, ?> body) {
        return nameRead(body, null);
    }

    /** The name sounds of the avakahada table, each with its nakshatra pada and sign. POST /name-sounds, scope compatibility:read. */
    public Map<String, Object> nameSounds(Map<String, ?> body, String requestId) {
        return call("POST", "/name-sounds", null, null, body, requestId);
    }

    /** The name sounds of the avakahada table, each with its nakshatra pada and sign. POST /name-sounds, scope compatibility:read. */
    public Map<String, Object> nameSounds(Map<String, ?> body) {
        return nameSounds(body, null);
    }

    /** The nine taras counted from the Moon's nakshatra, with the nakshatras in each, by their ids. POST /navatara, scope charts:read. */
    public Map<String, Object> navatara(Map<String, ?> body, String requestId) {
        return call("POST", "/navatara", null, null, body, requestId);
    }

    /** The nine taras counted from the Moon's nakshatra, with the nakshatras in each, by their ids. POST /navatara, scope charts:read. */
    public Map<String, Object> navatara(Map<String, ?> body) {
        return navatara(body, null);
    }

    /** From `from` (today without one): the coming phases and the next eclipse visible at the place. POST /next-sky-events, scope panchanga:read. */
    public Map<String, Object> nextSkyEvents(Map<String, ?> body, String requestId) {
        return call("POST", "/next-sky-events", null, null, body, requestId);
    }

    /** From `from` (today without one): the coming phases and the next eclipse visible at the place. POST /next-sky-events, scope panchanga:read. */
    public Map<String, Object> nextSkyEvents(Map<String, ?> body) {
        return nextSkyEvents(body, null);
    }

    /** Numerology compatibility facts of two people. POST /numerology/compatibility, scope numerology:read. */
    public Map<String, Object> numerologyCompatibility(Map<String, ?> body, String requestId) {
        return call("POST", "/numerology/compatibility", null, null, body, requestId);
    }

    /** Numerology compatibility facts of two people. POST /numerology/compatibility, scope numerology:read. */
    public Map<String, Object> numerologyCompatibility(Map<String, ?> body) {
        return numerologyCompatibility(body, null);
    }

    /** Core numbers (Chaldean by default, or Pythagorean). POST /numerology/core, scope numerology:read. */
    public Map<String, Object> numerologyCore(Map<String, ?> body, String requestId) {
        return call("POST", "/numerology/core", null, null, body, requestId);
    }

    /** Core numbers (Chaldean by default, or Pythagorean). POST /numerology/core, scope numerology:read. */
    public Map<String, Object> numerologyCore(Map<String, ?> body) {
        return numerologyCore(body, null);
    }

    /** Personal year, month and day cycles. POST /numerology/cycles, scope numerology:read. */
    public Map<String, Object> numerologyCycles(Map<String, ?> body, String requestId) {
        return call("POST", "/numerology/cycles", null, null, body, requestId);
    }

    /** Personal year, month and day cycles. POST /numerology/cycles, scope numerology:read. */
    public Map<String, Object> numerologyCycles(Map<String, ?> body) {
        return numerologyCycles(body, null);
    }

    /** The number of a mobile, vehicle or house number. POST /numerology/everyday, scope numerology:read. */
    public Map<String, Object> numerologyEveryday(Map<String, ?> body, String requestId) {
        return call("POST", "/numerology/everyday", null, null, body, requestId);
    }

    /** The number of a mobile, vehicle or house number. POST /numerology/everyday, scope numerology:read. */
    public Map<String, Object> numerologyEveryday(Map<String, ?> body) {
        return numerologyEveryday(body, null);
    }

    /** Numbers of other spellings of a name. POST /numerology/spellings, scope numerology:read. */
    public Map<String, Object> numerologySpellings(Map<String, ?> body, String requestId) {
        return call("POST", "/numerology/spellings", null, null, body, requestId);
    }

    /** Numbers of other spellings of a name. POST /numerology/spellings, scope numerology:read. */
    public Map<String, Object> numerologySpellings(Map<String, ?> body) {
        return numerologySpellings(body, null);
    }

    /** One further topic's numbers, by id: birth_chart (Chaldean); life_stages, essence, name_in_depth or karmic_numbers (Pythagorean). POST /numerology/topic, scope numerology:read. */
    public Map<String, Object> numerologyTopic(Map<String, ?> body, String requestId) {
        return call("POST", "/numerology/topic", null, null, body, requestId);
    }

    /** One further topic's numbers, by id: birth_chart (Chaldean); life_stages, essence, name_in_depth or karmic_numbers (Pythagorean). POST /numerology/topic, scope numerology:read. */
    public Map<String, Object> numerologyTopic(Map<String, ?> body) {
        return numerologyTopic(body, null);
    }

    /** Each check's convention, whether it is present and, for the Pitra dosha, its level. POST /other-afflictions, scope yoga:read. */
    public Map<String, Object> otherAfflictions(Map<String, ?> body, String requestId) {
        return call("POST", "/other-afflictions", null, null, body, requestId);
    }

    /** Each check's convention, whether it is present and, for the Pitra dosha, its level. POST /other-afflictions, scope yoga:read. */
    public Map<String, Object> otherAfflictions(Map<String, ?> body) {
        return otherAfflictions(body, null);
    }

    /** Tithi, vara, nakshatra, yoga and karana at one UTC instant. POST /panchanga, scope panchanga:read. */
    public Map<String, Object> panchanga(Map<String, ?> body, String requestId) {
        return call("POST", "/panchanga", null, null, body, requestId);
    }

    /** Tithi, vara, nakshatra, yoga and karana at one UTC instant. POST /panchanga, scope panchanga:read. */
    public Map<String, Object> panchanga(Map<String, ?> body) {
        return panchanga(body, null);
    }

    /** The current tithi, vara, nakshatra, yoga and karana at the instant, and each change of them within the window, at the place. POST /panchanga-transitions, scope panchanga:read. */
    public Map<String, Object> panchangaTransitions(Map<String, ?> body, String requestId) {
        return call("POST", "/panchanga-transitions", null, null, body, requestId);
    }

    /** The current tithi, vara, nakshatra, yoga and karana at the instant, and each change of them within the window, at the place. POST /panchanga-transitions, scope panchanga:read. */
    public Map<String, Object> panchangaTransitions(Map<String, ?> body) {
        return panchangaTransitions(body, null);
    }

    /** The sign ingresses, retrograde and direct stations and conjunctions of one body within the window after the instant. POST /planetary-events, scope transit:read. */
    public Map<String, Object> planetaryEvents(Map<String, ?> body, String requestId) {
        return call("POST", "/planetary-events", null, null, body, requestId);
    }

    /** The sign ingresses, retrograde and direct stations and conjunctions of one body within the window after the instant. POST /planetary-events, scope transit:read. */
    public Map<String, Object> planetaryEvents(Map<String, ?> body) {
        return planetaryEvents(body, null);
    }

    /** Sidereal (True Lahiri) ecliptic longitudes at one UTC instant, for the requested bodies or a default nine. POST /planetary-positions, scope charts:read. */
    public Map<String, Object> planetaryPositions(Map<String, ?> body, String requestId) {
        return call("POST", "/planetary-positions", null, null, body, requestId);
    }

    /** Sidereal (True Lahiri) ecliptic longitudes at one UTC instant, for the requested bodies or a default nine. POST /planetary-positions, scope charts:read. */
    public Map<String, Object> planetaryPositions(Map<String, ?> body) {
        return planetaryPositions(body, null);
    }

    /** The chart cast at `asked_at` at the place, and for the question's kind each verse's conditions, formed or not; never added up into a verdict. POST /prashna, scope charts:read. */
    public Map<String, Object> prashna(Map<String, ?> body, String requestId) {
        return call("POST", "/prashna", null, null, body, requestId);
    }

    /** The chart cast at `asked_at` at the place, and for the question's kind each verse's conditions, formed or not; never added up into a verdict. POST /prashna, scope charts:read. */
    public Map<String, Object> prashna(Map<String, ?> body) {
        return prashna(body, null);
    }

    /** The day in each regional calendar at the moment (now without one). POST /regional-calendars, scope panchanga:read. */
    public Map<String, Object> regionalCalendars(Map<String, ?> body, String requestId) {
        return call("POST", "/regional-calendars", null, null, body, requestId);
    }

    /** The day in each regional calendar at the moment (now without one). POST /regional-calendars, scope panchanga:read. */
    public Map<String, Object> regionalCalendars(Map<String, ?> body) {
        return regionalCalendars(body, null);
    }

    /** The next occurrence of each requested event kind after the instant, at the place, within the search window; an event that does not occur in the window says why. POST /rise-set, scope panchanga:read. */
    public Map<String, Object> riseSet(Map<String, ?> body, String requestId) {
        return call("POST", "/rise-set", null, null, body, requestId);
    }

    /** The next occurrence of each requested event kind after the instant, at the place, within the search window; an event that does not occur in the window says why. POST /rise-set, scope panchanga:read. */
    public Map<String, Object> riseSet(Map<String, ?> body) {
        return riseSet(body, null);
    }

    /** Whether Saturn, at the instant asked, is in sade sati from the natal Moon: the phase, the natal Moon sign and Saturn's house from the Moon. POST /sade-sati, scope transit:read. */
    public Map<String, Object> sadeSati(Map<String, ?> body, String requestId) {
        return call("POST", "/sade-sati", null, null, body, requestId);
    }

    /** Whether Saturn, at the instant asked, is in sade sati from the natal Moon: the phase, the natal Moon sign and Saturn's house from the Moon. POST /sade-sati, scope transit:read. */
    public Map<String, Object> sadeSati(Map<String, ?> body) {
        return sadeSati(body, null);
    }

    /** The Sarvatobhadra chakra rulesets. GET /sarvatobhadra/rulesets, scope sarvatobhadra:read. Pass null for an optional value. */
    public Map<String, Object> sarvatobhadraRulesets(String requestId) {
        return call("GET", "/sarvatobhadra/rulesets", null, null, null, requestId);
    }

    /** Saturn's house from the natal Moon at the instant asked, and whether that is ashtama, kantaka or ardhashtama shani. POST /saturn-transits, scope transit:read. */
    public Map<String, Object> saturnTransits(Map<String, ?> body, String requestId) {
        return call("POST", "/saturn-transits", null, null, body, requestId);
    }

    /** Saturn's house from the natal Moon at the instant asked, and whether that is ashtama, kantaka or ardhashtama shani. POST /saturn-transits, scope transit:read. */
    public Map<String, Object> saturnTransits(Map<String, ?> body) {
        return saturnTransits(body, null);
    }

    /** POST /shadbala, scope strength:read. */
    public Map<String, Object> shadbala(Map<String, ?> body, String requestId) {
        return call("POST", "/shadbala", null, null, body, requestId);
    }

    /** POST /shadbala, scope strength:read. */
    public Map<String, Object> shadbala(Map<String, ?> body) {
        return shadbala(body, null);
    }

    /** The Sun's sidereal sign as the solar month, the sankrantis within the window, the ayana and the ritu. POST /solar-calendar, scope panchanga:read. */
    public Map<String, Object> solarCalendar(Map<String, ?> body, String requestId) {
        return call("POST", "/solar-calendar", null, null, body, requestId);
    }

    /** The Sun's sidereal sign as the solar month, the sankrantis within the window, the ayana and the ritu. POST /solar-calendar, scope panchanga:read. */
    public Map<String, Object> solarCalendar(Map<String, ?> body) {
        return solarCalendar(body, null);
    }

    /** The calling key's prefix, plan, daily and monthly quotas, per-minute rate and burst. GET /status, scope meta:read. Pass null for an optional value. */
    public Map<String, Object> status(String requestId) {
        return call("GET", "/status", null, null, null, requestId);
    }

    /** The running Tajika month and day: each with its starts and ends on the birthplace's clock. POST /tajika-month-day, scope charts:read. */
    public Map<String, Object> tajikaMonthDay(Map<String, ?> body, String requestId) {
        return call("POST", "/tajika-month-day", null, null, body, requestId);
    }

    /** The running Tajika month and day: each with its starts and ends on the birthplace's clock. POST /tajika-month-day, scope charts:read. */
    public Map<String, Object> tajikaMonthDay(Map<String, ?> body) {
        return tajikaMonthDay(body, null);
    }

    /** The cards of a birth date, by name. POST /tarot/birth-cards, scope tarot:read. */
    public Map<String, Object> tarotBirthCards(Map<String, ?> body, String requestId) {
        return call("POST", "/tarot/birth-cards", null, null, body, requestId);
    }

    /** The cards of a birth date, by name. POST /tarot/birth-cards, scope tarot:read. */
    public Map<String, Object> tarotBirthCards(Map<String, ?> body) {
        return tarotBirthCards(body, null);
    }

    /** The 78 cards: ids and names. GET /tarot/cards, scope tarot:read. Pass null for an optional value. */
    public Map<String, Object> tarotCards(Object lang, String requestId) {
        return call("GET", "/tarot/cards", null, map("lang", lang), null, requestId);
    }

    /** One card: its id and name. GET /tarot/cards/{card_id}, scope tarot:read. Pass null for an optional value. */
    public Map<String, Object> tarotCardsCardId(String cardId, Object lang, String requestId) {
        return call("GET", "/tarot/cards/{card_id}", map("card_id", cardId), map("lang", lang), null, requestId);
    }

    /** One card for a date (today, UTC, when none is sent), fixed by the date and, when sent, the developer's seed: the same date and seed give the same card to anyone. POST /tarot/daily, scope tarot:read. */
    public Map<String, Object> tarotDaily(Map<String, ?> body, String requestId) {
        return call("POST", "/tarot/daily", null, null, body, requestId);
    }

    /** One card for a date (today, UTC, when none is sent), fixed by the date and, when sent, the developer's seed: the same date and seed give the same card to anyone. POST /tarot/daily, scope tarot:read. */
    public Map<String, Object> tarotDaily(Map<String, ?> body) {
        return tarotDaily(body, null);
    }

    /** A spread drawn at random: each position's card id and name, and whether it lies reversed. POST /tarot/draw, scope tarot:read. */
    public Map<String, Object> tarotDraw(Map<String, ?> body, String requestId) {
        return call("POST", "/tarot/draw", null, null, body, requestId);
    }

    /** A spread drawn at random: each position's card id and name, and whether it lies reversed. POST /tarot/draw, scope tarot:read. */
    public Map<String, Object> tarotDraw(Map<String, ?> body) {
        return tarotDraw(body, null);
    }

    /** count cards dealt from the 78 in order, each with whether it lies reversed. POST /tarot/shuffle, scope tarot:read. */
    public Map<String, Object> tarotShuffle(Map<String, ?> body, String requestId) {
        return call("POST", "/tarot/shuffle", null, null, body, requestId);
    }

    /** count cards dealt from the 78 in order, each with whether it lies reversed. POST /tarot/shuffle, scope tarot:read. */
    public Map<String, Object> tarotShuffle(Map<String, ?> body) {
        return tarotShuffle(body, null);
    }

    /** The spreads: ids, and positions by number and key. GET /tarot/spreads, scope tarot:read. Pass null for an optional value. */
    public Map<String, Object> tarotSpreads(Object lang, String requestId) {
        return call("GET", "/tarot/spreads", null, map("lang", lang), null, requestId);
    }

    /** The week's card for each sign, by name. GET /tarot/week-cards, scope tarot:read. Pass null for an optional value. */
    public Map<String, Object> tarotWeekCards(Object date, Object lang, String requestId) {
        return call("GET", "/tarot/week-cards", null, map("date", date, "lang", lang), null, requestId);
    }

    /** Each of the ten Poruthams for the bride and the groom, from their Moon nakshatras. POST /ten-poruthams, scope compatibility:read. */
    public Map<String, Object> tenPoruthams(Map<String, ?> body, String requestId) {
        return call("POST", "/ten-poruthams", null, null, body, requestId);
    }

    /** Each of the ten Poruthams for the bride and the groom, from their Moon nakshatras. POST /ten-poruthams, scope compatibility:read. */
    public Map<String, Object> tenPoruthams(Map<String, ?> body) {
        return tenPoruthams(body, null);
    }

    /** The day the thousandth Moon since birth is reached, on the place's clock. POST /thousand-moons, scope panchanga:read. */
    public Map<String, Object> thousandMoons(Map<String, ?> body, String requestId) {
        return call("POST", "/thousand-moons", null, null, body, requestId);
    }

    /** The day the thousandth Moon since birth is reached, on the place's clock. POST /thousand-moons, scope panchanga:read. */
    public Map<String, Object> thousandMoons(Map<String, ?> body) {
        return thousandMoons(body, null);
    }

    /** The moment the Sun and Moon return to the birth tithi in `target_year` (the year running now without one), and its chart. POST /tithi-pravesha, scope charts:read. */
    public Map<String, Object> tithiPravesha(Map<String, ?> body, String requestId) {
        return call("POST", "/tithi-pravesha", null, null, body, requestId);
    }

    /** The moment the Sun and Moon return to the birth tithi in `target_year` (the year running now without one), and its chart. POST /tithi-pravesha, scope charts:read. */
    public Map<String, Object> tithiPravesha(Map<String, ?> body) {
        return tithiPravesha(body, null);
    }

    /** The transiting planets at one instant, each with the house it occupies counted from the natal reference (the Moon by default) and its vedha. POST /transit, scope transit:read. */
    public Map<String, Object> transit(Map<String, ?> body, String requestId) {
        return call("POST", "/transit", null, null, body, requestId);
    }

    /** The transiting planets at one instant, each with the house it occupies counted from the natal reference (the Moon by default) and its vedha. POST /transit, scope transit:read. */
    public Map<String, Object> transit(Map<String, ?> body) {
        return transit(body, null);
    }

    /** Each change from `start` for `days` days, on the reader's clock, against the birth chart. POST /transit-calendar, scope transit:read. */
    public Map<String, Object> transitCalendar(Map<String, ?> body, String requestId) {
        return call("POST", "/transit-calendar", null, null, body, requestId);
    }

    /** Each change from `start` for `days` days, on the reader's clock, against the birth chart. POST /transit-calendar, scope transit:read. */
    public Map<String, Object> transitCalendar(Map<String, ?> body) {
        return transitCalendar(body, null);
    }

    /** The events of one planet's transit within a window, each with the sign entered, its house from the natal reference and the vedha that obstructs it. POST /transit-events, scope transit:read. */
    public Map<String, Object> transitEvents(Map<String, ?> body, String requestId) {
        return call("POST", "/transit-events", null, null, body, requestId);
    }

    /** The events of one planet's transit within a window, each with the sign entered, its house from the natal reference and the vedha that obstructs it. POST /transit-events, scope transit:read. */
    public Map<String, Object> transitEvents(Map<String, ?> body) {
        return transitEvents(body, null);
    }

    /** Gulika's and Mandi's longitudes and signs, and whether the birth is by day. POST /upagraha, scope charts:read. */
    public Map<String, Object> upagraha(Map<String, ?> body, String requestId) {
        return call("POST", "/upagraha", null, null, body, requestId);
    }

    /** Gulika's and Mandi's longitudes and signs, and whether the birth is by day. POST /upagraha, scope charts:read. */
    public Map<String, Object> upagraha(Map<String, ?> body) {
        return upagraha(body, null);
    }

    /** The solar return of `target_year` (the year running now without one): its chart, Muntha and year lord; `matter_house` asks one life area. POST /varshaphala, scope charts:read. */
    public Map<String, Object> varshaphala(Map<String, ?> body, String requestId) {
        return call("POST", "/varshaphala", null, null, body, requestId);
    }

    /** The solar return of `target_year` (the year running now without one): its chart, Muntha and year lord; `matter_house` asks one life area. POST /varshaphala, scope charts:read. */
    public Map<String, Object> varshaphala(Map<String, ?> body) {
        return varshaphala(body, null);
    }

    /** The Vastu marma rulesets. GET /vastu/marma/rulesets, scope vastu:read. Pass null for an optional value. */
    public Map<String, Object> vastuMarmaRulesets(String requestId) {
        return call("GET", "/vastu/marma/rulesets", null, null, null, requestId);
    }

    /** The Vastu rulesets. GET /vastu/rulesets, scope vastu:read. Pass null for an optional value. */
    public Map<String, Object> vastuRulesets(String requestId) {
        return call("GET", "/vastu/rulesets", null, null, null, requestId);
    }

    /** Each graha's strength out of 20 in each scheme; `notes` are codes. POST /vimsopaka, scope strength:read. */
    public Map<String, Object> vimsopaka(Map<String, ?> body, String requestId) {
        return call("POST", "/vimsopaka", null, null, body, requestId);
    }

    /** Each graha's strength out of 20 in each scheme; `notes` are codes. POST /vimsopaka, scope strength:read. */
    public Map<String, Object> vimsopaka(Map<String, ?> body) {
        return vimsopaka(body, null);
    }

    /** The six special nakshatras from the birth star with the grahas in each at noon on `date`, and the birth grahas in a pushkara degree. POST /vital-stars, scope charts:read. */
    public Map<String, Object> vitalStars(Map<String, ?> body, String requestId) {
        return call("POST", "/vital-stars", null, null, body, requestId);
    }

    /** The six special nakshatras from the birth star with the grahas in each at noon on `date`, and the birth grahas in a pushkara degree. POST /vital-stars, scope charts:read. */
    public Map<String, Object> vitalStars(Map<String, ?> body) {
        return vitalStars(body, null);
    }

    /** The midpoint composite chart (Townley) and its aspects. POST /western/composite, scope western:read. */
    public Map<String, Object> westernComposite(Map<String, ?> body, String requestId) {
        return call("POST", "/western/composite", null, null, body, requestId);
    }

    /** The midpoint composite chart (Townley) and its aspects. POST /western/composite, scope western:read. */
    public Map<String, Object> westernComposite(Map<String, ?> body) {
        return westernComposite(body, null);
    }

    /** The chart of the midpoint in time and place (Davison) and its aspects. POST /western/davison, scope western:read. */
    public Map<String, Object> westernDavison(Map<String, ?> body, String requestId) {
        return call("POST", "/western/davison", null, null, body, requestId);
    }

    /** The chart of the midpoint in time and place (Davison) and its aspects. POST /western/davison, scope western:read. */
    public Map<String, Object> westernDavison(Map<String, ?> body) {
        return westernDavison(body, null);
    }

    /** The Moon, Sun, Mercury, Venus and Mars across the birth chart on one local date. POST /western/day, scope western:read. */
    public Map<String, Object> westernDay(Map<String, ?> body, String requestId) {
        return call("POST", "/western/day", null, null, body, requestId);
    }

    /** The Moon, Sun, Mercury, Venus and Mars across the birth chart on one local date. POST /western/day, scope western:read. */
    public Map<String, Object> westernDay(Map<String, ?> body) {
        return westernDay(body, null);
    }

    /** The windows in `days` days from `start` that the electional rules mark for the matter. POST /western/good-days, scope western:read. */
    public Map<String, Object> westernGoodDays(Map<String, ?> body, String requestId) {
        return call("POST", "/western/good-days", null, null, body, requestId);
    }

    /** The windows in `days` days from `start` that the electional rules mark for the matter. POST /western/good-days, scope western:read. */
    public Map<String, Object> westernGoodDays(Map<String, ?> body) {
        return westernGoodDays(body, null);
    }

    /** The horary chart for the moment and place, with the significators of the topic. POST /western/horary, scope western:read. */
    public Map<String, Object> westernHorary(Map<String, ?> body, String requestId) {
        return call("POST", "/western/horary", null, null, body, requestId);
    }

    /** The horary chart for the moment and place, with the significators of the topic. POST /western/horary, scope western:read. */
    public Map<String, Object> westernHorary(Map<String, ?> body) {
        return westernHorary(body, null);
    }

    /** The return chart of the Moon to its natal longitude after `from`, compared with the birth chart. POST /western/lunar-return, scope western:read. */
    public Map<String, Object> westernLunarReturn(Map<String, ?> body, String requestId) {
        return call("POST", "/western/lunar-return", null, null, body, requestId);
    }

    /** The return chart of the Moon to its natal longitude after `from`, compared with the birth chart. POST /western/lunar-return, scope western:read. */
    public Map<String, Object> westernLunarReturn(Map<String, ?> body) {
        return westernLunarReturn(body, null);
    }

    /** The Moon's phase, sign, void-of-course and next phases at the instant. POST /western/moon, scope western:read. */
    public Map<String, Object> westernMoon(Map<String, ?> body, String requestId) {
        return call("POST", "/western/moon", null, null, body, requestId);
    }

    /** The Moon's phase, sign, void-of-course and next phases at the instant. POST /western/moon, scope western:read. */
    public Map<String, Object> westernMoon(Map<String, ?> body) {
        return westernMoon(body, null);
    }

    /** Planets, houses, angles, aspects, dignities and patterns of the birth chart, in the modern or the traditional layer. POST /western/natal, scope western:read. */
    public Map<String, Object> westernNatal(Map<String, ?> body, String requestId) {
        return call("POST", "/western/natal", null, null, body, requestId);
    }

    /** Planets, houses, angles, aspects, dignities and patterns of the birth chart, in the modern or the traditional layer. POST /western/natal, scope western:read. */
    public Map<String, Object> westernNatal(Map<String, ?> body) {
        return westernNatal(body, null);
    }

    /** The windows of the span that starts at `start`, across the birth chart. POST /western/periods, scope western:read. */
    public Map<String, Object> westernPeriods(Map<String, ?> body, String requestId) {
        return call("POST", "/western/periods", null, null, body, requestId);
    }

    /** The windows of the span that starts at `start`, across the birth chart. POST /western/periods, scope western:read. */
    public Map<String, Object> westernPeriods(Map<String, ?> body) {
        return westernPeriods(body, null);
    }

    /** The secondary progressed chart (Leo) for `target_date` and its aspects to the birth chart. POST /western/progressed, scope western:read. */
    public Map<String, Object> westernProgressed(Map<String, ?> body, String requestId) {
        return call("POST", "/western/progressed", null, null, body, requestId);
    }

    /** The secondary progressed chart (Leo) for `target_date` and its aspects to the birth chart. POST /western/progressed, scope western:read. */
    public Map<String, Object> westernProgressed(Map<String, ?> body) {
        return westernProgressed(body, null);
    }

    /** The birth chart, or a solar or lunar return, in the sidereal zodiac (Fagan-Bradley); `chart` picks `natal` (the default), `solar_return` (with `year`) or `lunar_return` (with `from` and `from_timezone`). POST /western/sidereal, scope western:read. */
    public Map<String, Object> westernSidereal(Map<String, ?> body, String requestId) {
        return call("POST", "/western/sidereal", null, null, body, requestId);
    }

    /** The birth chart, or a solar or lunar return, in the sidereal zodiac (Fagan-Bradley); `chart` picks `natal` (the default), `solar_return` (with `year`) or `lunar_return` (with `from` and `from_timezone`). POST /western/sidereal, scope western:read. */
    public Map<String, Object> westernSidereal(Map<String, ?> body) {
        return westernSidereal(body, null);
    }

    /** Each sign's element, modality and traditional ruler, and the angle between the two signs (the same sign, sextile, square, trine, opposition or disjunct), in the tropical zodiac. POST /western/sign-pair, scope western:read. */
    public Map<String, Object> westernSignPair(Map<String, ?> body, String requestId) {
        return call("POST", "/western/sign-pair", null, null, body, requestId);
    }

    /** Each sign's element, modality and traditional ruler, and the angle between the two signs (the same sign, sextile, square, trine, opposition or disjunct), in the tropical zodiac. POST /western/sign-pair, scope western:read. */
    public Map<String, Object> westernSignPair(Map<String, ?> body) {
        return westernSignPair(body, null);
    }

    /** The planets' signs and motion at the instant. POST /western/sky-now, scope western:read. */
    public Map<String, Object> westernSkyNow(Map<String, ?> body, String requestId) {
        return call("POST", "/western/sky-now", null, null, body, requestId);
    }

    /** The planets' signs and motion at the instant. POST /western/sky-now, scope western:read. */
    public Map<String, Object> westernSkyNow(Map<String, ?> body) {
        return westernSkyNow(body, null);
    }

    /** The year from `start`: the eclipses and retrograde periods, placed in the birth chart's houses. POST /western/sky-year, scope western:read. */
    public Map<String, Object> westernSkyYear(Map<String, ?> body, String requestId) {
        return call("POST", "/western/sky-year", null, null, body, requestId);
    }

    /** The year from `start`: the eclipses and retrograde periods, placed in the birth chart's houses. POST /western/sky-year, scope western:read. */
    public Map<String, Object> westernSkyYear(Map<String, ?> body) {
        return westernSkyYear(body, null);
    }

    /** The return chart (Morin) of the Sun to its natal longitude in `year`, compared with the birth chart. POST /western/solar-return, scope western:read. */
    public Map<String, Object> westernSolarReturn(Map<String, ?> body, String requestId) {
        return call("POST", "/western/solar-return", null, null, body, requestId);
    }

    /** The return chart (Morin) of the Sun to its natal longitude in `year`, compared with the birth chart. POST /western/solar-return, scope western:read. */
    public Map<String, Object> westernSolarReturn(Map<String, ?> body) {
        return westernSolarReturn(body, null);
    }

    /** The tropical sign the Sun stands in at `datetime_utc`, with the sign's element, modality and traditional ruler, the Sun's longitude, and the exact UTC instants of the Sun's ingress into this sign and into the next one (for a birth on a cusp day). POST /western/sun-sign, scope western:read. */
    public Map<String, Object> westernSunSign(Map<String, ?> body, String requestId) {
        return call("POST", "/western/sun-sign", null, null, body, requestId);
    }

    /** The tropical sign the Sun stands in at `datetime_utc`, with the sign's element, modality and traditional ruler, the Sun's longitude, and the exact UTC instants of the Sun's ingress into this sign and into the next one (for a birth on a cusp day). POST /western/sun-sign, scope western:read. */
    public Map<String, Object> westernSunSign(Map<String, ?> body) {
        return westernSunSign(body, null);
    }

    /** Each chart's aspects to the other (Leo's aspects and orbs) and each one's bodies in the other's houses. POST /western/synastry, scope western:read. */
    public Map<String, Object> westernSynastry(Map<String, ?> body, String requestId) {
        return call("POST", "/western/synastry", null, null, body, requestId);
    }

    /** Each chart's aspects to the other (Leo's aspects and orbs) and each one's bodies in the other's houses. POST /western/synastry, scope western:read. */
    public Map<String, Object> westernSynastry(Map<String, ?> body) {
        return westernSynastry(body, null);
    }

    /** The transit windows of 1 to 400 days from `start` to `end` across the birth chart. POST /western/transits, scope western:read. */
    public Map<String, Object> westernTransits(Map<String, ?> body, String requestId) {
        return call("POST", "/western/transits", null, null, body, requestId);
    }

    /** The transit windows of 1 to 400 days from `start` to `end` across the birth chart. POST /western/transits, scope western:read. */
    public Map<String, Object> westernTransits(Map<String, ?> body) {
        return westernTransits(body, null);
    }

    /** The yogas the engine evaluates for a birth chart. POST /yogas, scope yoga:read. */
    public Map<String, Object> yogas(Map<String, ?> body, String requestId) {
        return call("POST", "/yogas", null, null, body, requestId);
    }

    /** The yogas the engine evaluates for a birth chart. POST /yogas, scope yoga:read. */
    public Map<String, Object> yogas(Map<String, ?> body) {
        return yogas(body, null);
    }

    /** The eight Yoginis' Mahadashas from birth: Yogini, lord, years, start and end, and the balance at birth. POST /yogini-dasha, scope dasha:read. */
    public Map<String, Object> yoginiDasha(Map<String, ?> body, String requestId) {
        return call("POST", "/yogini-dasha", null, null, body, requestId);
    }

    /** The eight Yoginis' Mahadashas from birth: Yogini, lord, years, start and end, and the balance at birth. POST /yogini-dasha, scope dasha:read. */
    public Map<String, Object> yoginiDasha(Map<String, ?> body) {
        return yoginiDasha(body, null);
    }
}
