package com;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.binance.connector.client.impl.SpotClientImpl;
import com.binance.connector.client.impl.spot.Market;
import com.example.bian.client.bushu.PrivateConfig;
import com.example.bian.genDan.Postman;
import okhttp3.*;
import org.apache.commons.lang.StringUtils;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.*;

public class Binance {

    //获取某一时刻的价格
    public static BigDecimal getSymbolRice(String symbol, Long time){
        Map<String, Object> parameters = new HashMap<>();
        parameters.put("symbol", symbol);
        parameters.put("startTime", time);
        parameters.put("endTime", time + 3000L);
        parameters.put("limit", 1);
        Market market = new SpotClientImpl().createMarket();
        String s = market.aggTrades(parameters);
        JSONArray jsonArray = JSONObject.parseArray(s);
        return ((JSONObject) jsonArray.get(0)).getBigDecimal("p");
    }

    public static JSONArray getPositionHistorys(String genDan_portfolioId, ThreadPoolExecutor threadPoolExecutor, int pageNumber, int pageSize)  {
        for (int i = 0; i < 3; i++) {
            String s = null;
            try {
                s = getPositionHistory(genDan_portfolioId, threadPoolExecutor, pageNumber, pageSize);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            if (StringUtils.isNotBlank(s)) {
                JSONObject jsonObject = JSON.parseObject(s);
                if ("000000".equals(jsonObject.getString("code"))) {
                    JSONObject data = jsonObject.getJSONObject("data");
                    JSONArray jsonArray = data.getJSONArray("list");
                    if (org.apache.commons.collections4.CollectionUtils.isNotEmpty(jsonArray)) {
                        return jsonArray;
                    }
                } else {
                    try {
                        Thread.sleep(2000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
        return new JSONArray();
    }

    public static JSONArray getPositionHistorysZh(String genDan_portfolioId) throws IOException {
        OkHttpClient client = new OkHttpClient().newBuilder()
                .build();
        MediaType mediaType = MediaType.parse("application/json");
        RequestBody body = RequestBody.create(mediaType, "{\"pageNumber\":1,\"pageSize\":200,\"portfolioId\":\"" + genDan_portfolioId + "\",\"sort\":\"OPENING\"}");
        Request request = new Request.Builder()
                .url("https://www.usnbweb.mobi/bapi/futures/v1/friendly/future/copy-trade/lead-portfolio/position-history")
                .method("POST", body)
                .addHeader("authority", "www.usnbweb.mobi")
                .addHeader("sec-ch-ua", "\" Not;A Brand\";v=\"99\", \"Google Chrome\";v=\"97\", \"Chromium\";v=\"97\"")
                .addHeader("csrftoken", PrivateConfig.genDan_token)
                .addHeader("bnc-time-zone", "Asia/Shanghai")
                .addHeader("lang", "zh-CN")
                .addHeader("device-info", "eyJzY3JlZW5fcmVzb2x1dGlvbiI6IjE5MjAsMTA4MCIsImF2YWlsYWJsZV9zY3JlZW5fcmVzb2x1dGlvbiI6IjE5MjAsMTA0MCIsInN5c3RlbV92ZXJzaW9uIjoiV2luZG93cyA4LjEiLCJicmFuZF9tb2RlbCI6InVua25vd24iLCJzeXN0ZW1fbGFuZyI6InpoLUNOIiwidGltZXpvbmUiOiJHTVQrMDg6MDAiLCJ0aW1lem9uZU9mZnNldCI6LTQ4MCwidXNlcl9hZ2VudCI6Ik1vemlsbGEvNS4wIChXaW5kb3dzIE5UIDYuMzsgV2luNjQ7IHg2NCkgQXBwbGVXZWJLaXQvNTM3LjM2IChLSFRNTCwgbGlrZSBHZWNrbykgQ2hyb21lLzk3LjAuNDY5Mi43MSBTYWZhcmkvNTM3LjM2IiwibGlzdF9wbHVnaW4iOiJQREYgVmlld2VyLENocm9tZSBQREYgVmlld2VyLENocm9taXVtIFBERiBWaWV3ZXIsTWljcm9zb2Z0IEVkZ2UgUERGIFZpZXdlcixXZWJLaXQgYnVpbHQtaW4gUERGIiwiY2FudmFzX2NvZGUiOiJ1bmtub3duIiwid2ViZ2xfdmVuZG9yIjoiR29vZ2xlIEluYy4gKEdvb2dsZSkiLCJ3ZWJnbF9yZW5kZXJlciI6IkFOR0xFIChHb29nbGUsIFZ1bGthbiAxLjIuMCAoU3dpZnRTaGFkZXIgRGV2aWNlIChTdWJ6ZXJvKSAoMHgwMDAwQzBERSkpLCBTd2lmdFNoYWRlciBkcml2ZXItNS4wLjApIiwiYXVkaW8iOiIxMjQuMDQzNDc1Mjc1MTYwNzQiLCJwbGF0Zm9ybSI6IldpbjMyIiwid2ViX3RpbWV6b25lIjoiQXNpYS9TaGFuZ2hhaSIsImRldmljZV9uYW1lIjoiQ2hyb21lIFY5Ny4wLjQ2OTIuNzEgKFdpbmRvd3MpIiwiZmluZ2VycHJpbnQiOiIzMWFiNmVkNjdmNTFhM2EyMzM5MDEwNmZjZmRmYTkwNyIsImRldmljZV9pZCI6IiIsInJlbGF0ZWRfZGV2aWNlX2lkcyI6IiJ9")
                .addHeader("bnc-uuid", "1dd26834-a37b-4b51-9f06-2517eb28621b")
                .addHeader("fvideo-token", "uMUhJKOMpsZfhqkyKmSmxA2Hk4hBKFNNIlnpKB//891wq3CHUVrSd2rHIDrcjKa2EL96D0JBIPFg8X4yGlfhDWBQ9FuaMg5JX6v58D+NOEY/4xv0fV+7lPx+i06bh7YXVhn8lvmG+iw+V+HTEBx45HEt6sB2D702s3c907wvRXLUO8hcfIu4iugQr9BMsz4fE=1f")
                .addHeader("sec-ch-ua-platform", "\"Windows\"")
                .addHeader("fvideo-id", "33a9fc03569aaf299d84ca70b5abc34d0b277422")
                .addHeader("sec-ch-ua-mobile", "?0")
                .addHeader("x-ui-request-trace", "1ca903be-3b87-40ff-8c04-a651d15a4f2b")
                .addHeader("user-agent", "Mozilla/5.0 (Windows NT 6.3; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/97.0.4692.71 Safari/537.36")
                .addHeader("x-trace-id", "1ca903be-3b87-40ff-8c04-a651d15a4f2b")
                .addHeader("bnc-location", "CN")
                .addHeader("x-passthrough-token", "")
                .addHeader("content-type", "application/json")
                .addHeader("bnc-level", "0")
                .addHeader("clienttype", "web")
                .addHeader("accept", "*/*")
                .addHeader("origin", "https://www.usnbweb.mobi")
                .addHeader("sec-fetch-site", "same-origin")
                .addHeader("sec-fetch-mode", "cors")
                .addHeader("sec-fetch-dest", "empty")
                .addHeader("referer", "https://www.usnbweb.mobi/zh-CN/copy-trading/lead-details/4872767084124315648")
                .addHeader("accept-language", "zh-CN,zh;q=0.9")
                .addHeader("cookie", PrivateConfig.genDan_cookie)
                .build();
        Response response = client.newCall(request).execute();

        String s = response.body().string();
        if (StringUtils.isNotBlank(s)) {
            JSONObject jsonObject = JSON.parseObject(s);
            if ("000000".equals(jsonObject.getString("code"))) {
                JSONObject data = jsonObject.getJSONObject("data");
                JSONArray jsonArray = data.getJSONArray("list");
                if (org.apache.commons.collections4.CollectionUtils.isNotEmpty(jsonArray)) {
                    return jsonArray;
                }
            } else {


            }
        }
        return new JSONArray();
    }

    public static String getPositionHistory(String genDan_portfolioId, ThreadPoolExecutor threadPoolExecutor, int pageNumber, int pageSize) throws InterruptedException {

        //查询所有类型的订单 可以根据symbol 查询是比特币的 还是其他币的
        Callable callable = new Callable() {
            @Override
            public String call() throws Exception {
                return Postman.sendPost("https://www.binance.com/bapi/futures/v1/friendly/future/copy-trade/lead-portfolio/position-history",
                        "{\"pageNumber\":" + pageNumber + ",\"pageSize\":" + pageSize + ",\"portfolioId\":\"" + genDan_portfolioId + "\"}", PrivateConfig.genDan_cookie, PrivateConfig.genDan_token);
            }
        };
        int h = 0;
        while (true) {
            Future future = threadPoolExecutor.submit(callable);
            try {
                String s = (String) (future.get(3, TimeUnit.SECONDS));
                return s;
            } catch (TimeoutException e) {
                e.printStackTrace();
                Thread.sleep(3000);//前面有超时，歇2秒再跟
            } catch (Exception e) {
                e.printStackTrace();
                Thread.sleep(3000);//前面有超时，歇2秒再跟
            } catch (Throwable t) {
                t.printStackTrace();
                Thread.sleep(3000);//前面有超时，歇2秒再跟
            } finally {
                future.cancel(true);
                h++;
                if (h > 5) {
                    h = 0;
                }
            }
        }
    }


}
