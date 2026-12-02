package com;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import okhttp3.*;
import org.apache.commons.lang.StringUtils;
import org.springframework.util.CollectionUtils;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

public class 分红 {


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
        Map<String, BigDecimal> 客户Map = new HashMap<>();

        //以下是大资金返润
        客户Map.put("福小运", new BigDecimal("0.2"));
        客户Map.put("Sunpillar", new BigDecimal("0.2"));
        客户Map.put("执行_", new BigDecimal("0.5"));
        客户Map.put("从小有个千萬梦", new BigDecimal("0.2"));
        客户Map.put("MygoSoyorinlove", new BigDecimal("0.2"));
        客户Map.put("Tom-007", new BigDecimal("0.2"));
        客户Map.put("kaguri", new BigDecimal("0.2"));
        客户Map.put("这不是巧了", new BigDecimal("0.2"));
        客户Map.put("888hao88888888", new BigDecimal("0.2"));
        客户Map.put("维生素0401", new BigDecimal("0.2"));
        客户Map.put("溺水", new BigDecimal("0.2"));
        客户Map.put("Kasumiiii", new BigDecimal("0.2"));
        客户Map.put("AwaKeQAQ", new BigDecimal("0.2"));
        客户Map.put("拽驴", new BigDecimal("0.1"));
        客户Map.put("泪水打湿拼好饭", new BigDecimal("0.1"));
//        客户Map.put("Jaya An", new BigDecimal("0.15"));//返自己0.15


        //以下是plus转星辰
        客户Map.put("-无敌老狗-", new BigDecimal("1"));//只返星辰
        客户Map.put("屋嘎龙男孩", new BigDecimal("1"));
        客户Map.put("10u上1w", new BigDecimal("1"));

        //以下是推荐朋友（如果也在大客户名单里，记得改变系数）
        客户Map.put("User-f5f95", new BigDecimal("0.2"));
        客户Map.put("月月", new BigDecimal("0.2"));
        客户Map.put("唐伯虎點蠟燭", new BigDecimal("0.2"));
        客户Map.put("Tamala Hanzl qPIQ", new BigDecimal("0.2"));
        客户Map.put("内马尔分尔", new BigDecimal("0.2"));
        客户Map.put("fewiyuu", new BigDecimal("0.2"));
        客户Map.put("我想发财啊求求了", new BigDecimal("0.2"));
//        客户Map.put("Jaya An", new BigDecimal("1"));//返推荐人0.2
        客户Map.put("山鼎资本", new BigDecimal("0.2"));
        客户Map.put("Galaxy 银河", new BigDecimal("0.5"));

        //以下是推广人（如果也在大客户名单里，记得改变系数）
        客户Map.put("星辰的辰", new BigDecimal("0.2"));
        客户Map.put("乙台台", new BigDecimal("0.2"));
        客户Map.put("伟哥玩币", new BigDecimal("0.2"));
        客户Map.put("暹罗企鹅", new BigDecimal("0.2"));
        客户Map.put("雨273", new BigDecimal("0.2"));
        客户Map.put("天堂卫之天狼", new BigDecimal("0.2"));
        客户Map.put("我能一直赚", new BigDecimal("0.2"));
        客户Map.put("hhshb", new BigDecimal("0.5"));


        //以下是第一周饭润
        客户Map.put("AA韩立币圈修炼中", new BigDecimal("1"));
        客户Map.put("德泷", new BigDecimal("1"));

        //以下是中奖
        客户Map.put("Kasumiiii", new BigDecimal("1"));

