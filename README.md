# Android WebSocket 客户端项目

这是一个简单的 Android 应用，可以通过 WebSocket 接收 Python 后端发送的指令。

IPv4 地址 . . . . . . . . . . . . : 192.168.100.102

## 项目结构

```
├── app/                          # Android 应用代码
│   ├── build.gradle             # 应用级 Gradle 配置
│   ├── src/main/
│   │   ├── AndroidManifest.xml  # 应用清单文件
│   │   ├── java/com/example/websocketclient/
│   │   │   ├── MainActivity.java      # 主界面
│   │   │   └── WebSocketClient.java   # WebSocket 客户端
│   │   └── res/
│   │       ├── layout/
│   │       │   └── activity_main.xml  # 界面布局
│   │       └── values/
│   │           └── strings.xml        # 字符串资源
├── build.gradle                 # 项目级 Gradle 配置
├── settings.gradle              # Gradle 设置
├── python_server.py             # Python WebSocket 服务器
└── requirements.txt             # Python 依赖

```

## 功能特性

- ✅ WebSocket 实时通信
- ✅ 连接/断开控制
- ✅ 消息日志显示
- ✅ 支持自定义指令处理
- ✅ Toast 消息显示

## 使用步骤

### 1. 安装 Python 依赖

```bash
pip install -r requirements.txt
```

### 2. 启动 Python 服务器

```bash
python python_server.py
```

服务器将在 `0.0.0.0:8765` 上监听。

### 3. 在 Android Studio 中打开项目

1. 打开 Android Studio
2. 选择 "Open an Existing Project"
3. 选择此项目文件夹
4. 等待 Gradle 同步完成

### 4. 运行 Android 应用

1. 连接 Android 设备或启动模拟器
2. 点击 Android Studio 的 "Run" 按钮
3. 应用将安装到设备上

### 5. 连接到服务器

**使用模拟器:**
- 默认地址: `ws://10.0.2.2:8765`
- (10.0.2.2 是模拟器访问主机的特殊地址)

**使用真实设备:**
- 确保设备和电脑在同一网络
- 使用电脑的 IP 地址: `ws://你的电脑IP:8765`
- 查看电脑 IP: `ipconfig` (Windows) 或 `ifconfig` (Mac/Linux)

## 支持的指令

在 Python 服务器控制台输入以下指令:

- `TOAST:你的消息` - 在手机上显示 Toast 消息
- `VIBRATE` - 触发震动 (需要添加震动权限)
- 任何自定义文本 - 将显示在消息日志中

## 示例

启动服务器后，在控制台输入:

```
输入指令 > TOAST:你好，这是来自服务器的消息！
```

手机上将显示一个 Toast 消息。

## 扩展功能

你可以在 `MainActivity.java` 的 `handleCommand()` 方法中添加更多指令处理逻辑:

```java
private void handleCommand(String command) {
    if (command.startsWith("TOAST:")) {
        String message = command.substring(6);
        Toast.makeText(this, message, Toast.LENGTH_LONG).show();
    } else if (command.equals("VIBRATE")) {
        // 添加震动功能
    } else if (command.startsWith("CUSTOM:")) {
        // 添加你的自定义指令
    }
}
```

## 技术栈

- **Android**: Java + OkHttp WebSocket
- **Python**: asyncio + websockets
- **通信协议**: WebSocket

## 注意事项

1. 确保 Android 设备/模拟器能访问运行 Python 服务器的电脑
2. 如果使用真实设备，需要关闭防火墙或开放 8765 端口
3. 应用需要网络权限 (已在 AndroidManifest.xml 中配置)
4. 支持明文流量 (usesCleartextTraffic=true)

## 故障排除

**无法连接:**
- 检查服务器是否正在运行
- 检查 IP 地址是否正确
- 检查防火墙设置
- 模拟器使用 10.0.2.2，真实设备使用电脑实际 IP

**Gradle 同步失败:**
- 确保网络连接正常
- 尝试使用 VPN 或镜像源
- 检查 Android Studio 和 Gradle 版本

## 许可证

MIT License
