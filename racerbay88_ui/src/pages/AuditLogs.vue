<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card class="card-plain">
          <!-- <template slot="header">
            <h4 class="card-title">Table on Plain Background</h4>
            <p class="category">Here is a subtitle for this table</p>
          </template>-->
          <div class="table-full-width text-left">
            <auditLog-table
            v-if="auditLogs && auditLogs.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:auditLogs="auditLogs"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-audit-logs="getAllAuditLogs"
             >

            </auditLog-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import AuditLogTable from "@/components/AuditLogTable";
import AuditLogService from "../services/AuditLogService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    AuditLogTable,
  },
  data() {
    return {
      auditLogs: [],
	  totalElements: 0,
      page: 0,
      searchQuery: '',     
      table1: {
        title: "Simple Table",
        columns: [...tableColumns],
        data: [...tableData],
      },
    };
  },
  methods: {
    async getAllAuditLogs(sortBy='auditLogId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await AuditLogService.getAllAuditLogs(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.auditLogs.length) {
					this.auditLogs = response.data.auditLogs;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching auditLogs:", error);
        }
        
      } catch (error) {
        console.error("Error fetching auditLog details:", error);
      }
    },
  },
  mounted() {
    this.getAllAuditLogs();
  },
  created() {
    this.$root.$on('searchQueryForAuditLogsChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllAuditLogs();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllAuditLogs('auditLogId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
