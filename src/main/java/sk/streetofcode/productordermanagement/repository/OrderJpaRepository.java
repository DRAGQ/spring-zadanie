package sk.streetofcode.productordermanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import sk.streetofcode.productordermanagement.entity.Order;

import java.util.Optional;

@Repository
public interface OrderJpaRepository extends JpaRepository<Order, Integer> {

    Optional<Order> findById(Long id);

    @Modifying
    @Query(
            value = "UPDATE order_product op SET amount = (amount + :updatedAmount) WHERE op.order_id = (:orderId) AND op.product_id = (:productId)",
            nativeQuery = true
    )
    Integer updateAmountInOrder(@Param("updatedAmount") Long updatedAmount,
                                @Param ("orderId") Long orderId,
                                @Param ("productId") Long productId);
    @Modifying
    @Query(
            value = "INSERT into order_product (order_id, product_id, amount) VALUES (:orderId, :productId, :updatedAmount)",
            nativeQuery = true
    )
    void insertProductToOrder(@Param("orderId") Long orderId,
                               @Param ("productId") Long productId,
                               @Param("updatedAmount") Long updatedAmount);

    @Query(
            value = """
                    SELECT SUM(p.price * op.amount) FROM order o
                    INNER JOIN order_product op ON op.order_id = o.id
                    INNER JOIN product p ON p.id = op.product_id
                    WHERE o.id = :orderId
                    """,
            nativeQuery = true

    )
    double findSumOfOrder(@Param("orderId") Long orderId);

    @Query(
            value = "SELECT amount FROM product WHERE id = :productId",
            nativeQuery = true
    )
    Optional<Long> findAmountProductById(@Param("productId") Long productId);
    
    @Modifying
    @Query(
            value = "UPDATE product SET amount = (amount - :amount) WHERE id = :productId",
            nativeQuery = true
    )
    void decreaseAmountOfProduct(@Param("productId") Long productId,
                                 @Param("amount") Long amount);

    @Query(
            value = "SELECT paid FROM order WHERE id = :orderId",
            nativeQuery = true
    )
    boolean checkIfIsPaid(@Param("orderId") Long orderId);
}
