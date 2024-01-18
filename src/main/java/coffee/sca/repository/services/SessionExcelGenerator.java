package coffee.sca.repository.services;

import coffee.sca.repository.daos.CuppingSessionDao;
import coffee.sca.repository.daos.SessionCountDao;
import coffee.sca.repository.entities.VSessionsCount;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import java.math.BigDecimal;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.List;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/**
 *
 * @author Jaguilar
 */
@Service
public class SessionExcelGenerator {
    
    private static Logger LOGGER = LoggerFactory.getLogger(SessionExcelGenerator.class);

    private SessionCountDao sessionCountRep;
    private CuppingSessionDao cuppingSessionRep;

    public SessionExcelGenerator(SessionCountDao sessionCountRep, CuppingSessionDao cuppingSessionRep) {
        this.sessionCountRep = sessionCountRep;
        this.cuppingSessionRep = cuppingSessionRep;
    }

    public void generateSessionExcel(LocalDate begin, LocalDate end, HttpServletResponse response) {
        LOGGER.debug("generateExcel: {} - {}", begin, end);
        Workbook workbook = new XSSFWorkbook();
        generateCountsSheet(workbook, begin, end);
        generateAssessmentsSheet(workbook, begin, end);
        LOGGER.debug("Excel generated. Sending");
        
        try {
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            ServletOutputStream outputStream = response.getOutputStream();
            workbook.write(outputStream);
            workbook.close();
            outputStream.close();
        }
        catch(Exception ex) {
            LOGGER.warn("ERROR generating Excel", ex);
            throw new RuntimeException("Error generating Excel: " + ex.getMessage());
        }
        LOGGER.debug("Excel sent");
    }

    private DateTimeFormatter dtf = DateTimeFormatter.ofPattern("MMMM dd, yyyy");
    private void generateCountsSheet(Workbook workbook, LocalDate begin, LocalDate end) {
        Sheet sheet = workbook.createSheet("Totals");
        Row title = sheet.createRow(0);
        
        CellStyle titleStyle = workbook.createCellStyle();
        //headerStyle.setFillForegroundColor(IndexedColors.LIGHT_BLUE.getIndex());
        //headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

        XSSFFont font = ((XSSFWorkbook) workbook).createFont();
        font.setFontName("Calibri");
        font.setFontHeightInPoints((short) 16);
        font.setBold(true);
        titleStyle.setFont(font);
        
        Cell titleCell = title.createCell(0);
        titleCell.setCellValue("Cupping Sessions by Provider");
        titleCell.setCellStyle(titleStyle);

        Row periodRow = sheet.createRow(1);
        Cell periodCell = periodRow.createCell(0);
        periodCell.setCellValue("From " + begin.format(dtf) + " to " + end.format(dtf));
        
        Row headersRow = sheet.createRow(3);
        Cell headerCell = headersRow.createCell(0);
        headerCell.setCellValue("Provider");
        headerCell = headersRow.createCell(1);
        headerCell.setCellValue("# Sessions");
        
        Integer currentRow = headersRow.getRowNum();
        List<VSessionsCount> sessionCounts = sessionCountRep.getCountsByProvider(begin, end);
        
        CellStyle providerStyle = workbook.createCellStyle();
        CellStyle countStyle = workbook.createCellStyle();
        countStyle.setAlignment(HorizontalAlignment.RIGHT);
        
        for (VSessionsCount count : sessionCounts) {
            currentRow++;
            Row providerRow = sheet.createRow(currentRow);
            Cell cell = providerRow.createCell(0);
            cell.setCellStyle(providerStyle);
            cell.setCellValue(count.getProviderName());
            cell = providerRow.createCell(1);
            cell.setCellStyle(countStyle);
            cell.setCellValue(count.getSessionsCount());
        }
    }
    
    private static String[] HEADERS_LABELS = {
        "Affective Score","Moldy defect","Phenolic defect","Potato defect",
        "Defects/Cup","Non uniform cups",
        "Fragrance","Aroma","Flavor","Aftertase","Acidity","Sweetness","Mouthfeel",
        "Overall","Sensory description",
        "Date", "Type", "Purpose","Additional Info",
        "Fragrance","Aroma","Flavor","Aftertase","Acidity","Sweetness","Mouthfeel",
        "UID"
    };
    private static String[] COLS_TYPES = {
        "UUID","DOUBLE","BOOLEAN","BOOLEAN","BOOLEAN","LONG","LONG",
        "INTEGER","INTEGER","INTEGER","INTEGER","INTEGER","INTEGER","INTEGER","INTEGER",
        "STRING",
        "UUID","DATE", "STRING", "STRING", "STRING", 
        "DOUBLE", "DOUBLE","DOUBLE", "DOUBLE","DOUBLE", "DOUBLE","DOUBLE", "STRING"
    };
    private static List<Integer> SKIP_COLS = List.of(0, 16);
    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
    private void generateAssessmentsSheet(Workbook workbook, LocalDate begin, LocalDate end) {
        
        List<Object[]> assessmentsData = cuppingSessionRep.getAssessmentsByPeriod(begin, end);
        Sheet sheet = workbook.createSheet("Assessments");
        Row headers = sheet.createRow(0);
        
        CellStyle headerStyle = workbook.createCellStyle();
        headerStyle.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
        headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

        XSSFFont font = ((XSSFWorkbook) workbook).createFont();
        font.setFontName("Calibri");
        font.setFontHeightInPoints((short) 11);
        font.setBold(true);
        headerStyle.setFont(font);
        int colIndex = 0;
        for (String label : HEADERS_LABELS) {
            Cell headerCell = headers.createCell(colIndex++);
            headerCell.setCellStyle(headerStyle);
            headerCell.setCellValue(label);
        }
        int rowIndex = 1;
        for (Object[] objs : assessmentsData) {
            Row row = sheet.createRow(rowIndex++);
            colIndex = 0;
            int originalColIndex = 0;
            for (Object obj: objs) {
                if (!SKIP_COLS.contains(originalColIndex)) {
                    LOGGER.trace("col {} should be {} is {}", originalColIndex, COLS_TYPES[originalColIndex], 
                            obj != null ? obj.getClass().getName(): "NULL");
                    Cell cell = row.createCell(colIndex++);
                    if (obj != null) {
                        switch(COLS_TYPES[originalColIndex]) {
                            case("DATE"):
                                cell.setCellValue(sdf.format((Date) obj));
                                break;
                            case("DOUBLE"):
                                cell.setCellValue(((BigDecimal) obj).doubleValue());
                                break;
                            case("LONG"):
                                cell.setCellValue(((Long) obj).longValue());
                                break;
                            case("INTEGER"):
                                cell.setCellValue(((Integer) obj).intValue());
                                break;
                            case("BOOLEAN"):
                                cell.setCellValue(((Boolean) obj).booleanValue());
                                break;
                            case("STRING"):
                            default:
                                cell.setCellValue(obj.toString());
                        }
                    }
                }
                originalColIndex++;
            }
            Cell cell = row.createCell(colIndex-1);
            cell.setCellValue(objs[0].toString());
        }
    }
}
