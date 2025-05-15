package coffee.sca.repository.services;

import coffee.sca.repository.daos.CataDescriptorDao;
import coffee.sca.repository.daos.CoffeeSampleDao;
import coffee.sca.repository.daos.CuppingSessionDao;
import coffee.sca.repository.daos.DescriptiveCataDao;
import coffee.sca.repository.daos.SessionCountDao;
import coffee.sca.repository.entities.CataDescriptor;
import coffee.sca.repository.entities.VSessionsCount;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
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
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

/**
 *
 * @author Jaguilar
 */
@Service
public class SessionExcelGenerator {

    private static Logger LOGGER = LoggerFactory.getLogger(SessionExcelGenerator.class);

    private SessionCountDao sessionCountRep;
    private CuppingSessionDao cuppingSessionRep;
    private CataDescriptorDao cataDescriptorRep;
    private DescriptiveCataDao descriptiveCataRep;
    private CoffeeSampleDao coffeeSampleRep;

    public SessionExcelGenerator(SessionCountDao sessionCountRep, CuppingSessionDao cuppingSessionRep, CataDescriptorDao cataDescriptorRep, DescriptiveCataDao descriptiveCataRep, CoffeeSampleDao coffeeSampleRep) {
        this.sessionCountRep = sessionCountRep;
        this.cuppingSessionRep = cuppingSessionRep;
        this.cataDescriptorRep = cataDescriptorRep;
        this.descriptiveCataRep = descriptiveCataRep;
        this.coffeeSampleRep = coffeeSampleRep;
    }

    public void generateSessionExcel(LocalDate begin, LocalDate end, HttpServletResponse response) {
        LOGGER.debug("generateExcel: {} - {}", begin, end);
        Workbook workbook = new XSSFWorkbook();
        generateCountsSheet(workbook, begin, end);
        generateAssessmentsSheet(workbook, begin, end);
        generateSamplesSheet(workbook, begin, end);
        LOGGER.debug("Excel generated. Sending");

        try {
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setHeader("Content-Disposition","attachment; filename=\"SCA-Repository.xlsx\"");
            try (ServletOutputStream outputStream = response.getOutputStream()) {
                workbook.write(outputStream);
                workbook.close();
            }
        } catch (Exception ex) {
            LOGGER.warn("ERROR generating Excel", ex);
            throw new RuntimeException("Error generating Excel: " + ex.getMessage());
        }
        LOGGER.debug("Excel sent");
    }

    private DateTimeFormatter dtf = DateTimeFormatter.ofPattern("MMMM dd, yyyy");

