package com.example.ejemplos;

import com.example.modelo.Empleado;
import com.example.util.HibernateUtil;
import java.math.BigDecimal;
import org.hibernate.Session;
import org.hibernate.Transaction;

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
