package com.bolsadeideas.springboot.app.view.pdf;

import java.awt.Color;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.view.document.AbstractPdfView;

import com.bolsadeideas.springboot.app.models.entity.Factura;
import com.bolsadeideas.springboot.app.models.entity.ItemFactura;
import com.lowagie.text.Document;
import com.lowagie.text.Phrase;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

@Component("factura/ver")
public class FacturaPdfView extends AbstractPdfView{

	@Override
	protected void buildPdfDocument(Map<String, Object> model, Document document, PdfWriter writer,
			HttpServletRequest request, HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		
		Factura factura = (Factura) model.get("factura");
		
		PdfPTable tableDc = new PdfPTable(1);
		tableDc.setSpacingAfter(20);
		
		PdfPCell cell = null;
		
		cell = new PdfPCell(new Phrase("Datos del Cliente"));
		cell.setBackgroundColor(new Color(184,218,255));
		cell.setPadding(8f);
		tableDc.addCell(cell);
		
		tableDc.addCell(factura.getCliente().getNombre() + " " + factura.getCliente().getApellido() );
		tableDc.addCell(factura.getCliente().getEmail());
				
		PdfPTable tableDf = new PdfPTable(1);
		tableDf.setSpacingAfter(20);
		
		cell = new PdfPCell(new Phrase("Datos de la Factura"));
		cell.setBackgroundColor(new Color(195,230,203));
		cell.setPadding(8f);
		tableDf.addCell(cell);
		
		tableDf.addCell("Folio: " + factura.getId());
		tableDf.addCell("Descripcion: " + factura.getDescripcion());
		tableDf.addCell("Fecha: " + factura.getCreateAt());

		document.add(tableDc);
		document.add(tableDf);
		
		PdfPTable tablePPCT = new PdfPTable(4);
		tablePPCT.addCell("Producto");
		tablePPCT.addCell("Precio:");
		tablePPCT.addCell("Cantidad:");
		tablePPCT.addCell("Total:");
		
		for(ItemFactura item : factura.getItems()) {
			tablePPCT.setWidths(new float [] {3.5f, 1, 1, 1});
			tablePPCT.addCell(item.getProducto().getNombre());
			tablePPCT.addCell(item.getProducto().getPrecio().toString());
			
			cell = new PdfPCell(new Phrase(item.getCantidad().toString()));
			cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			
			tablePPCT.addCell(cell);
			tablePPCT.addCell(item.calcularImporte().toString());
		}
		
		cell = new PdfPCell(new Phrase("Total: "));
		cell.setColspan(3);
		cell.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
		tablePPCT.addCell(cell);
		
		tablePPCT.addCell(factura.getTotal().toString());
		
		
		document.add(tablePPCT);
	}

}
