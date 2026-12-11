const API_BASE = 'http://localhost:8080/api';

function showMessage(elementId, text, isError = false) {
  const el = document.getElementById(elementId);
  if (!el) return;
  el.textContent = text;
  el.className = isError ? 'mt-3 text-danger small' : 'mt-3 text-success small';
}

function saveAuth(token, username, role) {
  localStorage.setItem('smartgram_token', token);
  localStorage.setItem('smartgram_username', username);
  localStorage.setItem('smartgram_role', role);
}

function redirectByRole(role) {
  if (role === 'SARPANCH') {
    window.location.href = '/sarpanch-dashboard.html';
  } else {
    window.location.href = '/member-dashboard.html';
  }
}

document.addEventListener('DOMContentLoaded', () => {
  const loginForm = document.getElementById('loginForm');
  if (loginForm) {
    loginForm.addEventListener('submit', async (event) => {
      event.preventDefault();
      const username = document.getElementById('username').value.trim();
      const password = document.getElementById('password').value;

      try {
        const response = await fetch(`${API_BASE}/auth/login`, {
          method: 'POST',
          headers: { 'Content-Type': 'application/json' },
          body: JSON.stringify({ username, password })
        });

        const data = await response.json();
        if (!response.ok) {
          showMessage('loginMessage', data.message || 'Login failed', true);
          return;
        }

        saveAuth(data.token, data.username, data.role);
        redirectByRole(data.role);
      } catch (error) {
        showMessage('loginMessage', 'Unable to connect to server', true);
      }
    });
  }

  const registerForm = document.getElementById('registerForm');
  if (registerForm) {
    registerForm.addEventListener('submit', async (event) => {
      event.preventDefault();
      const formData = new FormData(registerForm);
      const payload = Object.fromEntries(formData.entries());
      payload.isFarmer = payload.isFarmer === 'true';

      try {
        const response = await fetch(`${API_BASE}/auth/register`, {
          method: 'POST',
          headers: { 'Content-Type': 'application/json' },
          body: JSON.stringify(payload)
        });
        const data = await response.json();
        if (!response.ok) {
          showMessage('registerMessage', data.message || 'Registration failed', true);
          return;
        }

        showMessage('registerMessage', data.message || 'Registered successfully');
        registerForm.reset();
      } catch (error) {
        showMessage('registerMessage', 'Unable to connect to server', true);
      }
    });
  }

});
