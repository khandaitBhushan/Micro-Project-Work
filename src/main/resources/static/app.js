const BASE_URL = "http://localhost:8080/api/student";

async function add() {
    let data = collect();
    await fetch(BASE_URL + "/add", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(data)
    });
    load();
}

async function update() {
    let data = collect();
    await fetch(BASE_URL + "/update", {
        method: "PUT",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(data)
    });
    load();
}

async function del() {
    let roll = document.getElementById("roll").value;
    await fetch(BASE_URL + "/delete", {
        method: "DELETE",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ rollNo: roll })
    });
    load();
}

function collect() {
    return {
        rollNo: document.getElementById("roll").value,
        name: document.getElementById("name").value,
        email: document.getElementById("email").value,
        phone: document.getElementById("phone").value
    };
}

async function load() {
    let res = await fetch(BASE_URL + "/all");
    res = await res.json();

    let rows = "";
    res.data.forEach(r => {
        rows += `<tr>
            <td>${r.rollNo}</td><td>${r.name}</td><td>${r.email}</td><td>${r.phone}</td>
        </tr>`;
    });
    document.getElementById("tableBody").innerHTML = rows;
}

window.onload = load;
