# Scala3 Either 示例

## 简介

展示 Scala 3 中 Either 的用法，用于表示两种互斥的结果，常用于错误处理。

## 基本原理

Either 有两个类型参数：`Either[A, B]`。通常：
- `Left[A]`: 表示错误或失败
- `Right[B]`: 表示成功

## 启动和使用

```bash
scala-cli run .
```

## 教程

### Either vs Option

- Option: 表示"有值"或"无值"
- Either: 表示"正确结果"或"错误信息"

### 基本操作

```scala
val right: Either[String, Int] = Right(42)
val left: Either[String, Int] = Left("错误")
```

**map**: 只对 Right 生效
```scala
right.map(_ * 2)  // Right(84)
left.map(_ * 2)   // Left("错误")
```

**flatMap**: 链式操作
```scala
def divide(a: Int, b: Int): Either[String, Int] =
  if b != 0 then Right(a / b) else Left("不能除以0")
```

**fold**: 统一处理
```scala
either.fold(
  error => s"错误: $error",
  value => s"值: $value"
)
```

### For Comprehension

```scala
for
  x <- validateName(name)
  y <- validateAge(age)
yield User(x, y)
```
如果验证失败，会返回第一个 Left。

## 关键代码详解

```scala
def createUser(name: String, age: Int): Either[String, User] =
  for
    n <- validateName(name)
    a <- validateAge(age)
  yield User(n, a)
```
使用 for comprehension 组合多个验证函数，所有验证通过才返回 User。

```scala
def divide(a: Int, b: Int): Either[String, Int] =
  if b != 0 then Right(a / b) else Left("不能除以0")
```
典型错误处理模式：成功返回 Right，失败返回 Left。
