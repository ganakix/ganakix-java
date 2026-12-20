// GENERATED from the Ganakix OpenAPI file, openapi.public.v1.json
// (API 0.5.0, spec 800f3d304920136e). Do not edit by hand: it is regenerated when the API changes.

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

    /** POST /birth-chart, scope charts:read. */
    public Map<String, Object> birthChart(Map<String, ?> body, String requestId) {
        return call("POST", "/birth-chart", null, null, body, requestId);
    }

    /** POST /birth-chart, scope charts:read. */
    public Map<String, Object> birthChart(Map<String, ?> body) {
        return birthChart(body, null);
    }

    /** POST /dasha, scope dasha:read. */
    public Map<String, Object> dasha(Map<String, ?> body, String requestId) {
        return call("POST", "/dasha", null, null, body, requestId);
    }

    /** POST /dasha, scope dasha:read. */
    public Map<String, Object> dasha(Map<String, ?> body) {
        return dasha(body, null);
    }

    /** POST /divisional-chart, scope charts:read. */
    public Map<String, Object> divisionalChart(Map<String, ?> body, String requestId) {
        return call("POST", "/divisional-chart", null, null, body, requestId);
    }

    /** POST /divisional-chart, scope charts:read. */
    public Map<String, Object> divisionalChart(Map<String, ?> body) {
        return divisionalChart(body, null);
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

    /** POST /houses, scope charts:read. */
    public Map<String, Object> houses(Map<String, ?> body, String requestId) {
        return call("POST", "/houses", null, null, body, requestId);
    }

    /** POST /houses, scope charts:read. */
    public Map<String, Object> houses(Map<String, ?> body) {
        return houses(body, null);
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

    /** POST /moon-phases, scope panchanga:read. */
    public Map<String, Object> moonPhases(Map<String, ?> body, String requestId) {
        return call("POST", "/moon-phases", null, null, body, requestId);
    }

    /** POST /moon-phases, scope panchanga:read. */
    public Map<String, Object> moonPhases(Map<String, ?> body) {
        return moonPhases(body, null);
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

    /** Tithi, vara, nakshatra, yoga and karana at one UTC instant. POST /panchanga, scope panchanga:read. */
    public Map<String, Object> panchanga(Map<String, ?> body, String requestId) {
        return call("POST", "/panchanga", null, null, body, requestId);
    }

    /** Tithi, vara, nakshatra, yoga and karana at one UTC instant. POST /panchanga, scope panchanga:read. */
    public Map<String, Object> panchanga(Map<String, ?> body) {
        return panchanga(body, null);
    }

    /** Sidereal (True Lahiri) ecliptic longitudes at one UTC instant, for the requested bodies or a default nine. POST /planetary-positions, scope charts:read. */
    public Map<String, Object> planetaryPositions(Map<String, ?> body, String requestId) {
        return call("POST", "/planetary-positions", null, null, body, requestId);
    }

    /** Sidereal (True Lahiri) ecliptic longitudes at one UTC instant, for the requested bodies or a default nine. POST /planetary-positions, scope charts:read. */
    public Map<String, Object> planetaryPositions(Map<String, ?> body) {
        return planetaryPositions(body, null);
    }

    /** POST /shadbala, scope strength:read. */
    public Map<String, Object> shadbala(Map<String, ?> body, String requestId) {
        return call("POST", "/shadbala", null, null, body, requestId);
    }

    /** POST /shadbala, scope strength:read. */
    public Map<String, Object> shadbala(Map<String, ?> body) {
        return shadbala(body, null);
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

    /** A spread drawn at random: each position's card id and name, and whether it lies reversed. POST /tarot/draw, scope tarot:read. */
    public Map<String, Object> tarotDraw(Map<String, ?> body, String requestId) {
        return call("POST", "/tarot/draw", null, null, body, requestId);
    }

    /** A spread drawn at random: each position's card id and name, and whether it lies reversed. POST /tarot/draw, scope tarot:read. */
    public Map<String, Object> tarotDraw(Map<String, ?> body) {
        return tarotDraw(body, null);
    }

    /** The spreads: ids, and positions by number and key. GET /tarot/spreads, scope tarot:read. Pass null for an optional value. */
    public Map<String, Object> tarotSpreads(Object lang, String requestId) {
        return call("GET", "/tarot/spreads", null, map("lang", lang), null, requestId);
    }

    /** The week's card for each sign, by name. GET /tarot/week-cards, scope tarot:read. Pass null for an optional value. */
    public Map<String, Object> tarotWeekCards(Object date, Object lang, String requestId) {
        return call("GET", "/tarot/week-cards", null, map("date", date, "lang", lang), null, requestId);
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
}
