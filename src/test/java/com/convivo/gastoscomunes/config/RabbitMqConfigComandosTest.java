package com.convivo.gastoscomunes.config;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.Queue;

class RabbitMqConfigComandosTest {

    private final MensajeriaProperties props = new MensajeriaProperties(
            "espacios_events", "gastos_reserva_creada_queue", "reserva_espacio_creada",
            "gasto_fallido", "gastos.dlx", "gastos_reserva_creada_dlq", 50, 10, 3);
    private final RabbitMqConfig config = new RabbitMqConfig(props);

    @Test
    void colaDeComandosEnviaFallosDefinitivosALaDlq() {
        Queue cola = config.gastosComandosQueue();
        assertThat(cola.getName()).isEqualTo("gastos_comandos_queue");
        assertThat(cola.isDurable()).isTrue();
        // Contrato con el BFF (bff/src/messaging/colas.ts): mismos argumentos, ni uno más ni uno menos.
        assertThat(cola.getArguments()).containsOnly(
                java.util.Map.entry("x-dead-letter-exchange", "gastos.dlx"),
                java.util.Map.entry("x-dead-letter-routing-key", "gastos_comandos_dlq"));
    }

    @Test
    void declaraDlqDuraderaConBindingAlDlx() {
        Queue dlq = config.gastosComandosDlq();
        assertThat(dlq.getName()).isEqualTo("gastos_comandos_dlq");
        assertThat(dlq.isDurable()).isTrue();

        Binding binding = config.bindingComandosDlq(dlq, config.gastosDlx());
        assertThat(binding.getExchange()).isEqualTo("gastos.dlx");
        assertThat(binding.getDestination()).isEqualTo("gastos_comandos_dlq");
        assertThat(binding.getRoutingKey()).isEqualTo("gastos_comandos_dlq");
    }
}
