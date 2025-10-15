<template> 


    <div>
        <div class="row card-container">
            <div class="col discount-card" v-for="discount in discounts" :key="discount.discountId">
                <div class="discount-info">
                
                         <div class="discount-image">
                            <img :src="require('@/assets/a01.png')" alt="Discount image" class="discount-img" />
                        </div>

        		<div class="discount-name"><a :href="'#discount/' +  discount.discountId"  target="_blank" class="discount-link">{{ discount.code }}</a></div>
		  	        		<div class="discount-detail">{{ discount.percentage }}</div>
	        		<div class="discount-detail">{{ discount.expiryDate }}</div>
	  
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
        discounts: Array,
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

.discount-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.discount-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.discount-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.discount-info {
    margin-top: 0px;
}

.discount-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.discount-details p {
    margin-top: 0px;
    text-align: left;
}

.discount-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.discount-image {
	height: 200px;

}

.discount-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
