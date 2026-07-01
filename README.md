# 家計簿アプリ

## 概要

Spring Boot、MySQL、Thymeleaf を使用した家計簿アプリです。
収入・支出一覧の表示、および詳細画面の表示ができます。

---

## ビルドの方法

プロジェクトのルートディレクトリで以下のコマンドを実行します。

```bash
mvn clean install
```

---

## アプリケーションの実行方法

プロジェクトのルートディレクトリで以下のコマンドを実行します。

```bash
mvn spring-boot:run
```

---

## application.properties を指定して実行する方法

application.properties を切り替えて実行する場合は、プロファイルを指定します。

例：

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

または

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=prod
```

---

## 使用技術

* Java
* Spring Boot
* Thymeleaf
* MySQL
* Bootstrap
* Maven

```
```
