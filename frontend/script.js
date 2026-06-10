fetch("http://localhost:8080/products")
.then(response => response.json())
.then(data => {

    console.log(data);

    let output = "";

    data.forEach(product => {

        output += `
        
        <div class="card">
            <h2>${product.pname}</h2>
            <h3>₹${product.price}</h3>
            <p>${product.features}</p>

            <button>Buy Now</button>
        </div>

        `;

    });

    document.getElementById("productContainer").innerHTML = output;

})
.catch(error => {

    console.log(error);

});