package org.learning.ecommerce.service;

import jakarta.transaction.Transactional;
import org.learning.ecommerce.dto.OrderDTO;

public interface OrderService {
    @Transactional
    OrderDTO placeOrder(String emailId, Long addressId, String paymentMethod, String pgName, String pgPaymentId, String pgStatus, String pgResponseMessage);
}
