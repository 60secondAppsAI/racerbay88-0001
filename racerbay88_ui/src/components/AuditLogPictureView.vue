<template> 


    <div>
        <div class="row card-container">
            <div class="col auditLog-card" v-for="auditLog in auditLogs" :key="auditLog.auditLogId">
                <div class="auditLog-info">
                
                         <div class="auditLog-image">
                            <img :src="require('@/assets/a01.png')" alt="AuditLog image" class="auditLog-img" />
                        </div>

        		<div class="auditLog-name"><a :href="'#auditLog/' +  auditLog.auditLogId"  target="_blank" class="auditLog-link">{{ auditLog.action }}</a></div>
		  	        		<div class="auditLog-detail">{{ auditLog.date }}</div>
	  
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
        auditLogs: Array,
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

.auditLog-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.auditLog-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.auditLog-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.auditLog-info {
    margin-top: 0px;
}

.auditLog-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.auditLog-details p {
    margin-top: 0px;
    text-align: left;
}

.auditLog-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.auditLog-image {
	height: 200px;

}

.auditLog-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
