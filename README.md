# 📌 AR Placement App

A simple ARCore-based Android demo app for the **Xeta Analytics internship assignment**.

---

## ✅ What this app does

- Lets the user select one of 3 drills (demo options).
- Shows a preview image, description, and tip.
- Opens the AR camera using **ARCore** + **Sceneform**.
- User taps on a detected surface to place a simple 3D shape (cube or cylinder).

---

## ⚙️ Tech Used

- **Language:** Java  
- **Frameworks:** Google ARCore, Sceneform  
- **IDE:** Android Studio  
- **Min SDK:** 24

---

## 🚀 How to run

1. Clone this repo  
   ```bash
   git clone https://github.com/Nirbhay018/ARPlacementApp.git

2. Open in Android Studio

3. Build the project — Gradle handles ARCore dependencies automatically.

4. Install the APK on an ARCore-supported phone (check Play Store if needed).

5. Make sure Google Play Services for AR is installed.

6. Select a drill → tap Start AR Drill → point camera to detect surface → tap to place object.

---

## ⚠️ Notes & Improvements

 - Placeholder shapes are used intentionally to keep the demo simple — real 3D drill models would be added in a full version.

 - Drill info is hardcoded for quick testing — in a real app this would come dynamically from an API or database.

 - Only one object can be placed — for this assignment that’s enough, but multi-placement or editing would be added in production.

 - Basic UI is used to keep the focus on AR functionality — real-world version would have polished design & instructions.

---

## ✅ Thank you for reviewing!
