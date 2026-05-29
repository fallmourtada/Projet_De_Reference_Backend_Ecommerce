package com.ecommerce.fullstackreactapp.repositories;

import com.ecommerce.fullstackreactapp.entites.User;
import org.hibernate.sql.ast.tree.expression.JdbcParameter;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {
}
