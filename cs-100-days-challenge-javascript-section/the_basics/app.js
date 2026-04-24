let x = "Welcome to JS";
document.getElementById("btn").onclick = function() {
    console.log("clicked");
    document.getElementById("demo").innerText = x;
}