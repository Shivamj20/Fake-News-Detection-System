package fakeNewsDetection.controller;

import jakarta.servlet.http.*;
import fakeNewsDetection.model.NewsClassifier;
import fakeNewsDetection.model.DBManager;
import org.json.JSONObject;

import java.io.*;
import java.util.stream.Collectors;

public class NewsController extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        BufferedReader reader = req.getReader();
        String body = reader.lines().collect(Collectors.joining());
        JSONObject input = new JSONObject(body);
        String headline = input.getString("headline");

        boolean isFake = NewsClassifier.isFake(headline);
        DBManager.logResult(headline, isFake);

        JSONObject output = new JSONObject();
        output.put("isFake", isFake);
        res.setContentType("application/json");
        res.getWriter().write(output.toString());
    }
}
