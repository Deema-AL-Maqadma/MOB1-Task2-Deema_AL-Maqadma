# Native Android UI Components & Interaction Showcase (Task 2)

**Course:** Mobile App Development 1 (ITNM3315)  
**Instructor:** Eng. Ibrahim O. I. Kaware  
**Student Name:** Deema Al-Maqadma  
**Institution:** Al-Aqsa University  
**Repository:** `MOB1-Task2-Deema_AL-Maqadma`

---

## 📌 Project Overview
This repository contains a modular multi-application suite developed in **Native Android (Java & XML)** as part of **Module 3: User Interaction**. The project explores rich interactive controls, state-machine architectures, mathematical calculations, and scalable list rendering using **RecyclerView** with full Day/Night theming.

---

## 📱 Multi-Device Showcase (Mockups)

### ☀️ Light Theme Showcase
<p align="center">
  <img src="mockup_task2_light.jpeg" width="800" alt="Task 2 Light Showcase Mockup" />
</p>

### 🌙 Dark Theme Showcase
<p align="center">
  <img src="mockup_task2_dark.jpeg" width="800" alt="Task 2 Dark Showcase Mockup" />
</p>

---

## 🛠️ Implemented Applications Suite

### 1. Dice Roller App 🎲
- **Concept:** Interactive single-screen random generator.
- **Implementation:** Custom vector dice faces (`dice_1.xml` to `dice_6.xml`) dynamically updated upon user button taps using a pseudo-random distribution algorithm.

### 2. Lemonade App 🍋
- **Concept:** Finite State Machine (FSM) interactive narrative.
- **Workflow:** Guides the user through a 4-step sequence:
  1. *Select:* Tap the lemon tree to pick fruit.
  2. *Squeeze:* Repeatedly squeeze the lemon (randomized counter between 2–4 taps).
  3. *Drink:* Consume the prepared lemonade.
  4. *Restart:* Tap the empty glass to reset the flow.

### 3. Tip Calculator App 💵
- **Concept:** Real-time financial calculations and input filtering.
- **Features:** 
  - Dynamic `TextWatcher` updating calculations on keystrokes.
  - Custom `SwitchMaterial` applying `Math.ceil()` for tip rounding.
  - Specialized `inputType` attributes for decimal formatting.

### 4. Affirmations App 📜
- **Concept:** Vertical linear list rendering.
- **Architecture:** `RecyclerView` utilizing a vertical `LinearLayoutManager` paired with an elevated `CardView` adapter to display motivational quotes with full-bleed landscape photography.

### 5. Courses List App (Daydream) 📚
- **Concept:** Multi-column adaptive grid.
- **Architecture:** `RecyclerView` configured with `GridLayoutManager(this, 2)` rendering topic cards with metadata icons and lesson volume counters.

---

## 🎨 Dual-Theme Architecture
Every interface is fully compliant with Material Design guidelines, leveraging semantic color resources across `res/values/colors.xml` and `res/values-night/colors.xml` for seamless runtime theme switching.

---

## 🔗 Submission Deliverables
* **📁 Google Drive Evidence Folder (All 10 Light/Dark Screenshots):**  
  [Click here to view original screenshots](https://drive.google.com/drive/folders/15jo7HhiOkhDwkzD5-E7UNJzmcCoy9yHX?usp=sharing)

---

## 🛠️ Environment & Tools
- **Language:** Java (JDK 17)
- **UI Architecture:** Declarative XML (ConstraintLayout, CardView, RecyclerView, MaterialComponents)
- **Target Device:** Xiaomi Redmi Note 12 (Android 14/15)
