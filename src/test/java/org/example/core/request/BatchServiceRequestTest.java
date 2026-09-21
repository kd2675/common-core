package org.example.core.request;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class BatchServiceRequestTest {

    @Test
    void createsPensionCheckRequest() {
        BatchServiceRequest request = BatchServiceRequest.checkPension();
        assertThat(request.getJobType()).isEqualTo("checkPension");
        assertThat(request.getSource()).isEqualTo("server-batch");
        assertThat(request.getPriority()).isEqualTo(Priority.MEDIUM);
        assertThat(request.getRequestTime()).isNotNull();
    }

    @Test
    void createsPensionPurchaseRequest() {
        BatchServiceRequest request = BatchServiceRequest.buyPension();

        assertThat(request.getJobType()).isEqualTo("buyPension");
        assertThat(request.getSource()).isEqualTo("server-batch");
        assertThat(request.getPriority()).isEqualTo(Priority.MEDIUM);
        assertThat(request.getRequestTime()).isNotNull();
    }
}