    private void generateCountsSheet(Workbook workbook, LocalDate begin, LocalDate end) {
        LOGGER.debug("Counts sheet");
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

        int currentRow = headersRow.getRowNum();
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

    private static final String[] ASSESSMENTS_HEADERS_LABELS = {
        "Date", "Type", "Blind", "Purpose", "Color", "Appearance", "Description",
        "Bean Size", "Moisture", "Chemical description", "Water activity",
        "Sample UID",
        "Fragrance", "Aroma", "Fragrance/Aroma_CATA",
        "Flavor", "Aftertaste", "Flavor/Aftertaste_CATA",
        "Acidity", "Acidity_CATA",
        "Sweetness",
        "Mouthfeel", "Mouthfeel_CATA",
        "Elicited descriptor",
        "Affective Score", "Moldy defect", "Phenolic defect", "Potato defect",
        "Defects/Cup", "Non uniform cups",
        "Fragrance", "Aroma", "Flavor", "Aftertase", "Acidity", "Sweetness", "Mouthfeel",
        "Overall", "Sensory description", "Assessment UID"
    };
    private static final String[] ASSESSMENTS_COLS_TYPES = {
        "DATE", "STRING", "BOOLEAN", "STRING", "STRING", "STRING", "STRING",
        "STRING", "STRING", "STRING", "STRING",
        "UID",
        "DOUBLE", "DOUBLE", "DOUBLE", "DOUBLE", "DOUBLE", "DOUBLE", "DOUBLE",
        "STRING", "DOUBLE", "BOOLEAN", "BOOLEAN", "BOOLEAN",
        "LONG", "LONG",
        "INTEGER", "INTEGER", "INTEGER", "INTEGER", "INTEGER", "INTEGER", "INTEGER", "INTEGER",
        "STRING", "UUID", "STRING"
    };
    private static final int NUM_COLUMNS = 85;
    //private static List<Integer> SKIP_COLS = List.of(0, 16);
    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

    CellStyle headerStyle;

    private void generateAssessmentsSheet(Workbook workbook, LocalDate begin, LocalDate end) {
        LOGGER.debug("Assessments sheet");
        Sheet sheet = workbook.createSheet("Assessments");
        Row headers = sheet.createRow(0);

        headerStyle = workbook.createCellStyle();
        headerStyle.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
        headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

        XSSFFont font = ((XSSFWorkbook) workbook).createFont();
        font.setFontName("Calibri");
        font.setFontHeightInPoints((short) 11);
        font.setBold(true);
        headerStyle.setFont(font);

        List<CataDescriptor> catas = cataDescriptorRep.findAll(Sort.by("cataId"));
        Map<Integer, Integer> catasColsIds = new HashMap<>();
        List<String> headersLabelsList = new ArrayList<>();

        for (String label : ASSESSMENTS_HEADERS_LABELS) {
            if (label.endsWith("_CATA")) {
                String prefijo = label.split("_")[0];
                LOGGER.trace("Adding CATA values for {}", prefijo);
                catas.stream()
                        .filter(c -> prefijo.equals(c.getCategory()))
                        .forEach(c -> {
                            catasColsIds.put(headersLabelsList.size(), c.getCataId());
                            headersLabelsList.add(c.getCategory() + "___" + c.getDescriptor());
                        });
            } else {
                headersLabelsList.add(label);
            }
        }
        //System.out.println(headersLabelsList);
        //System.out.println(catasColsIds.keySet());
        int colIndex = 0;
        for (String label : headersLabelsList) {
            Cell headerCell = headers.createCell(colIndex++);
            headerCell.setCellStyle(headerStyle);
            headerCell.setCellValue(label);
        }
        int rowIndex = 1;

        List<Object[]> assessmentsData = cuppingSessionRep.getAssessmentsByPeriod(begin, end);
        for (Object[] objs : assessmentsData) {
            Row row = sheet.createRow(rowIndex++);
            int originalColIndex = 0;
            String assessmentsCata = (String) objs[objs.length - 1];
            boolean haveCatas = StringUtils.hasText(assessmentsCata);
            for (colIndex = 0; colIndex < NUM_COLUMNS; colIndex++) {
                if (catasColsIds.containsKey(colIndex)) {
                    if (haveCatas) {
                        int cataId = catasColsIds.get(colIndex);
                        Cell cell = row.createCell(colIndex);
                        LOGGER.trace("col {} is CATA", colIndex);
                        if (assessmentsCata.contains(headersLabelsList.get(cataId))) {
                            cell.setCellValue(1);
                        }
                        else
                        {
                            cell.setCellValue(0);
                        }
                    }
                } else {//if (!SKIP_COLS.contains(originalColIndex)) {
                    Object obj = objs[originalColIndex];
                    LOGGER.trace("Assessments - col {} should be {} is {}", originalColIndex, ASSESSMENTS_COLS_TYPES[originalColIndex],
                            obj != null ? obj.getClass().getName() : "NULL");
                    Cell cell = row.createCell(colIndex);
                    if (obj != null) {
                        switch (ASSESSMENTS_COLS_TYPES[originalColIndex]) {
                            case ("DATE"):
                                cell.setCellValue(sdf.format((Date) obj));
                                break;
                            case ("DOUBLE"):
                                cell.setCellValue(((BigDecimal) obj).doubleValue());
                                break;
                            case ("LONG"):
                                cell.setCellValue(((Long) obj).longValue());
                                break;
                            case ("INTEGER"):
                                cell.setCellValue(((Integer) obj).intValue());
                                break;
                            case ("BOOLEAN"):
                                int intValue = (Boolean) obj ? 1 : 0;
                                cell.setCellValue(intValue);
                                break;
                            case ("STRING"):
                            default:
                                cell.setCellValue(obj.toString());
                        }
                    }
                    originalColIndex++;
                }

            }
        }
    }

    private static final String[] SAMPLES_HEADERS_LABELS = {
        "Sample UID", "Date", "Number", "Provider Identifier", "Weight", "Type",
        "Description", "Producer name", "Producer info", "Extended information", 
        "Session UID", "Session date", "Session notes", "Session description"
    };

    private static final String[] SAMPLES_COL_TYPES = {
        "UID", "DATE", "STRING", "STRING", "STRING", "STRING", 
        "STRING", "STRING", "STRING", "STRING", 
        "UID", "DATE", "STRING", "STRING"
    };

    private void generateSamplesSheet(Workbook workbook, LocalDate begin, LocalDate end) {
        LOGGER.debug("Samples sheet");
        Sheet sheet = workbook.createSheet("Coffee samples");
        Row headers = sheet.createRow(0);

        int colIndex = 0;
        for (String label : SAMPLES_HEADERS_LABELS) {
            Cell headerCell = headers.createCell(colIndex++);
            headerCell.setCellStyle(headerStyle);
            headerCell.setCellValue(label);
        }
        int rowIndex = 1;

        List<Object[]> samplesData = coffeeSampleRep.getSamplesByPeriod(begin, end);
        for (Object[] objs : samplesData) {
            Row row = sheet.createRow(rowIndex++);
            for (colIndex = 0; colIndex < SAMPLES_HEADERS_LABELS.length; colIndex++) {
                Object obj = objs[colIndex];
                LOGGER.trace("Samples - col {} should be {} is {}", colIndex, SAMPLES_COL_TYPES[colIndex],
                        obj != null ? obj.getClass().getName() : "NULL");
                Cell cell = row.createCell(colIndex);
                if (obj != null) {
                    switch (SAMPLES_COL_TYPES[colIndex]) {
                        case ("DATE"):
                            cell.setCellValue(sdf.format((Date) obj));
                            break;
                        case ("DOUBLE"):
                            cell.setCellValue(((BigDecimal) obj).doubleValue());
                            break;
                        case ("LONG"):
                            cell.setCellValue(((Long) obj).longValue());
                            break;
                        case ("INTEGER"):
                            cell.setCellValue(((Integer) obj).intValue());
                            break;
                        case ("BOOLEAN"):
                            // SCA indicated using 1s and 0s is more convenient
                            int intValue = (Boolean) obj ? 1 : 0;
                            cell.setCellValue(intValue);
                            //cell.setCellValue(((Boolean) obj).booleanValue());
                            break;
                        case ("STRING"):
                        default:
                            cell.setCellValue(obj.toString());
                    }
                }
            }
        }
    }

}
