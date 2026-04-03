package Especial;

import java.awt.Container;
import java.awt.Graphics2D;
import java.io.FileOutputStream;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.pdf.PdfContentByte;
import com.itextpdf.text.pdf.PdfWriter;
import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import javax.swing.JFileChooser;
import javax.swing.filechooser.FileNameExtensionFilter;

public class ExportarPDF {

    public static void exportarAPDF(Container container, String nombre) {
        JFileChooser chooser = new JFileChooser();
        FileNameExtensionFilter filter = new FileNameExtensionFilter("Archivos PDF", ".pdf");
        chooser.setFileFilter(filter);
        chooser.setDialogTitle("Guardar archivo");
        chooser.setAcceptAllFileFilterUsed(false);
        chooser.setSelectedFile(new File(nombre));
        if (chooser.showSaveDialog(null) == JFileChooser.APPROVE_OPTION) {
            String ruta = chooser.getSelectedFile().toString().concat(".pdf");
            try {
                Document document = new Document(PageSize.A4);
                PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(ruta));
                document.open();
                PdfContentByte cb = writer.getDirectContent();
                paintContainer(container, cb, document);
                document.close();
                Desktop.getDesktop().open(new File(ruta));
            } catch (DocumentException | IOException e) {
                e.printStackTrace();
            }
        }
    }

    private static void paintContainer(Container container, PdfContentByte cb, Document document) {
        Graphics2D g2d = cb.createGraphicsShapes(document.getPageSize().getWidth(), document.getPageSize().getHeight());
        container.paint(g2d);
        g2d.dispose();
    }

}
