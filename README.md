# OnrLox Mutant (Minecraft 1.12.2 Forge)

## GitHub Actions ile derleme

1. Bu projeyi bir GitHub deposuna yükle.
2. **Actions** sekmesini aç.
3. **Build Mod** iş akışını seçip **Run workflow** düğmesine bas (veya `main` dalına push yap).
4. Tamamlanan çalışmanın **Artifacts** bölümünden `onrlox_mutant-1.12.2` dosyasını indir.

Derleme Java 8, Gradle 4.9, ForgeGradle 2.3, MixinGradle 0.6 ve Forge 1.12.2-14.23.5.2847 kullanır. Forge'un bu sürümü eski ForgeGradle ile uyumlu `userdev` paketini sağlar; MixinGradle ise Mixin referans eşlemesini üretir.
