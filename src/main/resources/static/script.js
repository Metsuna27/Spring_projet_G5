const categoriesContainer = document.getElementById("categories");
const categoryCount = document.getElementById("category-count");
const bookCount = document.getElementById("book-count");
const status = document.getElementById("status");
const refreshButton = document.getElementById("refresh");

async function loadCategories() {
    status.textContent = "Chargement des données...";

    try {
        const response = await fetch("/api/categories");

        if (!response.ok) {
            throw new Error(`Erreur HTTP : ${response.status}`);
        }

        const categories = await response.json();

        displayCategories(categories);

        status.textContent = "Données chargées avec succès.";

    } catch (error) {
        status.textContent = error.message;
        console.error(error);
    }
}

function displayCategories(categories) {
    categoriesContainer.replaceChildren();

    categoryCount.textContent = categories.length;

    bookCount.textContent = categories.reduce(
        (total, category) => total + category.books.length,
        0
    );

    for (const category of categories) {
        const card = document.createElement("article");
        card.className = "category-card";

        const title = document.createElement("h3");
        title.textContent = category.name;

        const description = document.createElement("p");
        description.className = "category-description";
        description.textContent = category.description ?? "";

        card.append(title, description);

        if (category.books.length === 0) {
            const empty = document.createElement("p");
            empty.className = "empty";
            empty.textContent = "Aucun livre associé";

            card.appendChild(empty);
        } else {
            const list = document.createElement("ul");
            list.className = "book-list";

            for (const book of category.books) {
                const item = document.createElement("li");
                item.className = "book-item";

                const bookTitle = document.createElement("strong");
                bookTitle.textContent = book.title;

                const author = document.createElement("p");
                author.textContent = `Auteur : ${book.author}`;

                const isbn = document.createElement("p");
                isbn.textContent = `ISBN : ${book.isbn ?? "Non renseigné"}`;

                item.append(bookTitle, author, isbn);
                list.appendChild(item);
            }

            card.appendChild(list);
        }

        categoriesContainer.appendChild(card);
    }
}

refreshButton.addEventListener("click", loadCategories);

loadCategories();