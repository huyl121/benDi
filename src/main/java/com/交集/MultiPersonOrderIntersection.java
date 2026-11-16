package com.交集;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 多人订单时间公共交集计算
 * 自动计算2/3/4/5/6人组合，上限6人
 */
public class MultiPersonOrderIntersection {


    /**
     * 入口方法
     * @param personMap key:portfolioId 带单员ID, value:带单员名称
     * @param orderMap key:portfolioId, value:该带单员已平仓订单列表JSONArray
     */
    public static void run(Map<String, String> personMap, Map<String, JSONArray> orderMap) {
        if (personMap == null || personMap.size() < 2) {
            System.out.println("带单员数量不足2个，无需计算交集");
            return;
        }
        List<Map.Entry<String, String>> entryList = new ArrayList<>(personMap.entrySet());
        // 最大只计算到6人组合
        int maxGroup = Math.min(personMap.size(), 6);

        for (int groupSize = 2; groupSize <= maxGroup; groupSize++) {
            countGroupIntersection(entryList, orderMap, groupSize);
        }
    }


    /**
     * 计算指定人数组合的交集统计
     * @param entryList 带单员列表
     * @param mapOrder 订单数据
     * @param groupSize 组合人数：2,3,4,5,6
     */
    public static void countGroupIntersection(
            List<Map.Entry<String, String>> entryList,
            Map<String, JSONArray> mapOrder,
            int groupSize) {

        int n = entryList.size();
        if (n < groupSize) {
            System.out.println("带单员人数不足，无法生成 " + groupSize + " 人组合");
            return;
        }

        System.out.println("\n===== " + groupSize + " 人带单员时间交集统计开始 =====");
        List<List<Integer>> indexCombinations = generateCombinations(n, groupSize);

        for (List<Integer> indexGroup : indexCombinations) {
            List<String> names = new ArrayList<>();
            List<JSONArray> ordersList = new ArrayList<>();
            for (int idx : indexGroup) {
                String id = entryList.get(idx).getKey();
                String name = entryList.get(idx).getValue();
                names.add(name);
                ordersList.add(mapOrder.getOrDefault(id, new JSONArray()));
            }

            long count = countCommonIntersection(ordersList);
            System.out.printf("[%d人] %s，同时相交订单组合数：%d%n",
                    groupSize, String.join("-", names), count);
        }
        System.out.println("===== " + groupSize + " 人带单员时间交集统计结束 =====\n");
    }


    /**
     * DFS递归，统计N个人，各选一笔订单存在公共时间区间的组合数量
     * @param ordersList 每一个人的订单列表
     * @return 满足公共交集的组合总数
     */
    private static long countCommonIntersection(List<JSONArray> ordersList) {
        return dfs(ordersList, 0, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private static long dfs(List<JSONArray> ordersList, int index,
                            long currentMaxStart, long currentMinEnd) {
        // 剪枝：已经不存在公共区间，直接返回0
        if (currentMaxStart >= currentMinEnd) {
            return 0;
        }
        // 全部人员都选完一笔订单，该组合有效
        if (index == ordersList.size()) {
            return 1;
        }

        long total = 0;
        JSONArray orderArr = ordersList.get(index);
        for (Object obj : orderArr) {
            JSONObject jo = (JSONObject) obj;
            long opened = jo.getLong("opened");
            long closed = jo.getLong("closed");

            long newMaxS = Math.max(currentMaxStart, opened);
            long newMinE = Math.min(currentMinEnd, closed);
            total += dfs(ordersList, index + 1, newMaxS, newMinE);
        }
        return total;
    }


    /**
     * 组合生成器 C(n,k)，返回下标索引列表
     */
    private static List<List<Integer>> generateCombinations(int n, int k) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(n, k, 0, new ArrayList<>(), result);
        return result;
    }

    private static void backtrack(int n, int k, int start,
                                  List<Integer> current,
                                  List<List<Integer>> result) {
        if (current.size() == k) {
            result.add(new ArrayList<>(current));
            return;
        }
        for (int i = start; i < n; i++) {
            current.add(i);
            backtrack(n, k, i + 1, current, result);
            current.remove(current.size() - 1);
        }
    }


    // ----------- 测试main方法，可以单独运行测试逻辑 ------------
    public static void main(String[] args) {
        Map<String, String> personMap = new java.util.LinkedHashMap<>();
        personMap.put("p1", "A");
        personMap.put("p2", "B");
        personMap.put("p3", "C");
        personMap.put("p4", "D");

        Map<String, JSONArray> orderMap = new java.util.HashMap<>();
        // 模拟订单 [opened,closed]
        orderMap.put("p1", mockOrders(new long[][]{{100,200},{300,400}}));
        orderMap.put("p2", mockOrders(new long[][]{{120,180},{320,380}}));
        orderMap.put("p3", mockOrders(new long[][]{{140,160},{340,360}}));
        orderMap.put("p4", mockOrders(new long[][]{{150,170},{350,370}}));

        MultiPersonOrderIntersection.run(personMap, orderMap);
    }

    private static JSONArray mockOrders(long[][] arr) {
        JSONArray ja = new JSONArray();
        for (long[] item : arr) {
            JSONObject jo = new JSONObject();
            jo.put("opened", item[0]);
            jo.put("closed", item[1]);
            ja.add(jo);
        }
        return ja;
    }
}
