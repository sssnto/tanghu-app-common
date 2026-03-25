# 糖护 App 共享模块

糖尿病数字化管理 App 的公共代码库，包含：

- **DTO**: 数据传输对象（BloodGlucoseRecord, UserProfile）
- **API**: Retrofit 接口定义
- **Model**: 通用数据模型

## 模块依赖关系

```
tanghu-app-common (共享)
       ↑
  ┌────┴────┐
  ↓         ↓
tanghu-app-android  tanghu-app-ios
```

## 发布方式

发布到 Maven Central 或私有 Maven 仓库，供 Android/iOS 项目引用。

## 许可证

Proprietary - 糖护科技
