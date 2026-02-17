package com.example.bestonlinestore.config;

import com.example.bestonlinestore.orderdetail.repository.OrderDetailRepository;
import com.example.bestonlinestore.orders.repository.OrderRepository;
import com.example.bestonlinestore.products.repository.ProductRepository;
import com.example.bestonlinestore.users.dtos.UserCreateRequest;
import com.example.bestonlinestore.users.dtos.UserResponse;
import com.example.bestonlinestore.users.dtos.UserUpdateRequest;
import com.example.bestonlinestore.users.mappers.UserMapper;
import com.example.bestonlinestore.users.repository.UserRepository;
import com.example.bestonlinestore.users.service.command.UserCommandService;
import com.example.bestonlinestore.users.service.query.UserQueryService;
import org.springframework.stereotype.Component;

@Component
public class ConfigApp {

    private final UserCommandService userCommandService;
    private final UserQueryService userQueryService;
    private UserRepository userRepository;
    private OrderRepository orderRepository;
    private OrderDetailRepository orderDetailRepository;
    private ProductRepository productRepository;
    private UserMapper userMapper;

    public ConfigApp(
            UserRepository userRepository,
            OrderRepository orderRepository,
            OrderDetailRepository orderDetailRepository,
            ProductRepository productRepository,
            UserCommandService userCommandService, UserQueryService userQueryService){
        this.userRepository = userRepository;
        this.orderRepository = orderRepository;
        this.orderDetailRepository = orderDetailRepository;
        this.productRepository = productRepository;
        this.userCommandService = userCommandService;
        this.userQueryService = userQueryService;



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
//        this.testUpdateUser();
//        this.testDeleteUser();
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

        UserResponse created = userCommandService.createUser(createReq);
        System.out.println("Created user: " + created);
    }

    public void testUpdateUser(){
        UserUpdateRequest updateReq = new UserUpdateRequest(
                "testupdate@testupdate.com",
                "testUpdateUsername",
                "testUpdatePassword"
        );

        UserResponse updated = userCommandService.updateUser(1L,updateReq);

        System.out.println("Updated user: " + updated);
    }

    public void testDeleteUser(){
        System.out.println("Deleted user with id: " + userQueryService.getUserById(1L));
        userCommandService.deleteUser(1L);
    }

}
