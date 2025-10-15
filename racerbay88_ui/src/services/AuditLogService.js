import http from "../http-common"; 

class AuditLogService {
  getAllAuditLogs(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/auditLog/auditLogs`, searchDTO);
  }
 

  get(auditLogId) {
    return this.getRequest(`/auditLog/${auditLogId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/auditLog?field=${matchData}`, null);
  }

  addAuditLog(data) {
    return http.post("/auditLog/addAuditLog", data);
  }

  update(data) {
  	return http.post("/auditLog/updateAuditLog", data);
  }
  
  uploadImage(data,auditLogId) {
  	return http.postForm("/auditLog/uploadImage/"+auditLogId, data);
  }




	postRequest(url, data) {
		return http.post(url, data);
      };

	getRequest(url, params) {
        return http.get(url, {
        	params: params
        });
    };

}

export default new AuditLogService();
