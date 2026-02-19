package com.example.bestonlinestore.config;

import com.example.bestonlinestore.orderdetail.dtos.OrderDetailCreateRequest;
import com.example.bestonlinestore.orderdetail.dtos.OrderDetailPatchRequest;
import com.example.bestonlinestore.orderdetail.dtos.OrderDetailResponse;
import com.example.bestonlinestore.orderdetail.repository.OrderDetailRepository;
import com.example.bestonlinestore.orderdetail.service.command.OrderDetailCommandService;
import com.example.bestonlinestore.orderdetail.service.query.OrderDetailQueryService;
import com.example.bestonlinestore.orders.dtos.OrderCreateRequest;
import com.example.bestonlinestore.orders.dtos.OrderPatchRequest;
import com.example.bestonlinestore.orders.dtos.OrderResponse;
import com.example.bestonlinestore.orders.repository.OrderRepository;
import com.example.bestonlinestore.orders.service.command.OrderCommandService;
import com.example.bestonlinestore.orders.service.query.OrderQueryService;
import com.example.bestonlinestore.products.dtos.ProductCreateRequest;
import com.example.bestonlinestore.products.dtos.ProductPatchRequest;
import com.example.bestonlinestore.products.dtos.ProductResponse;
import com.example.bestonlinestore.products.repository.ProductRepository;
import com.example.bestonlinestore.products.service.command.ProductCommandService;
import com.example.bestonlinestore.users.dtos.UserCreateRequest;
import com.example.bestonlinestore.users.dtos.UserPatchRequest;
import com.example.bestonlinestore.users.dtos.UserResponse;
import com.example.bestonlinestore.users.repository.UserRepository;
import com.example.bestonlinestore.users.service.command.UserCommandService;
import com.example.bestonlinestore.users.service.query.UserQueryService;
import org.springframework.stereotype.Component;

@Component
public class ConfigApp {

    private UserCommandService userCommandService;
    private UserQueryService userQueryService;
    private OrderCommandService orderCommandService;
    private OrderQueryService orderQueryService;
    private UserRepository userRepository;
    private OrderRepository orderRepository;
    private OrderDetailRepository orderDetailRepository;
    private OrderDetailCommandService orderDetailCommandService;
    private OrderDetailQueryService orderDetailQueryService;
    private ProductRepository productRepository;
    private ProductCommandService productCommandService;

    public ConfigApp(
            UserRepository userRepository,
            UserCommandService userCommandService,
            UserQueryService userQueryService,
            OrderRepository orderRepository,
            OrderDetailRepository orderDetailRepository,
            OrderDetailCommandService orderDetailCommandService,
            OrderDetailQueryService orderDetailQueryService,
            ProductRepository productRepository,
            ProductCommandService productCommandService,
            OrderCommandService orderCommandService,
            OrderQueryService orderQueryService
    ){
        this.userRepository = userRepository;
        this.userCommandService = userCommandService;
        this.userQueryService = userQueryService;
        this.orderRepository = orderRepository;
        this.orderDetailRepository = orderDetailRepository;
        this.orderDetailCommandService = orderDetailCommandService;
        this.orderCommandService = orderCommandService;
        this.orderQueryService = orderQueryService;
        this.productRepository = productRepository;
        this.productCommandService = productCommandService;
        this.orderDetailQueryService = orderDetailQueryService;
        this.orderDetailCommandService = orderDetailCommandService;



//        this.testFindAllUsers();
//        this.testFindAllOrders();
//        this.testFindAllProducts();
//        this.testFindAllOrderDetails();

//        this.testFindUserById();
//        this.testFindProductById();
//        this.testFindOrderById();
//        this.testFindOrderDetailById();

//        this.testUserExistsByEmailJQPL();

//        this.testCreateUser();
//        this.testPatchUser();
//        this.testDeleteUser();
//        this.testCreateProduct();
//        this.testPatchProduct();
//        this.testDeleteProduct();
//        this.testCreateOrder();
//        this.testPatchOrder();
//        this.testDeleteOrder();
//        this.testCreateOrderDetail();
//        this.testPatchOrderDetail();
//        this.testDeleteOrderDetail();
    }


