package com.elsmasets.backend.service;

import com.elsmasets.backend.entity.Stock;
import com.elsmasets.backend.repository.StockRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StockService {

    private final StockRepository stockRepository;

    public List<Stock> obtenerTodos() {
        return stockRepository.findAll();
    }

    public Optional<Stock> obtenerPorId(Integer id) {
        return stockRepository.findById(id);
    }

    public Optional<Stock> obtenerPorProducto(Integer productoId) {
        return stockRepository.findByProductoId(productoId);
    }

    public List<Stock> obtenerStockBajoMinimo() {
        return stockRepository.findAll().stream()
                .filter(s -> s.getCantidadActual().compareTo(s.getCantidadMinima()) <= 0)
                .toList();
    }

    public Stock guardar(Stock stock) {
        return stockRepository.save(stock);
    }

    public void eliminar(Integer id) {
        stockRepository.deleteById(id);
    }
}