package com.example.invoicemaker;

import android.content.Context;
import android.graphics.pdf.PdfDocument;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.print.PageRange;
import android.print.PrintAttributes;
import android.print.PrintDocumentAdapter;
import android.print.PrintDocumentInfo;
import android.view.View;

import java.io.FileOutputStream;
import java.io.IOException;

public class MyPrintDocumentAdapter extends PrintDocumentAdapter {

    private View view;

    public MyPrintDocumentAdapter(View view) {
        this.view = view;
    }

    @Override
    public void onLayout(PrintAttributes oldAttributes, PrintAttributes newAttributes,
                         android.os.CancellationSignal cancellationSignal,
                         LayoutResultCallback callback, Bundle metadata) {

        // Create a new PdfDocument
        PdfDocument document = new PdfDocument();

        // Assume A4 page size (8.27 x 11.69 inches) in portrait mode
        PdfDocument.PageInfo pageInfo = new PdfDocument.PageInfo.Builder(842, 1170, 1).create();

        // Start the page
        PdfDocument.Page page = document.startPage(pageInfo);

        // Draw the content view on the page
        view.draw(page.getCanvas());

        // Finish the page
        document.finishPage(page);

        // Return the document info
        PrintDocumentInfo info = new PrintDocumentInfo.Builder("invoice.pdf")
                .setContentType(PrintDocumentInfo.CONTENT_TYPE_DOCUMENT)
                .setPageCount(1)
                .build();

        callback.onLayoutFinished(info, !newAttributes.equals(oldAttributes));
    }

    @Override
    public void onWrite(PageRange[] pages, ParcelFileDescriptor destination,
                        android.os.CancellationSignal cancellationSignal,
                        WriteResultCallback callback) {

        // Write the document content to the file descriptor
        try {
            PdfDocument document = new PdfDocument();

            PdfDocument.PageInfo pageInfo = new PdfDocument.PageInfo.Builder(1000, 1400, 1).create();
            PdfDocument.Page page = document.startPage(pageInfo);
            view.draw(page.getCanvas());
            document.finishPage(page);


            document.writeTo(new FileOutputStream(destination.getFileDescriptor()));
            document.close();

            callback.onWriteFinished(new PageRange[]{PageRange.ALL_PAGES});
        } catch (IOException e) {
            callback.onWriteFailed(e.getMessage());
        }
    }
}
