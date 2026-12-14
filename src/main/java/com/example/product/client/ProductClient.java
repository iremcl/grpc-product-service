package com.example.product.client;

import com.example.product.Product;
import com.example.product.ProductListRequest;
import com.example.product.ProductListResponse;
import com.example.product.ProductRequest;
import com.example.product.ProductServiceGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.Status;
import io.grpc.StatusRuntimeException;

import java.util.Iterator;
import java.util.concurrent.TimeUnit;

public class ProductClient {

    public static final String HOST = "localhost";
    public static final int PORT = 9090;

    public static void main(String[] args) throws Exception {
        ManagedChannel channel = ManagedChannelBuilder.forAddress(HOST, PORT)
                .usePlaintext()
                .build();

        try {
            ProductServiceGrpc.ProductServiceBlockingStub stub = ProductServiceGrpc.newBlockingStub(channel);

            System.out.println("=== GetProduct ===");
            int[] ids = {1, 3, 5};
            for (int id : ids) {
                Product product = stub.getProduct(ProductRequest.newBuilder().setProductId(id).build());
                printProduct(product);
            }

            System.out.println();
            System.out.println("=== GetAvailableProducts ===");
            ProductListResponse response = stub.getAvailableProducts(ProductListRequest.newBuilder().build());
            for (Product product : response.getProductsList()) {
                printProduct(product);
            }

            System.out.println();
            System.out.println("=== NOT_FOUND ===");
            try {
                stub.getProduct(ProductRequest.newBuilder().setProductId(999).build());
            } catch (StatusRuntimeException e) {
                if (e.getStatus().getCode() == Status.Code.NOT_FOUND) {
                    System.out.println("NOT_FOUND received: " + e.getStatus().getDescription());
                } else {
                    System.out.println("Unexpected status: " + e.getStatus());
                }
            }

            System.out.println();
            System.out.println("=== Deadline (2 seconds) ===");
            try {
                Product product = stub.withDeadlineAfter(2, TimeUnit.SECONDS)
                        .getProduct(ProductRequest.newBuilder().setProductId(2).build());
                printProduct(product);
            } catch (StatusRuntimeException e) {
                if (e.getStatus().getCode() == Status.Code.DEADLINE_EXCEEDED) {
                    System.out.println("DEADLINE_EXCEEDED: the server did not respond within 2 seconds");
                } else {
                    System.out.println("Unexpected status: " + e.getStatus());
                }
            }

            System.out.println();
            System.out.println("=== StreamProducts ===");
            Iterator<Product> stream = stub.streamProducts(ProductListRequest.newBuilder().build());
            while (stream.hasNext()) {
                printProduct(stream.next());
            }

            System.out.println();
            System.out.println("=== Serialization ===");
            ProductRequest request = ProductRequest.newBuilder()
                    .setProductId(150)
                    .build();
            byte[] data = request.toByteArray();
            for (byte value : data) {
                System.out.printf("%02X ", value & 0xFF);
            }
            System.out.println();
            ProductRequest parsed = ProductRequest.parseFrom(data);
            System.out.println("Decoded productId: " + parsed.getProductId());
            System.out.println("Decoded ID is 150: " + (parsed.getProductId() == 150));
        } finally {
            channel.shutdown();
        }
    }

    private static void printProduct(Product product) {
        System.out.println(product.getProductId() + " - " + product.getName()
                + " - " + product.getDescription()
                + " - " + product.getPrice()
                + " - " + product.getCategory()
                + " - available: " + product.getAvailable()
                + " - rating: " + product.getRating());
    }
}
