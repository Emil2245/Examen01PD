package com.prog.prestamos.repo;

import com.prog.prestamos.db.Prestamo;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

import java.util.List;

@ApplicationScoped
@Transactional
public class PrestamoRepo implements PanacheRepositoryBase<Prestamo,Integer> {
    public List<Prestamo> findByClienteId(Integer id) {
        return this.list(
                "select * from Prestamo o where o.clienteId=?1",
                id
        );
}
}
