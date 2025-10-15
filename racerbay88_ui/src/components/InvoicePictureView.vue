<template> 


    <div>
        <div class="row card-container">
            <div class="col invoice-card" v-for="invoice in invoices" :key="invoice.invoiceId">
                <div class="invoice-info">
                
                         <div class="invoice-image">
                            <img :src="require('@/assets/a01.png')" alt="Invoice image" class="invoice-img" />
                        </div>

        		<div class="invoice-name"><a :href="'#invoice/' +  invoice.invoiceId"  target="_blank" class="invoice-link">{{ invoice.totalAmount }}</a></div>
		  	        		<div class="invoice-detail">{{ invoice.invoiceDate }}</div>
	  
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
        invoices: Array,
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

.invoice-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.invoice-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.invoice-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.invoice-info {
    margin-top: 0px;
}

.invoice-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.invoice-details p {
    margin-top: 0px;
    text-align: left;
}

.invoice-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.invoice-image {
	height: 200px;

}

.invoice-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
