# Seekho Anime App - Android Assessment

A robust Android application built for the Seekho SDE-2 technical assessment. This app fetches popular anime data from the Jikan API, provides detailed views including video trailers, and supports full offline functionality.

## 🚀 Features
- **Top Anime List**: Displays a curated list of top-rated anime with titles, scores, and episodes.
- **Anime Details**: Comprehensive detail view featuring:
  - **Auto-playing Video Trailer** (using YouTube Player) with poster fallback.
  - **Filtered Main Cast** list (displaying only "Main" roles).
  - Plot synopsis, genres, and ratings.
- **Offline Support**: Powered by **Room Database**. Fetched data is cached locally so the app remains functional without an internet connection.
- **Syncing**: 
  - Automated sync on app launch.
  - **Swipe-to-Refresh** for manual on-demand syncing.
- **Clean Architecture**: Follows MVVM pattern with a clear separation of concerns (Remote, Local, Repository, UI).
- **Edge Case Handling**:
  - Graceful network error handling with user-friendly Toast messages.
  - Loading states (ProgressBars) for a smooth UI experience.
  - Profile images for cast are hidden per legal constraint requirements while maintaining layout integrity.

## 🛠 Tech Stack & Libraries
- **Language**: Kotlin
- **UI Framework**: Native XML (ConstraintLayout, CardView, Material 3)
- **Architecture**: MVVM
- **Networking**: Retrofit + GSON
- **Image Loading**: Glide
- **Local Database**: Room
- **Reactive Data**: LiveData & ViewModel
- **Video Playback**: Pierfrancesco Soffritti's YouTube Player
- **Navigation**: Jetpack Navigation Component

## 📋 Assumptions Made
1. **Trailer Availability**: The app assumes that if a `youtube_id` is provided by the Jikan API, the trailer is public and embeddable.
2. **Main Cast**: Per the requirement for "Main Cast," the app filters character lists to display only those explicitly marked as "Main" by the API.
3. **Legal Constraints**: Following the "legal change" scenario, character profile images are deliberately excluded from the UI to demonstrate adaptability to business/legal requirements.

## ⚠️ Known Limitations
- The current Jikan API (v4) has rate limits (3 requests per second). The app handles rapid calls gracefully, but heavy scrolling/refreshing might hit API limits temporarily.
- Offline mode currently supports the main list; details and cast lists require an initial online fetch before being available.

## 📥 Deliverables
- [x] Full Source Code
- [x] README (Assumptions, Features, Limitations)
- [x] MVVM Architecture implementation
- [x] Room Integration (Bonus)
- [x] Video Trailer Support