        //以下是投资人返润
//        客户Map.put("哨兵", new BigDecimal("1"));
//        客户Map.put("0xNan", new BigDecimal("1"));
//        客户Map.put("PulseQuant - 脈衝量化", new BigDecimal("1"));

//        带单账号 d = new 带单账号("5075332206126952449", "熬鹰资本", "8c326c94cdf73830dfd01fcb4725d9e7", "bnc-uuid=ed561181-5803-41e9-953c-61baa37142ab; OptanonAlertBoxClosed=2026-06-26T08:06:54.053Z; BNC_FV_KEY=331c533e7f37a79eb29fa8f4dbfd0a1e3bdd2c27; se_gd=QsEVlVgAWEGVgUGIbDVIgZZV1F1UABXW1ZVZaV0JlNQVQUVNWWYK1; se_gsd=ewAnCidwISU3BiM0NAg1MxAgBQgWBgoYVFhFVVVQW1NWM1NT1; userPreferredCurrency=USD_USD; changeBasisTimeZone=; neo-theme=dark; theme=dark; lang=zh-CN; _uetvid=18e21330713611f19f158961dc5c1393; _gcl_au=1.1.12153872.1790559798.-.-.1795652295.354357806.1795652296.1795652421; g_state={\"i_l\":0,\"i_ll\":1795663395546,\"i_b\":\"0mE4r8XovnyvdALr64ORdE0DfoGaAV0bsbpufb4XTpU\",\"i_e\":{\"enable_itp_optimization\":24},\"i_et\":1795663395546}; currentAccount=; BNC-Location=CN; logined=y; sensorsdata2015jssdkcross=%7B%22distinct_id%22%3A%221052357632%22%2C%22first_id%22%3A%2219fb385ec3b34a-0e5e214a60801b-5c123e18-2073600-19fb385ec3c79%22%2C%22props%22%3A%7B%22%24latest_traffic_source_type%22%3A%22%E7%9B%B4%E6%8E%A5%E6%B5%81%E9%87%8F%22%2C%22%24latest_search_keyword%22%3A%22%E6%9C%AA%E5%8F%96%E5%88%B0%E5%80%BC_%E7%9B%B4%E6%8E%A5%E6%89%93%E5%BC%80%22%2C%22%24latest_referrer%22%3A%22%22%7D%2C%22identities%22%3A%22eyIkaWRlbnRpdHlfY29va2llX2lkIjoiMTlmYjM4NWVjM2IzNGEtMGU1ZTIxNGE2MDgwMWItNWMxMjNlMTgtMjA3MzYwMC0xOWZiMzg1ZWMzYzc5IiwiJGlkZW50aXR5X2xvZ2luX2lkIjoiMTA1MjM1NzYzMiJ9%22%2C%22history_login_id%22%3A%7B%22name%22%3A%22%24identity_login_id%22%2C%22value%22%3A%221052357632%22%7D%7D; futures-layout=flex-layout; aws-waf-token=208fc38e-165c-4032-8b6f-5401d0bdecc0:AQoAugNp/n/BFQAA:H1vqQu9E4RGL0Y6NoqMF+4X15OKbGIPJSPZrN0rBNb/qW9/bYtXuZqW/sDLseOnVmbWTtqGStg01k7mLAz2PqqrMpf4UJUXo1tuydzcr7WMUTf92t4xNEdWYgmHmmxN6xpzdoVykU6ixMG4MDHPv7cZWyKkSvAaJzb2jdd4j2k7k0atRU0ws99GMteHUIsxfM5wQVuW949Xbv80VYmM1ZEGGhaW1N6Vk6O6LyV57gfoSk0nOLNNinseiP8yhzSqqBifXhVCrVZWpZbZKHmbqNncHzjzaKNmj3mNq7rHGQb5u1r9Kh1Vw2Xkdp0FE/VT8w6TBrUKQeGbQ8/rFEt8Lro0+um88cg==; BNC_FV_KEY_T=101-Qar8LNS7k6Kqpm6a1sj67PMbyv4sTxGt6wH%2FTXDswJ%2BZbBhgeHOT5G1YDFE%2BrgsmJ8k%2BHxzveKZEtlhpRB5KSA%3D%3D-bJg44qYeAIQLll1bvX2Ksg%3D%3D-9c; BNC_FV_KEY_EXPIRE=1796063506249; _ga_3WP50LGEEC=GS2.1.s1796041906$o210$g1$t1796041917$j49$l0$h0; _ga=GA1.1.1230848962.1782461244; cr00=2E008EE34198078C4E39C8E6B8DCD589; d1og=web.1052357632.75835A12CE5F0130783918F9A1D545AC; r2o1=web.1052357632.161F6477383D911B15A0ACEF6D163EC4; f30l=web.1052357632.3422A767DBDFF292EE62B32AAA1F99A6; p20t=web.1052357632.A7CBCE92A16FCEC80E261B3816F291AF; OptanonConsent=isGpcEnabled=0&datestamp=Wed+Dec+02+2026+10%3A34%3A34+GMT%2B0800+(%E4%B8%AD%E5%9B%BD%E6%A0%87%E5%87%86%E6%97%B6%E9%97%B4)&version=202604.2.0&browserGpcFlag=0&isDntEnabled=0&isIABGlobal=false&hosts=&consentId=c9622c8a-404d-4ebc-bbab-8c446aca86db&interactionCount=1&isAnonUser=1&prevHadToken=0&landingPath=NotLandingPage&groups=C0001%3A1%2CC0003%3A1%2CC0004%3A1%2CC0002%3A1&fclco=&lastConsentTs=1782461214&intType=1&crTime=1782461216002&geolocation=JP%3B13&AwaitingReconsent=false");
//        带单账号 d = new 带单账号("5078006013030982144", "熬鹰资本1.5", "8c326c94cdf73830dfd01fcb4725d9e7", "bnc-uuid=ed561181-5803-41e9-953c-61baa37142ab; OptanonAlertBoxClosed=2026-06-26T08:06:54.053Z; BNC_FV_KEY=331c533e7f37a79eb29fa8f4dbfd0a1e3bdd2c27; se_gd=QsEVlVgAWEGVgUGIbDVIgZZV1F1UABXW1ZVZaV0JlNQVQUVNWWYK1; se_gsd=ewAnCidwISU3BiM0NAg1MxAgBQgWBgoYVFhFVVVQW1NWM1NT1; userPreferredCurrency=USD_USD; changeBasisTimeZone=; neo-theme=dark; theme=dark; lang=zh-CN; _uetvid=18e21330713611f19f158961dc5c1393; _gcl_au=1.1.12153872.1790559798.-.-.1795652295.354357806.1795652296.1795652421; g_state={\"i_l\":0,\"i_ll\":1795663395546,\"i_b\":\"0mE4r8XovnyvdALr64ORdE0DfoGaAV0bsbpufb4XTpU\",\"i_e\":{\"enable_itp_optimization\":24},\"i_et\":1795663395546}; currentAccount=; BNC-Location=CN; logined=y; sensorsdata2015jssdkcross=%7B%22distinct_id%22%3A%221052357632%22%2C%22first_id%22%3A%2219fb385ec3b34a-0e5e214a60801b-5c123e18-2073600-19fb385ec3c79%22%2C%22props%22%3A%7B%22%24latest_traffic_source_type%22%3A%22%E7%9B%B4%E6%8E%A5%E6%B5%81%E9%87%8F%22%2C%22%24latest_search_keyword%22%3A%22%E6%9C%AA%E5%8F%96%E5%88%B0%E5%80%BC_%E7%9B%B4%E6%8E%A5%E6%89%93%E5%BC%80%22%2C%22%24latest_referrer%22%3A%22%22%7D%2C%22identities%22%3A%22eyIkaWRlbnRpdHlfY29va2llX2lkIjoiMTlmYjM4NWVjM2IzNGEtMGU1ZTIxNGE2MDgwMWItNWMxMjNlMTgtMjA3MzYwMC0xOWZiMzg1ZWMzYzc5IiwiJGlkZW50aXR5X2xvZ2luX2lkIjoiMTA1MjM1NzYzMiJ9%22%2C%22history_login_id%22%3A%7B%22name%22%3A%22%24identity_login_id%22%2C%22value%22%3A%221052357632%22%7D%7D; futures-layout=flex-layout; aws-waf-token=208fc38e-165c-4032-8b6f-5401d0bdecc0:AQoAugNp/n/BFQAA:H1vqQu9E4RGL0Y6NoqMF+4X15OKbGIPJSPZrN0rBNb/qW9/bYtXuZqW/sDLseOnVmbWTtqGStg01k7mLAz2PqqrMpf4UJUXo1tuydzcr7WMUTf92t4xNEdWYgmHmmxN6xpzdoVykU6ixMG4MDHPv7cZWyKkSvAaJzb2jdd4j2k7k0atRU0ws99GMteHUIsxfM5wQVuW949Xbv80VYmM1ZEGGhaW1N6Vk6O6LyV57gfoSk0nOLNNinseiP8yhzSqqBifXhVCrVZWpZbZKHmbqNncHzjzaKNmj3mNq7rHGQb5u1r9Kh1Vw2Xkdp0FE/VT8w6TBrUKQeGbQ8/rFEt8Lro0+um88cg==; BNC_FV_KEY_T=101-Qar8LNS7k6Kqpm6a1sj67PMbyv4sTxGt6wH%2FTXDswJ%2BZbBhgeHOT5G1YDFE%2BrgsmJ8k%2BHxzveKZEtlhpRB5KSA%3D%3D-bJg44qYeAIQLll1bvX2Ksg%3D%3D-9c; BNC_FV_KEY_EXPIRE=1796063506249; _ga_3WP50LGEEC=GS2.1.s1796041906$o210$g1$t1796041917$j49$l0$h0; _ga=GA1.1.1230848962.1782461244; cr00=2E008EE34198078C4E39C8E6B8DCD589; d1og=web.1052357632.75835A12CE5F0130783918F9A1D545AC; r2o1=web.1052357632.161F6477383D911B15A0ACEF6D163EC4; f30l=web.1052357632.3422A767DBDFF292EE62B32AAA1F99A6; p20t=web.1052357632.A7CBCE92A16FCEC80E261B3816F291AF; OptanonConsent=isGpcEnabled=0&datestamp=Wed+Dec+02+2026+10%3A34%3A34+GMT%2B0800+(%E4%B8%AD%E5%9B%BD%E6%A0%87%E5%87%86%E6%97%B6%E9%97%B4)&version=202604.2.0&browserGpcFlag=0&isDntEnabled=0&isIABGlobal=false&hosts=&consentId=c9622c8a-404d-4ebc-bbab-8c446aca86db&interactionCount=1&isAnonUser=1&prevHadToken=0&landingPath=NotLandingPage&groups=C0001%3A1%2CC0003%3A1%2CC0004%3A1%2CC0002%3A1&fclco=&lastConsentTs=1782461214&intType=1&crTime=1782461216002&geolocation=JP%3B13&AwaitingReconsent=false");
//        带单账号 d = new 带单账号("5211511405777367297", "熬鹰资本1.2", "5fa8e5921bb1872a6ea59c8a22168e23", "bnc-uuid=e82ccd39-0fdc-4ada-87e2-b095f538878b; BNC_FV_KEY=33f769b90381a57588be01f893bc3d923cb78e9d; se_gd=wYaWhRl1VTRGFQVhaChdgZZEACBQTBSUFoTdcW0RlNQVQDFNWWwV1; se_gsd=WgMgKyNhMDAmDVM1NQwxFToEEAALAwMaWF5BVVRWW1NWDVNT1; OptanonAlertBoxClosed=2026-06-28T03:48:36.764Z; BNC-Location=CN; changeBasisTimeZone=; userPreferredCurrency=USD_USD; lang=zh-CN; _uetvid=faeec3c072e411f1b7e9b3c0c2ee32dd; _gcl_au=1.1.103804712.1790561114.-.-.1794312456.2104887331.1795652625.1795652640; futures-layout=flex-layout; _gid=GA1.2.764411616.1795920517; aws-waf-token=208fc38e-165c-4032-8b6f-5401d0bdecc0:AQoAt3hqMIj1IwAA:Gc320uQwwCaALi2uoQspmOQue38i1kmuVbPjYFpD024uain+yYZmJ0NC8zbLv6gFVjm3UoBXFyPte+3YzvAJ5nf80LGndlodE2p2V0l1tTONT9lUSocQQPSLlWvE5vfKesZxxX+1Brw5Vl+FvZfkQyd9IWZRK0sUlKK7Z5PlKiCZTodWBqajYvH3QmjfmCQMnm+k0WhpmeKAcZSokLIja0xUi+Y1WxhvA9dtE72Gg6pd8vb8PJ7690anqnBJOSMpmarQ+WcyfR5e1aAlRoJjL68wj6sdkPnZ+r3cOVQnUtMMd150Tbv5/RwqlHvTl9iwkCmALiS8jWgXs1T1Kv/c1a16LQYtzw==; g_state={\"i_l\":0,\"i_ll\":1795922809845,\"i_b\":\"sZM5gvwZS2qk5yxqQE0hnyC7RJzFBXt0WYUOJ9LToP4\",\"i_e\":{\"enable_itp_optimization\":24},\"i_et\":1795922809845}; r20t=web.1255074828.D500C58CC9C149B8D1D7EEBC6900ECD9; r30t=1; cr00=509C26B3C4DCFADBCFAEC4CDE4261625; d1og=web.1255074828.B104DFE5C713D87991CCDBE963569123; r2o1=web.1255074828.6161A3CF7CAC4B7F2207CDDF7B897830; f30l=web.1255074828.350F671F7F9EB7598738F89B34484501; currentAccount=; logined=y; sensorsdata2015jssdkcross=%7B%22distinct_id%22%3A%221255074828%22%2C%22first_id%22%3A%2219f02ec6fda152-0d9aa74ba4228e-5c123e18-2073600-19f02ec6fdb34e%22%2C%22props%22%3A%7B%22%24latest_traffic_source_type%22%3A%22%E7%9B%B4%E6%8E%A5%E6%B5%81%E9%87%8F%22%2C%22%24latest_search_keyword%22%3A%22%E6%9C%AA%E5%8F%96%E5%88%B0%E5%80%BC_%E7%9B%B4%E6%8E%A5%E6%89%93%E5%BC%80%22%2C%22%24latest_referrer%22%3A%22%22%7D%2C%22identities%22%3A%22eyIkaWRlbnRpdHlfY29va2llX2lkIjoiMTlmMDJlYzZmZGExNTItMGQ5YWE3NGJhNDIyOGUtNWMxMjNlMTgtMjA3MzYwMC0xOWYwMmVjNmZkYjM0ZSIsIiRpZGVudGl0eV9sb2dpbl9pZCI6IjEyNTUwNzQ4MjgifQ%3D%3D%22%2C%22history_login_id%22%3A%7B%22name%22%3A%22%24identity_login_id%22%2C%22value%22%3A%221255074828%22%7D%7D; theme=dark; p20t=web.1255074828.10A49F1AD5237FF106492FC91B980463; BNC_FV_KEY_T=101-5UJyn2LnkMhF%2Fp91B5SX369bdKlo61s6cMUL2kEHKdjttuhEU3SGd3Jzdiggk45xmailMjJ7q7jbBEzyiqCO9Q%3D%3D-YJ05PzJ5PKEZglg9G2Qe3g%3D%3D-db; BNC_FV_KEY_EXPIRE=1796063566816; _ga_3WP50LGEEC=GS2.1.s1796041967$o90$g0$t1796041967$j60$l0$h0; _ga=GA1.2.2041619439.1782618518; _gat_UA-162512367-1=1; OptanonConsent=isGpcEnabled=0&datestamp=Mon+Nov+30+2026+20%3A32%3A48+GMT%2B0800+(%E4%B8%AD%E5%9B%BD%E6%A0%87%E5%87%86%E6%97%B6%E9%97%B4)&version=202604.2.0&browserGpcFlag=0&isDntEnabled=0&isIABGlobal=false&hosts=&consentId=9db340ba-444c-42bf-bcca-4f602ad257ee&interactionCount=2&isAnonUser=1&prevHadToken=0&landingPath=NotLandingPage&groups=C0001%3A1%2CC0003%3A1%2CC0004%3A1%2CC0002%3A1&crTime=1782618517519&AwaitingReconsent=false&fclco=&lastConsentTs=1782618516&intType=1&geolocation=JP%3B13");
//        带单账号 d = new 带单账号("5320040139967597056", "熬鹰资本1.8", "5fa8e5921bb1872a6ea59c8a22168e23", "bnc-uuid=e82ccd39-0fdc-4ada-87e2-b095f538878b; BNC_FV_KEY=33f769b90381a57588be01f893bc3d923cb78e9d; se_gd=wYaWhRl1VTRGFQVhaChdgZZEACBQTBSUFoTdcW0RlNQVQDFNWWwV1; se_gsd=WgMgKyNhMDAmDVM1NQwxFToEEAALAwMaWF5BVVRWW1NWDVNT1; OptanonAlertBoxClosed=2026-06-28T03:48:36.764Z; BNC-Location=CN; changeBasisTimeZone=; userPreferredCurrency=USD_USD; lang=zh-CN; _uetvid=faeec3c072e411f1b7e9b3c0c2ee32dd; _gcl_au=1.1.103804712.1790561114.-.-.1794312456.2104887331.1795652625.1795652640; futures-layout=flex-layout; _gid=GA1.2.764411616.1795920517; aws-waf-token=208fc38e-165c-4032-8b6f-5401d0bdecc0:AQoAt3hqMIj1IwAA:Gc320uQwwCaALi2uoQspmOQue38i1kmuVbPjYFpD024uain+yYZmJ0NC8zbLv6gFVjm3UoBXFyPte+3YzvAJ5nf80LGndlodE2p2V0l1tTONT9lUSocQQPSLlWvE5vfKesZxxX+1Brw5Vl+FvZfkQyd9IWZRK0sUlKK7Z5PlKiCZTodWBqajYvH3QmjfmCQMnm+k0WhpmeKAcZSokLIja0xUi+Y1WxhvA9dtE72Gg6pd8vb8PJ7690anqnBJOSMpmarQ+WcyfR5e1aAlRoJjL68wj6sdkPnZ+r3cOVQnUtMMd150Tbv5/RwqlHvTl9iwkCmALiS8jWgXs1T1Kv/c1a16LQYtzw==; g_state={\"i_l\":0,\"i_ll\":1795922809845,\"i_b\":\"sZM5gvwZS2qk5yxqQE0hnyC7RJzFBXt0WYUOJ9LToP4\",\"i_e\":{\"enable_itp_optimization\":24},\"i_et\":1795922809845}; r20t=web.1255074828.D500C58CC9C149B8D1D7EEBC6900ECD9; r30t=1; cr00=509C26B3C4DCFADBCFAEC4CDE4261625; d1og=web.1255074828.B104DFE5C713D87991CCDBE963569123; r2o1=web.1255074828.6161A3CF7CAC4B7F2207CDDF7B897830; f30l=web.1255074828.350F671F7F9EB7598738F89B34484501; currentAccount=; logined=y; sensorsdata2015jssdkcross=%7B%22distinct_id%22%3A%221255074828%22%2C%22first_id%22%3A%2219f02ec6fda152-0d9aa74ba4228e-5c123e18-2073600-19f02ec6fdb34e%22%2C%22props%22%3A%7B%22%24latest_traffic_source_type%22%3A%22%E7%9B%B4%E6%8E%A5%E6%B5%81%E9%87%8F%22%2C%22%24latest_search_keyword%22%3A%22%E6%9C%AA%E5%8F%96%E5%88%B0%E5%80%BC_%E7%9B%B4%E6%8E%A5%E6%89%93%E5%BC%80%22%2C%22%24latest_referrer%22%3A%22%22%7D%2C%22identities%22%3A%22eyIkaWRlbnRpdHlfY29va2llX2lkIjoiMTlmMDJlYzZmZGExNTItMGQ5YWE3NGJhNDIyOGUtNWMxMjNlMTgtMjA3MzYwMC0xOWYwMmVjNmZkYjM0ZSIsIiRpZGVudGl0eV9sb2dpbl9pZCI6IjEyNTUwNzQ4MjgifQ%3D%3D%22%2C%22history_login_id%22%3A%7B%22name%22%3A%22%24identity_login_id%22%2C%22value%22%3A%221255074828%22%7D%7D; theme=dark; p20t=web.1255074828.10A49F1AD5237FF106492FC91B980463; BNC_FV_KEY_T=101-5UJyn2LnkMhF%2Fp91B5SX369bdKlo61s6cMUL2kEHKdjttuhEU3SGd3Jzdiggk45xmailMjJ7q7jbBEzyiqCO9Q%3D%3D-YJ05PzJ5PKEZglg9G2Qe3g%3D%3D-db; BNC_FV_KEY_EXPIRE=1796063566816; _ga_3WP50LGEEC=GS2.1.s1796041967$o90$g0$t1796041967$j60$l0$h0; _ga=GA1.2.2041619439.1782618518; _gat_UA-162512367-1=1; OptanonConsent=isGpcEnabled=0&datestamp=Mon+Nov+30+2026+20%3A32%3A48+GMT%2B0800+(%E4%B8%AD%E5%9B%BD%E6%A0%87%E5%87%86%E6%97%B6%E9%97%B4)&version=202604.2.0&browserGpcFlag=0&isDntEnabled=0&isIABGlobal=false&hosts=&consentId=9db340ba-444c-42bf-bcca-4f602ad257ee&interactionCount=2&isAnonUser=1&prevHadToken=0&landingPath=NotLandingPage&groups=C0001%3A1%2CC0003%3A1%2CC0004%3A1%2CC0002%3A1&crTime=1782618517519&AwaitingReconsent=false&fclco=&lastConsentTs=1782618516&intType=1&geolocation=JP%3B13");
        带单账号 d = new 带单账号("4892870556182209281", "公域-星辰", "fa92a7520c1de81062d4366613eedf54", "bnc-uuid=1e34f244-8e54-4b6d-8b0e-4b823daffe5b; se_gd=hFbEwWloDAbAB4bdVCAtgZZDxXFMABVU1AeVfVU5lNQVQBVNWWMd1; se_gsd=VjQgL0ZVJQAgDQ0nJxM0CiUHUgYNBgIPVlRGVVZVW1NWJFNT1; OptanonAlertBoxClosed=2026-06-29T02:29:02.926Z; changeBasisTimeZone=; futures-layout=pro; userPreferredCurrency=USD_USD; _gcl_au=1.1.1839843897.1790559222; lang=zh-CN; BNC_FV_KEY=33a2b9253fb3a32e98cc0d1797ec7488d7396a73; currentAccount=; BNC-Location=CN; _uetvid=5beb27a0736211f18710d1f1f63ed495; aws-waf-token=b4563fbd-848b-40c2-92fc-934ded5af4ea:AQoAvLBpzA5UNgAA:YA+v1uMGleKvVNJavC1yFhTPiLKiRuPh3CFltH5qdIteZ45ehCExv3sPtI61cVB211PaSpUb0cJuqRrTfelLqgrIOslln9Ry89ZDSfoNAK2rjG6ru2G8PgC+kxZTYXe/gKdwR+ZRTWY82K87th8I3+2Oy+Tqhv1Q50UiztXV5ZhPV2SuJsOHVHujtl+C2DrEgEPqr0mtThmzLbtq2e3CRL33e4s4u4s4FHMhU3FRuxG3MIp1Y6Gn4k5SjxTBCRBhPHdj3Z4qAHJe1i6EMyN7zoKxVE0sQLHFi9UBwaatEdEgnRB+6KEwCmgCUFtsyKe3o1CYJ+dgngaexu9fcRoWnr/8bkvVrw==; _gid=GA1.2.1750023389.1795920273; g_state={\"i_l\":0,\"i_ll\":1795949545596,\"i_b\":\"f215eMlC/j1LeU32QfBTrfFtFRV+/gGucsnFl/JUYe8\",\"i_e\":{\"enable_itp_optimization\":24},\"i_et\":1795949545596}; r20t=web.1193259156.FACDEC52231975906A73FB6EFF3DBA24; r30t=1; cr00=D4E9661340118832D6FC47AE3A866E49; d1og=web.1193259156.2B72895C11A20418749975161A2E9399; r2o1=web.1193259156.427D46C3B91E664AE14B4558423701A4; f30l=web.1193259156.5506D91AEE92A854A1763602FC3081B2; logined=y; sensorsdata2015jssdkcross=%7B%22distinct_id%22%3A%221193259156%22%2C%22first_id%22%3A%2219f030f4c5d113-03335728ce3464e-5c123e18-921600-19f030f4c5e6dd%22%2C%22props%22%3A%7B%22%24latest_traffic_source_type%22%3A%22%E7%9B%B4%E6%8E%A5%E6%B5%81%E9%87%8F%22%2C%22%24latest_search_keyword%22%3A%22%E6%9C%AA%E5%8F%96%E5%88%B0%E5%80%BC_%E7%9B%B4%E6%8E%A5%E6%89%93%E5%BC%80%22%2C%22%24latest_referrer%22%3A%22%22%7D%2C%22identities%22%3A%22eyIkaWRlbnRpdHlfY29va2llX2lkIjoiMTlmMDMwZjRjNWQxMTMtMDMzMzU3MjhjZTM0NjRlLTVjMTIzZTE4LTkyMTYwMC0xOWYwMzBmNGM1ZTZkZCIsIiRpZGVudGl0eV9sb2dpbl9pZCI6IjExOTMyNTkxNTYifQ%3D%3D%22%2C%22history_login_id%22%3A%7B%22name%22%3A%22%24identity_login_id%22%2C%22value%22%3A%221193259156%22%7D%7D; theme=dark; p20t=web.1193259156.F6A0417648E98E1D648C5803A29F7568; _ga=GA1.2.531584620.1782700144; se_sd=1kPV1UFpXGLA1YQBTDwIgZZVwBRcEEVVlIPRQVUZ1dUUQGVNWWIC1; BNC_FV_KEY_T=101-%2FOn8JGNPTaxEDHFNLATJ7we96WsriM5NuVIckctkUj6rVhIpZ5WKgNFjY2F%2B5Gb8y03ia5v%2BW1Hyhe9NFGyR%2Fw%3D%3D-9t1RL3ivk6vuabrXlKPARQ%3D%3D-a3; BNC_FV_KEY_EXPIRE=1796049774978; OptanonConsent=isGpcEnabled=0&datestamp=Mon+Nov+30+2026+16%3A43%3A00+GMT%2B0800+(%E4%B8%AD%E5%9B%BD%E6%A0%87%E5%87%86%E6%97%B6%E9%97%B4)&version=202604.2.0&browserGpcFlag=0&isDntEnabled=0&isIABGlobal=false&hosts=&consentId=de433a9d-63c4-4c84-8063-1fc127a3ad3e&interactionCount=2&isAnonUser=1&prevHadToken=0&landingPath=NotLandingPage&groups=C0001%3A1%2CC0003%3A1%2CC0004%3A1%2CC0002%3A1&crTime=1782700144551&AwaitingReconsent=false&fclco=&lastConsentTs=1782700142&intType=1&geolocation=JP%3B13; _ga_3WP50LGEEC=GS2.1.s1796028215$o104$g0$t1796028215$j60$l0$h0");
//        带单账号 d = new 带单账号("5189348793350152448", "渊", "9cfd5d91109c083dc201c2b71c5e2db6", "bnc-uuid=d8882fdd-e0b6-4a71-ba85-db488e12eddb; OptanonAlertBoxClosed=2026-06-26T08:30:11.617Z; BNC_FV_KEY=336046d73adea7e2a74c4fa65289974b2ccdc776; se_gd=g5XBwRwsSRPDhYAIFGFkgZZCgXAQTBWU1ECVeWkNlNQVQVlNWW5R1; se_gsd=eyQkBSt2NjIlFhEwIBMxBVY9CAdXBgQIWVlFVVZUW1NWI1NT1; changeBasisTimeZone=; lang=zh-CN; userPreferredCurrency=USD_USD; g_state={\"i_l\":0,\"i_ll\":1795922511828,\"i_b\":\"kWSioMPUDVOH/wYxW/kQMSpGxLStacy4SLtSeAZYxh0\",\"i_e\":{\"enable_itp_optimization\":24},\"i_et\":1795922511828}; r20t=web.1252617051.1C99D148A520537E661A44BB81DD543D; r30t=1; cr00=D3446F617F42F39E651BF2781ED07462; d1og=web.1252617051.0C965D3F3BBA4EE2E7EFB5F41E47A3DF; r2o1=web.1252617051.28E687CE4D93458AD56042BB23964246; f30l=web.1252617051.D89A446DA55E9B0B70569B7058540435; currentAccount=; BNC-Location=; logined=y; sensorsdata2015jssdkcross=%7B%22distinct_id%22%3A%221252617051%22%2C%22first_id%22%3A%2219f030d3277363-0c9867f1f40f738-5c123e18-921600-19f030d32782cc%22%2C%22props%22%3A%7B%22%24latest_traffic_source_type%22%3A%22%E7%9B%B4%E6%8E%A5%E6%B5%81%E9%87%8F%22%2C%22%24latest_search_keyword%22%3A%22%E6%9C%AA%E5%8F%96%E5%88%B0%E5%80%BC_%E7%9B%B4%E6%8E%A5%E6%89%93%E5%BC%80%22%2C%22%24latest_referrer%22%3A%22%22%7D%2C%22identities%22%3A%22eyIkaWRlbnRpdHlfY29va2llX2lkIjoiMTlmMDMwZDMyNzczNjMtMGM5ODY3ZjFmNDBmNzM4LTVjMTIzZTE4LTkyMTYwMC0xOWYwMzBkMzI3ODJjYyIsIiRpZGVudGl0eV9sb2dpbl9pZCI6IjEyNTI2MTcwNTEifQ%3D%3D%22%2C%22history_login_id%22%3A%7B%22name%22%3A%22%24identity_login_id%22%2C%22value%22%3A%221252617051%22%7D%7D; aws-waf-token=208fc38e-165c-4032-8b6f-5401d0bdecc0:AQoAg6lqMyX7RQAA:mBM/5yiimmv84mqb/BdpqCD0910n7cmP/GEOyYIbhrgjFSPfa8yu0EuBO5cEQtG9vUQR310DpCURmRjLI1YSsKuee+YEUxFGy5HB5Xc+9QEOWQCUV+A6AfmAr4nm6V94kiThFfVu7PWMSFRQKswwQyIS5zfr9Zl0w156HgJb2WFBnHMx7TGfTBYYAl2jhDhU79yc8E8miJL620B9an9uuvjy1VG9kzdEQSqJCkgwAwsZNofWrDe1McQj0+N3dd7dn/rPTxPSNOwtm6BighUtj/jmZ5bnmXwiCEDuvl8ldNle0rwCCwR6nZ2G6u2HeWznXhwKugh2gOrAg1b7DOiu/anAHJEcEg==; theme=dark; p20t=web.1252617051.2E100FABB578DD5FA216122E771D5613; BNC_FV_KEY_T=101-cCoTjzcIzC7FpJEFHeUJ2jrxw9u8hXEz8WE7ohSvBd80zAvEpuG2GsRVnvieyvSu3W%2BK%2FfWrTWidX4KTzeTmrQ%3D%3D-rJSBswA00i3tq1HpvKTqbQ%3D%3D-36; BNC_FV_KEY_EXPIRE=1796063713504; OptanonConsent=isGpcEnabled=0&datestamp=Mon+Nov+30+2026+20%3A35%3A15+GMT%2B0800+(%E4%B8%AD%E5%9B%BD%E6%A0%87%E5%87%86%E6%97%B6%E9%97%B4)&version=202604.2.0&browserGpcFlag=0&isDntEnabled=0&isIABGlobal=false&hosts=&consentId=2a4adce1-c7a5-451e-b655-01190519e863&interactionCount=1&isAnonUser=1&prevHadToken=0&landingPath=NotLandingPage&groups=C0001%3A1%2CC0003%3A0%2CC0004%3A0%2CC0002%3A0&fclco=&lastConsentTs=1782462611&intType=5&crTime=1782462613440&geolocation=JP%3B13&AwaitingReconsent=false");
        //
//        带单账号 d = new 带单账号("5250289069775337729", "Bran", "d41d8cd98f00b204e9800998ecf8427e", "bnc-uuid=69a46f46-f8a9-4b0f-a74f-6d91f223d32b; OptanonAlertBoxClosed=2026-09-26T02:53:00.503Z; BNC_FV_KEY=33380b9b79eba0b0aa5c1f3fbfaeb0bdcdbb6b97; se_gd=hJaAlRxkLAIExcS0UVwogZZAhFAQXBTU1JWZZWkB1FXWgUVNWWEN1; se_gsd=Ajc1FRFkJSskGQkvIwgxCikEVwgGBAIUWVpAWlVTWlFRElNT1; lang=zh-CN; userPreferredCurrency=USD_USD; changeBasisTimeZone=; futures-layout=flex-layout; _gcl_au=1.1.2015998282.1790391258.-.-.1790900151.237985981.1790900151.1790900151; r20t=web.1281469830.E0905680124AF8CC2D720A0F8685E25F; currentAccount=; logined=y; BNC-Location=CN; sensorsdata2015jssdkcross=%7B%22distinct_id%22%3A%221281469830%22%2C%22first_id%22%3A%221a0dba1547781a-0481b880aacea04-5c123e18-2073600-1a0dba1547882f%22%2C%22props%22%3A%7B%22%24latest_traffic_source_type%22%3A%22%E7%9B%B4%E6%8E%A5%E6%B5%81%E9%87%8F%22%2C%22%24latest_search_keyword%22%3A%22%E6%9C%AA%E5%8F%96%E5%88%B0%E5%80%BC_%E7%9B%B4%E6%8E%A5%E6%89%93%E5%BC%80%22%2C%22%24latest_referrer%22%3A%22%22%7D%2C%22identities%22%3A%22eyIkaWRlbnRpdHlfY29va2llX2lkIjoiMWEwZGJhMTU0Nzc4MWEtMDQ4MWI4ODBhYWNlYTA0LTVjMTIzZTE4LTIwNzM2MDAtMWEwZGJhMTU0Nzg4MmYiLCIkaWRlbnRpdHlfbG9naW5faWQiOiIxMjgxNDY5ODMwIn0%3D%22%2C%22history_login_id%22%3A%7B%22name%22%3A%22%24identity_login_id%22%2C%22value%22%3A%221281469830%22%7D%7D; _uetvid=92d70100b95511f19ae33d9dc09c7790; aws-waf-token=353f8069-2f36-49c5-b917-ac0d14e024e2:EQoArhxqHuwvdwAA:Gvpuoc5N8T0TiuUDLiWc5ESthRnOnd0J6sR+95ADfvxs26Gc3hgTjeLS2d9T4zEJyiacoBqizQEGT1ruTj3cNyYcB/M5FUqR2Z+P01V25kgiGBZQpexUy5tSZRP4gsOE2I73zyTOC0vtw3iZl0xhgPHvoB5PNdNXAzZpK2EXqOzUVw0onsc81IX+jpMrmoJvh0WAxfbjpcoiA/pt91R4hfgLc+3XDOJMPgnwcU+8xc62bH9P8KKw4b7uCFl596R+g1Gtm1wbkw69t0f4O02X40Kgrvru4MJRFg==; _gid=GA1.2.1550965518.1793587601; theme=dark; BNC_FV_KEY_T=101-rfcwaE5ea8WuOaNAJG6WWwr6htmSDIdJ%2F97lJOK2kCgVJpnJcbW5maN4ZonIzmtVwqie2kOJKmcJdhgIkZBxWw%3D%3D-hO8m8D96CpqMDYEyJOagPg%3D%3D-1d; BNC_FV_KEY_EXPIRE=1793646159633; OptanonConsent=isGpcEnabled=0&datestamp=Mon+Nov+02+2026+21%3A02%3A41+GMT%2B0800+(%E4%B8%AD%E5%9B%BD%E6%A0%87%E5%87%86%E6%97%B6%E9%97%B4)&version=202604.2.0&browserGpcFlag=0&isDntEnabled=0&isIABGlobal=false&hosts=&consentId=36194027-842e-474d-9cc3-c0207d6c75dd&interactionCount=1&isAnonUser=1&prevHadToken=0&landingPath=NotLandingPage&groups=C0001%3A1%2CC0003%3A1%2CC0004%3A1%2CC0002%3A1&fclco=&lastConsentTs=1790391180&intType=1&crTime=1790391181274&geolocation=JP%3B13&AwaitingReconsent=false; g_state={\"i_l\":0,\"i_ll\":1793624562587,\"i_b\":\"oA5ffOjrgMcXxL2ynminTaFu0JQ/W0cIMsGp6iY1cxI\",\"i_e\":{\"enable_itp_optimization\":24},\"i_et\":1793624562587}; _gat_UA-162512367-1=1; _ga_3WP50LGEEC=GS2.1.s1793624562$o18$g0$t1793624562$j60$l0$h0; _ga=GA1.1.494635668.1790391184");
//        带单账号 d = new 带单账号("5086488055220053761", "意钦公域", "f576d3f86aa54bc4d8026b2ac78c0e01", "bnc-uuid=1e34f244-8e54-4b6d-8b0e-4b823daffe5b; BNC_FV_KEY=332d7bde643fa6af9a59d9fb8abf8c7618c59f41; se_gd=hFbEwWloDAbAB4bdVCAtgZZDxXFMABVU1AeVfVU5lNQVQBVNWWMd1; se_gsd=VjQgL0ZVJQAgDQ0nJxM0CiUHUgYNBgIPVlRGVVZVW1NWJFNT1; BNC-Location=CN; OptanonAlertBoxClosed=2026-06-29T02:29:02.926Z; changeBasisTimeZone=; futures-layout=pro; userPreferredCurrency=USD_USD; _gcl_au=1.1.1839843897.1790559222; lang=zh-CN; _uetvid=5beb27a0736211f18710d1f1f63ed495; BNC_FV_KEY_T=101-LQZNTkrA9UaFFCPCf9S%2Fpc6IGq92NUj4CvL0cA257oLVXoGn067VsA6JpJ1uMUdEptqlUb%2F7ePajsSdvJV3rXA%3D%3D-69QkGh9gA2xU%2FfVTONkSgA%3D%3D-f0; BNC_FV_KEY_EXPIRE=1793004813017; _gid=GA1.2.868228840.1792983216; g_state={\"i_l\":0,\"i_ll\":1792983234893,\"i_b\":\"lbVe0BsIXDvW39w5TmxNs4z3BW+ihDCbTy/cWmhx8rc\",\"i_e\":{\"enable_itp_optimization\":24},\"i_et\":1792983234893}; aws-waf-token=f6b1adec-ac7a-4ebc-bc2b-515551f5f014:AQoAtKFr0kuvOQAA:7MoTYCuDbF2AHq3H08r+LjPTx2x0H/V24JT/aphq5f8O0nnfn+X2Ps1yNzoEzJ5JXhFsQZ9qrDLupllsUhUK4teb7SqyG5K1SuLFbm2sKJCz/OeyPlXIHX2vHyHFwK9R5d0hM9LT6g6+YNu1+bGD2uXTjno1bHmPGiKdllr+KhhPTIyY6YN0Dp5jGRLcx68pudgngVjpITPspWQo3IclT5zEUcZpTUQ7NE2eQ/xHLOeWw7b6cDmF87FD09AiJO/zWxROzKM7Cgr1xtoXHp2LtcQ3JkdCa3nPMXCGJAKcSlSRBIiEjMb1+LzX9r0SrfrckArK+wwIpl2GNrxxxbxM00s=; r20t=web.1193259156.D38CD1407B416A2DE74ED418EA3F6FEA; r30t=1; cr00=82BF50EB1F0079487AF56AD75A542744; d1og=web.1193259156.6131F999C79B4F3A9C9BE868A5126A4B; r2o1=web.1193259156.3C46EA83175D403A2A2CBA59D29741B7; f30l=web.1193259156.FAED5B8B1F67C35F0D5E114DF668CE68; currentAccount=; logined=y; sensorsdata2015jssdkcross=%7B%22distinct_id%22%3A%221193259156%22%2C%22first_id%22%3A%2219f030f4c5d113-03335728ce3464e-5c123e18-921600-19f030f4c5e6dd%22%2C%22props%22%3A%7B%22%24latest_traffic_source_type%22%3A%22%E7%9B%B4%E6%8E%A5%E6%B5%81%E9%87%8F%22%2C%22%24latest_search_keyword%22%3A%22%E6%9C%AA%E5%8F%96%E5%88%B0%E5%80%BC_%E7%9B%B4%E6%8E%A5%E6%89%93%E5%BC%80%22%2C%22%24latest_referrer%22%3A%22%22%7D%2C%22identities%22%3A%22eyIkaWRlbnRpdHlfY29va2llX2lkIjoiMTlmMDMwZjRjNWQxMTMtMDMzMzU3MjhjZTM0NjRlLTVjMTIzZTE4LTkyMTYwMC0xOWYwMzBmNGM1ZTZkZCIsIiRpZGVudGl0eV9sb2dpbl9pZCI6IjExOTMyNTkxNTYifQ%3D%3D%22%2C%22history_login_id%22%3A%7B%22name%22%3A%22%24identity_login_id%22%2C%22value%22%3A%221193259156%22%7D%7D; _ga=GA1.1.531584620.1782700144; _ga_3WP50LGEEC=GS2.1.s1792983215$o73$g1$t1792983967$j27$l0$h0; theme=dark; OptanonConsent=isGpcEnabled=0&datestamp=Mon+Oct+26+2026+20%3A44%3A24+GMT%2B0800+(%E4%B8%AD%E5%9B%BD%E6%A0%87%E5%87%86%E6%97%B6%E9%97%B4)&version=202604.2.0&browserGpcFlag=0&isDntEnabled=0&isIABGlobal=false&hosts=&consentId=de433a9d-63c4-4c84-8063-1fc127a3ad3e&interactionCount=2&isAnonUser=1&prevHadToken=0&landingPath=NotLandingPage&groups=C0001%3A1%2CC0003%3A1%2CC0004%3A1%2CC0002%3A1&crTime=1782700144551&AwaitingReconsent=false&fclco=&lastConsentTs=1782700142&intType=1&geolocation=JP%3B13");
//        带单账号 d = new 带单账号("4577970699563577857", "风火公域-风火", "af555861a7b5a4d7bb6d35fbe522845c", "bnc-uuid=b283926a-cc01-4019-9413-0a4797a681ab; se_gd=lcGVgBhsATbFRwCAPFxsgZZAhCgAaBXVVUFRdVU5lNQVQB1NWWwJ1; se_gsd=czIlPwV0MAAnCREiNAMhDgAiElAFDwoJVlREVVdXW1NWHVNT1; BNC_FV_KEY=33346763535facb6869b0be721d5249536f862b8; OptanonAlertBoxClosed=2026-06-26T08:59:05.611Z; BNC-Location=CN; changeBasisTimeZone=; userPreferredCurrency=USD_USD; futures-layout=pro; _gcl_au=1.1.414185508.1790559636; g_state={\"i_l\":0,\"i_ll\":1791806211048,\"i_b\":\"nyO9SAhvaDA8hUUI690D8hDrqtVe49RV5F5CM/oXYOM\",\"i_e\":{\"enable_itp_optimization\":24},\"i_et\":1791806211048}; r30t=1; currentAccount=; lang=zh-CN; logined=y; sensorsdata2015jssdkcross=%7B%22distinct_id%22%3A%221022341272%22%2C%22first_id%22%3A%2219f031ba0fd2f0-04e49beaee172d4-5c123e18-921600-19f031ba0fe3e3%22%2C%22props%22%3A%7B%22%24latest_traffic_source_type%22%3A%22%E7%9B%B4%E6%8E%A5%E6%B5%81%E9%87%8F%22%2C%22%24latest_search_keyword%22%3A%22%E6%9C%AA%E5%8F%96%E5%88%B0%E5%80%BC_%E7%9B%B4%E6%8E%A5%E6%89%93%E5%BC%80%22%2C%22%24latest_referrer%22%3A%22%22%7D%2C%22identities%22%3A%22eyIkaWRlbnRpdHlfY29va2llX2lkIjoiMTlmMDMxYmEwZmQyZjAtMDRlNDliZWFlZTE3MmQ0LTVjMTIzZTE4LTkyMTYwMC0xOWYwMzFiYTBmZTNlMyIsIiRpZGVudGl0eV9sb2dpbl9pZCI6IjEwMjIzNDEyNzIifQ%3D%3D%22%2C%22history_login_id%22%3A%7B%22name%22%3A%22%24identity_login_id%22%2C%22value%22%3A%221022341272%22%7D%7D; _uetvid=6c7780f0716611f1af9801d4366e1e89; aws-waf-token=8b4a60b1-2875-4683-a166-7e8ee4130875:BgoAdzVp02xPIAAA:ecCs8meeQdAf5CSh7qVEcFKHb7z2Qb9t0MyxU2V8Gplh1sG84SzLbtQOF3AiU5FY3C5eAHtQtGSeywbfN5LD9RoEsBlf3760HEAWULyWpwf/Mn4wcwJ+w1ilNhRlAmlAV+kuu9bTEHExqMnHk1At0Kj6VuUaZh2dp+s92etjLOD23URYeOsEBnj9TilinL7W3xp1Jd6HrdQs/gAenrllm8ud93ycPAUccFxp9iNSJJqUn7UMsXfmyudWuTkT9UHr3sM6PefmMbYqzIbc+OmScIw2WEcsC+0SJ6ox2vZuYcY0m0EG7ZvmTTF3v6c=; r20t=web.1022341272.B8C8EC64A8CEAA7A30D02F6D163FC5C3; cr00=1E7ACD9822325AD66A6B084EEA883059; d1og=web.1022341272.DF7C8A8154637F17073505335D1B5F39; r2o1=web.1022341272.3BE4A895438B788E05B7D738EE203777; f30l=web.1022341272.8F5B740EED8246FAAF115430B7B77CB4; p20t=web.1022341272.C7706DC2D6563F927428FBF4D4009F80; _gid=GA1.2.1019633633.1792373798; theme=dark; OptanonConsent=isGpcEnabled=0&datestamp=Mon+Oct+19+2026+21%3A03%3A55+GMT%2B0800+(%E4%B8%AD%E5%9B%BD%E6%A0%87%E5%87%86%E6%97%B6%E9%97%B4)&version=202604.2.0&browserGpcFlag=0&isDntEnabled=0&isIABGlobal=false&hosts=&consentId=0b5fd487-2eb9-4742-8b4f-bfefdbfde5ad&interactionCount=2&isAnonUser=1&prevHadToken=0&landingPath=NotLandingPage&groups=C0001%3A1%2CC0003%3A1%2CC0004%3A1%2CC0002%3A1&AwaitingReconsent=false&fclco=&lastConsentTs=1782464345&intType=1&crTime=1782464347257&geolocation=JP%3B13; BNC_FV_KEY_T=101-P6vwZ2oUWymIa9rJkMVb6fN9O7tLXIy5UDcNcI3gc6Yq6oKTW2GOGTETg%2FQ7aacKkwAFDhlC1k%2FeVM8v5sReRA%3D%3D-EmRht%2FL0nbgqNRdm6HSCYA%3D%3D-76; BNC_FV_KEY_EXPIRE=1792436638062; _gat_UA-162512367-1=1; _ga_3WP50LGEEC=GS2.1.s1792415039$o47$g1$t1792415043$j56$l0$h0; _ga=GA1.1.111781793.1782464404");
//        带单账号 d = new 带单账号("", "1年10倍", "b2949dc311d96b870a5e01c1c407e345", "bnc-uuid=c07628a8-bd1b-4871-b6e2-101572dcedcb; OptanonAlertBoxClosed=2026-09-26T02:44:17.300Z; BNC_FV_KEY=330715b94f9faf8fb400594ab7dea8f89475d53d; se_gd=BURCFBwQWAaVR1RhVElVgZZAQHVNQBUW1YDdeW0d1FXWgEFNWWwG1; se_gsd=WjQmP0NlJQM3FjM0ISIhIDY3BAFSBgoNWF1EWlRUWlFRCVNT1; lang=zh-CN; changeBasisTimeZone=; futures-layout=pro; _gcl_au=1.1.268270087.1790390775.-.-.1790830733.918436097.1790830733.1790907971; g_state={\"i_l\":0,\"i_ll\":1791710664719,\"i_b\":\"sSVQFlCa9qCH54GGud+BI28TJrrpD0YzwzvWeYtS/PI\",\"i_e\":{\"enable_itp_optimization\":24},\"i_et\":1791710664719}; r30t=1; BNC-Location=CN; sensorsdata2015jssdkcross=%7B%22distinct_id%22%3A%221281469396%22%2C%22first_id%22%3A%221a0db995a475c5-0f65fa859562d1-5c123e18-2073600-1a0db995a487b8%22%2C%22props%22%3A%7B%22%24latest_traffic_source_type%22%3A%22%E7%9B%B4%E6%8E%A5%E6%B5%81%E9%87%8F%22%2C%22%24latest_search_keyword%22%3A%22%E6%9C%AA%E5%8F%96%E5%88%B0%E5%80%BC_%E7%9B%B4%E6%8E%A5%E6%89%93%E5%BC%80%22%2C%22%24latest_referrer%22%3A%22%22%7D%2C%22identities%22%3A%22eyIkaWRlbnRpdHlfY29va2llX2lkIjoiMWEwZGI5OTVhNDc1YzUtMGY2NWZhODU5NTYyZDEtNWMxMjNlMTgtMjA3MzYwMC0xYTBkYjk5NWE0ODdiOCIsIiRpZGVudGl0eV9sb2dpbl9pZCI6IjEyODE0NjkzOTYifQ%3D%3D%22%2C%22history_login_id%22%3A%7B%22name%22%3A%22%24identity_login_id%22%2C%22value%22%3A%221281469396%22%7D%7D; _uetvid=72078f40b95411f1b455ab0eb3de4eb8; aws-waf-token=1188bb21-3743-4ca8-8a61-bf19fa7460c0:AQoApH5p0bVrDgAA:0OVSdzP7SDV3ME5+hqdnrAriocgKTUu9XXmz4DDzpVUth57OCAuyB9SPif3YZ0nRv3WtNP3p3Gg6T/5632L1/kna7NyO+aepFBmV9OeOGtvZcUZGQTizK4S9n3wnWNlPLtKByKGc8VF0cooDK/yJa5/UxgLHUslenqmllKIUJd2dncC3UkCgtogNZdhK7RO/83wVNcCWdBaTLJYX7QNkBmCYRuQtekNk6HpQAp51WGQX9se4B23IB1t8PdfiGrGkAEgxLM+1MoCihYDl2BW1tp8w+hIY0j8/Ep4=; r20t=web.1281469396.3E962CF7A824AD9C12F7DA2C69E11254; cr00=23DA0A78CFC27B78D0EE9FD4ADF0D6DF; d1og=web.1281469396.A0BD6B71EDFAC84B712345E5525B19D7; r2o1=web.1281469396.FA8F398ECF59E96956D59F75BD21CEBB; f30l=web.1281469396.60F1058B2C42746AAC3E7500FC8227C9; p20t=web.1281469396.04893EB37B1A3516DF4EF007FF8762FB; _gid=GA1.2.187610578.1792373701; theme=dark; OptanonConsent=isGpcEnabled=0&datestamp=Mon+Oct+19+2026+21%3A10%3A31+GMT%2B0800+(%E4%B8%AD%E5%9B%BD%E6%A0%87%E5%87%86%E6%97%B6%E9%97%B4)&version=202604.2.0&browserGpcFlag=0&isDntEnabled=0&isIABGlobal=false&hosts=&consentId=1ed1f7e7-9f20-4c53-ae33-d9007fd67869&interactionCount=1&isAnonUser=1&prevHadToken=0&landingPath=NotLandingPage&groups=C0001%3A1%2CC0003%3A1%2CC0004%3A1%2CC0002%3A1&fclco=&lastConsentTs=1790390657&intType=1&crTime=1790390660521&geolocation=JP%3B13&AwaitingReconsent=false; _ga_3WP50LGEEC=GS2.1.s1792415434$o19$g0$t1792415434$j60$l0$h0; _ga=GA1.2.901133434.1790390667; _gat_UA-162512367-1=1; BNC_FV_KEY_T=101-GRZ8ep04wgJln%2BxDKVIZMlKNpZVb8B4PhTC%2FTltiNOWoToKEr9bUrovbbLKmuYPiSx2%2FbYqsumIGQVHwMxI6zg%3D%3D-0N%2Bz2BV%2FPgP%2BdBZUsqzrxg%3D%3D-88; BNC_FV_KEY_EXPIRE=1792437049945");
//        带单账号 d = new 带单账号("5250289069775337729", "Bran Brandon同频", "7ba330f26134a0320613c556e40c38ba", "bnc-uuid=69a46f46-f8a9-4b0f-a74f-6d91f223d32b; g_state={\"i_l\":0,\"i_ll\":1790391179506,\"i_b\":\"VY1w+U7eMP6EbFwexG4d2mC+IKEpAOfoSzS0XUPeahM\",\"i_e\":{\"enable_itp_optimization\":24},\"i_et\":1790391179506}; OptanonAlertBoxClosed=2026-09-26T02:53:00.503Z; BNC_FV_KEY=33380b9b79eba0b0aa5c1f3fbfaeb0bdcdbb6b97; se_gd=hJaAlRxkLAIExcS0UVwogZZAhFAQXBTU1JWZZWkB1FXWgUVNWWEN1; se_gsd=Ajc1FRFkJSskGQkvIwgxCikEVwgGBAIUWVpAWlVTWlFRElNT1; r30t=1; lang=zh-CN; sensorsdata2015jssdkcross=%7B%22distinct_id%22%3A%221281469830%22%2C%22first_id%22%3A%221a0dba1547781a-0481b880aacea04-5c123e18-2073600-1a0dba1547882f%22%2C%22props%22%3A%7B%22%24latest_traffic_source_type%22%3A%22%E7%9B%B4%E6%8E%A5%E6%B5%81%E9%87%8F%22%2C%22%24latest_search_keyword%22%3A%22%E6%9C%AA%E5%8F%96%E5%88%B0%E5%80%BC_%E7%9B%B4%E6%8E%A5%E6%89%93%E5%BC%80%22%2C%22%24latest_referrer%22%3A%22%22%7D%2C%22identities%22%3A%22eyIkaWRlbnRpdHlfY29va2llX2lkIjoiMWEwZGJhMTU0Nzc4MWEtMDQ4MWI4ODBhYWNlYTA0LTVjMTIzZTE4LTIwNzM2MDAtMWEwZGJhMTU0Nzg4MmYiLCIkaWRlbnRpdHlfbG9naW5faWQiOiIxMjgxNDY5ODMwIn0%3D%22%2C%22history_login_id%22%3A%7B%22name%22%3A%22%24identity_login_id%22%2C%22value%22%3A%221281469830%22%7D%7D; userPreferredCurrency=USD_USD; changeBasisTimeZone=; futures-layout=flex-layout; _gcl_au=1.1.2015998282.1790391258.-.-.1790900151.237985981.1790900151.1790900151; aws-waf-token=43c1627c-ddb8-4add-8e9a-544797f5a84c:AQoAt1Bp+dOOFwAA:Qx+iyuz9fzmF8EnrGeBSKmn4HFRjMNCjNW/M7Vu30cKsb05mzF5xvtZGSbC8Hk/PoaHHm//aHMAY0Pgauyg4D8Ou9qkB1wEWiltXvsykJqQ0o+dtgSnhaZEkXk3Z6QSPeXdxwrEUQdgMqlWjrnsdPrJxtzghFAfzMDvivnRNnLsTp80EEdLqr9tjk6DOG1cGuGE4Ta6ZhKQBiXRj6ILt0720/MR5HhHj5a25dK7yHigGT5xhl2vLiqCwt9AsoGYqwb8H2fY0AxZyqWfTXx6HzD4+JSgJPwLFRg==; _gid=GA1.2.503824350.1791170993; theme=dark; BNC_FV_KEY_EXPIRE=1791269279824; BNC_FV_KEY_T=101-c93G8QLmpp6D5lZOzxOy0MnVXi1FPbPCa41dxn9DQ2hQfFhKpgOu6%2BhHmJQ5UC3l%2Bisa7urN4C7A4Zh146euxQ%3D%3D-DZFY2dobGcZJoXCP6KmbUQ%3D%3D-4c; _gat_UA-162512367-1=1; r20t=web.1281469830.06C5B242BD362F4A4A0FE34DE8A8D910; cr00=81FC6D8DE169E3C4BD6CA8C9196CE259; d1og=web.1281469830.2245CB87116656D049A39211E4E7B3FA; r2o1=web.1281469830.265A68EDEB3789C799C2CF4BAA927482; f30l=web.1281469830.C67D683124C17FF67EDA615355D0A419; p20t=web.1281469830.59440F7CFC3BB0552344C6E996285606; _ga_3WP50LGEEC=GS2.1.s1791247680$o5$g1$t1791247733$j7$l0$h0; _ga=GA1.1.494635668.1790391184; OptanonConsent=isGpcEnabled=0&datestamp=Tue+Oct+06+2026+08%3A48%3A54+GMT%2B0800+(%E4%B8%AD%E5%9B%BD%E6%A0%87%E5%87%86%E6%97%B6%E9%97%B4)&version=202604.2.0&browserGpcFlag=0&isDntEnabled=0&isIABGlobal=false&hosts=&consentId=36194027-842e-474d-9cc3-c0207d6c75dd&interactionCount=1&isAnonUser=1&prevHadToken=0&landingPath=NotLandingPage&groups=C0001%3A1%2CC0003%3A1%2CC0004%3A1%2CC0002%3A1&fclco=&lastConsentTs=1790391180&intType=1&crTime=1790391181274&geolocation=JP%3B13&AwaitingReconsent=false; _uetsid=42b54840c06d11f1bbec09f8207380d6; _uetvid=92d70100b95511f19ae33d9dc09c7790");
//        带单账号 d = new 带单账号("5004754260218990081", "仓王", "", "");
//        带单账号 d = new 带单账号("5084159823592983552", "Eenis", "", "");
//        带单账号 d = new 带单账号("5105441994801342464", "Money私域-money", "", "");





