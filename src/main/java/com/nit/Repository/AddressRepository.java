package com.nit.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nit.Entity.Address;

public interface AddressRepository extends JpaRepository<Address, Long>{

}
