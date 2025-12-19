package com.prog.prestamos.repo;

import com.prog.prestamos.db.Pago;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

import java.util.List;

@ApplicationScoped
@Transactional
public class PagoRepo implements PanacheRepositoryBase<Pago,Integer> {
    public List<Pago> findByPrestamoId(Integer id) {
        return this.list(
                "select * from Pago o where o.prestamoId=?1",
                id
        );
}
}
