package org.br.mineracao.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

@Jacksonized
@Data
@Builder
@AllArgsConstructor
public class USDBRL {
    public String code;
    public String codein;
    public String name;
    public String ask;
    public String varBid;
    public String bid;
    public String high;
    public String low;
    public String percentChange;
    public String timeStamp;
    public String create_date;

}
