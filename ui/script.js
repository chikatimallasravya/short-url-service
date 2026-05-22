async function shortenUrl() {

  const longUrl = document.getElementById("longUrl").value;

  if (longUrl === "") {
    alert("Please enter a URL");
    return;
  }

  try {

    const response = await fetch("http://localhost:8080/api/url/shorten", {

      method: "POST",

      headers: {
        "Content-Type": "application/json"
      },

      body: JSON.stringify({
        longUrl: longUrl
      })

    });



    const data = await response.json();

    document.getElementById("shortUrl").innerHTML = `
            <a href="${data.shortUrl}" target="_blank">
                ${data.shortUrl}
            </a>
        `;

  } catch (error) {

    console.log(error);

    alert("Unable to connect to backend!");
  }

}