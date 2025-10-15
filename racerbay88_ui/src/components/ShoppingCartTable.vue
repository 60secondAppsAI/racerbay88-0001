
<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">

              <h5 class="card-title">Shopping Carts</h5>
              
              <div>
                  <base-button class="btn btn-primary" @click="modalShoppingCarts = true">Add</base-button>
	              <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalShoppingCarts">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add ShoppingCart</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="ShoppingCartId" type="text" placeholder="Enter ShoppingCartId" v-model="shoppingCartToAdd.shoppingCartId"></base-input>
  <base-input label="Quantity" type="text" placeholder="Enter Quantity" v-model="shoppingCartToAdd.quantity"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
<div>
          <span class="table-title">ShoppingCarts</span>
          <span>({{this.totalElements}})</span>
          <span><a-pagination
				      :current="pagination.current"
				      :total="pagination.total"
				      :pageSize="pagination.pageSize"
				      @change="onTableChange"
				      show-size-changer
				      :pageSizeOptions="['5','10', '20', '30', '40']"
				      @showSizeChange="handleSizeChange"
				    /></span>
</div>
			<div class="toggle-view">
				<base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
			</div>

          <!-- Conditionally render the view based on the 'isTableView' flag -->
          <div v-if="isTableView">
            <!-- Render the existing Table View -->
            <a-table :columns="columnsBound" :data-source="shoppingCarts" :row-key="record => record.ShoppingCartId" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

	              <template slot="shoppingCartId" slot-scope="dataIndex">
	              	<router-link  :to="`/shoppingCart/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
	              </template>



             <template slot="lastModified" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="createdOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="endedOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="blackOutStartDate" slot-scope="dataIndex">
              	{{ formatDate(dataIndex) }}
              </template>
            </a-table>
          </div>
          <div v-else>
            <!-- Render the Picture View  -->
            <ShoppingCartPictureView :shoppingCarts="shoppingCarts" />
          </div>

        </card>
      </div>
    </div>

  </div>
</template>

<script>
import Modal from "@/components/Modal";
import BaseButton from "@/components/BaseButton";
import BaseInput from "@/components/BaseInput";
import NotificationTemplate from "@/pages/Notifications/NotificationTemplate";
import { Card } from "@/components/Card";
import ShoppingCartService from "../services/ShoppingCartService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import ShoppingCartPictureView from './ShoppingCartPictureView.vue';
import { formatDate, formatTime, formatCurrency, buildColumnsBound, toggleView, onTableChange, handleSizeChange, initializeColumns } from "@/utils/tvHelpers";


const shoppingCartsColumns = [
  "shoppingCartId",
  "shoppingCartId"
]

