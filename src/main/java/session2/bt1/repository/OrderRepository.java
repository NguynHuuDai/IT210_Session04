package session2.bt1.repository;

import org.springframework.stereotype.Repository;

@Repository
public class OrderRepository {
    public String getAllOrders() {
        return "Danh sach toan bo don hang";
    }
    public String getOrderByUd(long id){
        return "Thong tin don hang co id: " + id;
    }
}
