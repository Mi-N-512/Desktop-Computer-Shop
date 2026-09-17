# Desktop-Computer-Shop

Swing shop with account registration/login, admin user changes, nine computer choices, cart and local sales/peripheral listings.

This is a full application. It is preserved as an educational implementation; the limitations below describe its actual scope.

## Implemented behavior

- Local Access account signup and login
- Admin username change and delete
- Nine school/work/leisure computer choices across three tiers
- Database-driven base price and multiplier
- In-memory cart total
- Insert local sale records at checkout
- Insert peripheral sale listings by type and brand

## Stack and structure

Java SE; Java SE Swing/AWT. Build system: Ant. Verified with JDK 21.0.1. Original configured Java level: 1.8.

`src/` contains application source where present; Maven projects use `src/main/java` and `src/test/java`. `nbproject/` and `build.xml` preserve portable NetBeans Ant build definitions.

## Prerequisites and commands

Use JDK 21 and Apache Ant 1.10+. Run from this repository root.

Declared dependencies: UCanAccess JDBC driver and transitive dependencies, version not declared in source.

```text
ant jar
```

Run a selected entrypoint after a successful build (PowerShell/Windows):

```text
java -cp "build/classes;lib/*" GUI.AdminScreen
```

On Linux/macOS replace the classpath semicolon with a colon. Swing applications need a graphical desktop.

Entrypoints:

- `GUI.AdminScreen`
- `GUI.CheckoutScreen`
- `GUI.Computers`
- `GUI.LogIn`
- `GUI.MainMenu`
- `GUI.SellScreen`
- `GUI.SignUp`

No meaningful original automated test suite was found. A successful build is not proof that every feature works.

## Configuration and data

Set `COMPUTER_SHOP_DB` to your own readable local Access `.accdb` file. Supply the UCanAccess JDBC driver and its runtime dependencies in ignored `lib/`; original machine-specific driver bindings are not portable. Create a new Access database and execute the statements in `database/schema.sql` individually using Access-compatible SQL tooling. This source-inferred minimal schema and synthetic pricing are untested against a live driver. No accounts are seeded; create synthetic accounts through the application. The original database and its records/passwords are excluded. No cloud account or payment API is implemented.

## Verification

Build passed. Interactive application flow was not exercised. A focused check verified lazy construction and a safe missing-configuration failure. Database-backed flows were not exercised. 

Repairs:

- Database connection is now lazy and uses COMPUTER_SHOP_DB, with safe missing-configuration errors. Added source-inferred Access schema and synthetic pricing.

## Known limitations

- Plaintext local passwords and concatenated SQL; no payment processing; cart not reset; DB failures poorly handled.
- SQL writes swallow failures and UI can claim success despite failure
- Cart uses fixed 50-item array and no checkout reset
- No payment gateway, inventory fulfillment or network service
- storeUsers.newUser unused helper passes Address in phone position and ignores PN
- Signup uses positional seven-column INSERT, so schema order matters
- Original database not yet decoded by this scout
- Password comparison remains plaintext and SQL is concatenated. This is a local educational prototype, not a production account/payment system.

## Source preparation and history

Published as a new clean snapshot with a GitHub noreply author. No original Git history was present in these NetBeans project folders. Source structure, build manifests, relevant assets and synthetic fixtures are retained. Original folders remain untouched. Related older copies, starters and archives are accounted for in the separate publication inventory. 

Private IDE state, machine paths, personal author metadata, original personal datasets, local databases, dependencies, generated build output and archives are excluded or replaced. Local real configuration and credentials must remain ignored. No discovered credentials were used. Only a credential’s owner can revoke it; this export does not establish whether an original credential was active.
