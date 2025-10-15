<template> 


    <div>
        <div class="row card-container">
            <div class="col address-card" v-for="address in addresss" :key="address.addressId">
                <div class="address-info">
                
                         <div class="address-image">
                            <img :src="require('@/assets/a01.png')" alt="Address image" class="address-img" />
                        </div>

        		<div class="address-name"><a :href="'#address/' +  address.addressId"  target="_blank" class="address-link">{{ address.street }}</a></div>
		  	        		<div class="address-detail">{{ address.city }}</div>
	        		<div class="address-detail">{{ address.postalCode }}</div>
	        		<div class="address-detail">{{ address.country }}</div>
	  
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
        addresss: Array,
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

.address-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.address-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.address-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.address-info {
    margin-top: 0px;
}

.address-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.address-details p {
    margin-top: 0px;
    text-align: left;
}

.address-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.address-image {
	height: 200px;

}

.address-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
