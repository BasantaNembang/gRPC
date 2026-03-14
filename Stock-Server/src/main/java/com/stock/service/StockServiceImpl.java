package com.stock.service;


import com.stock.StockRequest;
import com.stock.StockResponse;
import com.stock.StockTradingServiceGrpc;
import com.stock.entity.Stock;
import com.stock.repo.StockRepo;
import io.grpc.stub.StreamObserver;
import org.springframework.grpc.server.service.GrpcService;

import java.time.Instant;
import java.util.Random;

@GrpcService
public class StockServiceImpl extends StockTradingServiceGrpc.StockTradingServiceImplBase {

    private final StockRepo stockRepo;

    public StockServiceImpl(StockRepo stockRepo) {
        this.stockRepo = stockRepo;
    }

    @Override
    public void getStockPrice(StockRequest request, StreamObserver<StockResponse> responseObserver) {

        String symbol = request.getSymbol();
        Stock stock = stockRepo.findByStockSymbol(symbol);

       StockResponse response = StockResponse.newBuilder()
               .setPrice(stock.getPrice())
               .setTimeStamp(stock.getLastUpdated().toString())
               .setSymbol(stock.getStockSymbol())
               .build();

       responseObserver.onNext(response);

       responseObserver.onCompleted();

    }


    @Override
    public void suscribeStock(StockRequest request, StreamObserver<StockResponse> responseObserver) {
        String symbol = request.getSymbol();
        try {
            for (int i = 0; i < 5; i++) {
                StockResponse response = StockResponse.newBuilder()
                        .setSymbol(symbol)
                        .setPrice(new Random().nextDouble(200))
                        .setTimeStamp(Instant.now().toString())
                        .build();

                responseObserver.onNext(response);

                Thread.sleep(1000); // simpler
            }
            responseObserver.onCompleted();
        } catch (InterruptedException e) {
            responseObserver.onError(e); // notify client
            Thread.currentThread().interrupt(); // restore interrupted status
        }
    }



}


