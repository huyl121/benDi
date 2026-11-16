package com.交集;
import com.Binance;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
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

public class 交集3 {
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
        Long startTime = 0L;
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

        //===== 直接调用新类，自动跑2~6人交集 =====
        MultiPersonOrderIntersection.run(map, mapOrder);

        /*// ==========原有两两交集计算============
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
                    //修复原来的时间相交判断（包含边界相等）
                    if (isTimeOverlap(opened, closed, opened1, closed1)) {
                        jiaoJiCount++;
                    }
                }
            }
            System.out.println("[两两] " + entry1.getValue() + "，重叠订单次数：" + jiaoJiCount);
        }

        // ============新增：三个人组合交集计算============
        calcThreeIntersection(entryList, mapOrder);*/
    }


    /**
     * 判断两个时间区间是否重叠 [s1,e1] 与 [s2,e2]
     */
    private static boolean isTimeOverlap(long s1, long e1, long s2, long e2) {
        // 区间相交通用公式：不相交的取反
        return !(e1 < s2 || e2 < s1);
    }


    /**
     * 三元组合，C(n,3)，统计三人同时存在时间重叠的组合
     * 逻辑：遍历A所有订单，B所有订单，C所有订单；只要A订单、B订单、C订单三者时间段存在共同交集，则计数+1
     */
    private static void calcThreeIntersection(List<Map.Entry<String, String>> entryList, Map<String, JSONArray> mapOrder) {
        System.out.println("\n===== 三人带单员时间交集统计开始 =====");
        // i<j<k 生成全部三元组合，不重复
        for (int i = 0; i < entryList.size(); i++) {
            String idA = entryList.get(i).getKey();
            String nameA = entryList.get(i).getValue();

            for (int j = i + 1; j < entryList.size(); j++) {
                String idB = entryList.get(j).getKey();
                String nameB = entryList.get(j).getValue();

                for (int k = j + 1; k < entryList.size(); k++) {
                    String idC = entryList.get(k).getKey();
                    String nameC = entryList.get(k).getValue();

                    JSONArray orderA = mapOrder.get(idA);
                    JSONArray orderB = mapOrder.get(idB);
                    JSONArray orderC = mapOrder.get(idC);

                    int threeOverlapCnt = 0;

                    //三层循环遍历A、B、C全部订单
                    for (Object oa : orderA) {
                        JSONObject ja = (JSONObject) oa;
                        long sa = ja.getLong("opened");
                        long ea = ja.getLong("closed");

                        for (Object ob : orderB) {
                            JSONObject jb = (JSONObject) ob;
                            long sb = jb.getLong("opened");
                            long eb = jb.getLong("closed");

                            for (Object oc : orderC) {
                                JSONObject jc = (JSONObject) oc;
                                long sc = jc.getLong("opened");
                                long ec = jc.getLong("closed");

                                //求三个区间公共交集：公共开始=max三个开始，公共结束=min三个结束；如果公共开始 < 公共结束，代表三者时间重叠
                                long commonStart = Math.max(Math.max(sa, sb), sc);
                                long commonEnd = Math.min(Math.min(ea, eb), ec);
                                if (commonStart < commonEnd) {
                                    threeOverlapCnt++;
                                }
                            }
                        }
                    }
                    System.out.println("[三元] "+nameA+"-"+nameB+"-"+nameC + "，三者同时时间重叠的订单配对次数：" + threeOverlapCnt);
                }
            }
        }
        System.out.println("===== 三人带单员时间交集统计结束 =====");
    }
}
