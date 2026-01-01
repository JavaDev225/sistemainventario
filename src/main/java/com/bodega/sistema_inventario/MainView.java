package com.bodega.sistema_inventario;

import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;
import jakarta.annotation.security.PermitAll;

@Route("") // Esta anotación hace que esta sea la vista principal (localhost:8080)
@PermitAll  // Permite acceso a todos los usuarios autenticados
public class MainView extends VerticalLayout {
    
    public MainView() {
        // Título principal
        H1 title = new H1("🏪 Sistema de Inventario - Negocio de Succionador de tubos");
        title.getStyle()
            .set("color", "#2E5BFF")
            .set("margin-bottom", "20px");
        
        // Subtítulo
        Paragraph subtitle = new Paragraph("Bienvenido al sistema de gestión de inventario");
        subtitle.getStyle()
            .set("font-size", "18px")
            .set("color", "#666");
        
        // Tarjetas informativas
        VerticalLayout cards = new VerticalLayout();
        cards.setSpacing(true);
        cards.setPadding(false);
        
        // Tarjeta 1
        VerticalLayout card1 = createCard("📦 Productos", "Gestione su inventario de productos");
        // Tarjeta 2
        VerticalLayout card2 = createCard("📊 Dashboard", "Vea reportes y estadísticas");
        // Tarjeta 3
        VerticalLayout card3 = createCard("👤 Usuarios", "Administre usuarios del sistema");
        
        cards.add(card1, card2, card3);
        
        // Agregar todo a la vista
        add(title, subtitle, cards);
        
        // Estilo del layout principal
        setSizeFull();
        setPadding(true);
        setSpacing(true);
        setAlignItems(Alignment.CENTER);
        setJustifyContentMode(JustifyContentMode.START);
    }
    
    private VerticalLayout createCard(String title, String description) {
        VerticalLayout card = new VerticalLayout();
        
        H1 cardTitle = new H1(title);
        cardTitle.getStyle()
            .set("font-size", "20px")
            .set("margin", "0");
        
        Paragraph cardDesc = new Paragraph(description);
        cardDesc.getStyle()
            .set("color", "#888")
            .set("margin", "5px 0 0 0");
        
        card.add(cardTitle, cardDesc);
        card.getStyle()
            .set("background", "white")
            .set("border-radius", "8px")
            .set("padding", "20px")
            .set("box-shadow", "0 2px 4px rgba(0,0,0,0.1)")
            .set("width", "300px");
        
        return card;
    }
}