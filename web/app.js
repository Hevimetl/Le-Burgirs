const products = [
    {
        id: 1,
        name: "Chickenjoy",
        description: "Crispy and juicy fried chicken with a golden, savory finish.",
        price: 89,
        category: "Meals",
        tag: "Bestseller",
        image: "../src/images/products/1pc-Chickenjoy-Solo.png"
    },
    {
        id: 2,
        name: "Yumburger",
        description: "A classic burger layered with creamy special dressing.",
        price: 45,
        category: "Meals",
        tag: "Classic",
        image: "../src/images/products/Yumburger-Solo.png"
    },
    {
        id: 3,
        name: "Jolly Hotdog",
        description: "A warm hotdog sandwich with cheese and special sauce.",
        price: 70,
        category: "Meals",
        tag: "Popular",
        image: "../src/images/products/jolly-hotdog.png"
    },
    {
        id: 4,
        name: "Peach Mango Pie",
        description: "A crisp golden pie filled with sweet peach and mango.",
        price: 45,
        category: "Desserts",
        tag: "Sweet",
        image: "../src/images/products/Peach-Mango-Pie.png"
    },
    {
        id: 5,
        name: "Jolly Crispy Fries",
        description: "Golden crispy fries finished with a tasty seasoning.",
        price: 65,
        category: "Sides",
        tag: "Crunchy",
        image: "../src/images/products/fries.png"
    },
    {
        id: 6,
        name: "Jolly Float",
        description: "A refreshing cola float topped with vanilla ice cream.",
        price: 50,
        category: "Desserts",
        tag: "Refreshing",
        image: "../src/images/products/float.png"
    }
];

const state = {
    category: "All",
    query: "",
    quantities: {},
    cart: [],
    history: [
        { id: "LB-1048", name: "Chickenjoy + Jolly Float", date: "Today, 12:42 PM", total: 139 },
        { id: "LB-1037", name: "Yumburger + Crispy Fries", date: "Yesterday, 6:18 PM", total: 110 },
        { id: "LB-1021", name: "Peach Mango Pie", date: "Dec 14, 2026", total: 45 }
    ]
};

const loginScreen = document.querySelector("#login-screen");
const app = document.querySelector("#app");
const menuGrid = document.querySelector("#menu-grid");
const cartPanel = document.querySelector("#cart-panel");
const cartOverlay = document.querySelector("#cart-overlay");
const cartItems = document.querySelector("#cart-items");
const cartEmpty = document.querySelector("#cart-empty");
const cartCount = document.querySelector("#cart-count");
const cartSubtotal = document.querySelector("#cart-subtotal");
const cartTotal = document.querySelector("#cart-total");
const checkoutButton = document.querySelector("#checkout-button");
const toast = document.querySelector("#toast");

function formatPeso(value) {
    return `₱${value.toFixed(2)}`;
}

function enterApp(username = "Guest") {
    document.querySelector("#welcome-name").textContent = username || "Guest";
    loginScreen.classList.add("hidden");
    app.classList.remove("hidden");
    app.setAttribute("aria-hidden", "false");
    renderMenu();
    renderHistory();
    updateCart();
}

function renderMenu() {
    const filtered = products.filter(product => {
        const categoryMatch = state.category === "All" || product.category === state.category;
        const queryMatch = product.name.toLowerCase().includes(state.query.toLowerCase());
        return categoryMatch && queryMatch;
    });

    menuGrid.innerHTML = filtered.map(product => {
        const quantity = state.quantities[product.id] || 1;
        return `
            <article class="food-card">
                <div class="food-card__image">
                    <span class="food-card__tag">${product.tag}</span>
                    <img src="${product.image}" alt="${product.name}">
                </div>
                <div class="food-card__body">
                    <div class="food-card__title">
                        <h3>${product.name}</h3>
                        <strong>${formatPeso(product.price)}</strong>
                    </div>
                    <p>${product.description}</p>
                    <div class="food-card__footer">
                        <div class="quantity-control" aria-label="Quantity for ${product.name}">
                            <button type="button" data-action="decrease" data-id="${product.id}" aria-label="Decrease quantity">−</button>
                            <span>${quantity}</span>
                            <button type="button" data-action="increase" data-id="${product.id}" aria-label="Increase quantity">+</button>
                        </div>
                        <button class="add-button" type="button" data-action="add" data-id="${product.id}">
                            Add to cart
                        </button>
                    </div>
                </div>
            </article>
        `;
    }).join("");

    if (!filtered.length) {
        menuGrid.innerHTML = `<div class="history-empty">No dishes match your search. Try another craving.</div>`;
    }
}

function updateQuantity(id, change) {
    const current = state.quantities[id] || 1;
    state.quantities[id] = Math.max(1, Math.min(10, current + change));
    renderMenu();
}

function addToCart(id) {
    const product = products.find(item => item.id === id);
    const quantity = state.quantities[id] || 1;
    const existing = state.cart.find(item => item.id === id);

    if (existing) {
        existing.quantity += quantity;
    } else {
        state.cart.push({ ...product, quantity });
    }

    updateCart();
    showToast(`${quantity} × ${product.name} added to your cart`);
}

function removeFromCart(id) {
    state.cart = state.cart.filter(item => item.id !== id);
    updateCart();
}

