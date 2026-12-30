<img src="screenshots/icon-512.png" width="96" alt="">

# Wallet

Loyalty cards, library and membership cards, event tickets and boarding passes, kept on the phone and shown as barcodes a scanner can read off an E Ink screen. For the [Mudita Kompakt](https://mudita.com/products/kompakt/) and other E Ink devices with Android 12 or later.

| | | | |
|---|---|---|---|
| ![The cards](screenshots/1-cards.png) | ![A library card](screenshots/2-library-card.png) | ![A boarding pass](screenshots/3-boarding.png) | ![Adding a card](screenshots/4-add.png) |

## Features

- **Show a card:** a large, sharp barcode with its number written under it.
- **Add a card:** scan it, type it, or read it from a picture, PDF ticket or `.pkpass` file.
- **Tickets and passes:** give a card a first and last day, and see when it has expired.
- **Sort:** favorites, groups, several orders, and a place to put finished cards away.
- **Move your cards:** bring them in from Catima, FidMe or Voucher Vault, and save them all to a file.
- **Keep cards private:** screenshots of cards are blocked unless you allow them.
- **With other apps:** add ticket days to Datebook, or show today's tickets in Glance.

Everything it does, in detail: [the guide](docs/GUIDE.md).

## Good to know

- The app does not encrypt the cards itself. They sit in its private storage, which Android encrypts while the phone is locked.
- Android backup is switched off for your cards, so save them to a file to keep a copy.

## Install

Download [satsuire.apk](https://github.com/wanderwildwood/satsuire/releases/latest/download/satsuire.apk) and open it on the phone. For updates, use [InkWell](https://github.com/kongeskog/inkwell) or [Obtainium](https://github.com/ImranR98/Obtainium).

## Privacy

No internet permission, so your cards stay on the phone unless you share one or save them to a file. No account, no ads and no tracking. The camera is used only for scanning. The full list is in the [privacy policy](PRIVACY.md).

## Building

```
./gradlew assembleRelease
```

Without a signing key of your own in `signing/`, the APK comes out unsigned.

## Credits and license

A fork of [Catima](https://github.com/CatimaLoyalty/Android) (GPL-3.0-or-later), for its database, readers, importers, exporter and tests. Barcodes are drawn and read by [ZXing](https://github.com/zxing/zxing) and scanned with [ZXing Android Embedded](https://github.com/journeyapps/zxing-android-embedded), both Apache 2.0. Icons are [Material Symbols](https://fonts.google.com/icons) (Apache 2.0). Interface with Mudita's [MMD](https://github.com/mudita/MMD).

[GPL-3.0-only](LICENSE) for what is written here; Catima's own files stay GPL-3.0-or-later. Questions and ideas: [Discord](https://discord.gg/UMW8yJg7dQ).
