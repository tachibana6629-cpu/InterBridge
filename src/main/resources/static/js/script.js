const publishButton = document.getElementById("publishRegisterButton");

if (publishButton) {

    publishButton.addEventListener("click", function () {

        const modalElement = document.getElementById("publishModal");
        const modal = bootstrap.Modal.getInstance(modalElement);
        modal.hide();

        const toast = document.getElementById("publishToast");
        toast.classList.remove("d-none");

        setTimeout(function () {
            toast.classList.add("d-none");
        }, 2500);

        const statusBadge = document.getElementById("articleStatusBadge");
        statusBadge.textContent = "公開済み";
        statusBadge.className = "badge bg-success";
    });

}
const requestButton = document.getElementById("requestSubmitButton");

if (requestButton) {
    requestButton.addEventListener("click", function () {
        const modalElement = document.getElementById("requestModal");
        const modal = bootstrap.Modal.getInstance(modalElement);
        modal.hide();

        const toast = document.getElementById("publishToast");
        toast.textContent = "承認依頼を送信しました。";
        toast.classList.remove("d-none");

        setTimeout(function () {
            toast.classList.add("d-none");
        }, 2500);

        const statusBadge = document.getElementById("articleStatusBadge");
        statusBadge.textContent = "承認待ち";
        statusBadge.className = "badge bg-warning text-dark";
    });
}

const scheduleButton = document.getElementById("scheduleCreateButton");

if (scheduleButton) {

    scheduleButton.addEventListener("click", function () {

        // モーダルを閉じる
        const modalElement = document.getElementById("scheduleCreateModal");
        const modal = bootstrap.Modal.getInstance(modalElement);
        modal.hide();

        // トースト表示
        const toast = document.getElementById("scheduleToast");

        toast.classList.remove("d-none");

        setTimeout(function () {
            toast.classList.add("d-none");
        }, 2500);

    });

}

const deleteButton = document.getElementById("deleteConfirmButton");

if (deleteButton) {
    deleteButton.addEventListener("click", function () {
        const modalElement = document.getElementById("deleteModal");
        const modal = bootstrap.Modal.getInstance(modalElement);
        modal.hide();

        const toast = document.getElementById("publishToast");
        toast.textContent = "記事を削除しました。";
        toast.classList.remove("d-none");

        setTimeout(function () {
            window.location.href = "/articles";
        }, 1200);
    });
}
const pdfButton = document.getElementById("pdfOutputButton");

if (pdfButton) {
    pdfButton.addEventListener("click", function () {
        const toast = document.getElementById("publishToast");
        toast.textContent = "PDFを出力しました。";
        toast.classList.remove("d-none");

        setTimeout(function () {
            toast.classList.add("d-none");
        }, 2500);
    });
}
const scheduleEditButton = document.getElementById("scheduleEditButton");

if (scheduleEditButton) {

    scheduleEditButton.addEventListener("click", function () {

        const modalElement = document.getElementById("scheduleEditModal");
        const modal = bootstrap.Modal.getInstance(modalElement);
        modal.hide();

        const toast = document.getElementById("scheduleToast");
        toast.textContent = "日程を更新しました。";
        toast.classList.remove("d-none");

        setTimeout(function () {
            toast.classList.add("d-none");
        }, 2500);

    });

}

const scheduleDeleteButton = document.getElementById("scheduleDeleteButton");

if (scheduleDeleteButton) {

    scheduleDeleteButton.addEventListener("click", function () {

        const modalElement = document.getElementById("scheduleDeleteModal");
        const modal = bootstrap.Modal.getInstance(modalElement);
        modal.hide();

        const toast = document.getElementById("scheduleToast");
        toast.textContent = "日程を削除しました。";
        toast.classList.remove("d-none");

        setTimeout(function () {
            toast.classList.add("d-none");
        }, 2500);

    });

}

const csvButton = document.getElementById("csvImportButton");

if (csvButton) {

    csvButton.addEventListener("click", function () {

        const modalElement = document.getElementById("csvImportModal");
        const modal = bootstrap.Modal.getInstance(modalElement);
        modal.hide();

        const toast = document.getElementById("userToast");

        toast.classList.remove("d-none");

        setTimeout(function () {
            toast.classList.add("d-none");
        }, 2500);

    });

}

const sideMenu = document.getElementById("sideMenu");

if (sideMenu) {

    sideMenu.addEventListener("hidden.bs.offcanvas", function () {

        document.querySelectorAll("#sideMenu .collapse.show").forEach(function (item) {

            bootstrap.Collapse.getOrCreateInstance(item).hide();

        });

    });

}

const approveConfirmButton = document.getElementById("approveConfirmButton");

if (approveConfirmButton) {
    approveConfirmButton.addEventListener("click", function () {
        const modalElement = document.getElementById("approveModal");
        const modal = bootstrap.Modal.getInstance(modalElement);
        modal.hide();

        const toast = document.getElementById("publishToast");
        toast.textContent = "記事を承認しました。";
        toast.classList.remove("d-none");

        setTimeout(function () {
            toast.classList.add("d-none");
        }, 2500);

        const statusBadge = document.getElementById("articleStatusBadge");
        statusBadge.textContent = "承認済み";
        statusBadge.className = "badge bg-success";
    });
}

document.getElementById("rejectArea").classList.remove("d-none");

const rejectButton = document.getElementById("rejectButton");

if (rejectButton) {
    rejectButton.addEventListener("click", function () {
        const rejectReason = document.getElementById("rejectReason");

        if (rejectReason.value.trim() === "") {
            alert("差し戻し理由を入力してください。");
            return;
        }

        const toast = document.getElementById("publishToast");
        toast.textContent = "記事を差し戻しました。";
        toast.classList.remove("d-none");

        setTimeout(function () {
            toast.classList.add("d-none");
        }, 2500);

        const statusBadge = document.getElementById("articleStatusBadge");
        statusBadge.textContent = "差し戻し";
        statusBadge.className = "badge bg-danger";
    });
}