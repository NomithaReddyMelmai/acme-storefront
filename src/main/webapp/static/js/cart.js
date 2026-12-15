// Stops a double click from placing the same order twice.
function disableAfterSubmit(form) {
  form.addEventListener("submit", function () {
    form.querySelector("button").disabled = true;
  });
}

disableAfterSubmit(document.getElementById("checkout"));
