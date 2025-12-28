const deleteBtn = document.querySelector(".delete-btn");

deleteBtn.addEventListener("click", (e) => {
    const isConfirmed = confirm("Are you want to delete this item?")

    if (!isConfirmed) {
        e.preventDefault();
    }
}
)