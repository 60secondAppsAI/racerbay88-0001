<template> 


    <div>
        <div class="row card-container">
            <div class="col tag-card" v-for="tag in tags" :key="tag.tagId">
                <div class="tag-info">
                
                         <div class="tag-image">
                            <img :src="require('@/assets/a01.png')" alt="Tag image" class="tag-img" />
                        </div>

        		<div class="tag-name"><a :href="'#tag/' +  tag.tagId"  target="_blank" class="tag-link">{{ tag.name }}</a></div>
		  	        		<div class="tag-detail">{{ tag.description }}</div>
	  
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
        tags: Array,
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

.tag-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.tag-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.tag-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.tag-info {
    margin-top: 0px;
}

.tag-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.tag-details p {
    margin-top: 0px;
    text-align: left;
}

.tag-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.tag-image {
	height: 200px;

}

.tag-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
