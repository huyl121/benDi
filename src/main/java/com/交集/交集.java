package com.交集;

import com.Binance;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.example.bian.client.bushu.PrivateConfig;
import org.apache.commons.collections4.CollectionUtils;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class 交集 {

    public static void main(String[] args) throws InterruptedException, IOException {

        // 对https也开启代理
        System.setProperty("https.proxySet", "true");
        System.setProperty("https.proxyHost", "127.0.0.1");
        System.setProperty("https.proxyPort", "10809");

//        System.out.println(Binance.getSymbolRice("BTCUSDT", 1773217740089L, 1773217740089L));
        method();
        System.out.println("结束");
    }


    public static void method() throws InterruptedException, IOException {
        ThreadPoolExecutor threadPoolExecutor =
                new ThreadPoolExecutor(1, 1, 1,
                        TimeUnit.SECONDS,
                        new LinkedBlockingQueue<>(),
                        Executors.defaultThreadFactory(),
                        new ThreadPoolExecutor.DiscardPolicy());
        Map<String, String> map = new HashMap<>();

        map.put("4908633203782592768", "二老");
        map.put("4735056052019030017", "dogi55");
        map.put("4158362121576449024", "YesIts");

        /*map.put("4788776444236355328", "易钦");
        map.put("4734191021916905217", "Quant");

        map.put("4662628079386208001", "公主");
        map.put("4235245655188894209", "money");



        map.put("4742591755713795072", "ArabianMau");
        map.put("4743297218068030720", "持仓的决心");
        map.put("3786918873935536128", "Quiet_");*/

        List<Map.Entry<String, String>> entryList = new ArrayList<>(map.entrySet());
        Map<String, String> map2 = new HashMap<>();

        for (int i = 0; i < entryList.size(); i++) {
            Map.Entry<String, String> e1 = entryList.get(i);
            String id1 = e1.getKey();
            String name1 = e1.getValue();
            for (int j = i + 1; j < entryList.size(); j++) {
                Map.Entry<String, String> e2 = entryList.get(j);
                String id2 = e2.getKey();
                String name2 = e2.getValue();
                String key = id1 + "-" + id2;
                String val = name1 + "-" + name2;
                map2.put(key, val);
            }
        }
        //查看下单数
        Map<String, JSONArray> mapOrder = new HashMap<>();
        Long startTime = 0L ;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String genDan_portfolioId = entry.getKey();
            JSONArray all = new JSONArray();
            for (int i = 1; i <= 5; i++) {
                JSONArray jsonArray = Binance.getPositionHistorys(genDan_portfolioId, threadPoolExecutor, i, 100);
                if (CollectionUtils.isNotEmpty(jsonArray)) {
                    for (Object o : jsonArray) {
                        JSONObject jsonObject = (JSONObject) o;
                        String status = jsonObject.getString("status");
                        if (!status.equals("All Closed")) {
                            continue;
                        }
                        Long openedTime = jsonObject.getLong("opened");
                        if (openedTime < startTime) {
                            continue;
                        }
                        all.add(jsonObject);
                    }
                } else {
                    break;
                }
                Thread.sleep(5000);
            }
            System.out.println(entry.getValue() + "：" + all.size());
            mapOrder.put(genDan_portfolioId, all);
        }


        //获取两两交集}
        for (Map.Entry<String, String> entry1 : map2.entrySet()) {
            String port = entry1.getKey();
            String port1 = port.split("-")[0];
            String port2 = port.split("-")[1];
            int jiaoJiCount = 0;
            for (Object o1 : mapOrder.get(port1)) {
                JSONObject jsonObject1 = (JSONObject) o1;
                Long opened1 = jsonObject1.getLong("opened");
                Long closed1 = jsonObject1.getLong("closed");
                for (Object o : mapOrder.get(port2)) {
                    JSONObject jsonObject = (JSONObject) o;
                    Long opened = jsonObject.getLong("opened");
                    Long closed = jsonObject.getLong("closed");
                    if ((opened < opened1 && opened1 < closed) || (opened1 < opened && opened < closed1)) {
                        System.out.println(entry1.getValue() + "：" + PrivateConfig.timeTo(opened1)+ "：" + PrivateConfig.timeTo(closed1)+ "：" + PrivateConfig.timeTo(opened)+ "：" + PrivateConfig.timeTo(closed));
                        jiaoJiCount++;
                    }
                }
            }
            System.out.println(entry1.getValue() + "，次数：" + jiaoJiCount);
        }


    }


}
