package com;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.example.bian.client.RequestOptions;
import com.example.bian.client.SyncRequestClient;
import com.example.bian.client.bushu.PrivateConfig;
import com.example.bian.client.model.enums.CandlestickInterval;
import com.example.bian.client.model.market.Candlestick;
import org.apache.commons.collections4.CollectionUtils;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

import static com.example.bian.client.bushu.PrivateConfig.endTime;
import static com.example.bian.client.bushu.PrivateConfig.readData;

public class 后入 {



    public static void main(String[] args) throws InterruptedException, IOException, ParseException {

        // 对https也开启代理
        System.setProperty("https.proxySet", "true");
        System.setProperty("https.proxyHost", "127.0.0.1");
        System.setProperty("https.proxyPort", "10809");

        args = new String[2];
        PrivateConfig.printLog("开始啦");
        args[0] = "E://code//benDi";
        args[1] = "0-genDan";
        PrivateConfig.before(args[0], args[1]);

        ThreadPoolExecutor threadPoolExecutor =
                new ThreadPoolExecutor(1, 1, 1,
                        TimeUnit.SECONDS,
                        new LinkedBlockingQueue<>(),
                        Executors.defaultThreadFactory(),
                        new ThreadPoolExecutor.DiscardPolicy());

        RequestOptions options = new RequestOptions();
        SyncRequestClient syncRequestClient = SyncRequestClient.create(PrivateConfig.API_KEY, PrivateConfig.SECRET_KEY, options);

        zuiDaHuiChe(threadPoolExecutor, "5075281354358777856", syncRequestClient);
    }



    static SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    static BigDecimal yingLvTatal = new BigDecimal("0");
    //详细做单信息
    public static void zuiDaHuiChe(ThreadPoolExecutor threadPoolExecutor, String genDan_portfolioId, SyncRequestClient syncRequestClient) throws InterruptedException, ParseException {
        int error = 0;
        BigDecimal total = PrivateConfig.ling;
        List<BigDecimal> huiCheList = new ArrayList<>();
        for (int i = 1; i <= 1; i++) {
            if(error>=3){
                break;
            }
            JSONArray jsonArray = Binance.getPositionHistorys(genDan_portfolioId, threadPoolExecutor, i, 100);
//            JSONArray jsonArray = readData();
            if(CollectionUtils.isEmpty(jsonArray)){
                i--;
                error++;
            }else {
                error = 0;
                for (Object o : jsonArray) {

                    JSONObject trade = (JSONObject) o;
                    BigDecimal qian = trade.getBigDecimal("closingPnl").setScale(2, RoundingMode.DOWN);
                    BigDecimal maxOpenInterest = trade.getBigDecimal("maxOpenInterest");//最大持仓量
                    BigDecimal avgCost = trade.getBigDecimal("avgCost");//开仓价格
                    BigDecimal avgClosePrice = trade.getBigDecimal("avgClosePrice");//平仓价格
                    String symbol = trade.getString("symbol");

                    Long openedTime = trade.getLong("opened");//开仓时间
                    Long closedTime = trade.getLong("closed");//平仓时间
                    if(closedTime == null){
                        continue;
                    }


                    String side = trade.getString("side");
                    //价格差赢率
                    BigDecimal yingLv = (avgClosePrice.subtract(avgCost).divide(avgCost,5,BigDecimal.ROUND_HALF_UP));
                    if("Short".equals(side)){
                        yingLv = yingLv.multiply(new BigDecimal("-1"));
                    }
                    List<Candlestick> candlestickList = null;
                    try{
                         candlestickList = syncRequestClient.getCandlestick(symbol, CandlestickInterval.HOURLY, openedTime - 1000 * 60 * 60, closedTime, 1500);
                    }catch (Exception e){
                        Thread.sleep(1000);
                        candlestickList = syncRequestClient.getCandlestick(symbol, CandlestickInterval.HOURLY, openedTime - 1000 * 60 * 60, closedTime, 1500);
                    }
                    Thread.sleep(200);
                    System.out.println();
                    BigDecimal zuiGao = new BigDecimal("0");
                    BigDecimal zuiGaoStart = candlestickList.get(0).getHigh();
                    BigDecimal zuiDiStart = candlestickList.get(0).getLow();
                    BigDecimal zuiDi = new BigDecimal("100000000");
                    for (int j = 1; j < candlestickList.size(); j++) {
                        Candlestick candlestick = candlestickList.get(j);
                        BigDecimal high = candlestick.getHigh();
                        BigDecimal low = candlestick.getLow();
                        if (zuiGao.compareTo(high) < 0) {
                            zuiGao = high;
                        }
                        if (low.compareTo(zuiDi) < 0) {
                            zuiDi = low;
                        }
                    }

                    if (zuiGaoStart.compareTo(zuiGao) >= 0 || zuiDiStart.compareTo(zuiDi) <= 0) {
                        List<Candlestick> candlestickList1 = null;
                        try{
                            candlestickList1 = syncRequestClient.getCandlestick(symbol, CandlestickInterval.ONE_MINUTE, openedTime - 1000 * 60, openedTime + 1000 * 60 * 60, 1500);
                        }catch (Exception e){
                            Thread.sleep(1000);
                            candlestickList1 = syncRequestClient.getCandlestick(symbol, CandlestickInterval.ONE_MINUTE, openedTime - 1000 * 60, openedTime + 1000 * 60 * 60, 1500);
                        }
                        Thread.sleep(200);
                        System.out.println();
                        BigDecimal zuiGao1 = new BigDecimal("0");
                        BigDecimal zuiDi1 = new BigDecimal("100000000");
                        for(Candlestick candlestick1 : candlestickList1){
                            BigDecimal high1 = candlestick1.getHigh();
                            BigDecimal low1 = candlestick1.getLow();
                            if(zuiGao1.compareTo(high1) < 0){
                                zuiGao1 = high1;
                            }
                            if(low1.compareTo(zuiDi1) < 0){
                                zuiDi1 = low1;
                            }
                        }

                        if(zuiGao1.compareTo(zuiGao) > 0){
                            zuiGao = zuiGao1;
                        }

                        if(zuiDi1.compareTo(zuiDi) < 0){
                            zuiDi = zuiDi1;
                        }
                    }

                    //价格差赢率
                    BigDecimal huiChe = (avgCost.subtract(zuiDi).divide(avgCost,5,BigDecimal.ROUND_HALF_UP));
                    if("Short".equals(side)){
                        huiChe = (zuiGao.subtract(avgCost).divide(avgCost,5,BigDecimal.ROUND_HALF_UP));
                    }

                    System.out.println(symbol + "："
                            + PrivateConfig.timeTo(openedTime) + "："
                            + PrivateConfig.timeTo(closedTime) + "："
                            + side + "："
                            + avgCost + "："
                            + zuiGao + "："
                            + zuiDi + "："
                            + huiChe + "："
                            + yingLv);
                    System.out.println();

                    yingLvTatal = yingLvTatal.add(yingLv);
                    huiCheList.add(huiChe);
                }
            }
            Thread.sleep(3000);
        }

        System.out.println("总共挣了百分比：" + yingLvTatal);
        huiCheList.sort(BigDecimal::compareTo);
        for (BigDecimal num : huiCheList) {
            System.out.println(num);
        }

    }
}
