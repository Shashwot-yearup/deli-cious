package com.pluralsight.util;

import com.pluralsight.models.Order;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class ReceiptWriter implements ReceiptService {

    //Folder where all the receipts will be stored at
    private static final Path RECEIPTS_FOLDER =
            Paths.get("Receipts");

    //Format use for the receipt fileName
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
}
