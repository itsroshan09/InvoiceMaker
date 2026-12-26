# Invoice Maker

A Java Android app that turns a customer and project form into a printable invoice. The Android print framework handles the destination and a custom adapter draws the invoice into a PDF.

## How it works

| Source | Responsibility |
| --- | --- |
| [MainActivity.java](app/src/main/java/com/example/invoicemaker/MainActivity.java) | Passes customer, contact, project and college details to the preview using intent extras. |
| [InvoiceActivity.java](app/src/main/java/com/example/invoicemaker/InvoiceActivity.java) | Populates the invoice and starts a `PrintManager` job. |
| [MyPrintDocumentAdapter.java](app/src/main/java/com/example/invoicemaker/MyPrintDocumentAdapter.java) | Renders the invoice view onto a PDF canvas. |

## Local setup

Open the repository root in Android Studio with Android SDK 34 installed. Use a device or emulator running API 24 or later.

Sync Gradle and run the `app` configuration. To build a debug APK from the root, use `./gradlew :app:assembleDebug` or `.\gradlew.bat :app:assembleDebug` on Windows.

## Walkthrough

Enter sample customer and project details, generate the invoice and check the preview. Select Print and choose Save as PDF if the device offers it. Open the saved file and check that long project names fit within the page.
