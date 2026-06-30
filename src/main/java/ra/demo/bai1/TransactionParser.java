package ra.demo.bai1;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TransactionParser {
    private static final Logger log =
            LoggerFactory.getLogger(TransactionParser.class);
    private final ObjectMapper objectMapper;

    public TransactionParser(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    public List<TransactionDTO> parse(String rawJson) {
        List<TransactionDTO> result = new ArrayList<>();

        try {
            JsonNode root = objectMapper.readTree(rawJson);

            if (!root.isArray()) {
                log.error("Input JSON is not an array");
                return result;
            }

            for (JsonNode node : root) {
                parseTransaction(node).ifPresent(result::add);
            }
        } catch (Exception e) {
            log.error("Cannot parse JSON", e);
        }

        return result;
    }

    private Optional<TransactionDTO> parseTransaction(JsonNode node) {
        try {
            String id = node.path("id").asText();

            if (id == null || id.isBlank()) {
                log.error("Invalid transaction: empty id");
                return Optional.empty();
            }

            JsonNode amountNode = node.get("amount");
            if (amountNode == null || !amountNode.isNumber()) {
                log.error("Invalid amount for transaction {}", id);
                return Optional.empty();
            }

            BigDecimal amount = amountNode.decimalValue();

            if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                log.error("Amount must be greater than zero: {}", id);
                return Optional.empty();
            }

            String status = node.path("status").asText();

            if (!"SUCCESS".equals(status)
                    && !"FAILED".equals(status)) {
                log.error("Invalid status for transaction {}", id);
                return Optional.empty();
            }

            String dateText =
                    node.path("transactionDate").asText();

            LocalDateTime date =
                    LocalDateTime.parse(dateText);

            return Optional.of(
                    new TransactionDTO(
                            id,
                            amount,
                            status,
                            date
                    )
            );
        } catch (DateTimeParseException ex) {
            log.error("Invalid transaction date", ex);
        } catch (Exception ex) {
            log.error("Cannot parse transaction", ex);
        }

        return Optional.empty();
    }
}