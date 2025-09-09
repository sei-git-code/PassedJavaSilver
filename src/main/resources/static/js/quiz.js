// タイマー機能
class QuizTimer {
  constructor() {
    this.duration = 90 * 60 * 1000; // 90分（ミリ秒）
    this.timerElement = document.getElementById("timer");
    this.intervalId = null;

    // セッションストレージから開始時間を取得、なければ現在時刻を設定
    const storedStartTime = sessionStorage.getItem("quizStartTime");
    if (storedStartTime) {
      this.startTime = parseInt(storedStartTime);
    } else {
      this.startTime = new Date().getTime();
      sessionStorage.setItem("quizStartTime", this.startTime.toString());
    }
  }

  start() {
    this.intervalId = setInterval(() => {
      this.updateDisplay();
    }, 1000);
  }

  stop() {
    if (this.intervalId) {
      clearInterval(this.intervalId);
      this.intervalId = null;
    }
  }

  updateDisplay() {
    const currentTime = new Date().getTime();
    const elapsed = currentTime - this.startTime;
    const remaining = Math.max(0, this.duration - elapsed);

    const totalMinutes = Math.floor(remaining / (1000 * 60));
    const seconds = Math.floor((remaining % (1000 * 60)) / 1000);

    const timeString = `${totalMinutes.toString().padStart(2, "0")}:${seconds
      .toString()
      .padStart(2, "0")}`;

    if (this.timerElement) {
      this.timerElement.textContent = timeString;

      // 残り時間が少ない場合の警告
      if (remaining < 5 * 60 * 1000) {
        // 5分未満
        this.timerElement.style.color = "#e74c3c";
        this.timerElement.style.animation = "blink 1s infinite";
      } else if (remaining < 15 * 60 * 1000) {
        // 15分未満
        this.timerElement.style.color = "#f39c12";
      }
    }

    // 時間切れの場合
    if (remaining <= 0) {
      this.stop();
      // セッションストレージをクリア
      sessionStorage.removeItem("quizStartTime");
      alert("時間切れです！");
      // 自動的に結果画面に遷移
      window.location.href = "/result";
    }
  }
}

// グローバル変数
let quizTimer;

// ページ読み込み時の初期化
document.addEventListener("DOMContentLoaded", function () {
  // フォーム送信フラグをリセット
  isFormSubmitting = false;

  // タイマー開始
  quizTimer = new QuizTimer();
  quizTimer.start();

  // ラジオボタンの選択状態を復元
  restoreAnswerSelection();

  // フォーム送信の防止は不要（Ajax使用のため）
});

// 回答選択の復元
function restoreAnswerSelection() {
  const selectedAnswer = document.querySelector(
    'input[name="answerIndex"]:checked'
  );
  if (selectedAnswer) {
    selectedAnswer.checked = true;
  }
}

// 次へボタンの処理
function goNext() {
  const selectedAnswer = document.querySelector(
    'input[name="answerIndex"]:checked'
  );
  if (!selectedAnswer) {
    alert("回答を選択してください。");
    return;
  }

  // フォーム送信フラグを設定
  isFormSubmitting = true;

  // Ajaxで送信
  submitAnswerAjax(selectedAnswer.value, "next");
}

// 戻るボタンの処理
function goBack() {
  // フォーム送信フラグを設定
  isFormSubmitting = true;

  // Ajaxで送信
  const selectedAnswer = document.querySelector(
    'input[name="answerIndex"]:checked'
  );
  const answerIndex = selectedAnswer ? selectedAnswer.value : -1;
  submitAnswerAjax(answerIndex, "back");
}

// Ajax送信関数
function submitAnswerAjax(answerIndex, action) {
  const formData = new FormData();
  formData.append("answerIndex", answerIndex);
  formData.append("action", action);

  fetch("/quiz/answer-ajax", {
    method: "POST",
    body: formData,
  })
    .then((response) => response.json())
    .then((data) => {
      if (data.success) {
        updateQuestionContent(data);
      } else {
        // クイズ終了
        window.location.href = data.redirect;
      }
    })
    .catch((error) => {
      console.error("Error:", error);
      alert("エラーが発生しました。");
    })
    .finally(() => {
      isFormSubmitting = false;
    });
}

