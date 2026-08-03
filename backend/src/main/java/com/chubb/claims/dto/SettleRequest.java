package com.chubb.claims.dto;
import java.math.BigDecimal;
public class SettleRequest {
    private BigDecimal settledAmount;
    public BigDecimal getSettledAmount() { return settledAmount; }
    public void setSettledAmount(BigDecimal settledAmount) { this.settledAmount = settledAmount; }
}