        JSONArray jsonArray = new JSONArray();
        System.out.println("下面是：" + d.getName() + "的分润");
        for (int i = 1; i < 6; i++) {
            JSONArray temp = sendPOST(1, d.getCookie(), d.getToken(), i, d.getId());
            if (CollectionUtils.isEmpty(temp)) {
                break;
            } else {
                jsonArray.addAll(temp);
            }
            Thread.sleep(5000);
        }
        String startTime = "2026-11-23 12:00:00";
        String endDime = "2026-11-30 09:00:00";
        Long startTimeLong = zhuanHuan(startTime);
        Long endTimeLong = zhuanHuan(endDime);
        for (Object o : jsonArray) {
            JSONObject jsonObject = (JSONObject) o;
            Long timeFen = jsonObject.getLong("time");
            if (timeFen >= startTimeLong && timeFen <= endTimeLong) {
                String nickname = jsonObject.getString("nickname");
                if (客户Map.containsKey(nickname)) {
                    BigDecimal qian = jsonObject.getBigDecimal("sharedAmount").multiply(客户Map.get(nickname)).setScale(1, BigDecimal.ROUND_DOWN);
                    System.out.println(nickname + ":" + qian);
                }
            }
        }

    }

    public static JSONArray sendPOST(int daiLi, String cookie, String token, int pageNumber, String portfolioId) throws IOException {
        Response response;
        if (daiLi == 1) {
            OkHttpClient client = new OkHttpClient().newBuilder()
                    .build();
            MediaType mediaType = MediaType.parse("application/json");
            RequestBody body = RequestBody.create(mediaType, "{\"pageNumber\":"+ pageNumber + ",\"pageSize\":200,\"portfolioId\":" + portfolioId + "}");
            Request request = new Request.Builder()
                    .url("https://www.binance.com/bapi/futures/v1/private/future/copy-trade/lead-portfolio/profit-shared-history")
                    .method("POST", body)
                    .addHeader("authority", "www.binance.com")
                    .addHeader("sec-ch-ua", "\" Not;A Brand\";v=\"99\", \"Google Chrome\";v=\"97\", \"Chromium\";v=\"97\"")
                    .addHeader("csrftoken", token)
                    .addHeader("bnc-time-zone", "Asia/Shanghai")
                    .addHeader("lang", "zh-CN")
                    .addHeader("device-info", "eyJzY3JlZW5fcmVzb2x1dGlvbiI6IjE5MjAsMTA4MCIsImF2YWlsYWJsZV9zY3JlZW5fcmVzb2x1dGlvbiI6IjE5MjAsMTA0MCIsInN5c3RlbV92ZXJzaW9uIjoiV2luZG93cyA4LjEiLCJicmFuZF9tb2RlbCI6InVua25vd24iLCJzeXN0ZW1fbGFuZyI6InpoLUNOIiwidGltZXpvbmUiOiJHTVQrMDg6MDAiLCJ0aW1lem9uZU9mZnNldCI6LTQ4MCwidXNlcl9hZ2VudCI6Ik1vemlsbGEvNS4wIChXaW5kb3dzIE5UIDYuMzsgV2luNjQ7IHg2NCkgQXBwbGVXZWJLaXQvNTM3LjM2IChLSFRNTCwgbGlrZSBHZWNrbykgQ2hyb21lLzk3LjAuNDY5Mi43MSBTYWZhcmkvNTM3LjM2IiwibGlzdF9wbHVnaW4iOiJQREYgVmlld2VyLENocm9tZSBQREYgVmlld2VyLENocm9taXVtIFBERiBWaWV3ZXIsTWljcm9zb2Z0IEVkZ2UgUERGIFZpZXdlcixXZWJLaXQgYnVpbHQtaW4gUERGIiwiY2FudmFzX2NvZGUiOiJ1bmtub3duIiwid2ViZ2xfdmVuZG9yIjoiR29vZ2xlIEluYy4gKEdvb2dsZSkiLCJ3ZWJnbF9yZW5kZXJlciI6IkFOR0xFIChHb29nbGUsIFZ1bGthbiAxLjIuMCAoU3dpZnRTaGFkZXIgRGV2aWNlIChTdWJ6ZXJvKSAoMHgwMDAwQzBERSkpLCBTd2lmdFNoYWRlciBkcml2ZXItNS4wLjApIiwiYXVkaW8iOiIxMjQuMDQzNDc1Mjc1MTYwNzQiLCJwbGF0Zm9ybSI6IldpbjMyIiwid2ViX3RpbWV6b25lIjoiQXNpYS9TaGFuZ2hhaSIsImRldmljZV9uYW1lIjoiQ2hyb21lIFY5Ny4wLjQ2OTIuNzEgKFdpbmRvd3MpIiwiZmluZ2VycHJpbnQiOiIzMWFiNmVkNjdmNTFhM2EyMzM5MDEwNmZjZmRmYTkwNyIsImRldmljZV9pZCI6IiIsInJlbGF0ZWRfZGV2aWNlX2lkcyI6IiJ9")
                    .addHeader("bnc-uuid", "b283926a-cc01-4019-9413-0a4797a681ab")
                    .addHeader("fvideo-token", "Rbtb9zlqn93PAtJt+S2F4CiwnVqIefwB2aXE0XFq6OFC9wgxNrm2jlr3WdzAKwd1DCj89K7ofYdV5TcMqslzlQ1VZD+NSJmvgVAufKetNAuMZoxad9ZaesLGYj+MmxMueaeGYy7SWkicufGzblTuAE7nXrkxiru5X2/oFdVEvpA4mYhSZ+ZDZHa5g4EFFawCY=45")
                    .addHeader("sec-ch-ua-platform", "\"Windows\"")
                    .addHeader("fvideo-id", "33346763535facb6869b0be721d5249536f862b8")
                    .addHeader("sec-ch-ua-mobile", "?0")
                    .addHeader("x-ui-request-trace", "dfa76664-9fbb-4550-ab69-1e5aca37ef1b")
                    .addHeader("user-agent", "Mozilla/5.0 (Windows NT 6.3; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/97.0.4692.71 Safari/537.36")
                    .addHeader("x-trace-id", "dfa76664-9fbb-4550-ab69-1e5aca37ef1b")
                    .addHeader("bnc-location", "CN")
                    .addHeader("x-passthrough-token", "")
                    .addHeader("content-type", "application/json")
                    .addHeader("bnc-level", "0")
                    .addHeader("clienttype", "web")
                    .addHeader("accept", "*/*")
                    .addHeader("origin", "https://www.binance.com")
                    .addHeader("sec-fetch-site", "same-origin")
                    .addHeader("sec-fetch-mode", "cors")
                    .addHeader("sec-fetch-dest", "empty")
                    .addHeader("referer", "https://www.binance.com/zh-CN/copy-trading/profit-sharing?portfolioId=4577970699563577857")
                    .addHeader("accept-language", "zh-CN,zh;q=0.9")
                    .addHeader("cookie", cookie)
                    .build();
            response = client.newCall(request).execute();
        }else {
            OkHttpClient client = new OkHttpClient().newBuilder()
                    .build();
            MediaType mediaType = MediaType.parse("application/json");
            RequestBody body = RequestBody.create(mediaType, "{\"pageNumber\":"+ pageNumber + ",\"pageSize\":200,\"portfolioId\":" + portfolioId + "}");

            Request request = new Request.Builder()
                    .url("https://www.usnbweb.mobi/bapi/futures/v1/private/future/copy-trade/lead-portfolio/profit-shared-history")
                    .method("POST", body)
                    .addHeader("authority", "www.usnbweb.mobi")
                    .addHeader("sec-ch-ua", "\" Not;A Brand\";v=\"99\", \"Google Chrome\";v=\"97\", \"Chromium\";v=\"97\"")
                    .addHeader("csrftoken", token)
                    .addHeader("bnc-time-zone", "Asia/Shanghai")
                    .addHeader("lang", "zh-CN")
                    .addHeader("device-info", "eyJzY3JlZW5fcmVzb2x1dGlvbiI6IjE5MjAsMTA4MCIsImF2YWlsYWJsZV9zY3JlZW5fcmVzb2x1dGlvbiI6IjE5MjAsMTA0MCIsInN5c3RlbV92ZXJzaW9uIjoiV2luZG93cyA4LjEiLCJicmFuZF9tb2RlbCI6InVua25vd24iLCJzeXN0ZW1fbGFuZyI6InpoLUNOIiwidGltZXpvbmUiOiJHTVQrMDg6MDAiLCJ0aW1lem9uZU9mZnNldCI6LTQ4MCwidXNlcl9hZ2VudCI6Ik1vemlsbGEvNS4wIChXaW5kb3dzIE5UIDYuMzsgV2luNjQ7IHg2NCkgQXBwbGVXZWJLaXQvNTM3LjM2IChLSFRNTCwgbGlrZSBHZWNrbykgQ2hyb21lLzk3LjAuNDY5Mi43MSBTYWZhcmkvNTM3LjM2IiwibGlzdF9wbHVnaW4iOiJQREYgVmlld2VyLENocm9tZSBQREYgVmlld2VyLENocm9taXVtIFBERiBWaWV3ZXIsTWljcm9zb2Z0IEVkZ2UgUERGIFZpZXdlcixXZWJLaXQgYnVpbHQtaW4gUERGIiwiY2FudmFzX2NvZGUiOiJ1bmtub3duIiwid2ViZ2xfdmVuZG9yIjoiR29vZ2xlIEluYy4gKEdvb2dsZSkiLCJ3ZWJnbF9yZW5kZXJlciI6IkFOR0xFIChHb29nbGUsIFZ1bGthbiAxLjIuMCAoU3dpZnRTaGFkZXIgRGV2aWNlIChTdWJ6ZXJvKSAoMHgwMDAwQzBERSkpLCBTd2lmdFNoYWRlciBkcml2ZXItNS4wLjApIiwiYXVkaW8iOiIxMjQuMDQzNDc1Mjc1MTYwNzQiLCJwbGF0Zm9ybSI6IldpbjMyIiwid2ViX3RpbWV6b25lIjoiQXNpYS9TaGFuZ2hhaSIsImRldmljZV9uYW1lIjoiQ2hyb21lIFY5Ny4wLjQ2OTIuNzEgKFdpbmRvd3MpIiwiZmluZ2VycHJpbnQiOiIzMWFiNmVkNjdmNTFhM2EyMzM5MDEwNmZjZmRmYTkwNyIsImRldmljZV9pZCI6IiIsInJlbGF0ZWRfZGV2aWNlX2lkcyI6IiJ9")
                    .addHeader("bnc-uuid", "1831bbfa-0e49-429f-8a7f-48b04fce3c9b")
                    .addHeader("fvideo-token", "PR3ypaeBHlU2fNOETorjVrId+w4BJOsZ1yjJFwvoxd9TjKOm6lsabHYZwLWUvAOaMrgpuZsWjEEDC4jV0ZkGQoiNBgGBQwTCeKodLhtjum1vxFSpGLbWoTae4U+IgdeKq9qJ1wmCOat70TwHj4+vObSukRAqSLCJlrsuOQIcPzJmNG+MDsyj22y5BlaM0Mv2w=57")
                    .addHeader("sec-ch-ua-platform", "\"Windows\"")
                    .addHeader("fvideo-id", "33c0cb12aab4a440ba0e7fde24b420289e7df811")
                    .addHeader("sec-ch-ua-mobile", "?0")
                    .addHeader("x-ui-request-trace", "15a70b88-0ab9-458a-a76a-e9ea4fa4624b")
                    .addHeader("user-agent", "Mozilla/5.0 (Windows NT 6.3; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/97.0.4692.71 Safari/537.36")
                    .addHeader("x-trace-id", "15a70b88-0ab9-458a-a76a-e9ea4fa4624b")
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
                    .addHeader("referer", "https://www.usnbweb.mobi/zh-CN/copy-trading/profit-sharing?portfolioId=4892870556182209281")
                    .addHeader("accept-language", "zh-CN,zh;q=0.9")
                    .addHeader("cookie", cookie)
                    .build();
            response = client.newCall(request).execute();
        }


        String s = response.body().string();
        JSONArray jsonArray = null;
        if (StringUtils.isNotBlank(s)) {
            JSONObject jsonObject = JSON.parseObject(s);
            if ("000000".equals(jsonObject.getString("code"))) {
                jsonArray = jsonObject.getJSONObject("data").getJSONArray("list");

            }
        }
        return jsonArray;
    }

    static long zhuanHuan(String time) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        // 转成时间戳（毫秒）
        LocalDateTime dateTime = LocalDateTime.parse(time, formatter);
        long timestamp = dateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
        return timestamp;
    }


}
