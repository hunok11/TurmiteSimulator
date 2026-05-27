# Turmite Simulator

Ez egy Java nyelven írt, objektumorientált szemléletű szimulációs alkalmazás, amely a **Turmite-ok** (kétdimenziós Turing-gépek) működését és az általuk generált komplex, determinisztikus mintázatokat mutatja be egy vizuális felületen. A projekt a klasszikus Langton-féle hangya általánosított koncepciójára épül.

---

## 📋 Főbb funkciók

* **Szimulációs logika:** Kétdimenziós rácshálón mozgó ágensek (Turmite), amelyek a rács aktuális színe és a saját belső állapotuk alapján döntenek a következő lépésről.
* **Grafikus felhasználói felület (GUI):** Egy letisztult, Java Swing alapú felület, ahol élőben követhető a szimuláció alakulása.
* **Interaktív vezérlés:** A szimuláció bármikor elindítható, megállítható, illetve lépésenként is futtatható.
* **Testreszabhatóság:** Lehetőség van a rácsháló méretének állítására, a szimuláció sebességének (késleltetésének) szabályozására, valamint egyedi szabályrendszerek és állapotátmenetek kezelésére.

---

## 🛠️ Architektúra és Technológia

A projekt a tiszta kód és a fenntarthatóság érdekében a klasszikus **MVC (Model-View-Controller)** vagy ahhoz közeli rétegzett architektúrát követi:

* **`logic` / `controller`:** A szimuláció magja, amely a Turmite mozgási szabályait, az állapotváltozásokat és az időzítést (szálkezelést) vezérli.
* **`model`:** A szimulációs világ adatszerkezetei (a rácsháló állapota, a Turmite aktuális pozíciója, iránya és belső állapota).
* **`view`:** A Java Swing alapú vizuális komponensek, a rács kirajzolása és a kezelőszervek (gombok, csúszkák).

### Felhasznált technológiák:
* **Nyelv:** Java (JDK 17+)
* **Grafika:** Java Swing / AWT
* **Fejlesztőkörnyezet:** IntelliJ IDEA

---

## 🚀 Telepítés és futtatás IntelliJ IDEA-ban

1. **Klónozd a projektet:**
   ```bash
   git clone [https://github.com/hunok11/TurmiteSimulator.git](https://github.com/hunok11/TurmiteSimulator.git)