export default {
  props: {
    shoppingCarts: {
      type: Array,
      required: true,
    },
    totalElements: {
      type: Number,
      required: true,
    },
    page: {
      type: Number,
      required: true,
    },
  },
  components: {
    Card,
    Modal,
    BaseButton,
    BaseInput,
    Table,

    Pagination,
    ShoppingCartPictureView
  },

  data() {
    return {
      modalShoppingCarts: false,
        isTableView: false,

      columns: [
        {
          title: 'Shopping Cart Id',
		dataIndex: 'shoppingCartId',
          visible: true,
          scopedSlots: { customRender: 'shoppingCartId' },
          sorter: true
          //sorter: (a, b) => a.shoppingCartId - b.shoppingCartId,
          //sorter: (a, b) => a.shoppingCartId.localeCompare(b.shoppingCartId),
        },
        {
          title: 'Quantity',
		dataIndex: 'quantity',
          visible: true,
          scopedSlots: { customRender: 'quantity' },
          sorter: true
          //sorter: (a, b) => a.quantity - b.quantity,
          //sorter: (a, b) => a.quantity.localeCompare(b.quantity),
        },
      ],
			pagination: {
				current: 1,
				pageSize: 10,
				total: 0,
				showSizeChanger: true,
				showQuickJumper: true,
				showTotal: (total) => `Total ${total} shoppingCarts`,
			},

			shoppingCarts: [],
			shoppingCartToAdd: {},

			shoppingCartsTable: {
				columns: [...shoppingCartsColumns],
				data: [],
			},

			// New properties for sorting and searching
			sortBy: 'shoppingCartId',           // Column to sort by
			sortOrder: 'desc',     // Sort order (asc or desc)
			searchQuery: '',      // Search query
			searchLoading: false, // Initialize searchLoading property

			requestPageSize: null,
			requestPage: null,
		};
	},

	watch: {
		searchQuery: {
			handler: "handleSearchQueryChanged", // Call the fetchData method when searchQuery changes
			immediate: true, // Trigger immediately when the component is mounted
		},
		page(newPage) {
			this.pagination.current = newPage;
		},
		totalElements(newTotal) {
			this.pagination.total = newTotal;
		},
		pageSize(newSize) {
			this.pagination.pageSize = newSize;
		},
	},

	methods: {

		formatDate,
		formatTime,
	    formatCurrency,
		onTableChange,
		handleSizeChange,
		toggleView,
		initializeColumns,
  
		handleSearchQueryChanged() {
			console.log("handleSearchQueryChanged CALLED FROM @search")
			this.$root.$emit('searchQueryForShoppingCartsChanged', this.searchQuery);
		},
		onSearch(value) {
			console.log(value);
			this.searchQuery = value; // Update searchQuery when the user types
		},

		async renderShoppingCartsTable() {
			this.searchLoading = true; // Set searchLoading to true while fetching data
			this.searchLoading = false;
			
			this.pagination.total = this.totalElements;
			this.pagination.current = this.page;
			
			let shoppingCartsTableData = [];
			for (let i = 0; i < this.shoppingCarts.length; i++) {
				shoppingCartsTableData.push({
					id: i,
					shoppingCartId: this.shoppingCarts[i].shoppingCartId,
					shoppingCartId: this.shoppingCarts[i].shoppingCartId,
				});
			}
			this.searchLoading = false;
		},

		async emitPageRequest() {
			this.$emit('get-all-shopping-carts', this.sortBy, this.sortOrder, this.requestPage, this.requestPageSize);
		},

	    routingToUserDetail(id) {
	      this.$router.push({ name: 'UserDetail', params: { userId: id.toString() }})
	    },
	    routingToListingDetail(id) {
	      this.$router.push({ name: 'ListingDetail', params: { listingId: id.toString() }})
	    },
	    routingToBidDetail(id) {
	      this.$router.push({ name: 'BidDetail', params: { bidId: id.toString() }})
	    },
	    routingToCategoryDetail(id) {
	      this.$router.push({ name: 'CategoryDetail', params: { categoryId: id.toString() }})
	    },
	    routingToFeedbackDetail(id) {
	      this.$router.push({ name: 'FeedbackDetail', params: { feedbackId: id.toString() }})
	    },
	    routingToOrderDetail(id) {
	      this.$router.push({ name: 'OrderDetail', params: { orderId: id.toString() }})
	    },
	    routingToPaymentDetail(id) {
	      this.$router.push({ name: 'PaymentDetail', params: { paymentId: id.toString() }})
	    },
	    routingToAddressDetail(id) {
	      this.$router.push({ name: 'AddressDetail', params: { addressId: id.toString() }})
	    },
	    routingToShoppingCartDetail(id) {
	      this.$router.push({ name: 'ShoppingCartDetail', params: { shoppingCartId: id.toString() }})
	    },
	    routingToWatchlistDetail(id) {
	      this.$router.push({ name: 'WatchlistDetail', params: { watchlistId: id.toString() }})
	    },
	    routingToMessageDetail(id) {
	      this.$router.push({ name: 'MessageDetail', params: { messageId: id.toString() }})
	    },
	    routingToNotificationDetail(id) {
	      this.$router.push({ name: 'NotificationDetail', params: { notificationId: id.toString() }})
	    },
	    routingToReviewDetail(id) {
	      this.$router.push({ name: 'ReviewDetail', params: { reviewId: id.toString() }})
	    },
	    routingToDiscountDetail(id) {
	      this.$router.push({ name: 'DiscountDetail', params: { discountId: id.toString() }})
	    },
	    routingToSubscriptionDetail(id) {
	      this.$router.push({ name: 'SubscriptionDetail', params: { subscriptionId: id.toString() }})
	    },
	    routingToInvoiceDetail(id) {
	      this.$router.push({ name: 'InvoiceDetail', params: { invoiceId: id.toString() }})
	    },
	    routingToRoleDetail(id) {
	      this.$router.push({ name: 'RoleDetail', params: { roleId: id.toString() }})
	    },
	    routingToAuditLogDetail(id) {
	      this.$router.push({ name: 'AuditLogDetail', params: { auditLogId: id.toString() }})
	    },
	    routingToTagDetail(id) {
	      this.$router.push({ name: 'TagDetail', params: { tagId: id.toString() }})
	    },
	    routingToPromotionDetail(id) {
	      this.$router.push({ name: 'PromotionDetail', params: { promotionId: id.toString() }})
	    },
    
		async handleAddSubmitted() {
	      this.modalShoppingCarts = false;
	
	      const currentDate = new Date().getTime();
	      this.shoppingCartToAdd.created = currentDate;
	
	      const jsonData = JSON.stringify(this.shoppingCartToAdd);
	      console.log(jsonData);
	      
	      const res = await ShoppingCartService.addShoppingCart(jsonData);
	
	      if (res.status === 200) {
	        this.$notify({
	          component: NotificationTemplate,
	          icon: "tim-icons icon-bell-55",
	          type: "success",
	          timeout: 3000,
	        });
	      }
		},
	},
	computed: {
	    columnsBound() {
	      return buildColumnsBound(this.columns, this.sortBy, this.sortOrder);
	    }
	},
	mounted() {
	  	this.initializeColumns();
	    this.renderShoppingCartsTable();
	}
};
</script>

<style>
.modal-dialog {
  margin-top: -300px;
}
.ant-table-row  {
	text-align: center;
}
.ant-table-thead th span {
	text-align: center;
	width: 100%
}
.ant-table-fixed td span {
    text-align: center;
}

.table-title {
	font-size: 1.75rem;
	font-weight: bold;
	font-style: italic;
	color: rgb(52, 152, 219); 
	text-align: left;
	padding: 0px 15px;
}

.shoppingCart-link {
	color: #11ba81;
}

</style>
