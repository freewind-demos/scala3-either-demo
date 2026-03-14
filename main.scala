// Scala 3 Either 示例 - 处理错误
@main
def main(): Unit =
  // 创建 Either
  val right: Either[String, Int] = Right(42)
  val left: Either[String, Int] = Left("错误信息")

  println(s"Right: $right")
  println(s"Left: $left")

  // isRight 和 isLeft
  println(s"right.isRight: ${right.isRight}")
  println(s"left.isLeft: ${left.isLeft}")

  // getOrElse
  val value1 = right.getOrElse(0)
  val value2 = left.getOrElse(0)
  println(s"right.getOrElse: $value1")
  println(s"left.getOrElse: $value2")

  // map: 转换 Right 中的值
  val mapped = right.map(_ * 2)
  println(s"map 结果: $mapped")

  // map 对 Left 不起作用
  val leftMapped = left.map(_ * 2)
  println(s"left.map: $leftMapped")

  // flatMap: 链式操作
  def divide(a: Int, b: Int): Either[String, Int] =
    if b != 0 then Right(a / b) else Left("不能除以0")

  val result = divide(10, 2).map(_ + 1)
  println(s"divide(10, 2).map: $result")

  val failed = divide(10, 0).map(_ + 1)
  println(s"divide(10, 0).map: $failed")

  // fold: 统一处理
  def describe(either: Either[String, Int]): String =
    either.fold(
      error => s"错误: $error",
      value => s"值: $value"
    )

  println(describe(right))
  println(describe(left))

  // 模式匹配
  def process(either: Either[String, Int]): String = either match
    case Right(value) => s"成功: $value"
    case Left(error) => s"失败: $error"

  println(process(right))
  println(process(left))

  // For comprehension
  def add(a: Int, b: Int): Either[String, Int] = Right(a + b)
  def multiply(a: Int, b: Int): Either[String, Int] = Right(a * b)

  val forResult = for
    x <- Right(10)
    y <- Right(2)
    z <- add(x, y)
    w <- multiply(z, y)
  yield w
  println(s"for comprehension: $forResult")

// Either 实战: 验证
@main
def validationDemo(): Unit =
  case class User(name: String, age: Int)

  def validateName(name: String): Either[String, String] =
    if name.nonEmpty then Right(name) else Left("姓名不能为空")

  def validateAge(age: Int): Either[String, Int] =
    if age > 0 && age < 150 then Right(age) else Left("年龄无效")

  def createUser(name: String, age: Int): Either[String, User] =
    for
      n <- validateName(name)
      a <- validateAge(age)
    yield User(n, a)

  println(createUser("Alice", 30))
  println(createUser("", 30))
  println(createUser("Bob", -1))
