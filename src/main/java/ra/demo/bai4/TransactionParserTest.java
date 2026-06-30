package ra.demo.bai4;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ra.demo.bai1.TransactionDTO;
import ra.demo.bai1.TransactionParser;

import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class TransactionParserTest {
    private TransactionParser transactionParser;

    @BeforeEach
    void setUp() {
        transactionParser =
                new TransactionParser(new ObjectMapper());
    }

    @Test
    void should_ReturnEmptyList_When_JsonIsEmpty() {
        List<TransactionDTO> result =
                transactionParser.parse("");

        assertTrue(result.isEmpty());
    }

    @Test
    void should_ReturnEmptyList_When_JsonIsMalformed() {
        String json =
                "[{\"id\":\"TX01\",\"amount\":100";

        List<TransactionDTO> result =
                transactionParser.parse(json);

        assertTrue(result.isEmpty());
    }

    @Test
    void should_ReturnEmptyList_When_AmountIsNegative() {
        String json = """
            [
              {
                "id":"TX01",
                "amount":-100,
                "status":"SUCCESS",
                "transactionDate":"2025-06-20T10:00:00"
              }
            ]
            """;

        List<TransactionDTO> result =
                transactionParser.parse(json);

        assertEquals(0, result.size());
    }

    @Test
    void should_ReturnParsedTransaction_When_JsonIsValid() {
        String json = """
            [
              {
                "id":"TX01",
                "amount":1000,
                "status":"SUCCESS",
                "transactionDate":"2025-06-20T10:00:00"
              }
            ]
            """;

        List<TransactionDTO> result =
                transactionParser.parse(json);

        assertEquals(1, result.size());
        assertEquals("TX01", result.get(0).id());
    }
}