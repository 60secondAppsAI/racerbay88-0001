<template> 


    <div>
        <div class="row card-container">
            <div class="col watchlist-card" v-for="watchlist in watchlists" :key="watchlist.watchlistId">
                <div class="watchlist-info">
                
                         <div class="watchlist-image">
                            <img :src="require('@/assets/a01.png')" alt="Watchlist image" class="watchlist-img" />
                        </div>

  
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
        watchlists: Array,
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

.watchlist-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.watchlist-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.watchlist-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.watchlist-info {
    margin-top: 0px;
}

.watchlist-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.watchlist-details p {
    margin-top: 0px;
    text-align: left;
}

.watchlist-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.watchlist-image {
	height: 200px;

}

.watchlist-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
