<template> 


    <div>
        <div class="row card-container">
            <div class="col shoppingCart-card" v-for="shoppingCart in shoppingCarts" :key="shoppingCart.shoppingCartId">
                <div class="shoppingCart-info">
                
                         <div class="shoppingCart-image">
                            <img :src="require('@/assets/a01.png')" alt="ShoppingCart image" class="shoppingCart-img" />
                        </div>

        		<div class="shoppingCart-name"><a :href="'#shoppingCart/' +  shoppingCart.shoppingCartId"  target="_blank" class="shoppingCart-link">{{ shoppingCart.quantity }}</a></div>
		  	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        shoppingCarts: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.shoppingCart-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.shoppingCart-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.shoppingCart-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.shoppingCart-info {
    margin-top: 0px;
}

.shoppingCart-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.shoppingCart-details p {
    margin-top: 0px;
    text-align: left;
}

.shoppingCart-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.shoppingCart-image {
	height: 200px;

}

.shoppingCart-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
