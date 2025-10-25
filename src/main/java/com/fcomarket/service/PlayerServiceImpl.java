package com.fcomarket.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fcomarket.constant.ResponseConstant.Code;
import com.fcomarket.constant.ResponseConstant.Message;
import com.fcomarket.dto.response.EtlPlayerApiResponse;
import com.fcomarket.dto.response.Response;
import com.fcomarket.entity.Player;
import com.fcomarket.repository.PlayerRepository;
import com.fcomarket.service.interfaces.PlayerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class PlayerServiceImpl implements PlayerService {

    private final PlayerRepository playerRepository;
    private final ObjectMapper objectMapper;

    @Override
    public Response<Object> insertPlayers(List<Player> players) {
        try {

            playerRepository.saveAll(players);

            return Response.success();

        } catch (Exception e) {
            log.error("insertPlayers exception", e);
            return Response.error(Code.SERVICE_ERROR, Message.SERVICE_ERROR);
        }
    }

    @Override
    public Response<Object> etlPlayers(String season) {
        WebDriver driver = null;
        try {
            driver = createChromeDriver();
            JavascriptExecutor js = (JavascriptExecutor) driver;
            
            driver.get("https://vn.fifaaddict.com");
            Thread.sleep(800);
            
            injectResponseInterceptor(js);
            
            js.executeScript("document.querySelector(\"input[name='season'][value='" + season + "']\").click();");
            Thread.sleep(300);
            
            js.executeScript("document.querySelector('button.btn-submit').click();");
            Thread.sleep(2500);
            
            String apiResponse = (String) js.executeScript("return window.capturedResponse;");
            if (apiResponse != null && !apiResponse.isEmpty()) {
                EtlPlayerApiResponse response = objectMapper.readValue(apiResponse, EtlPlayerApiResponse.class);
                playerRepository.saveAll(response.getDb());
                log.info("Saved {} players to database", response.getDb().size());
            } else {
                log.warn("No API response captured");
            }
            
            return Response.success();
            
        } catch (Exception e) {
            log.error("etlPlayers exception", e);
            return Response.error(Code.SERVICE_ERROR, Message.SERVICE_ERROR);
        } finally {
            if (driver != null) {
                driver.quit();
            }
        }
    }
    
    private WebDriver createChromeDriver() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-dev-shm-usage", "--no-sandbox", "--disable-extensions", "--log-level=3");
        options.setExperimentalOption("useAutomationExtension", false);
        return new ChromeDriver(options);
    }
    
    private void injectResponseInterceptor(JavascriptExecutor js) {
        js.executeScript(
            "window.capturedResponse = null;" +
            "const originalFetch = window.fetch;" +
            "window.fetch = function(...args) {" +
            "  return originalFetch.apply(this, args).then(response => {" +
            "    if (args[0].includes('api2')) {" +
            "      response.clone().text().then(text => window.capturedResponse = text);" +
            "    }" +
            "    return response;" +
            "  });" +
            "};" +
            "const originalSend = XMLHttpRequest.prototype.send;" +
            "XMLHttpRequest.prototype.send = function() {" +
            "  this.addEventListener('readystatechange', function() {" +
            "    if (this.readyState === 4 && this.responseURL.includes('api2')) {" +
            "      window.capturedResponse = this.responseText;" +
            "    }" +
            "  });" +
            "  return originalSend.apply(this, arguments);" +
            "};"
        );
    }

}
