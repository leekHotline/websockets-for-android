#!/usr/bin/env python3
"""
简单的 WebSocket 服务器，用于向 Android 客户端发送指令
"""
import asyncio
import websockets
import json

# 存储所有连接的客户端
connected_clients = set()

async def handle_client(websocket, path):
    """处理客户端连接"""
    print(f"新客户端连接: {websocket.remote_address}")
    connected_clients.add(websocket)
    
    try:
        async for message in websocket:
            print(f"收到消息: {message}")
            # 可以处理客户端发来的消息
            await websocket.send(f"服务器收到: {message}")
    except websockets.exceptions.ConnectionClosed:
        print(f"客户端断开: {websocket.remote_address}")
    finally:
        connected_clients.remove(websocket)

async def send_command_to_all(command):
    """向所有连接的客户端发送指令"""
    if connected_clients:
        await asyncio.gather(
            *[client.send(command) for client in connected_clients],
            return_exceptions=True
        )
        print(f"已发送指令到 {len(connected_clients)} 个客户端: {command}")
    else:
        print("没有连接的客户端")

async def command_input():
    """从控制台读取指令并发送"""
    print("\n可用指令:")
    print("  TOAST:你的消息 - 在手机上显示Toast消息")
    print("  VIBRATE - 触发震动")
    print("  quit - 退出服务器\n")
    
    loop = asyncio.get_event_loop()
    while True:
        # 在异步环境中读取输入
        command = await loop.run_in_executor(None, input, "输入指令 > ")
        
        if command.lower() == 'quit':
            print("正在关闭服务器...")
            break
        
        if command.strip():
            await send_command_to_all(command)

async def main():
    """启动 WebSocket 服务器"""
    print("启动 WebSocket 服务器...")
    print("监听地址: 0.0.0.0:8765")
    print("Android 模拟器连接地址: ws://10.0.2.2:8765")
    print("真实设备连接地址: ws://你的电脑IP:8765\n")
    
    # 启动 WebSocket 服务器
    server = await websockets.serve(handle_client, "0.0.0.0", 8765)
    
    # 启动命令输入协程
    try:
        await command_input()
    except KeyboardInterrupt:
        print("\n收到中断信号，正在关闭...")
    finally:
        server.close()
        await server.wait_closed()

if __name__ == "__main__":
    asyncio.run(main())
