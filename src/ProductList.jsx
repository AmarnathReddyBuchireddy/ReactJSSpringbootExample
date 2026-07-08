const ProductList = ({ products }) => {

    if (!products || products.length === 0) {
        return <h4>No Products Available</h4>;
    }

    return (
        <div className="row">
            {products.map((product) => (
                <div
                    className="col-lg-4 col-md-6 col-sm-12 mb-4"
                    key={product.id}
                >
                    <div className="card h-100">
                        <img
                            src={product.imageUrl || "https://placehold.co/600x400"}
                            className="card-img-top"
                            alt={product.name}
                            
                        />

                        <div className="card-body">
                            <h6 className="card-title">{product.name}</h6>

                            <p className="card-text">
                                {product.description}
                            </p>

                            <p className="card-text">
                                <strong>${product.price?.toFixed(2)}</strong>
                            </p>
                        </div>
                    </div>
                </div>
            ))}
        </div>
    );
};

export default ProductList;