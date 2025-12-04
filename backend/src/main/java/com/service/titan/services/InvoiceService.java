package com.service.titan.services;

import com.google.gson.Gson;
import com.service.titan.dto.Request.InvoiceRequestDto;
import com.service.titan.dto.Response.InvoiceResponseDto;
import com.service.titan.dto.Response.ResponseDto;
import com.service.titan.entity.Invoice;
import com.service.titan.entity.JobType;
import com.service.titan.repository.RepositoryAccessor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InvoiceService {
    private final Logger LOGGER = LoggerFactory.getLogger(InvoiceService.class);

    @Autowired
    private Gson gson;
    public ResponseDto<String> saveInvoice(InvoiceRequestDto invoiceRequestDto) {

        LOGGER.info("[InvoiceService >> saveInvoice] Creating new invoice with details : {}", gson.toJson(invoiceRequestDto));
        try{
            Invoice invoice = Invoice.builder()
                    .invoiceNumber(invoiceRequestDto.getInvoiceNumber())
                    .amount(invoiceRequestDto.getAmount())
                    .dueDate(invoiceRequestDto.getDueDate())
                    .issueDate(invoiceRequestDto.getIssueDate())
                    .status(invoiceRequestDto.getStatus())
                    .build();
            RepositoryAccessor.getInvoiceRepository().save(invoice);
            return new ResponseDto<>(
                    HttpStatus.OK.value(),
                    "successfully save invoice",
                    HttpStatus.OK,
                    null);

        }catch (Exception e) {
            LOGGER.error("[InvoiceService >> saveInvoice] Failed to create invoice", e);
            throw new RuntimeException(e);
        }
    }

    public ResponseDto<InvoiceResponseDto> getInvoiceById(Long id) {
        LOGGER.info("[InvoiceService >> getInvoiceById] Fetching invoice with id : {}", id);
        try {
            Invoice invoice = RepositoryAccessor.getInvoiceRepository().findByIdAndIsActiveAndIsDeleted(id,true,false).orElseThrow(() -> new RuntimeException("Invoice not found"));
            InvoiceResponseDto invoiceResponseDto = InvoiceResponseDto.builder()
                    .id(invoice.getId())
                    .invoiceNumber(invoice.getInvoiceNumber())
                    .amount(invoice.getAmount())
                    .dueDate(invoice.getDueDate())
                    .issueDate(invoice.getIssueDate())
                    .status(invoice.getStatus())
                    .build();
            return new ResponseDto<>(
                    HttpStatus.OK.value(),
                    "successfully fetched invoice",
                    HttpStatus.OK,
                    invoiceResponseDto);
        } catch (Exception e) {
            LOGGER.error("[InvoiceService >> getInvoiceById] Failed to fetch invoice", e);
            throw new RuntimeException(e);
        }
    }

    public ResponseDto<List<InvoiceResponseDto>> getAllInvoice() {
        LOGGER.info("[InvoiceService >> getAllInvoice] Fetching all invoices");
        try {
            List<Invoice> invoices = RepositoryAccessor.getInvoiceRepository().findAllByIsActiveAndIsDeleted(true,false);
            List<InvoiceResponseDto> invoiceResponseDtos = invoices.stream().map(invoice -> InvoiceResponseDto.builder()
                    .id(invoice.getId())
                    .invoiceNumber(invoice.getInvoiceNumber())
                    .amount(invoice.getAmount())
                    .dueDate(invoice.getDueDate())
                    .issueDate(invoice.getIssueDate())
                    .status(invoice.getStatus())
                    .build()).toList();
            return new ResponseDto<>(
                    HttpStatus.OK.value(),
                    "successfully fetched all invoices",
                    HttpStatus.OK,
                    invoiceResponseDtos);
        } catch (Exception e) {
            LOGGER.error("[InvoiceService >> getAllInvoice] Failed to fetch invoices", e);
            throw new RuntimeException(e);
        }
    }

    public ResponseDto<String> updateInvoice(InvoiceRequestDto invoiceRequestDto) {
        LOGGER.info("[InvoiceService >> updateInvoice] Updating invoice with details : {}", gson.toJson(invoiceRequestDto));
        try {
            Invoice invoice = RepositoryAccessor.getInvoiceRepository().findByIdAndIsActiveAndIsDeleted(invoiceRequestDto.getId(), true, false).orElseThrow(() -> new RuntimeException("Invoice not found"));

            invoice.setInvoiceNumber(invoiceRequestDto.getInvoiceNumber());
            invoice.setAmount(invoiceRequestDto.getAmount());
            invoice.setDueDate(invoiceRequestDto.getDueDate());
            invoice.setIssueDate(invoiceRequestDto.getIssueDate());
            invoice.setStatus(invoiceRequestDto.getStatus());

            RepositoryAccessor.getInvoiceRepository().save(invoice);
            return new ResponseDto<>(
                    HttpStatus.OK.value(),
                    "successfully updated invoice",
                    HttpStatus.OK,
                    null);
        } catch (Exception e) {
            LOGGER.error("[InvoiceService >> updateInvoice] Failed to update invoice", e);
            throw new RuntimeException(e);
        }
    }

    public ResponseDto<String> deleteInvoice(Long id) {
        LOGGER.info("[InvoiceService >> deleteInvoice] Deleting invoice with id : {}", id);
        try {
            Invoice invoice = RepositoryAccessor.getInvoiceRepository().findByIdAndIsActiveAndIsDeleted(id, true, false).orElseThrow(() -> new RuntimeException("Invoice not found"));
            invoice.setActive(false);
            invoice.setDeleted(true);
            RepositoryAccessor.getInvoiceRepository().save(invoice);
            return new ResponseDto<>(
                    HttpStatus.OK.value(),
                    "successfully deleted invoice",
                    HttpStatus.OK,
                    null);
        } catch (Exception e) {
            LOGGER.error("[InvoiceService >> deleteInvoice] Failed to delete invoice", e);
            throw new RuntimeException(e);
        }
    }
}
