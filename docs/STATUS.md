# ZOVA rebuild status
Source: ZOVA_MASTER_REBUILD_EN.md + original ZIP with 56 screen references, 19 flows (one empty). This is an incremental implementation, not completion of the master contract.
- Android: revised dark cosmic identity, orbit art, five destinations, context-specific partial surfaces for live, spaces, conversations, profile, collections, settings, etc.; independent local filter draft and local preference storage. No account connected; online actions blocked. New CI not yet verified.
- iOS: visual updates to root layout, art and distinct entry cards; child functionality incomplete. Previous CI canceled.
- Shared: 56-route catalog, match preference invariants and regression tests; prior domain retained. No hosted backend connected.
- Missing: final anime art, full auth and age provider, secure storage and real profile/discovery, live matchmaking, calls/TURN/SFU, messaging, community/rooms, content, roleplay, games, studio, inventory, moderation, notifications, all backend and device validation. No simulated social operations or invented users. No DIZ changes, costs, or deployment.
- Baseline Android build: run 47842945288 success, APK artifact 16071410740. New revision requires Android/iOS CI and visual review. No release approved.

## Correções de integridade da prévia
Baseline 3c477cf97e7a2b01147f999d4d36d33064bf06ab: Android run 47847217826 / job 146726083735 SUCCESS, APK artifact 16070463731; iOS queued at review. Fixes in this revision: persist applied local preferences by scope, discard unsaved drafts on back, restore Android preview/navigation/draft after recreation, validate malformed saved state, wire native touch feedback respecting device settings, replace misleading empty/search states, add local iOS filter controls, migrate two deprecated directional Compose icons. No backend simulation. New CI and device validation pending.
