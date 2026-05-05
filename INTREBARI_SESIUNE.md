# Intrebari sesiune - 04 Mai 2026

---

## 1. Cache Annotations
> **"Modifica-mi tu clasa TeamService cu adnotarile de cache. Fara comentarii"**

Adaugat `@Cacheable` pe toate metodele de citire si `@CacheEvict(allEntries = true)` pe toate metodele de scriere din `TeamService.java`.

---

## 2. Explicatie generala
> **"Explica-mi tot ceea ce am facut azi. Fiecare adnotare si tot ceea ce am implementat, incat sa pot explica mai departe."**

Explicat:
- `@Cacheable` — salveaza rezultatul in cache, nu mai merge la DB la urmatorul apel identic
- `@CacheEvict(allEntries = true)` — sterge tot cache-ul dupa create/update/delete
- `@PostConstruct` / `@PreDestroy` — porneste/opreste Embedded Redis odata cu aplicatia
- `@EnableCaching` — activeaza mecanismul de cache in Spring
- Embedded Redis vs Redis real
- Configurare `application.properties` pentru Redis

---

## 3. Pagina Redis cu before/after si setup
> **"In pagina respectiva am ceva cu redis server, cu before si after, cu setup si tot asa. In ce consta?"**

Explicat continutul ghidului `GHID_I18N_SI_REDIS.md`:
- **Before** = fara cache, fiecare request merge la DB (~200ms)
- **After** = cu cache, requesturile 2+ vin din Redis (~2ms)
- **Setup** = cum pornesti Redis (Docker sau nativ pe Windows)
- Diferenta intre abordarea din ghid (Docker/nativ) vs ce am implementat noi (Embedded)

---

## 4. Link Medium
> **"https://medium.com/@wahyudi.hh/embedded-redis-for-spring-boot-integration-test-e0d6b164b8fa"**

Explicat continutul articolului:
- Foloseste `@BeforeAll` / `@AfterAll` pentru pornirea Redis in teste de integrare
- Diferenta fata de implementarea noastra (`@PostConstruct` / `@PreDestroy`)
- Tabel comparativ: Redis pentru teste vs Redis in runtime

---

## 5. Redis si HTML
> **"Si cum pot integra redis cu pagina html?"**

Raspuns: Redis si HTML nu se integreaza direct. Redis este un cache pe server, HTML-ul nu stie ca exista.
- Fluxul: `Browser → Controller → Service (@Cacheable) → Redis sau DB`
- Proiectul nu are pagini HTML (folderele `templates/` si `static/` sunt goale)
- Optiuni pentru a adauga HTML: Thymeleaf (server-side) sau HTML static + JavaScript (fetch)

---

## 6. MapStruct — ce trebuie facut
> **"Explica-mi ce ar trebui sa fac cu mapstruct"**

Explicat:
- Mapper-ele actuale sunt scrise manual (`PlayerMapper.java` - 72 linii, `TeamMapper.java` - 93 linii)
- Cu MapStruct devin interfete de ~20 linii fiecare
- Adnotarile principale: `@Mapper`, `@Mapping`, `@MappingTarget`, `@BeanMapping`
- MapStruct genereaza automat implementarea in `target/generated-sources/`

---

## 7. MapStruct — beneficii si integrare detaliata
> **"Vreau sa imi explici exact care sunt beneficiile, cum sa il integrez si tot asa"**

Explicat detaliat:
- **Beneficiu 1** — Cod de 4x mai putin (165 linii → 38 linii)
- **Beneficiu 2** — Siguranta la compilare (campuri noi mapate automat)
- **Beneficiu 3** — Campuri nested (`team.teamName` → `teamName`) gestionate automat
- **Beneficiu 4** — Update partial fara if-uri manuale (`@BeanMapping` cu `IGNORE`)

**Pasi de integrare:**
1. Adaugi dependinta `mapstruct` in `pom.xml`
2. Adaugi `mapstruct-processor` in `annotationProcessorPaths` (dupa Lombok)
3. Rescrii `PlayerMapper.java` ca interfata cu `@Mapper`
4. Rescrii `TeamMapper.java` ca interfata cu `@Mapper`
5. Rulezi `mvn compile` → implementarile se genereaza automat

---

## Rezumat tehnologii atinse azi

| Tehnologie | Ce am facut |
|---|---|
| **Spring Cache** | `@Cacheable`, `@CacheEvict` pe PlayerService si TeamService |
| **Embedded Redis** | `EmbeddedRedisConfig` cu `@PostConstruct` / `@PreDestroy` |
| **MapStruct** | Explicat beneficii si pasi de integrare |
| **i18n** | Recapitulat ghidul existent (before/after, setup) |

