package com.example.ejemplos;

import com.example.modelo.Empleado;
import com.example.util.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.math.BigDecimal;

/*
 * TODO: transferir() resta una cantidad del salario de un empleado y la suma al de otro en
 *       UNA transacción; si algo falla, rollback(). main() hace una transferencia correcta y
 *       otra que falla. Apartado 12.2.
 */
public class TransferenciaSalario {

    static void transferir(int idOrigen, int idDestino, BigDecimal cantidad) {
        // TODO: implementar
    }

    public static void main(String[] args) {
        // TODO: implementar
    }
}
