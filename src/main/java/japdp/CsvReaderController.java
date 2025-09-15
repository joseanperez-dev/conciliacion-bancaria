package japdp;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.Map;

@Controller
public class CsvReaderController {

    CsvReaderUtils utils;

    public CsvReaderController(CsvReaderUtils utils) {
        this.utils = utils;
    }

    @GetMapping
    public String getForm() {
        return "Form";
    }

    @GetMapping("/all")
    public String getTableAll(Model model) throws Exception {
        File fileSeneca = new File("uploads/seneca.csv");
        File fileBanco = new File("uploads/banco.csv");
        // String table = utils.showAll(utils.build(fileSeneca, fileBanco));
        Map<BigDecimal, ListsConnector> table = utils.build(fileSeneca, fileBanco);
        model.addAttribute("table", table);
        return "TableAll";
    }

    @GetMapping("/incompletes")
    public String getTableIncompletes(Model model) throws Exception {
        File fileSeneca = new File("uploads/seneca.csv");
        File fileBanco = new File("uploads/banco.csv");
        //String table = utils.showIncompletes(utils.build(fileSeneca, fileBanco));
        Map<BigDecimal, ListsConnector> table = utils.build(fileSeneca, fileBanco);
        model.addAttribute("table", table);
        return "TableIncompletes";
    }

    @PostMapping
    public String postTable(@RequestParam("seneca") MultipartFile seneca, @RequestParam("banco") MultipartFile banco) throws IOException {
        String projectRoot = System.getProperty("user.dir");
        File uploadsDir = new File(projectRoot, "uploads");
        if (!uploadsDir.exists()) {
            uploadsDir.mkdirs();
        }
        File senecaFile = new File(uploadsDir, "seneca.csv");
        File bancoFile = new File(uploadsDir, "banco.csv");
        if (senecaFile.exists()) {
            senecaFile.delete();
        }
        if (bancoFile.exists()) {
            bancoFile.delete();
        }

        seneca.transferTo(senecaFile);
        banco.transferTo(bancoFile);
        return "redirect:/all";
    }
}
