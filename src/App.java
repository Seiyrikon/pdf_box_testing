import java.io.File;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType0Font;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;

public class App {
    public static void main(String[] args) throws Exception {
        PDDocument document = new PDDocument();
        PDPage page = new PDPage();
        document.addPage(page);

        // PDType0Font font = PDType0Font.load(
        //         document,
        //         new File("fonts/SF-Pro-Italic.ttf")
        // );

        PDPageContentStream content = new PDPageContentStream(document, page);

        content.beginText();
        content.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA), 12);
        // content.setFont(font, 12);
        content.newLineAtOffset(50, 700);
        content.showText("Hello, this is a PDF generated using PDFBox!");
        content.endText();

        content.close();
        document.save("Helvetica.pdf");
        document.close();

        System.out.println("PDF created!");
    }
}