// 問題内容を更新する関数
function updateQuestionContent(data) {
  // 問題文を更新
  const questionText = document.querySelector(".question-text");
  questionText.textContent = data.questionText;

  // 選択肢を更新
  const answerOptions = document.querySelector(".answer-options");
  answerOptions.innerHTML = "";

  data.options.forEach((option, index) => {
    const optionDiv = document.createElement("div");
    optionDiv.className = "answer-option";

    const radioInput = document.createElement("input");
    radioInput.type = "radio";
    radioInput.id = `answer${index}`;
    radioInput.name = "answerIndex";
    radioInput.value = index;
    if (data.selectedAnswer === index) {
      radioInput.checked = true;
    }

    const label = document.createElement("label");
    label.htmlFor = `answer${index}`;
    label.textContent = option;

    optionDiv.appendChild(radioInput);
    optionDiv.appendChild(label);
    answerOptions.appendChild(optionDiv);
  });

  // 問題番号を更新
  const questionNumber = document.querySelector(
    ".question-progress span:first-child"
  );
  questionNumber.textContent = data.currentQuestionNumber;

  // レビュー数を更新
  const reviewCount = document.querySelector(".review-count span");
  reviewCount.textContent = data.reviewCount;

  // アニメーション効果
  const questionContainer = document.querySelector(".question-container");
  questionContainer.style.opacity = "0.7";
  setTimeout(() => {
    questionContainer.style.opacity = "1";
  }, 100);
}

// レビューボタンの処理
function toggleReview() {
  // フォーム送信フラグを設定
  isFormSubmitting = true;

  const form = document.createElement("form");
  form.method = "POST";
  form.action = "/quiz/review";

  document.body.appendChild(form);
  form.submit();
}

// キーボードショートカット
document.addEventListener("keydown", function (e) {
  // 数字キーで回答選択
  if (e.key >= "1" && e.key <= "9") {
    const answerIndex = parseInt(e.key) - 1;
    const radioButton = document.querySelector(
      `input[name="answerIndex"][value="${answerIndex}"]`
    );
    if (radioButton) {
      radioButton.checked = true;
    }
  }

  // Enterキーで次へ
  if (e.key === "Enter") {
    goNext();
  }

  // 左右矢印キーでナビゲーション
  if (e.key === "ArrowLeft") {
    goBack();
  } else if (e.key === "ArrowRight") {
    goNext();
  }

  // Rキーでレビュー
  if (e.key === "r" || e.key === "R") {
    toggleReview();
  }
});

// ページ離脱時の警告（フォーム送信時は除外）
let isFormSubmitting = false;

window.addEventListener("beforeunload", function (e) {
  if (isFormSubmitting) {
    return; // フォーム送信時は警告を表示しない
  }
  const message = "クイズを終了しますか？進捗が失われる可能性があります。";
  e.returnValue = message;
  return message;
});

// 回答選択時の視覚的フィードバック
document.addEventListener("change", function (e) {
  if (e.target.type === "radio" && e.target.name === "answerIndex") {
    // 選択された回答にハイライト効果
    const allOptions = document.querySelectorAll(".answer-option");
    allOptions.forEach((option) => {
      option.classList.remove("selected");
    });

    const selectedOption = e.target.closest(".answer-option");
    if (selectedOption) {
      selectedOption.classList.add("selected");
    }
  }
});

// アニメーション用のCSSを動的に追加
const style = document.createElement("style");
style.textContent = `
    @keyframes blink {
        0%, 50% { opacity: 1; }
        51%, 100% { opacity: 0.3; }
    }
    
    .answer-option.selected {
        transform: scale(1.02);
        box-shadow: 0 4px 12px rgba(125, 211, 192, 0.3);
    }
`;
document.head.appendChild(style);
