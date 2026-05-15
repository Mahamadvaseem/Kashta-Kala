# Kashta-Kala 🪵
### The Carpenter's Digital Companion
**MINDMATRIX Internship Project #62**

---

## How to Open in Android Studio

### Step 1 — Get the gradle-wrapper.jar
The `gradle-wrapper.jar` is a binary file that cannot be included as text.
Run this one-time command inside the project root to fetch it:

```bash
# Mac/Linux:
curl -sL https://raw.githubusercontent.com/gradle/gradle/v8.4.0/gradle/wrapper/gradle-wrapper.jar \
  -o gradle/wrapper/gradle-wrapper.jar

# OR just open in Android Studio — it will auto-download the wrapper
```

### Step 2 — Open the project
1. Launch **Android Studio** (Hedgehog 2023.1.1 or newer)
2. Click **File → Open** and select the `KashtaKala` folder
3. Wait for **Gradle sync** to complete (downloads dependencies automatically)
4. Connect a device or start an emulator (API 26+)
5. Click ▶️ **Run**

---

## Project Structure
```
KashtaKala/
├── app/src/main/
│   ├── java/com/mindmatrix/kashtakala/
│   │   ├── adapter/        ← RecyclerView adapters
│   │   ├── data/
│   │   │   ├── db/         ← Room DAO + Database
│   │   │   ├── model/      ← Estimate, PortfolioItem, FurnitureDesign
│   │   │   └── repository/ ← AppRepository
│   │   ├── ui/
│   │   │   ├── home/       ← HomeFragment + ViewModel
│   │   │   ├── catalog/    ← CatalogFragment + FurnitureDetailActivity
│   │   │   ├── estimator/  ← EstimatorFragment + ViewModel
│   │   │   └── portfolio/  ← PortfolioFragment + AddPortfolioActivity
│   │   └── utils/          ← FurnitureData, Extensions
│   └── res/
│       ├── layout/         ← All XML layouts
│       ├── drawable/       ← Vector icons + backgrounds
│       ├── navigation/     ← nav_graph.xml
│       └── values/         ← colors, strings, themes, dimens
```

## Features
- 🗂️ **Design Catalog** — 15 furniture designs across 5 categories with search & filter
- 🧮 **Material Estimator** — Wood CFT calculator with cost breakdown (saved to Room DB)
- 📁 **My Portfolio** — Add/edit/delete completed projects with photos
- 🏠 **Home Dashboard** — Daily tips, quick actions, recent estimates

## Tech Stack
- Kotlin + View Binding
- Navigation Component (Bottom Nav)
- Room Database (Estimates + Portfolio)
- Material Design 3
- ViewModel + LiveData + Coroutines + Flow
