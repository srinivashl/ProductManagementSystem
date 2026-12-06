const API = '/api/v1/products';
let products = [];
let modal;

document.addEventListener('DOMContentLoaded', () => {
  modal = new bootstrap.Modal(document.getElementById('productModal'));
  document.getElementById('productForm').addEventListener('submit', saveProduct);
  loadProducts();
});

function notify(message) {
  const el = document.getElementById('message');
  el.textContent = message;
  el.style.display = 'block';
  window.clearTimeout(notify.timer);
  notify.timer = window.setTimeout(() => { el.style.display = 'none'; }, 3000);
}

async function request(url, options = {}) {
  const response = await fetch(url, {
    ...options,
    headers: { 'Content-Type': 'application/json', ...(options.headers || {}) }
  });
  if (!response.ok) {
    let message = `Request failed (${response.status})`;
    try { const error = await response.json(); message = error.message || message; } catch (_) {}
    throw new Error(message);
  }
  if (response.status === 204) return null;
  if (response.status === 201 || response.status === 200) {
    const text = await response.text();
    return text ? JSON.parse(text) : null;
  }
  return null;
}

async function loadProducts() {
  const tbody = document.getElementById('productRows');
  try {
    products = await request(API) || [];
    updateStats();
    updateCategoryFilter();
    renderProducts();
  } catch (error) {
    notify(error.message);
    tbody.innerHTML = '<tr><td colspan="7" class="text-center py-4">Could not load products. Check that Spring Boot and MySQL are running.</td></tr>';
  }
}

function updateStats() {
  document.getElementById('totalProducts').textContent = products.length;
  document.getElementById('totalUnits').textContent = products.reduce((sum, product) => sum + Number(product.quantity || 0), 0);
  document.getElementById('lowStock').textContent = products.filter(product => Number(product.quantity) < 5).length;
  document.getElementById('categories').textContent = new Set(products.map(product => String(product.category || '').toLowerCase())).size;
}

function updateCategoryFilter() {
  const select = document.getElementById('categoryFilter');
  const selected = select.value;
  const categories = [...new Set(products.map(product => product.category).filter(Boolean))].sort((a, b) => a.localeCompare(b));
  select.innerHTML = '<option value="all">All categories</option>' +
    categories.map(category => `<option value="${escapeHtml(category)}">${escapeHtml(category)}</option>`).join('');
  if (categories.includes(selected)) select.value = selected;
}

function renderProducts() {
  const query = document.getElementById('search').value.trim().toLowerCase();
  const category = document.getElementById('categoryFilter').value;
  const stock = document.getElementById('stockFilter').value;
  const rows = products.filter(product => {
    const matchesSearch = String(product.productName || '').toLowerCase().includes(query) ||
      String(product.category || '').toLowerCase().includes(query);
    const matchesCategory = category === 'all' || product.category === category;
    const quantity = Number(product.quantity || 0);
    const matchesStock = stock === 'all' || (stock === 'low' ? quantity < 5 : quantity >= 5);
    return matchesSearch && matchesCategory && matchesStock;
  });

  document.getElementById('productRows').innerHTML = rows.length ? rows.map(product => {
    const low = Number(product.quantity) < 5;
    return `<tr>
      <td>#${Number(product.productId)}</td>
      <td><div class="product-name">${escapeHtml(product.productName)}</div><div class="product-sub">Product ID: ${Number(product.productId)}</div></td>
      <td><span class="category-pill">${escapeHtml(product.category)}</span></td>
      <td class="fw-semibold">₹${Number(product.price).toFixed(2)}</td>
      <td class="fw-semibold">${Number(product.quantity)}</td>
      <td><span class="stock-badge ${low ? 'low-stock' : 'in-stock'}">${low ? 'Low stock' : 'In stock'}</span></td>
      <td class="text-end">
        <button class="action-btn" title="Edit product" aria-label="Edit product" onclick="editProduct(${Number(product.productId)})">✎</button>
        <button class="action-btn delete" title="Delete product" aria-label="Delete product" onclick="deleteProduct(${Number(product.productId)})">♜</button>
      </td>
    </tr>`;
  }).join('') : '<tr><td colspan="7" class="text-center py-4 text-secondary">No products found</td></tr>';

  document.getElementById('showingCount').textContent = `Showing ${rows.length} of ${products.length} products`;
}

