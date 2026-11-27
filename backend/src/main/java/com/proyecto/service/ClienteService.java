
package com.proyecto.service;

import com.proyecto.dao.IClienteDAO;
import com.proyecto.dao.ICuentaDAO;
import com.proyecto.dao.ITransaccionDAO;
import com.proyecto.model.Cliente;
import com.proyecto.model.Cuenta;
import com.proyecto.model.TransaccionVista;

import java.sql.SQLException;
import java.util.List;

import org.springframework.stereotype.Service;

/**
 * Gestiona las consultas del cliente sobre sus propias cuentas
 * y movimientos (RF-04).
 */
@Service
public class ClienteService {

    private final ICuentaDAO cuentas;
    private final ITransaccionDAO transacciones;
    private final IClienteDAO clientes;

    public ClienteService(
            ICuentaDAO cuentas,
            ITransaccionDAO transacciones,
            IClienteDAO clientes) {

        this.cuentas = cuentas;
        this.transacciones = transacciones;
        this.clientes = clientes;
    }

    /**
     * Obtiene las cuentas asociadas al usuario autenticado.
     */
    public List<Cuenta> misCuentas(int usuarioId) throws SQLException {

        return cuentas.listarPorUsuario(usuarioId);
    }

    /**
     * Obtiene los movimientos de una cuenta.
     * Verifica previamente que la cuenta pertenezca al usuario.
     */
    public List<TransaccionVista> movimientos(
            int usuarioId,
            int cuentaId) throws SQLException {

        Cuenta cuenta = cuentas.buscarDeUsuario(cuentaId, usuarioId);

        if (cuenta == null) {
            throw new IllegalArgumentException(
                    "La cuenta seleccionada no existe."
            );
        }

        return transacciones.listarPorCuenta(cuentaId);
    }

    /**
     * Obtiene los datos del cliente asociados a un usuario.
     */
    public Cliente clienteDe(int usuarioId) throws SQLException {

        Cliente cliente = clientes.buscarPorUsuarioId(usuarioId);

        if (cliente == null) {
            throw new IllegalArgumentException(
                    "Tu usuario no tiene datos de cliente registrados."
            );
        }

        return cliente;
    }
}
