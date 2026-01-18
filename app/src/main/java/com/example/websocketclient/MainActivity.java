package com.example.websocketclient;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private EditText serverUrlInput;
    private Button connectButton;
    private Button disconnectButton;
    private TextView statusText;
    private TextView messageLog;
    private WebSocketClient webSocketClient;
    private Handler mainHandler;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mainHandler = new Handler(Looper.getMainLooper());
        
        serverUrlInput = findViewById(R.id.serverUrlInput);
        connectButton = findViewById(R.id.connectButton);
        disconnectButton = findViewById(R.id.disconnectButton);
        statusText = findViewById(R.id.statusText);
        messageLog = findViewById(R.id.messageLog);

        connectButton.setOnClickListener(v -> connectToServer());
        disconnectButton.setOnClickListener(v -> disconnectFromServer());
    }

    private void connectToServer() {
        String serverUrl = serverUrlInput.getText().toString().trim();
        if (serverUrl.isEmpty()) {
            Toast.makeText(this, "请输入服务器地址", Toast.LENGTH_SHORT).show();
            return;
        }

        webSocketClient = new WebSocketClient(serverUrl, new WebSocketClient.WebSocketListener() {
            @Override
            public void onConnected() {
                mainHandler.post(() -> {
                    statusText.setText("状态: 已连接");
                    connectButton.setEnabled(false);
                    disconnectButton.setEnabled(true);
                    appendLog("✓ 连接成功");
                });
            }

            @Override
            public void onMessage(String message) {
                mainHandler.post(() -> {
                    appendLog("收到消息: " + message);
                    handleCommand(message);
                });
            }

            @Override
            public void onDisconnected() {
                mainHandler.post(() -> {
                    statusText.setText("状态: 已断开");
                    connectButton.setEnabled(true);
                    disconnectButton.setEnabled(false);
                    appendLog("✗ 连接断开");
                });
            }

            @Override
            public void onError(String error) {
                mainHandler.post(() -> {
                    appendLog("错误: " + error);
                    Toast.makeText(MainActivity.this, "错误: " + error, Toast.LENGTH_SHORT).show();
                });
            }
        });

        webSocketClient.connect();
        appendLog("正在连接到 " + serverUrl + "...");
    }

    private void disconnectFromServer() {
        if (webSocketClient != null) {
            webSocketClient.disconnect();
        }
    }

    private void handleCommand(String command) {
        // 处理从服务器接收的指令
        if (command.startsWith("TOAST:")) {
            String message = command.substring(6);
            Toast.makeText(this, message, Toast.LENGTH_LONG).show();
        } else if (command.equals("VIBRATE")) {
            appendLog("执行: 震动");
            // 可以添加震动功能
        } else {
            appendLog("未知指令: " + command);
        }
    }

    private void appendLog(String message) {
        String currentLog = messageLog.getText().toString();
        messageLog.setText(currentLog + "\n" + message);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (webSocketClient != null) {
            webSocketClient.disconnect();
        }
    }
}
