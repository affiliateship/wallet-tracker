package com.cointracker.backend.controller;

import com.cointracker.backend.dto.WalletRequest;
import com.cointracker.backend.dto.WalletResponse;
import com.cointracker.backend.service.WalletService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/wallets")
@Tag(name = "Wallet", description = "Operations pertaining to wallet")
public class WalletController {

  @Autowired WalletService walletService;

  @Operation(summary = "Get all wallet addresses")
  @GetMapping()
  public ResponseEntity<List<WalletResponse>> getAddresses(
      @RequestParam(defaultValue = "50", required = false) Integer limit,
      @RequestParam(defaultValue = "0", required = false) Integer offset) {
    List<WalletResponse> walletList = this.walletService.findAll(limit, offset);
    return new ResponseEntity<>(walletList, HttpStatus.OK);
  }

  @Operation(summary = "Get wallet by address")
  @GetMapping("/{address}")
  public ResponseEntity<WalletResponse> getWallet(@PathVariable String address) {
    WalletResponse wallet = this.walletService.getWallet(address);
    return new ResponseEntity<>(wallet, HttpStatus.OK);
  }

  @Operation(summary = "Add wallet")
  @PostMapping()
  public ResponseEntity<WalletResponse> createAddress(@RequestBody WalletRequest addressRequest) {
    WalletResponse response = walletService.createWallet(addressRequest);
    return ResponseEntity.status(HttpStatus.CREATED).body(response);
  }

  @Operation(summary = "Delete wallet by address")
  @DeleteMapping("/{address}")
  public ResponseEntity<Void> delete(@PathVariable String address) {
    walletService.deleteWallet(address);
    return new ResponseEntity<>(HttpStatus.NO_CONTENT);
  }
}
