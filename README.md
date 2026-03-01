# CoffeaBeans - Modern Coffee Ordering App

CoffeaBeans is a beautifully designed, modern coffee ordering application built with **Jetpack Compose** and **Material 3**. It features a unique, organic UI inspired by the warmth and textures of specialty coffee.

## 🚀 Recent Update: "Brew & Bean" (Commit 16e5d81)

The latest major update, **"Brew & Bean"**, establishes the core foundation of the application, introducing several key features and design refinements:

### ✨ Core Features
- **Dynamic Coffee Pager**: A smooth `HorizontalPager` to browse different coffee types (Espresso, Cappuccino, Latte, Cold Brew, Flat White).
- **Custom Coffee Illustrations**: Unique vector-based illustrations that sit on a "medallion" for each coffee type.
- **Wavy History Sidebar**: An organic, "blob-shaped" sidebar to track previous orders, with a perfectly synchronized sliding animation.
- **Interactive Order Panel**: 
  - Swipe-to-change size gestures.
  - Animated chips for Milk and Sugar selection.
  - Custom Quantity controls.
- **Receipt System**: A visually rich receipt overlay with a "torn-paper" aesthetic that appears after placing an order.

### 🛠 Technical Highlights
- **Jetpack Compose & Material 3**: Fully declarative UI with modern design components.
- **Custom Graphics**: Extensive use of `GenericShape` and `Canvas` to create the organic, wavy UI elements and custom coffee bag illustrations.
- **State Management**: Built using `StateFlow` and `ViewModel` for a predictable, reactive UI state.
- **Custom Theming**: A warm, coffee-inspired color palette (`CoffeeBeans`, `ParchmentBg`, `MilkFoam`) and typography using `Playfair Display`.

## 📦 Project Structure
- `app/src/main/java/com/github/coffeabeans/ui/components`: Reusable UI elements (HistorySidebar, OrderComponents, CoffeeIllustration).
- `app/src/main/java/com/github/coffeabeans/ui/screens`: Main feature screens (OrderScreen, ReceiptScreen).
- `app/src/main/java/com/github/coffeabeans/data`: Data models and repository for the coffee menu.
- `app/src/main/java/com/github/coffeabeans/viewmodel`: Core business logic and UI state management.

## 🏁 Getting Started
1. Clone the repository.
2. Open the project in **Android Studio Ladybug (or newer)**.
3. Sync Gradle and run the `:app` module.

---
*Created with ☕ by Januprasad*
