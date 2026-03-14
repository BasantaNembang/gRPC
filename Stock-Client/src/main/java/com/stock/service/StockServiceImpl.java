package com.stock.service;


import com.stock.StockRequest;
import com.stock.StockResponse;
import com.stock.StockTradingServiceGrpc;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Service;

@Service
public class StockServiceImpl {


//    StockTradingServiceBlockingStub is used for UNARY operations
//    @GrpcClient("stockService")
//    private StockTradingServiceGrpc.StockTradingServiceBlockingStub serviceBlockingStub;
//
//    public StockResponse getStockResponse(String symbol){
//        StockRequest request = StockRequest.newBuilder().setSymbol(symbol).build();
//        return serviceBlockingStub.getStockPrice(request);
//    }


        @GrpcClient("stockService")
        private StockTradingServiceGrpc.StockTradingServiceStub stockTradingServiceStub;

        public void suscribeStockPrice(String symbol){

         StockRequest request = StockRequest.newBuilder().setSymbol(symbol).build();
         stockTradingServiceStub.suscribeStock(request, new StreamObserver<StockResponse>() {

             @Override
             public void onNext(StockResponse stockResponse) {
                 System.out.println("hey there");
                 System.out.println("price " +  stockResponse.getPrice() + "symbol " + stockResponse.getSymbol()
                 + " time  " + stockResponse.getTimeStamp());
             }

             @Override
             public void onError(Throwable throwable) {
                 System.out.println("ERROR  " + throwable.getMessage());
             }

             @Override
             public void onCompleted() {
                 System.out.println("completed........");
             }
         });



        }




}



