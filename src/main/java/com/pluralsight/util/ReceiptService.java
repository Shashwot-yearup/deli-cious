package com.pluralsight.util;

import com.pluralsight.models.Order;

import java.io.IOException;
import java.nio.file.Path;

public interface ReceiptService {

    //Method that classes will implement to save a receipt
    Path saveReceipt(Order order) throws IOException;
}
