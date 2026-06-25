# --- ステージ1: Java環境でソースコードをコンパイル・Warビルド ---
FROM eclipse-temurin:21-jdk AS builder
WORKDIR /app

# Gradleのキャッシュを効かせるため、まずはビルド設定ファイルをコピー
COPY gradlew .
COPY gradle gradle
COPY build.gradle .
COPY settings.gradle .

# ソースコードとリソースをコピー
COPY src src

# Docker内部でWarファイルをビルド
RUN ./gradlew bootWar --no-daemon

# --- ステージ2: 軽量なTomcat環境にWarを配置して実行 ---
FROM tomcat:10-jre21
WORKDIR /usr/local/tomcat

# ステージ1（builder）で生成されたWarファイルを、Tomcatの公開領域にROOT.warとしてコピー
COPY --from=builder /app/build/libs/*.war webapps/ROOT.war

EXPOSE 8080