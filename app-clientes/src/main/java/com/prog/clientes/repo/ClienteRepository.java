package com.prog.clientes.repo;

import com.prog.clientes.db.Cliente;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;


@ApplicationScoped
@Transactional
public class ClienteRepository implements PanacheRepositoryBase<Cliente,Integer > {
}
