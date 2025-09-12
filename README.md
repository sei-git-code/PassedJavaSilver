# Java Silver クイズアプリケーション

Spring Boot で作成された Java Silver 試験の模擬問題クイズアプリケーションです。Supabase を使用してデータベース管理とユーザー認証を行います。

## 機能

- 60 問の Java Silver 模擬問題
- 90 分の制限時間
- 問題のレビュー機能
- リアルタイムタイマー
- レスポンシブデザイン
- Supabase データベース統合
- ユーザー認証（Supabase Auth）
- 回答履歴の保存
- 6 行にわたるコード表示対応

## 技術スタック

- Spring Boot 3.x
- Thymeleaf
- HTML/CSS/JavaScript
- Maven
- PostgreSQL (Supabase)
- JPA/Hibernate
- Supabase Java SDK

## セットアップ

### 1. Supabase プロジェクトの設定

既存の Supabase プロジェクト情報：

- Project URL: https://rfgoqekbsadhsbcxolks.supabase.co
- API Key: eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6InJmZ29xZWtic2FkaHNiY3hvbGtzIiwicm9sZSI6ImFub24iLCJpYXQiOjE3NTc1MTI1OTQsImV4cCI6MjA3MzA4ODU5NH0.BuExh4dZJZCjldB4a05RRgDELwQL9w-HMrRTY7zGes4

### 2. 環境変数の設定

`env.example`をコピーして`.env`ファイルを作成し、Supabase の設定を入力：

```bash
cp env.example .env
```

`.env`ファイルを編集：

```
SUPABASE_URL=https://rfgoqekbsadhsbcxolks.supabase.co
SUPABASE_ANON_KEY=eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6InJmZ29xZWtic2FkaHNiY3hvbGtzIiwicm9sZSI6ImFub24iLCJpYXQiOjE3NTc1MTI1OTQsImV4cCI6MjA3MzA4ODU5NH0.BuExh4dZJZCjldB4a05RRgDELwQL9w-HMrRTY7zGes4
SUPABASE_SERVICE_KEY=your-service-key
DATABASE_URL=jdbc:postgresql://db.rfgoqekbsadhsbcxolks.supabase.co:5432/postgres
DATABASE_USERNAME=postgres
DATABASE_PASSWORD=NMCtX8qrUp9msvY5
```

### 3. データベースマイグレーション

Supabase の SQL Editor で`Supabase Migration SQL`ファイルの内容を実行してください。

### 4. アプリケーションの起動

```bash
mvn spring-boot:run
```

ブラウザで `http://localhost:8080` にアクセスしてください。

## データベース設計

- **users**: ユーザー情報（Supabase Auth と同期）
- **questions**: 問題文と説明
- **choices**: 選択肢（正解フラグ付き）
- **answers**: ユーザーの回答履歴
- **answer_choices**: 回答と選択肢の関連
- **tags**: 問題のタグ分類
- **user_logs**: ユーザーアクションログ

## 特徴

- 6 行にわたるコードブロックの適切な表示
- 長文選択肢の自動改行対応
- AJAX によるスムーズな問題遷移
- セッション管理によるタイマー継続
- データベース永続化による回答保存
