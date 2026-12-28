# ganakix (Java and Kotlin)

A thin client for the Ganakix astrology API: one method per route, Java 11+,
no dependencies (java.net.http and a small JSON reader of its own). Kotlin
uses the same jar.

> Preview release, version 0.1.2. Maven coordinates: `com.ganakix:ganakix:0.1.2`.

Get a free API key at https://ganakix.com. API reference: https://ganakix.com/docs/reference

## Install

From JitPack ([ganakix/ganakix-java](https://jitpack.io/#ganakix/ganakix-java)). Maven, in your pom.xml:

```xml
<repositories>
  <repository>
    <id>jitpack.io</id>
    <url>https://jitpack.io</url>
  </repository>
</repositories>

<dependency>
  <groupId>com.github.ganakix</groupId>
  <artifactId>ganakix-java</artifactId>
  <version>v0.1.2</version>
</dependency>
```

Gradle (Kotlin), in build.gradle.kts:

```kotlin
repositories { maven("https://jitpack.io") }
dependencies { implementation("com.github.ganakix:ganakix-java:v0.1.2") }
```

Or from GitHub, into your local Maven repository:

```sh
git clone https://github.com/ganakix/ganakix-java
cd ganakix-java && mvn install
```

Then depend on `com.ganakix:ganakix:0.1.2` (Gradle: add `mavenLocal()` to your repositories).

## Quickstart (Java)

```java
import com.ganakix.GanakixClient;
import com.ganakix.GanakixException;
import java.util.Map;

GanakixClient ganakix = new GanakixClient(System.getenv("GANAKIX_API_KEY"));
try {
    Map<String, Object> reply = ganakix.panchanga(Map.of(
        "datetime_utc", "2024-06-15T04:00:00Z",
        "latitude", 51.5074,
        "longitude", -0.1278,
        "timezone", "Europe/London"));
    System.out.println(reply.get("data"));
} catch (GanakixException e) {
    System.out.println(e.getStatus() + " " + e.getCode() + " " + e.getRequestId());
}
```

## Quickstart (Kotlin)

```kotlin
val ganakix = GanakixClient(System.getenv("GANAKIX_API_KEY"))
try {
    val reply = ganakix.panchanga(mapOf(
        "datetime_utc" to "2024-06-15T04:00:00Z",
        "latitude" to 51.5074,
        "longitude" to -0.1278,
        "timezone" to "Europe/London"))
    println(reply["data"])
} catch (e: GanakixException) {
    println("${e.status} ${e.code} ${e.requestId}")
}
```

POST routes take the body as a `Map` (with an optional request id); GET routes
take their path and query parameters as arguments, `null` for an optional one,
and the request id last. Replies are `Map<String, Object>`: objects are maps,
arrays lists, whole numbers `Long`. Pass your own `Transport` for tests or
another HTTP library.

## Live smoke test

One live `/birth-chart` call with a made-up chart, to check a key and a server. It needs `GANAKIX_API_KEY`; `GANAKIX_BASE_URL` is optional (the default is `https://api.ganakix.com/v1`). It prints the request id and exits 0 on success, 1 on an error reply, 2 without a key. It never prints the key.

```sh
javac -d out src/main/java/com/ganakix/*.java smoke/Smoke.java
GANAKIX_API_KEY=... java -cp out Smoke
```

## Develop

No build tool is needed to test:

```sh
javac --release 11 -d out $(find src -name "*.java") && java -cp out com.ganakix.ClientTest
```
