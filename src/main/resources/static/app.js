const api = {
    users: "/api/users",
    elections: "/api/elections",
    candidates: "/api/candidates",
    votes: "/api/votes",
    results: "/api/results/election"
};

const state = {
    users: [],
    elections: [],
    candidates: [],
    votes: []
};

document.addEventListener("DOMContentLoaded", () => {
    bindEvents();
    loadDashboard();
});

function bindEvents() {
    document.getElementById("refreshDashboardBtn").addEventListener("click", loadDashboard);
    document.getElementById("reloadUsersBtn").addEventListener("click", loadUsers);
    document.getElementById("reloadElectionsBtn").addEventListener("click", loadElections);
    document.getElementById("reloadCandidatesBtn").addEventListener("click", loadCandidates);

    document.getElementById("userForm").addEventListener("submit", createUser);
    document.getElementById("electionForm").addEventListener("submit", createElection);
    document.getElementById("candidateForm").addEventListener("submit", createCandidate);
    document.getElementById("voteForm").addEventListener("submit", submitVote);

    document.getElementById("loadResultsBtn").addEventListener("click", loadResults);
    document.getElementById("loadWinnerBtn").addEventListener("click", loadWinner);
}

async function loadDashboard() {
    setStatus("globalStatus", "Loading dashboard data...");
    try {
        await Promise.all([loadUsers(), loadElections(), loadCandidates(), loadVotes()]);
        setStatus("globalStatus", "Dashboard data loaded.", "success");
    } catch (error) {
        setStatus("globalStatus", error.message, "error");
    }
}

async function requestJson(url, options = {}) {
    const response = await fetch(url, {
        headers: {
            "Content-Type": "application/json",
            ...(options.headers || {})
        },
        ...options
    });

    const text = await response.text();
    const data = text ? JSON.parse(text) : null;

    if (!response.ok) {
        throw new Error(data?.message || `Request failed with status ${response.status}`);
    }

    return data;
}

async function loadUsers() {
    state.users = await requestJson(api.users);
    document.getElementById("usersCount").textContent = state.users.length;
    renderUsers();
}

async function loadElections() {
    state.elections = await requestJson(api.elections);
    document.getElementById("electionsCount").textContent = state.elections.length;
    renderElections();
}

async function loadCandidates() {
    state.candidates = await requestJson(api.candidates);
    document.getElementById("candidatesCount").textContent = state.candidates.length;
    renderCandidates();
}

async function loadVotes() {
    state.votes = await requestJson(api.votes);
    document.getElementById("votesCount").textContent = state.votes.length;
}

async function createUser(event) {
    event.preventDefault();
    const payload = {
        fullName: value("userFullName"),
        email: value("userEmail"),
        password: value("userPassword"),
        role: value("userRole")
    };

    await submitForm(api.users, payload, "userForm", "globalStatus", "User created successfully.");
    await loadUsers();
}

async function createElection(event) {
    event.preventDefault();
    const payload = {
        title: value("electionTitle"),
        description: value("electionDescription"),
        startDate: value("electionStartDate"),
        endDate: value("electionEndDate"),
        active: document.getElementById("electionActive").checked
    };

    await submitForm(api.elections, payload, "electionForm", "globalStatus", "Election created successfully.");
    await loadElections();
}

async function createCandidate(event) {
    event.preventDefault();
    const payload = {
        fullName: value("candidateFullName"),
        description: value("candidateDescription"),
        electionId: numberValue("candidateElectionId")
    };

    await submitForm(api.candidates, payload, "candidateForm", "globalStatus", "Candidate created successfully.");
    await loadCandidates();
}

async function submitVote(event) {
    event.preventDefault();
    const payload = {
        userId: numberValue("voteUserId"),
        electionId: numberValue("voteElectionId"),
        candidateId: numberValue("voteCandidateId")
    };

    setStatus("voteStatus", "Submitting vote...");
    try {
        const response = await requestJson(api.votes, {
            method: "POST",
            body: JSON.stringify(payload)
        });
        setStatus("voteStatus", response.message || "Vote submitted successfully.", "success");
        document.getElementById("voteForm").reset();
        await loadVotes();
    } catch (error) {
        setStatus("voteStatus", error.message, "error");
    }
}