    public void testFindAllUsers(){
        userRepository.findAll().forEach(System.out::println);
    }

    public void testFindAllOrders(){
        orderRepository.findAll().forEach(System.out::println);
    }

    public void testFindAllOrderDetails(){
        orderDetailRepository.findAll().forEach(System.out::println);
    }

    public void testFindAllProducts(){
        productRepository.findAll().forEach(System.out::println);
    }


    public void testFindUserById(){
        System.out.println("User found: " + userRepository.findById(1L));
    }

    public void testFindProductById(){
        System.out.println("Product found: " + productRepository.findById(1L));
    }

    public void testFindOrderById(){
        System.out.println("Order found: " + orderRepository.findById(1L));
    }

    public void testFindOrderDetailById(){
        System.out.println("OrderDetail found: " + orderDetailRepository.findById(1L));
    }

    public void testUserExistsByEmailJQPL(){
        if(userRepository.existsByEmailJPQL("ion.popescu@example.com")){
            System.out.println("Exista");
        } else System.out.println("Nu exista");
    }


    public void testCreateUser(){
        UserCreateRequest createReq = new UserCreateRequest(
                "testUser",
                "testEmail@test.com",
                "testUsername",
                "testPassword");

        UserResponse created = userCommandService.create(createReq);
        System.out.println("Created user: " + created);
    }

    public void testPatchUser(){
        UserPatchRequest updateReq = new UserPatchRequest(
                "testupdate@testupdate.com",
                "testUpdateUsername",
                "testUpdatePassword"
        );

        UserResponse patched = userCommandService.patch(1L,updateReq);

        System.out.println("Patched user: " + patched);
    }

    public void testDeleteUser(){
        System.out.println("Deleted user with id: " + userQueryService.getUserById(1L));
        userCommandService.delete(1L);
    }

    public void testCreateProduct(){
        ProductCreateRequest req = new ProductCreateRequest(
                "testCreate",
                100,
                100,
                "test",
                1000);

        ProductResponse created = productCommandService.create(req);
        System.out.println("Created: " + created);
    }

    public void testPatchProduct(){
        ProductPatchRequest req = new ProductPatchRequest(
                "patch",
                100,
                100,
                "patch",
                1000);

        ProductResponse patched = productCommandService.patch(1L,req);
        System.out.println("Patched; " + patched);
    }

    public void testDeleteProduct(){
        System.out.println("Deleted: " + productRepository.findById(1L));
        productCommandService.delete(1L);
    }

    public void testCreateOrder(){
        OrderCreateRequest req = new OrderCreateRequest(
                2L,
                300,
                "testCreate"
        );

        OrderResponse created = orderCommandService.create(req);
        System.out.println("Created: " + created + " cu user-ul: " + created.userId());
    }

    public void testPatchOrder(){
        OrderPatchRequest req = new OrderPatchRequest(
                5L,
                250,
                "testPatch"
        );

        OrderResponse patched = orderCommandService.patch(251L, req);
        System.out.println("Patched: " + patched + " cu user-ul: " + patched.userId());
    }

    public void testDeleteOrder(){
        System.out.println("Deleted: " + orderQueryService.getOrderById(401L));
        orderCommandService.delete(401L);
    }

    public void testCreateOrderDetail(){
        OrderDetailCreateRequest req = new OrderDetailCreateRequest(
                200,
                300,
                5L
        );

        OrderDetailResponse created = orderDetailCommandService.create(req);
        System.out.println("Created: " + created + " cu order-ul: " + created.orderId());

    }

    public void testPatchOrderDetail(){
        OrderDetailPatchRequest req = new OrderDetailPatchRequest(
                600,
                5454,
                6L
        );

        OrderDetailResponse patched = orderDetailCommandService.patch(251L, req);
        System.out.println("Patched: " + patched + " cu order-ul: " + patched.orderId());
    }

    public void testDeleteOrderDetail(){
        System.out.println("Deleted: " + orderDetailQueryService.getOrderDetailById(10L));
        orderDetailCommandService.delete(10L);
    }

}
