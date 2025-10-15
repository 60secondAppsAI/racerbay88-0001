<template> 


    <div>
        <div class="row card-container">
            <div class="col role-card" v-for="role in roles" :key="role.roleId">
                <div class="role-info">
                
                         <div class="role-image">
                            <img :src="require('@/assets/a01.png')" alt="Role image" class="role-img" />
                        </div>

        		<div class="role-name"><a :href="'#role/' +  role.roleId"  target="_blank" class="role-link">{{ role.name }}</a></div>
		  	        		<div class="role-detail">{{ role.description }}</div>
	  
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
        roles: Array,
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

.role-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.role-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.role-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.role-info {
    margin-top: 0px;
}

.role-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.role-details p {
    margin-top: 0px;
    text-align: left;
}

.role-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.role-image {
	height: 200px;

}

.role-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
