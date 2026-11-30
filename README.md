# BossMod (Fabric 1.21.1)

Estructura lista para subir a GitHub y compilar con GitHub Actions (`ubuntu-latest`, Java 21 Temurin, Gradle 8.11.1, Fabric Loom 1.9.2).

## Contenido incluido
- **Totem (`totem`)**: otorga Absorcion, Resistencia y Regeneracion con particulas y sonido.
- **Tirachina (`tirachina`) + Bola de Piedras (`bola_de_piedras`)**: carga progresiva y disparo de proyectiles de piedra (`BolaPiedrasEntity`), ademas de lanzamiento directo.
- **Niebla (`niebla`)**: crea una nube de humo/niebla en area, ceguera y lentitud a cercanos e invisibilidad temporal al usuario.
- **Flauta Oscura (`flauta_oscura`)**: 5 tonos musicales variados, impulso a aliados y empujon leve a enemigos.
- **Serpentina (`serpentina`)**: rafaga multicolor de confeti y destellos.
- **SUV Helicoptero y Deportivo Volador**: entidad `VehiculoHibridoEntity` de 4 asientos con alternancia entre modo terrestre (`stepHeight = 1.1f`) y modo vuelo con tecla `V`, `Espacio` para subir y `Ctrl` para bajar.

## Pendiente antes de compilar en local/CI
Agrega tus archivos `.png` de texturas en `src/main/resources/assets/bossmod/textures/item/` (`totem.png`, `tirachina.png`, `bola_de_piedras.png`, `niebla.png`, `flauta_oscura.png`, `serpentina.png`) y tus texturas/modelos de entidades en `src/main/resources/assets/bossmod/textures/entity/`.
