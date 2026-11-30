package com.example.bian.genDan;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.example.bian.client.bushu.PrivateConfig;
import com.example.bian.client.bushu.T5;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang.StringUtils;

import java.io.IOException;
import java.math.BigDecimal;

import static com.example.bian.client.bushu.PrivateConfig.genDans_genPortfolioIds;

public class 出金 {

    public static void main(String[] args) throws IOException {

        // 准备工作



        args = new String[2];
        args[0] = "E://code//benDi";
        args[1] = "0-genDan";
        PrivateConfig.before(args[0], args[1]);

        // 对https也开启代理

        System.out.println("开代理");
        System.setProperty("https.proxySet", "true");
        System.setProperty("https.proxyHost", "127.0.0.1");
        System.setProperty("https.proxyPort", "10809");


        出金 huoQuDingDan = new 出金();
        huoQuDingDan.method();

    }

    public void method() throws IOException {
        int i=100;
        while (true){
            i++;
            try{
                for (Object o : genDans_genPortfolioIds) {
                    JSONObject genPortfolio = (JSONObject) o;
                    String genPortfolioId = genPortfolio.getString("genPortfolioId");
                    String name = genPortfolio.getString("name");
                    String count = genPortfolio.getString("count");
                    String s = GetPositions.getPosition(genPortfolioId);
                    if (StringUtils.isNotBlank(s)) {
                        JSONObject jsonObject = JSON.parseObject(s);
                        if ("000000".equals(jsonObject.getString("code")) && jsonObject.getBoolean("success")) {
                            if (i > 10) {
                                System.out.println(jsonObject.toJSONString());
                                System.out.println(name + PrivateConfig.getCurrentTime());
                            }


                            if (CollectionUtils.isEmpty(jsonObject.getJSONArray("data"))) {
                                String usdtAll = getUsdt(genPortfolioId);
                                String code = chuUsdt(genPortfolioId, new BigDecimal(usdtAll).subtract(new BigDecimal(count)));
                                if(code.equals("SUCCESS")){
                                    T5.searchAll(name + "出金成功");
                                }else {
                                    T5.searchAll(name + "出金失败");
                                }
                                return;
                            }
                        } else {
                            PrivateConfig.printLog("订单失败，连续5次，有问题！1");
                            T5.searchAll("订单失败，连续5次，有问题！3");
                        }
                    }
                    try {
                        Thread.sleep(1000*30);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
                if (i > 10) {
                    i = 0;
                }

            }catch (IOException e){
                System.out.println(e.getMessage());
                try {
                    Thread.sleep(1000*10);
                } catch (InterruptedException e1) {
                    throw new RuntimeException(e1);
                }
            }catch (Exception e){
                System.out.println(e.getMessage());
                try {
                    Thread.sleep(1000*60*10);
                } catch (InterruptedException e1) {
                    throw new RuntimeException(e1);
                }
            }

        }
    }

    public static String getUsdt(String genPortfolioId) throws IOException {

        MediaType mediaType = MediaType.parse("application/json");
        RequestBody body = RequestBody.create(mediaType, "{\"portfolioId\":\"" + genPortfolioId + "\",\"asset\":\"USDT\"}");

        Request request = new Request.Builder()
                .url("https://www.binance.com/bapi/futures/v1/private/future/copy-trade/lead-portfolio/transfer-info")
                .method("POST", body)
                .addHeader("authority", "www.binance.com")
                .addHeader("sec-ch-ua", "\" Not;A Brand\";v=\"99\", \"Google Chrome\";v=\"97\", \"Chromium\";v=\"97\"")
                .addHeader("bnc-level", "0")
                .addHeader("csrftoken", PrivateConfig.genDan_token)
                .addHeader("bnc-time-zone", "Asia/Shanghai")
                .addHeader("lang", "zh-CN")
                .addHeader("fvideo-id", "33da7e181c2ca9589f6ba07b2213be4b03fec0b1")
                .addHeader("device-info", "eyJzY3JlZW5fcmVzb2x1dGlvbiI6IjE5MjAsMTA4MCIsImF2YWlsYWJsZV9zY3JlZW5fcmVzb2x1dGlvbiI6IjE5MjAsMTA0MCIsInN5c3RlbV92ZXJzaW9uIjoiV2luZG93cyA4LjEiLCJicmFuZF9tb2RlbCI6InVua25vd24iLCJzeXN0ZW1fbGFuZyI6InpoLUNOIiwidGltZXpvbmUiOiJHTVQrMDg6MDAiLCJ0aW1lem9uZU9mZnNldCI6LTQ4MCwidXNlcl9hZ2VudCI6Ik1vemlsbGEvNS4wIChXaW5kb3dzIE5UIDYuMzsgV2luNjQ7IHg2NCkgQXBwbGVXZWJLaXQvNTM3LjM2IChLSFRNTCwgbGlrZSBHZWNrbykgQ2hyb21lLzk3LjAuNDY5Mi43MSBTYWZhcmkvNTM3LjM2IiwibGlzdF9wbHVnaW4iOiJQREYgVmlld2VyLENocm9tZSBQREYgVmlld2VyLENocm9taXVtIFBERiBWaWV3ZXIsTWljcm9zb2Z0IEVkZ2UgUERGIFZpZXdlcixXZWJLaXQgYnVpbHQtaW4gUERGIiwiY2FudmFzX2NvZGUiOiJ1bmtub3duIiwid2ViZ2xfdmVuZG9yIjoiR29vZ2xlIEluYy4gKEdvb2dsZSkiLCJ3ZWJnbF9yZW5kZXJlciI6IkFOR0xFIChHb29nbGUsIFZ1bGthbiAxLjIuMCAoU3dpZnRTaGFkZXIgRGV2aWNlIChTdWJ6ZXJvKSAoMHgwMDAwQzBERSkpLCBTd2lmdFNoYWRlciBkcml2ZXItNS4wLjApIiwiYXVkaW8iOiIxMjQuMDQzNDc1Mjc1MTYwNzQiLCJwbGF0Zm9ybSI6IldpbjMyIiwid2ViX3RpbWV6b25lIjoiQXNpYS9TaGFuZ2hhaSIsImRldmljZV9uYW1lIjoiQ2hyb21lIFY5Ny4wLjQ2OTIuNzEgKFdpbmRvd3MpIiwiZmluZ2VycHJpbnQiOiIzMWFiNmVkNjdmNTFhM2EyMzM5MDEwNmZjZmRmYTkwNyIsImRldmljZV9pZCI6IiIsInJlbGF0ZWRfZGV2aWNlX2lkcyI6IiJ9")
                .addHeader("bnc-uuid", "06794427-5f45-457b-a40d-9bbe448af1db")
                .addHeader("fvideo-token", "cItvQxYD1iv0KoUGW1ekOu5/vcdoeLN1BjnQwsbTC0D1k8sj7H+koz1SIqVQVwRFJjegNma7Qoajhky7uyi6ZgvuNOeuTikts47LioQBjy8CZOebOcb+qwPCZHspA86iKshZ7+piM3xNRvf4GyDELylCBmTsfvO2v+JRMb3k7v47fS/PWKVfq2/LEjd6UodOo=03")
                .addHeader("sec-ch-ua-platform", "\"Windows\"")
                .addHeader("x-trace-id", "f56ae189-8b30-41a5-9712-113c1e04be8b")
                .addHeader("sec-ch-ua-mobile", "?0")
                .addHeader("x-ui-request-trace", "f56ae189-8b30-41a5-9712-113c1e04be8b")
                .addHeader("user-agent", "Mozilla/5.0 (Windows NT 6.3; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/97.0.4692.71 Safari/537.36")
                .addHeader("content-type", "application/json")
                .addHeader("bnc-location", "CN")
                .addHeader("x-passthrough-token", "eyJhbGciOiJSUzI1NiJ9.eyJpYXQiOjE3ODc4MzkzODIsImlzcyI6Imh0dHBzOi8vYmluYW5jZS5jb20iLCJzdWIiOiJ2YWxpZGF0aW9uX3Rva2VuIiwiZGV2aWNlSWQiOiIwOEIyNDZEOTU3NDM5MTBDOURFNjg2M0E1MkJBQkQ0RSIsImV4cCI6MTc4NzgzOTY4MiwibmJmIjoxNzg3ODM5MzgyfQ.GIVzgwthItmEksPwk0ObYOdAYccZYOrouISMTXXPXZWJg2CurzHyFNQA9uSwo9L34pQppFpRJcVtuTjlOZQBvf8-WP0CzN8JZT2xyWTHHx-tLqrt58UnZRnHb8zWzf-8OPj5BphZP6_U1ROT9_3-SlyU09XZGhaNIuL5D5t_0ME")
                .addHeader("baggage", "sentry-environment=prod,sentry-release=20261102-28d642ec-9927,sentry-public_key=af78a307ddf943f1b2b9d61200bd034b,sentry-trace_id=f98b229203374c44b3f633c7f460150b")
                .addHeader("sentry-trace", "f98b229203374c44b3f633c7f460150b-84acd5f42cc2decd")
                .addHeader("clienttype", "web")
                .addHeader("accept", "*/*")
                .addHeader("origin", "https://www.binance.com")
                .addHeader("sec-fetch-site", "same-origin")
                .addHeader("sec-fetch-mode", "cors")
                .addHeader("sec-fetch-dest", "empty")
                .addHeader("referer", "https://www.binance.com/zh-CN/copy-trading/lead-details/5198922466846524929")
                .addHeader("accept-language", "zh-CN,zh;q=0.9")
                .addHeader("cookie", PrivateConfig.genDan_cookie)
                .build();
        return getS(request);

    }

    public static String chuUsdt(String genPortfolioId, BigDecimal bigDecimal) throws IOException {
        MediaType mediaType = MediaType.parse("application/json");
        RequestBody body = RequestBody.create(mediaType, "{\"amount\":"+bigDecimal +",\"asset\":\"USDT\",\"direction\":\"WITHDRAW\",\"portfolioId\":\""+genPortfolioId+"\"}");

        Request request = new Request.Builder()
                .url("https://www.binance.com/bapi/futures/v1/private/future/copy-trade/lead-portfolio/transfer")
                .method("POST", body)
                .addHeader("authority", "www.binance.com")
                .addHeader("sec-ch-ua", "\" Not;A Brand\";v=\"99\", \"Google Chrome\";v=\"97\", \"Chromium\";v=\"97\"")
                .addHeader("bnc-level", "0")
                .addHeader("csrftoken", PrivateConfig.genDan_token)
                .addHeader("bnc-time-zone", "Asia/Shanghai")
                .addHeader("lang", "zh-CN")
                .addHeader("fvideo-id", "33da7e181c2ca9589f6ba07b2213be4b03fec0b1")
                .addHeader("device-info", "eyJzY3JlZW5fcmVzb2x1dGlvbiI6IjE5MjAsMTA4MCIsImF2YWlsYWJsZV9zY3JlZW5fcmVzb2x1dGlvbiI6IjE5MjAsMTA0MCIsInN5c3RlbV92ZXJzaW9uIjoiV2luZG93cyA4LjEiLCJicmFuZF9tb2RlbCI6InVua25vd24iLCJzeXN0ZW1fbGFuZyI6InpoLUNOIiwidGltZXpvbmUiOiJHTVQrMDg6MDAiLCJ0aW1lem9uZU9mZnNldCI6LTQ4MCwidXNlcl9hZ2VudCI6Ik1vemlsbGEvNS4wIChXaW5kb3dzIE5UIDYuMzsgV2luNjQ7IHg2NCkgQXBwbGVXZWJLaXQvNTM3LjM2IChLSFRNTCwgbGlrZSBHZWNrbykgQ2hyb21lLzk3LjAuNDY5Mi43MSBTYWZhcmkvNTM3LjM2IiwibGlzdF9wbHVnaW4iOiJQREYgVmlld2VyLENocm9tZSBQREYgVmlld2VyLENocm9taXVtIFBERiBWaWV3ZXIsTWljcm9zb2Z0IEVkZ2UgUERGIFZpZXdlcixXZWJLaXQgYnVpbHQtaW4gUERGIiwiY2FudmFzX2NvZGUiOiJ1bmtub3duIiwid2ViZ2xfdmVuZG9yIjoiR29vZ2xlIEluYy4gKEdvb2dsZSkiLCJ3ZWJnbF9yZW5kZXJlciI6IkFOR0xFIChHb29nbGUsIFZ1bGthbiAxLjIuMCAoU3dpZnRTaGFkZXIgRGV2aWNlIChTdWJ6ZXJvKSAoMHgwMDAwQzBERSkpLCBTd2lmdFNoYWRlciBkcml2ZXItNS4wLjApIiwiYXVkaW8iOiIxMjQuMDQzNDc1Mjc1MTYwNzQiLCJwbGF0Zm9ybSI6IldpbjMyIiwid2ViX3RpbWV6b25lIjoiQXNpYS9TaGFuZ2hhaSIsImRldmljZV9uYW1lIjoiQ2hyb21lIFY5Ny4wLjQ2OTIuNzEgKFdpbmRvd3MpIiwiZmluZ2VycHJpbnQiOiIzMWFiNmVkNjdmNTFhM2EyMzM5MDEwNmZjZmRmYTkwNyIsImRldmljZV9pZCI6IiIsInJlbGF0ZWRfZGV2aWNlX2lkcyI6IiJ9")
                .addHeader("bnc-uuid", "06794427-5f45-457b-a40d-9bbe448af1db")
                .addHeader("fvideo-token", "I1QD35RiCxz7XSgrGq2njHKjbiLCGu7WgWkRWkstIaIeA6EZSUBV2XxDaHzwkiw67bv3sPHxHuKcGN7lyAk2jtKeISgjoTEJaW+KoRzGOGiSqyN9a57VYcHkfOwjBkZSRzV+Yr+Njz/QckD8Hsun7bTD62tYQqA3hT097J3CsRo9UCr0KZuSxmGEN3NH9xh0A=55")
                .addHeader("sec-ch-ua-platform", "\"Windows\"")
                .addHeader("x-trace-id", "47f471f0-129b-4281-830d-ee472a4ded9b")
                .addHeader("sec-ch-ua-mobile", "?0")
                .addHeader("x-ui-request-trace", "47f471f0-129b-4281-830d-ee472a4ded9b")
                .addHeader("user-agent", "Mozilla/5.0 (Windows NT 6.3; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/97.0.4692.71 Safari/537.36")
                .addHeader("content-type", "application/json")
                .addHeader("bnc-location", "CN")
                .addHeader("x-passthrough-token", "eyJhbGciOiJSUzI1NiJ9.eyJpYXQiOjE3ODc4MzkzODIsImlzcyI6Imh0dHBzOi8vYmluYW5jZS5jb20iLCJzdWIiOiJ2YWxpZGF0aW9uX3Rva2VuIiwiZGV2aWNlSWQiOiIwOEIyNDZEOTU3NDM5MTBDOURFNjg2M0E1MkJBQkQ0RSIsImV4cCI6MTc4NzgzOTY4MiwibmJmIjoxNzg3ODM5MzgyfQ.GIVzgwthItmEksPwk0ObYOdAYccZYOrouISMTXXPXZWJg2CurzHyFNQA9uSwo9L34pQppFpRJcVtuTjlOZQBvf8-WP0CzN8JZT2xyWTHHx-tLqrt58UnZRnHb8zWzf-8OPj5BphZP6_U1ROT9_3-SlyU09XZGhaNIuL5D5t_0ME")
                .addHeader("baggage", "sentry-environment=prod,sentry-release=20261102-28d642ec-9927,sentry-public_key=af78a307ddf943f1b2b9d61200bd034b,sentry-trace_id=f98b229203374c44b3f633c7f460150b")
                .addHeader("sentry-trace", "f98b229203374c44b3f633c7f460150b-84acd5f42cc2decd")
                .addHeader("clienttype", "web")
                .addHeader("accept", "*/*")
                .addHeader("origin", "https://www.binance.com")
                .addHeader("sec-fetch-site", "same-origin")
                .addHeader("sec-fetch-mode", "cors")
                .addHeader("sec-fetch-dest", "empty")
                .addHeader("referer", "https://www.binance.com/zh-CN/copy-trading/lead-details/5198922466846524929")
                .addHeader("accept-language", "zh-CN,zh;q=0.9")
                .addHeader("cookie", PrivateConfig.genDan_cookie)
                .build();
        return getS1(request);

    }

    private static String getS1(Request request) throws IOException {
        String s = getResponse(request);
        if (StringUtils.isNotBlank(s)) {
            JSONObject jsonObject = JSON.parseObject(s);
            if ("000000".equals(jsonObject.getString("code"))) {
                return jsonObject.getJSONObject("data").getString("status");
            }
        }
        return "";
    }

    private static String getS(Request request) throws IOException {
        String s = getResponse(request);
        if (StringUtils.isNotBlank(s)) {
            JSONObject jsonObject = JSON.parseObject(s);
            if ("000000".equals(jsonObject.getString("code"))) {
                return jsonObject.getJSONObject("data").getString("availableBalance");
            }
        }
        return "";
    }

    public static String getResponse(Request request) throws IOException {
        try (Response response = PrivateConfig.HTTP_CLIENT.newCall(request).execute()) {
            return response.body().string();
        }
    }



}
