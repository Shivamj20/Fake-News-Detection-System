function checkNews() {
  const input = document.getElementById("newsInput").value;
  
  fetch("/fakeNewsDetection/check-news", {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({ headline: input })
  })
  .then(res => {
    if (!res.ok) {
      throw new Error("Server error: " + res.status);
    }
    return res.json();
  })
  .then(data => {
    document.getElementById("result").innerText = data.isFake ? "🚫 Fake News" : "✅ Real News";
  })
  .catch(err => {
    document.getElementById("result").innerText = "Error: " + err.message;
  });
}