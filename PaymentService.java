@Service
@RequiredArgsConstructor
public class PaymentService {
    private final OrderClient orderClient;

    public PaymentResponse process(Long orderId) {
        var order = orderClient.getOrder(orderId);
        return new PaymentResponse(orderId, "SUCCESS", order.getAmount());
    }
}
