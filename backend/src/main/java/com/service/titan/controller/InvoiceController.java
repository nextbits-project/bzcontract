package com.service.titan.controller;

import com.service.titan.dto.Request.InvoiceRequestDto;
import com.service.titan.dto.Request.JobTypeRequest;
import com.service.titan.dto.Response.InvoiceResponseDto;
import com.service.titan.dto.Response.JobTypeResponse;
import com.service.titan.dto.Response.ResponseDto;
import com.service.titan.repository.ServiceAccessor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("invoice")
public class InvoiceController {
    @PostMapping("save")
    public ResponseDto<String> saveInvoice(@RequestBody InvoiceRequestDto invoiceRequestDto){
        return ServiceAccessor.getInvoiceService().saveInvoice(invoiceRequestDto);
    }

    @GetMapping("get-by-id/{id}")
    public ResponseDto<InvoiceResponseDto> getInvoiceById(Long id){
        return ServiceAccessor.getInvoiceService().getInvoiceById(id);
    }

    @GetMapping("get-all")
    public ResponseDto<List<InvoiceResponseDto>> getAllInvoice(){
        return ServiceAccessor.getInvoiceService().getAllInvoice();
    }

    @PutMapping("update")
    public ResponseDto<String> updateInvoice(@RequestBody InvoiceRequestDto invoiceRequestDto) {
        return ServiceAccessor.getInvoiceService().updateInvoice(invoiceRequestDto);
    }
    @DeleteMapping("delete/{id}")
    public ResponseDto<String> deleteInvoice(@PathVariable Long id) {
        return ServiceAccessor.getInvoiceService().deleteInvoice(id);
    }
}
