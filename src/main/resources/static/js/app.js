let accessToken = localStorage.getItem('accessToken') || '';
let supplierChart;

function showSection(id) {
  document.querySelectorAll('.panel').forEach(p => p.classList.remove('active'));
  document.getElementById(id).classList.add('active');
}

async function api(path, options = {}) {
  const headers = options.headers || {};
  if (accessToken) headers['Authorization'] = `Bearer ${accessToken}`;
  headers['Content-Type'] = 'application/json';
  const response = await fetch(path, { ...options, headers });
  if (!response.ok) throw new Error(await response.text());
  return response.json();
}

async function login() {
  try {
    const payload = { email: email.value, password: password.value };
    const result = await api('/api/auth/login', { method: 'POST', body: JSON.stringify(payload) });
    accessToken = result.accessToken;
    localStorage.setItem('accessToken', accessToken);
    authMessage.textContent = 'Login successful';
  } catch (e) {
    authMessage.textContent = `Login failed: ${e.message}`;
  }
}

async function loadDashboard() {
  try {
    const data = await api('/api/dashboard/kpis');
    kpis.innerHTML = Object.entries(data)
      .filter(([k]) => k !== 'supplierScores')
      .map(([k, v]) => `<div><strong>${k}</strong><br>${v}</div>`).join('');

    const labels = data.supplierScores.map(s => s.name);
    const scores = data.supplierScores.map(s => s.score);
    if (supplierChart) supplierChart.destroy();
    supplierChart = new Chart(document.getElementById('supplierChart'), {
      type: 'bar',
      data: { labels, datasets: [{ label: 'Reliability Score', data: scores, backgroundColor: '#3b82f6' }] }
    });
  } catch (e) {
    alert('Unable to load dashboard: ' + e.message);
  }
}

async function loadSuppliers() {
  const page = await api('/api/suppliers?page=0&size=20');
  supplierList.innerHTML = page.content.map(s => `<li>${s.name} (${s.reliabilityScore?.toFixed(1) || 0})</li>`).join('');
}

async function createSupplier() {
  await api('/api/suppliers', {
    method: 'POST',
    body: JSON.stringify({ name: supplierName.value, onTimeDeliveryRate: 90, defectRate: 5 })
  });
  supplierName.value = '';
  loadSuppliers();
}

async function loadInventory() {
  const items = await api('/api/inventory');
  inventoryList.innerHTML = items.map(i => `<li>${i.product.name} @ ${i.warehouse.code}: ${i.quantity}</li>`).join('');
}

loadSuppliers();
