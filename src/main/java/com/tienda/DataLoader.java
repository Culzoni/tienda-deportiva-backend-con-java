package com.tienda;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(DataLoader.class);
    private final ProductoRepository productoRepository;

    public DataLoader(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }   

    @Override
    public void run(String... args) {
        if (productoRepository.count() <= 1) {
            productoRepository.deleteAll();

            List<Producto> catalogoInicial = List.of(
                new Producto (
                    "Pelota Profesional FIFA Pro",
                    "Nro 5 termosellada de alta precision para cesped natural y sintético. Certificada por FIFA Quality Pro.",
                    90000.0,
                    "https://www.tiendadeportes.com.ar/media/catalog/product/cache/1/image/800x800/9df78eab33525d08d6e5fb8d27136e95/p/e/pelota-futbol-adidas-fifa-pro-n5-2023-2024.jpg"
                ),

                new Producto (
                    "Zapatillas Running Nitro",
                    "Amortiguacion ultraliviana con malla respirable para fondo",
                    120000.0,
                    "https://www.tiendadeportes.com.ar/media/catalog/product/cache/1/image/800x800/9df78eab33525d08d6e5fb8d27136e95/a/s/asics-nitro-2.jpg"
                ),
                new Producto (
                    "Short Depotivo Nike Dri-FIT",
                    "Cintura elastica con bolsillos laterales con cierre y tecnologia Dri-FIT para mantenerte seco",
                    35000.0,
                    "https://www.tiendadeportes.com.ar/media/catalog/product/cache/1/image/800x800/9df78eab33525d08d6e5fb8d27136e95/n/i/nike-dri-fit-short-2.jpg"
                ),
                new Producto (
                    "Bolso Gimnasio Pro 45L",
                    "Compartimiento separado para calzado y tela impermeable",
                    65000.0,
                    "https://www.tiendadeportes.com.ar/media/catalog/product/cache/1/image/800x800/9df78eab33525d08d6e5fb8d27136e95/b/o/bolso-gimnasio-pro-45l-2.jpg"
                ),

                new Producto (
                    "Botella Termica Acero Inoxidable 1L",
                    "Mantiene bebidas frias por 24hs con pico deportivo",
                    25000.0,
                    "https://www.tiendadeportes.com.ar/media/catalog/product/cache/1/image/800x800/9df78eab33525d08d6e5fb8d27136e95/b/o/botella-termica-acero-inoxidable-1l-2.jpg"
                )
            );

            productoRepository.saveAll(catalogoInicial);
            logger.info("Catalogo inicial cargado en PostgreSQL (" + catalogoInicial.size() + " productos)");
        }
    }
}