function updateCart() {
    const itemCount = state.cart.reduce((sum, item) => sum + item.quantity, 0);
    const total = state.cart.reduce((sum, item) => sum + item.price * item.quantity, 0);

    cartCount.textContent = itemCount;
    cartSubtotal.textContent = formatPeso(total);
    cartTotal.textContent = formatPeso(total);
    checkoutButton.disabled = state.cart.length === 0;
    cartEmpty.classList.toggle("hidden", state.cart.length > 0);

    cartItems.innerHTML = state.cart.map(item => `
        <article class="cart-item">
            <img src="${item.image}" alt="">
            <div>
                <strong>${item.name}</strong>
                <span>${item.quantity} × ${formatPeso(item.price)}</span>
            </div>
            <div class="cart-item__actions">
                <strong>${formatPeso(item.price * item.quantity)}</strong>
                <button class="remove-item" type="button" data-remove="${item.id}">Remove</button>
            </div>
        </article>
    `).join("");
}

function openCart() {
    cartPanel.classList.add("open");
    cartOverlay.classList.add("open");
    cartPanel.setAttribute("aria-hidden", "false");
}

function closeCart() {
    cartPanel.classList.remove("open");
    cartOverlay.classList.remove("open");
    cartPanel.setAttribute("aria-hidden", "true");
}

function checkout() {
    if (!state.cart.length) return;
    const total = state.cart.reduce((sum, item) => sum + item.price * item.quantity, 0);
    const names = state.cart.map(item => item.name).join(" + ");
    state.history.unshift({
        id: `LB-${Math.floor(1000 + Math.random() * 8999)}`,
        name: names,
        date: "Just now",
        total
    });
    state.cart = [];
    updateCart();
    renderHistory();
    closeCart();
    showToast("Order placed successfully — thank you!");
}

function renderHistory() {
    const historyList = document.querySelector("#history-list");
    if (!state.history.length) {
        historyList.innerHTML = `<div class="history-empty">No orders yet. Your next favorite is waiting on the menu.</div>`;
        return;
    }

    historyList.innerHTML = state.history.map(order => `
        <article class="history-row">
            <div class="history-row__icon">🍔</div>
            <div>
                <strong>${order.name}</strong>
                <span>${order.id} · ${order.date}</span>
            </div>
            <strong class="history-row__price">${formatPeso(order.total)}</strong>
        </article>
    `).join("");
}

function switchView(viewName) {
    document.querySelectorAll(".view").forEach(view => view.classList.remove("active"));
    document.querySelector(`#${viewName}-view`).classList.add("active");
    document.querySelectorAll(".nav-item[data-view]").forEach(item => {
        item.classList.toggle("active", item.dataset.view === viewName);
    });
    document.querySelector(".sidebar").classList.remove("open");
    window.scrollTo({ top: 0, behavior: "smooth" });
}

let toastTimer;
function showToast(message) {
    toast.textContent = message;
    toast.classList.add("show");
    clearTimeout(toastTimer);
    toastTimer = setTimeout(() => toast.classList.remove("show"), 2400);
}

document.querySelector("#login-form").addEventListener("submit", event => {
    event.preventDefault();
    const username = document.querySelector("#username").value.trim();
    enterApp(username || "Guest");
});

document.querySelector("#guest-login").addEventListener("click", () => enterApp("Guest"));

document.querySelector("#register-link").addEventListener("click", () => {
    document.querySelector("#username").focus();
    document.querySelector("#username").placeholder = "Guest showcase — no account needed";
});

document.querySelector("#logout-button").addEventListener("click", () => {
    app.classList.add("hidden");
    app.setAttribute("aria-hidden", "true");
    loginScreen.classList.remove("hidden");
    closeCart();
});

document.querySelectorAll("[data-view]").forEach(button => {
    button.addEventListener("click", event => {
        event.preventDefault();
        switchView(button.dataset.view);
    });
});

document.querySelector("#menu-toggle").addEventListener("click", () => {
    document.querySelector(".sidebar").classList.toggle("open");
});

document.querySelector("#browse-menu").addEventListener("click", () => {
    document.querySelector(".section-heading").scrollIntoView({ behavior: "smooth" });
});

document.querySelector("#category-tabs").addEventListener("click", event => {
    const tab = event.target.closest("[data-category]");
    if (!tab) return;
    state.category = tab.dataset.category;
    document.querySelectorAll(".category-tab").forEach(item => item.classList.toggle("active", item === tab));
    renderMenu();
});

document.querySelector("#menu-search").addEventListener("input", event => {
    state.query = event.target.value;
    switchView("menu");
    renderMenu();
});

menuGrid.addEventListener("click", event => {
    const button = event.target.closest("[data-action]");
    if (!button) return;
    const id = Number(button.dataset.id);
    if (button.dataset.action === "increase") updateQuantity(id, 1);
    if (button.dataset.action === "decrease") updateQuantity(id, -1);
    if (button.dataset.action === "add") addToCart(id);
});

cartItems.addEventListener("click", event => {
    const button = event.target.closest("[data-remove]");
    if (button) removeFromCart(Number(button.dataset.remove));
});

document.querySelector("#cart-button").addEventListener("click", openCart);
document.querySelector("#close-cart").addEventListener("click", closeCart);
cartOverlay.addEventListener("click", closeCart);
checkoutButton.addEventListener("click", checkout);

document.querySelector("#clear-history").addEventListener("click", () => {
    state.history = [];
    renderHistory();
    showToast("Demo order history cleared");
});

document.addEventListener("keydown", event => {
    if (event.key === "Escape") closeCart();
});
