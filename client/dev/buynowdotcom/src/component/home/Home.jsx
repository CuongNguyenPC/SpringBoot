import React, {useState, useEffect} from "react";
import Hero from "../hero/Hero";
import Paginator from "../common/Paginator";
import {Card} from "react-bootstrap"
import {Link} from "react-router-dom"
import ProductImage from "../utils/ProductImage";
import {toast, ToastContainer} from "react-toastify";
import { setTotalItems } from "../../store/features/paginationSlice";
import {getDistinctProductsByName} from "../services/ProductService";
import { useSelector, useDispatch } from "react-redux";
import LoadSpinner from "../common/LoadSpinner";
import StockStatus from "../utils/StockStatus";


const Home = () =>{
    const dispatch = useDispatch();
    const[products, setProducts] = useState([]);
    const[filteredProducts, setFilteredProducts] = useState([]);
    const{searchQuery, selectedCategory}  = useSelector((state) => state.search);
    const[errorMessage, setErrorMessage] = useState(null);
    const {itemsPerPage, currentPage}= useSelector((state) => state.pagination);
    //const isLoading = useSelector((state) => state.product.isLoading);

useEffect(()=> {
    const getProducts = async () => {
        try {
            const response = await getDistinctProductsByName();
            setProducts(response.data);
        } catch (error) {
            setErrorMessage(error.message);
            toast.error(errorMessage);
        }
    };
    getProducts();
}, []);

  useEffect(()=>{
    const results = products.filter((product) => {
      const matchesQuery = product.name.toLowerCase().includes(searchQuery.toLowerCase());
      const matchesCategory = selectedCategory == "all" || 
      product.category.name.toLowerCase().includes(selectedCategory.toLowerCase());
      return matchesQuery && matchesCategory;
    })
    setFilteredProducts(results);
  }, [searchQuery, selectedCategory, products]);

  useEffect (()=> {
    dispatch(setTotalItems(filteredProducts.length));
  
  },[filteredProducts, dispatch]);


  const indexOfLastProduct = currentPage * itemsPerPage;
  const indexOfFirstProduct = indexOfLastProduct - itemsPerPage;
  const currentProducts = filteredProducts.slice(
    indexOfFirstProduct,
    indexOfLastProduct
  );
  
  // if (isLoading) {
  //   return (
  //     <div>
  //       <LoadSpinner />
  //     </div>
  //   );
  // }

  return (
    <>
      <Hero />
      <div className='d-flex flex-wrap justify-content-center p-5'>
        <ToastContainer />
        {currentProducts && currentProducts.map((product) => (
            <Card key={product.id} className='home-product-card'>
              <Link to={`/products/${product.name}`} className='link'>
                <div className='image-container'>
                  {product.images.length > 0 && (
                    <ProductImage productId={product.images[0].id} />
                  )}
                </div>
              </Link>


                <Card.Body>
                <p className='product-description'>
                  {product.name} - {product.description}
                </p>
                <h4 className='price'>$  {product.price}</h4>

              <StockStatus inventory={product.inventory} />

                <Link
                  to={`/products/${product.name}`}
                  className='shop-now-button'>
                  {" "}
                  Shop now
                </Link>
              </Card.Body>
            </Card>
          ))}
      </div>

      <Paginator />
    </>
  );
};

export default Home;
