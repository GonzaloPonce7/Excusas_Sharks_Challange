package com.excusas.repository;

import com.excusas.model.Fragment;
import com.excusas.model.Fragment.TipoFragment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FragmentRepository extends JpaRepository<Fragment, Long> {
    List<Fragment> findByTipo(TipoFragment tipo);
    List<Fragment> findByTipoAndRoleId(TipoFragment tipo, Long roleId);
}
