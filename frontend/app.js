const API_BASE = "http://localhost:8080/api";

const DEMO_EVENTS = [
  { eventCode: "CAMPUS-IT-2026-0004", title: "Advanced Java Workshop", department: "IT", status: "HOD Verification", lifecycleStage: 13 },
  { eventCode: "CAMPUS-NSS-2026-0002", title: "Swachh Campus Awareness Drive", department: "NSS", status: "Documentation", lifecycleStage: 11 },
  { eventCode: "CAMPUS-MECH-2026-0004", title: "Robotics Club Induction Workshop", department: "MECH", status: "Pre-Event Preparation", lifecycleStage: 7 },
  { eventCode: "CAMPUS-CSE-2026-0001", title: "Annual Tech Symposium", department: "CSE", status: "Verified & Archived", lifecycleStage: 15 }
];

function renderEvents(events) {
  const container = document.getElementById("eventsList");
  container.innerHTML = events.map(ev => `
    <div class="card">
      <small style="color:#64748b;font-weight:600;">${ev.eventCode}</small>
      <h3>${ev.title}</h3>
      <p><strong>Department:</strong> ${ev.department}</p>
      <p><strong>Status:</strong> ${ev.status} (${ev.lifecycleStage}/15)</p>
    </div>
  `).join("");
}

async function init() {
  try {
    const [mRes, eRes] = await Promise.all([
      fetch(`${API_BASE}/events/metrics`),
      fetch(`${API_BASE}/events`)
    ]);
    if (mRes.ok) {
      const m = await mRes.json();
      document.getElementById("kpiTotal").textContent = m.totalEvents;
      document.getElementById("kpiOngoing").textContent = m.ongoing;
      document.getElementById("kpiVerified").textContent = m.verified;
    }
    if (eRes.ok) {
      const list = await eRes.json();
      renderEvents(list.length ? list : DEMO_EVENTS);
      return;
    }
  } catch (_) {
    // Fallback to demo preview when backend is not running locally
  }
  renderEvents(DEMO_EVENTS);
}

init();
