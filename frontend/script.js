const API = "http://localhost:8080/api/alerts";

async function loadAlerts(){
  try{
    const res = await fetch(API);
    const arr = await res.json();
    const list = document.getElementById('alertsList');
    list.innerHTML = '';
    arr.forEach(a=>{
      const li = document.createElement('li');
      li.textContent = `[${new Date(a.timestamp).toLocaleString()}] ${a.authority} - ${a.threatType} (${a.severity}) : ${a.message}`;
      list.appendChild(li);
    });
  }catch(e){
    console.error(e);
  }
}

document.getElementById('alertForm').addEventListener('submit', async function(e){
  e.preventDefault();
  const payload = {
    location: document.getElementById('location').value,
    tideHeight: parseFloat(document.getElementById('tideHeight').value),
    waveHeight: parseFloat(document.getElementById('waveHeight').value),
    windSpeed: parseFloat(document.getElementById('windSpeed').value),
    rainfall: parseFloat(document.getElementById('rainfall').value),
    pressure: parseFloat(document.getElementById('pressure').value),
    mangroveCover: parseFloat(document.getElementById('mangroveCover').value),
    seagrassDensity: parseFloat(document.getElementById('seagrassDensity').value)
  };

  const statusDiv = document.getElementById('status');
  statusDiv.textContent = 'Sending...';
  try{
    const res = await fetch(API + '/trigger', {
      method: 'POST',
      headers: {'Content-Type':'application/json'},
      body: JSON.stringify(payload)
    });
    if(!res.ok) throw new Error('Status ' + res.status);
    const data = await res.json();
    statusDiv.textContent = 'Alert created: ' + data.threatType + ' (' + data.severity + ')';
    loadAlerts();
  }catch(err){
    console.error(err);
    statusDiv.textContent = 'Failed to send data: ' + err;
  }
});

loadAlerts();
setInterval(loadAlerts, 20000);