package com.example.shopmohinh.service;

import com.example.shopmohinh.dto.response.BillResponse;
import com.example.shopmohinh.entity.Bill;
import org.springframework.beans.factory.annotation.Value;

import com.example.shopmohinh.dto.request.BillCreateRequest;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import com.example.shopmohinh.entity.enumeration.BillStatus;

@Service
public class PayMomoService {
    @Autowired
    private BillService billService;

    private static final String PARTNER_CODE = "MOMO";
//    private static final String ACCESS_KEY = EnvConfig.get("MOMO_ACCESS_KEY");
//    private static final String SECRET_KEY = EnvConfig.get("MOMO_SECRET_KEY");
//    private static final String REDIRECT_URL = "http://localhost:4200/momo-return/";
//    private static final String IPN_URL = "https://callback.url/notify";
    private static final String REQUEST_TYPE = "payWithMethod";

    @Value("${momo.access-key}")
    private String accessKey;

    @Value("${momo.secret-key}")
    private String secretKey;

    @Value("${momo.redirect-url}")
    private String redirectUrl;

    @Value("${momo.ipn-url}")
    private String ipnUrl;

    public String createPaymentRequest(BillCreateRequest request) {
        BillResponse billResponse = billService.createBill(request);
        try {
            Float amountFloat = billResponse.getTotalMoney();
            BigDecimal amount = BigDecimal.valueOf(amountFloat);
            String amountStr = String.valueOf(amount.longValue());
            Long paymentId = billResponse.getPaymentId();
            String requestId = billResponse.getId().toString();
            String orderId = requestId;
            String orderInfo = "Thanh toán mua hàng tại Figure Shop";
            String extraData = "";

            // Generate raw signature
            String rawSignature = String.format(
                    "accessKey=%s&amount=%s&extraData=%s&ipnUrl=%s&orderId=%s&orderInfo=%s&partnerCode=%s&redirectUrl=%s&requestId=%s&requestType=%s",
                    accessKey, amountStr, extraData, ipnUrl, orderId, orderInfo, PARTNER_CODE, redirectUrl, requestId, REQUEST_TYPE);

            // Sign with HMAC SHA256
            String signature = signHmacSHA256(rawSignature, secretKey);
            System.out.println("Generated Signature: " + signature);

            JSONObject requestBody = new JSONObject();
            requestBody.put("partnerCode", PARTNER_CODE);
            requestBody.put("accessKey", accessKey);
            requestBody.put("requestId", requestId);
            requestBody.put("amount", amount);
            requestBody.put("orderId", orderId);
            requestBody.put("orderInfo", orderInfo);
            requestBody.put("redirectUrl", redirectUrl);
            requestBody.put("ipnUrl", ipnUrl);
            requestBody.put("extraData", extraData);
            requestBody.put("requestType", REQUEST_TYPE);
            requestBody.put("signature", signature);
            requestBody.put("lang", "en");

            CloseableHttpClient httpClient = HttpClients.createDefault();
            HttpPost httpPost = new HttpPost("https://test-payment.momo.vn/v2/gateway/api/create");
            httpPost.setHeader("Content-Type", "application/json");
            httpPost.setEntity(new StringEntity(requestBody.toString(), StandardCharsets.UTF_8));

            try (CloseableHttpResponse response = httpClient.execute(httpPost)) {
                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(response.getEntity().getContent(), StandardCharsets.UTF_8));
                StringBuilder result = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    result.append(line);
                }
                System.out.println("Response from MoMo: " + result.toString());
                return result.toString();
            }
        } catch (Exception e) {
            e.printStackTrace();
            return "{\"error\": \"Failed to create payment request: " + e.getMessage() + "\"}";
        }
    }

    // HMAC SHA256 signing method
    private static String signHmacSHA256(String data, String key) throws Exception {
        Mac hmacSHA256 = Mac.getInstance("HmacSHA256");
        SecretKeySpec secretKey = new SecretKeySpec(key.getBytes(StandardCharsets.UTF_8), "HmacSHA256");
        hmacSHA256.init(secretKey);
        byte[] hash = hmacSHA256.doFinal(data.getBytes(StandardCharsets.UTF_8));
        StringBuilder hexString = new StringBuilder();
        for (byte b : hash) {
            String hex = Integer.toHexString(0xff & b);
            if (hex.length() == 1)
                hexString.append('0');
            hexString.append(hex);
        }
        return hexString.toString();
    }

    public String checkPaymentStatus(String orderId) {
        try {
            // Generate requestId
            String requestId = orderId;
            // Generate raw signature for the status check
            String rawSignature = String.format(
                    "accessKey=%s&orderId=%s&partnerCode=%s&requestId=%s",
                    accessKey, orderId, PARTNER_CODE, requestId);

            // Sign with HMAC SHA256
            String signature = signHmacSHA256(rawSignature, secretKey);
            System.out.println("Generated Signature for Status Check: " + signature);

            // Prepare request body
            JSONObject requestBody = new JSONObject();
            requestBody.put("partnerCode", PARTNER_CODE);
            requestBody.put("accessKey", accessKey);
            requestBody.put("requestId", requestId);
            requestBody.put("orderId", orderId);
            requestBody.put("signature", signature);
            requestBody.put("lang", "en");

            CloseableHttpClient httpClient = HttpClients.createDefault();
            HttpPost httpPost = new HttpPost("https://test-payment.momo.vn/v2/gateway/api/query");
            httpPost.setHeader("Content-Type", "application/json");
            httpPost.setEntity(new StringEntity(requestBody.toString(), StandardCharsets.UTF_8));

            try (CloseableHttpResponse response = httpClient.execute(httpPost)) {
                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(response.getEntity().getContent(), StandardCharsets.UTF_8));
                StringBuilder result = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    result.append(line);
                }
                System.out.println("Response from MoMo (Status Check): " + result.toString());
                return updatePaymentStatus(result.toString(), orderId);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return "{\"error\": \"Failed to check payment status: " + e.getMessage() + "\"}";
        }
    }

    private String updatePaymentStatus(String momoResponse, String orderId) throws JSONException {
        JSONObject responseJson = new JSONObject(momoResponse);
        int resultCode = responseJson.getInt("resultCode");
        String message = responseJson.getString("message");

        Long id = Long.parseLong(orderId);

        // 0 = Thành công, các mã khác = thất bại
        if (resultCode == 0) {
            // Cập nhật đơn hàng
            billService.updateBillStatus(id, BillStatus.WAITING_FOR_CONFIRMATION.getValue());
            return "{\"status\":\"success\",\"orderId\":\"" + orderId + "\"}";
        } else {
            billService.updateBillStatus(id, BillStatus.CANCELED.getValue());
            return "{\"status\":\"fail\", \"orderId\":\"" + orderId + "\", \"message\":\"" + message + "\"}";
        }
    }


}