async function submitForm(url, payload, formId, statusId, successMessage) {
    setStatus(statusId, "Saving...");
    try {
        await requestJson(url, {
            method: "POST",
            body: JSON.stringify(payload)
        });
        document.getElementById(formId).reset();
        setStatus(statusId, successMessage, "success");
    } catch (error) {
        setStatus(statusId, error.message, "error");
    }
}

async function loadResults() {
    const electionId = numberValue("resultsElectionId");
    if (!electionId) {
        setStatus("resultsStatus", "Election ID is required.", "error");
        return;
    }

    setStatus("resultsStatus", "Loading results...");
    try {
        const data = await requestJson(`${api.results}/${electionId}`);
        document.getElementById("resultsElectionTitle").textContent = data.electionTitle || "-";
        document.getElementById("resultsTotalVotes").textContent = data.totalVotes;
        renderRows("resultsTable", data.results, result => [
            result.candidateId,
            result.candidateName,
            result.votes,
            `${Number(result.percentage).toFixed(1)}%`
        ]);
        setStatus("resultsStatus", "Results loaded.", "success");
    } catch (error) {
        setStatus("resultsStatus", error.message, "error");
    }
}

async function loadWinner() {
    const electionId = numberValue("resultsElectionId");
    if (!electionId) {
        setStatus("resultsStatus", "Election ID is required.", "error");
        return;
    }

    setStatus("resultsStatus", "Loading winner...");
    try {
        const winner = await requestJson(`${api.results}/${electionId}/winner`);
        const name = winner.winnerName ? ` Winner: ${winner.winnerName}.` : "";
        const votes = winner.votes ? ` Votes: ${winner.votes}.` : "";
        document.getElementById("winnerBox").textContent = `${winner.message}.${name}${votes}`;
        setStatus("resultsStatus", "Winner response loaded.", "success");
    } catch (error) {
        setStatus("resultsStatus", error.message, "error");
    }
}

function renderUsers() {
    renderRows("usersTable", state.users, user => [
        user.id,
        user.fullName,
        user.email,
        user.role,
        user.hasVoted ? "Yes" : "No",
        formatDate(user.createdAt)
    ]);
}

function renderElections() {
    renderRows("electionsTable", state.elections, election => [
        election.id,
        election.title,
        election.description,
        formatDate(election.startDate),
        formatDate(election.endDate),
        election.active ? "Yes" : "No"
    ]);
}

function renderCandidates() {
    renderRows("candidatesTable", state.candidates, candidate => [
        candidate.id,
        candidate.fullName,
        candidate.description,
        candidate.electionId,
        candidate.electionTitle,
        formatDate(candidate.createdAt)
    ]);
}

function renderRows(tableId, items, mapper) {
    const table = document.getElementById(tableId);
    if (!items || items.length === 0) {
        table.innerHTML = `<tr><td colspan="8">No records found.</td></tr>`;
        return;
    }

    table.innerHTML = items
        .map(item => `<tr>${mapper(item).map(cell => `<td>${escapeHtml(cell)}</td>`).join("")}</tr>`)
        .join("");
}

function setStatus(id, message, type = "") {
    const element = document.getElementById(id);
    element.textContent = message;
    element.className = `status-message ${type}`.trim();
}

function value(id) {
    return document.getElementById(id).value.trim();
}

function numberValue(id) {
    const rawValue = value(id);
    return rawValue ? Number(rawValue) : null;
}

function formatDate(dateValue) {
    if (!dateValue) {
        return "-";
    }

    return dateValue.replace("T", " ").slice(0, 16);
}

function escapeHtml(valueToEscape) {
    return String(valueToEscape ?? "")
        .replaceAll("&", "&amp;")
        .replaceAll("<", "&lt;")
        .replaceAll(">", "&gt;")
        .replaceAll('"', "&quot;")
        .replaceAll("'", "&#039;");
}
