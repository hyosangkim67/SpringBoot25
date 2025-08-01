package org.mbc.board.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.extern.log4j.Log4j2;

@Getter
@Setter
@Log4j2
public class MemberModifyDTO {


    private String mid;
    private String mpw;
    private String email;
    private boolean del;
    private boolean social;
}
