package org.arinfo.easystation.security.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class ChangementMDPReq {
        private String userName;
        private String ancMdp;
        private String nmdp;
        private String cnmpd;
}
