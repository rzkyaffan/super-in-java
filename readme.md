# Kata Kunci `super` dalam Java

![Java](https://img.shields.io/badge/Language-Java_17+-ED8B00?style=flat-square)
![Concept](https://img.shields.io/badge/OOP-Super_Keyword-007396?style=flat-square)
![Scope](https://img.shields.io/badge/Scope-Complete_Technical_Guide-2E8B57?style=flat-square)

Dokumentasi teknis menyeluruh mengenai penggunaan kata kunci **`super`** dalam pemrograman berorientasi objek (OOP) menggunakan bahasa Java. Dokumen ini membahas tiga fungsi utama `super`, aturan pemanggilan konstruktor (*constructor chaining*), perbandingan `super` vs `this`, akses *interface default method*, studi kasus lengkap, serta jebakan umum.

---

## Daftar Isi

1. [Pengertian Dasar Kata Kunci `super`](#1-pengertian-dasar-kata-kunci-super)
2. [Tiga Fungsi Utama `super`](#2-tiga-fungsi-utama-super)
3. [Memanggil Konstruktor Induk dengan `super()`](#3-memanggil-konstruktor-induk-dengan-super)
4. [Mengakses Atribut Induk dengan `super.namaAtribut`](#4-mengakses-atribut-induk-dengan-supernamaatribut)
5. [Memanggil Method Induk dengan `super.namaMethod()`](#5-memanggil-method-induk-dengan-supernamamethod)
6. [Perbandingan `super` vs `this`](#6-perbandingan-super-vs-this)
7. [Penggunaan `super` pada Interface (Java 8+)](#7-penggunaan-super-pada-interface-java-8)
8. [Aturan dan Batasan Penting](#8-aturan-dan-batasan-penting)
9. [Studi Kasus Lengkap (Sistem Hero)](#9-studi-kasus-lengkap-sistem-hero)
10. [Jebakan Umum (Pitfalls)](#10-jebakan-umum-pitfalls)
11. [Cara Menjalankan Kode](#11-cara-menjalankan-kode)

---

## 1. Pengertian Dasar Kata Kunci `super`

Di dalam Java, **`super`** adalah variabel referensi khusus yang digunakan di dalam *subclass* (kelas anak) untuk merujuk langsung kepada objek *superclass* (kelas induk) terdekatnya.

Secara konseptual, setiap kali sebuah objek *subclass* dibuat di memori (*heap*), bagian dari *superclass* ikut tercipta di dalamnya. Kata kunci `super` memberikan akses eksplisit ke anggota milik kelas induk tersebut.

```text
  Objek Subclass di Memori (Heap)
  +-----------------------------------+
  |  [ Bagian Superclass ] <-- super  |
  |   - atribut induk                 |
  |   - method induk                  |
  |-----------------------------------|
  |  [ Bagian Subclass ]   <-- this   |
  |   - atribut anak                  |
  |   - method anak (override/baru)   |
  +-----------------------------------+
```

---

## 2. Tiga Fungsi Utama `super`

1. **`super()` atau `super(argumen)`**: Memanggil konstruktor milik *superclass*.
2. **`super.namaAtribut`**: Mengakses atribut (variabel *instance*) milik *superclass* ketika terjadi *field hiding* (nama variabel sama di induk dan anak).
3. **`super.namaMethod()`**: Memanggil implementasi asli *method* milik *superclass* yang sudah di-*override* oleh *subclass*.

---

## 3. Memanggil Konstruktor Induk dengan `super()`

Konstruktor tidak diwariskan ke *subclass*, namun konstruktor *superclass* selalu dieksekusi terlebih dahulu untuk menginisialisasi atribut milik induk (*Constructor Chaining*).

### Aturan Pemanggilan `super()`
* Harus ditulis di **baris pertama** di dalam konstruktor *subclass*.
* Jika tidak ditulis secara eksplisit, kompilator Java secara otomatis menyisipkan `super()` (tanpa parameter) di baris pertama.
* Jika *superclass* **hanya** memiliki konstruktor berparameter (tidak punya konstruktor kosong), maka *subclass* **wajib** memanggil `super(argumen)` secara eksplisit. Jika tidak, akan terjadi *compile error*.

```java
class Hero {
    protected String name;
    protected int hp;

    // Konstruktor berparameter (tidak ada konstruktor kosong)
    public Hero(String name, int hp) {
        this.name = name;
        this.hp = hp;
        System.out.println("Konstruktor Hero dipanggil");
    }
}

class HeroStrength extends Hero {
    private double defencePower;

    public HeroStrength(String name, int hp, double defencePower) {
        super(name, hp); // Wajib berada di baris pertama
        this.defencePower = defencePower;
        System.out.println("Konstruktor HeroStrength dipanggil");
    }
}
```

**Output saat `new HeroStrength("Alucard", 1000, 80.5)`:**
```text
Konstruktor Hero dipanggil
Konstruktor HeroStrength dipanggil
```

---

## 4. Mengakses Atribut Induk dengan `super.namaAtribut`

Jika *subclass* mendeklarasikan atribut dengan nama yang **sama persis** dengan atribut di *superclass* (*Field Hiding* / *Variable Shadowing*), maka akses biasa (atau `this.nama`) akan merujuk pada atribut milik *subclass*. Untuk mengambil nilai milik *superclass*, gunakan `super.nama`.

```java
class Hero {
    String name = "Hero Induk";
}

class HeroStrength extends Hero {
    String name = "HeroStrength Anak";

    void showNames() {
        System.out.println("Tanpa super : " + name);       // HeroStrength Anak
        System.out.println("Pakai this  : " + this.name);  // HeroStrength Anak
        System.out.println("Pakai super : " + super.name); // Hero Induk
    }
}
```

---

## 5. Memanggil Method Induk dengan `super.namaMethod()`

Saat *subclass* melakukan `@Override` terhadap sebuah *method*, terkadang kita masih membutuhkan logika asli dari *superclass* agar tidak perlu menulis ulang kode yang sama (*DRY*).

```java
class Hero {
    protected String name;

    public Hero(String name) {
        this.name = name;
    }

    public void show() {
        System.out.println("Hero Name: " + name);
    }
}

class HeroStrength extends Hero {
    private double defencePower;

    public HeroStrength(String name, double defencePower) {
        super(name);
        this.defencePower = defencePower;
    }

    @Override
    public void show() {
        super.show(); // Menjalankan show() milik Hero terlebih dahulu
        System.out.println("Defence Power: " + defencePower);
    }
}
```

---

## 6. Perbandingan `super` vs `this`

| Aspek | `super` | `this` |
| :--- | :--- | :--- |
| **Target Referensi** | Objek *superclass* (kelas induk) | Objek *subclass* (kelas saat ini) |
| **Konstruktor** | `super()` memanggil konstruktor induk | `this()` memanggil konstruktor lain di kelas yang sama |
| **Atribut** | `super.x` mengakses atribut induk | `this.x` mengakses atribut kelas saat ini |
| **Method** | `super.method()` memanggil method asli induk | `this.method()` memanggil method kelas saat ini |
| **Penggunaan Bersama** | `super()` dan `this()` **tidak boleh** dipakai bersamaan di satu konstruktor | Keduanya sama-sama wajib berada di baris pertama konstruktor |

---

## 7. Penggunaan `super` pada Interface (Java 8+)

Pada *Multiple Inheritance* menggunakan *interface*, jika dua *interface* memiliki `default method` dengan nama yang sama, kelas yang mengimplementasikannya wajib melakukan *override* dan dapat menggunakan sintaks `NamaInterface.super.namaMethod()` untuk memilih salah satu versi secara eksplisit.

```java
interface Penyerang {
    default void aksi() {
        System.out.println("Melancarkan serangan!");
    }
}

interface Pelindung {
    default void aksi() {
        System.out.println("Mengangkat perisai!");
    }
}

class Paladin implements Penyerang, Pelindung {
    @Override
    public void aksi() {
        Penyerang.super.aksi(); // Memanggil aksi() milik interface Penyerang
        Pelindung.super.aksi(); // Memanggil aksi() milik interface Pelindung
    }
}
```

---

## 8. Aturan dan Batasan Penting

1. **Tidak Bisa Digunakan di Konteks `static`**: `super` merujuk pada *instance* objek, sehingga tidak dapat digunakan di dalam `static method` (termasuk `main`) maupun `static` block.
2. **Hanya Satu Tingkat ke Atas**: Java **tidak mengizinkan** pemanggilan berantai seperti `super.super.namaMethod()` untuk melompati induk langsung menuju kakek (*grandparent class*).
3. **Tidak Bisa Mengakses Anggota `private`**: `super` tetap tunduk pada *access modifier*. Atribut atau *method* `private` di kelas induk tidak dapat diakses langsung melalui `super`.

---

## 9. Studi Kasus Lengkap (Sistem Hero)

### `Hero.java`
```java
public class Hero {
    protected String name;
    protected int baseDamage;

    public Hero(String name, int baseDamage) {
        this.name = name;
        this.baseDamage = baseDamage;
    }

    public void display() {
        System.out.println("Nama       : " + name);
        System.out.println("Base Damage: " + baseDamage);
    }
}
```

### `HeroStrength.java`
```java
public class HeroStrength extends Hero {
    private int armor;

    public HeroStrength(String name, int baseDamage, int armor) {
        super(name, baseDamage); // Memanggil konstruktor Hero
        this.armor = armor;
    }

    @Override
    public void display() {
        System.out.println("=== Hero Strength ===");
        super.display(); // Memanggil method display() milik Hero
        System.out.println("Armor      : " + armor);
    }
}
```

### `Main.java`
```java
public class Main {
    public static void main(String[] args) {
        HeroStrength alucard = new HeroStrength("Alucard", 50, 85);
        alucard.display();
    }
}
```

### Output Program
```text
=== Hero Strength ===
Nama       : Alucard
Base Damage: 50
Armor      : 85
```

---

## 10. Jebakan Umum (Pitfalls)

### A. Lupa Memanggil `super(argumen)`
Jika *superclass* hanya memiliki konstruktor `public Hero(String name)` tanpa konstruktor kosong `public Hero()`, lalu *subclass* tidak menulis `super(name)`, kode akan gagal dikompilasi dengan pesan error: `Implicit super constructor Hero() is undefined`.

### B. Menaruh `super()` Bukan di Baris Pertama
Menulis baris kode lain (misalnya `System.out.println(...)`) sebelum `super()` di dalam konstruktor akan memicu compile error: `Constructor call must be the first statement in a constructor`.

### C. Rekursi Tak Terbatas (StackOverflowError)
Saat melakukan *overriding*, lupa menambahkan `super.` ketika memanggil method yang sama (`show()` alih-alih `super.show()`) akan menyebabkan method memanggil dirinya sendiri secara terus-menerus hingga memori *stack* penuh (`StackOverflowError`).

---

## 11. Cara Menjalankan Kode

Simpan semua file `.java` di dalam satu direktori yang sama, lalu jalankan perintah berikut melalui terminal:

```bash
# Kompilasi seluruh file Java
javac *.java

# Jalankan program utama
java Main
```

---

## Referensi

* [Oracle Java Tutorials - Using the Keyword super](https://docs.oracle.com/javase/tutorial/java/IandI/super.html)
* [Oracle Java Language Specification (SE 21) - Method Invocation Expressions](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.12)