function escapeHtml(value) {
  return String(value ?? '').replace(/[&<>"']/g, char => ({
    '&': '&amp;', '<': '&lt;', '>': '&gt;', '"': '&quot;', "'": '&#39;'
  })[char]);
}

function clearFilters() {
  document.getElementById('search').value = '';
  document.getElementById('categoryFilter').value = 'all';
  document.getElementById('stockFilter').value = 'all';
  renderProducts();
}

function newProduct() {
  document.getElementById('productForm').reset();
  document.getElementById('productId').value = '';
  document.getElementById('modalTitle').textContent = 'Add Product';
}

async function editProduct(id) {
  try {
    const product = await request(`${API}/${id}`);
    document.getElementById('productId').value = product.productId;
    document.getElementById('productName').value = product.productName;
    document.getElementById('category').value = product.category;
    document.getElementById('price').value = product.price;
    document.getElementById('quantity').value = product.quantity;
    document.getElementById('modalTitle').textContent = 'Edit Product';
    modal.show();
  } catch (error) { notify(error.message); }
}

async function saveProduct(event) {
  event.preventDefault();
  const id = document.getElementById('productId').value;
  const data = {
    productName: document.getElementById('productName').value.trim(),
    category: document.getElementById('category').value.trim(),
    price: Number(document.getElementById('price').value),
    quantity: Number(document.getElementById('quantity').value)
  };
  if (!data.productName || !data.category || !(data.price > 0) ||
      !Number.isInteger(data.quantity) || data.quantity < 0) {
    notify('Enter valid details. Price must be greater than 0 and quantity must be 0 or more.');
    return;
  }
  try {
    await request(id ? `${API}/${id}` : API, {
      method: id ? 'PUT' : 'POST',
      body: JSON.stringify(data)
    });
    modal.hide();
    notify(id ? 'Product updated successfully' : 'Product added successfully');
    await loadProducts();
  } catch (error) { notify(error.message); }
}

async function deleteProduct(id) {
  if (!window.confirm('Are you sure you want to delete this product?')) return;
  try {
    await request(`${API}/${id}`, { method: 'DELETE' });
    notify('Product deleted successfully');
    await loadProducts();
  } catch (error) { notify(error.message); }
}

async function report(type) {
  let url;
  if (type === 'price') {
    const value = document.getElementById('minPrice').value;
    if (value === '' || Number(value) < 0) { notify('Enter a minimum price of zero or more'); return; }
    url = `${API}/reports/price?minPrice=${encodeURIComponent(value)}`;
  } else if (type === 'category') {
    const value = document.getElementById('categoryReport').value.trim();
    if (!value) { notify('Enter a category'); return; }
    url = `${API}/reports/category?category=${encodeURIComponent(value)}`;
  } else {
    const value = Number(document.getElementById('limit').value);
    if (!Number.isInteger(value) || value < 1 || value > 100) { notify('Limit must be between 1 and 100'); return; }
    url = `${API}/reports/top-stock?limit=${value}`;
  }

  try {
    const result = await request(url) || [];
    document.getElementById('reportPanel').innerHTML = `
      <div class="card border"><div class="card-body">
        <h6 class="mb-3">Report Results (${result.length})</h6>
        <div class="table-responsive"><table class="table table-sm align-middle mb-0">
          <thead><tr><th>ID</th><th>Product</th><th>Category</th><th>Price</th><th>Quantity</th></tr></thead>
          <tbody>${result.map(product => `<tr>
            <td>${Number(product.productId)}</td><td>${escapeHtml(product.productName)}</td>
            <td>${escapeHtml(product.category)}</td><td>₹${Number(product.price).toFixed(2)}</td>
            <td>${Number(product.quantity)}</td>
          </tr>`).join('') || '<tr><td colspan="5">No matching products</td></tr>'}</tbody>
        </table></div>
      </div></div>`;
  } catch (error) { notify(error.message); }
}
