# Invoice Maker

A Java Android app that turns a customer and project form into a printable invoice. The Android print framework handles the destination and a custom adapter draws the invoice into a PDF.

**Java · Android SDK 34 · Gradle 8.2**

## Why I built this

I wanted to understand the entire path from an Android form to a document someone could save or print. An invoice is a useful example because values must survive screen navigation, a balance must be calculated and a layout designed for a phone has to fit a page.

## How it works

| Source | Responsibility |
| --- | --- |
| [MainActivity.java](app/src/main/java/com/example/invoicemaker/MainActivity.java) | Passes customer, contact, project and college details to the preview using intent extras. |
| [InvoiceActivity.java](app/src/main/java/com/example/invoicemaker/InvoiceActivity.java) | Populates the invoice and starts a `PrintManager` job. |
| [MyPrintDocumentAdapter.java](app/src/main/java/com/example/invoicemaker/MyPrintDocumentAdapter.java) | Renders the invoice view onto a PDF canvas. |

## Design decisions and trade-offs

The first activity sends seven strings through an intent. The preview uses `Integer.parseInt` for the two amounts and displays their difference in rupees. The print adapter then draws the view into a PDF canvas. Reusing the preview reduces duplication, but it makes paper output sensitive to view size and long text.

The printer destination is chosen in the Android system dialog. The application does not need its own printer driver.

## Form contract

The preview expects `customerName`, `contactNo`, `projectName`, `collegeName`, `totalAmount`, `amountReceived` and `date`. A missing or renamed extra can affect the preview even when the original form looks correct.

## Local setup

### 1. Get the source

```sh
git clone https://github.com/itsroshan09/InvoiceMaker.git
cd InvoiceMaker
```

### 2. Configure Android Studio

Open the cloned folder containing `settings.gradle.kts`. Install Android SDK Platform 34 in SDK Manager, select JDK 17 as the Gradle JDK and use the included Gradle 8.2 wrapper. Use a device or emulator running Android 7.0 (API 24) or later.

Use whole-number amounts and fictitious contact details. Enable the device’s print service or use an emulator with a PDF print destination. No Firebase account or separate server is required.

### 3. Build and launch

Sync the project and select the `app` run configuration. To check compilation independently from a connected device, run the following from the root.

```powershell
.\gradlew.bat :app:assembleDebug
```

On macOS or Linux use `sh gradlew :app:assembleDebug`. Look in `app/build/outputs/apk/debug/` for the debug artifact. Launch the app from Android Studio to exercise the screens.

## Walkthrough

Enter sample customer and project details, generate the invoice and check the preview. Select Print and choose Save as PDF if the device offers it. Open the saved file and check that long project names fit within the page.

## What to verify

These are manual checks for a local build.

| Scenario | What to inspect |
| --- | --- |
| Total 5,000 and received 1,750 | Type `5000` and `1750` without commas. The displayed balance should be ₹3250. |
| Equal amounts | The balance should be zero. |
| Long college or project name | Inspect the saved page for clipping around the right and bottom edges. |
| Blank or decimal amount | The integer parser cannot represent these values. Check input validation before using the print screen. |

## What I would improve next

Validate amounts before navigation, represent currency in minor units and generate the page from an invoice model with explicit margins. That would make it easier to test calculations independently of the screen and support multiple pages.
