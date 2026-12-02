package com.pluralsight.util;

import com.pluralsight.models.Order;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class ReceiptWriter implements ReceiptService {

    //Folder where all the receipts will be stored at
    private static final Path RECEIPTS_FOLDER =
            Paths.get("Receipts");

    //Format use for the receipt fileName
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    //Override method to save customer order as a receipt
    @Override
    public Path saveReceipt(Order order) throws IOException {

        //Checks if the order is valid or not
        if (order == null) {
            throw new IllegalArgumentException("Order cannot be null");
        }

        //Creates the file if it does not exist
        Files.createDirectories(RECEIPTS_FOLDER);

        //Gets the local current time and date
        LocalDateTime dateTime = LocalDateTime.now();

        //Creates the receipt filename
        String fileName = dateTime.format(FORMATTER) + ".txt";

        Path receiptPath = RECEIPTS_FOLDER.resolve(fileName);

        //Prevent overwriting an existing receipt
        while (Files.exists(receiptPath)) {
            dateTime = dateTime.plusSeconds(1);

            fileName = dateTime.format(FORMATTER) + ".txt";

            receiptPath = RECEIPTS_FOLDER.resolve(fileName);

        }

        //Stringbuilder to build the reciept ui
        StringBuilder receiptContent = new StringBuilder();

        //Header for the receipt
        receiptContent.append("****************************************************\n");
        receiptContent.append("*                                                  *\n");
        receiptContent.append("*                  DELI-cious                      *\n");
        receiptContent.append("*             CUSTOM SANDWICH SHOP                 *\n");
        receiptContent.append("*                                                  *\n");
        receiptContent.append("*                 ORDER RECEIPT                   *\n");
        receiptContent.append("*                                                  *\n");
        receiptContent.append("****************************************************\n");

        //Display receipt date and filename
        receiptContent.append("\n");
        receiptContent.append("  RECEIPT INFORMATION\n");
        receiptContent.append("  ----------------------------------------------\n");

        receiptContent.append(" Date: ")
                .append(LocalDateTime.now().format(
                        DateTimeFormatter.ofPattern(
                                "dd/MM/yyyy HH:mm:ss"))).append("\n");

        receiptContent.append(" Receipt:").append(fileName)
                .append("\n");

        //Display order products
        receiptContent.append("\n");
        receiptContent.append("  YOUR ORDER\n");
        receiptContent.append("  ==============================================\n");

        //Add each product and its details
        order.getSummaryLines().forEach(item -> {
            receiptContent.append("\n");
            receiptContent.append("  ")
                    .append(item.replace("\n", "\n  "))
                    .append("\n");

            receiptContent.append("  ..............................................\n");
        });

        //Display the total price
        receiptContent.append("\n");
        receiptContent.append("*****************************************************\n");
        receiptContent.append("                    ORDER TOTAL\n");
        receiptContent.append("                   $")
                .append(order.getTotalPrice().toPlainString())
                .append("\n");

        //Ending message
        receiptContent.append("\n");
        receiptContent.append("*                                                  *\n");
        receiptContent.append("*       THANK YOU FOR CHOOSING DELI-cious!        *\n");
        receiptContent.append("*                                                  *\n");
        receiptContent.append("*            WE HOPE TO SEE YOU AGAIN!            *\n");
        receiptContent.append("*                                                  *\n");
        receiptContent.append("****************************************************\n");

        //Write the receipt into the text file format
        Files.writeString(receiptPath, receiptContent.toString());

        return receiptPath;
    }
}
