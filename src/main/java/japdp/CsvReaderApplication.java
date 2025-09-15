package japdp;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.File;
import java.math.BigDecimal;
import java.util.Map;

@SpringBootApplication
public class CsvReaderApplication /*implements CommandLineRunner*/ {

	public static void main(String[] args) {
		SpringApplication.run(CsvReaderApplication.class, args);
	}

	// mvn spring-boot:run -Dspring-boot.run.arguments="seneca.csv banco.csv"
	/*@Override
	public void run(String... args) throws Exception {
		File fileSeneca = new File(args[0]);
		File fileBanco = new File(args[1]);
		CsvReaderUtils utils = new CsvReaderUtils();
		try {
			Map<BigDecimal, Alfa> table = utils.build(fileSeneca, fileBanco);
			//utils.showAll(table);
			utils.showIncompletes(table);
			//utils.printCsv(fileSeneca);
		}
		catch (Exception exception) {
			System.out.println(exception.getMessage());
		}
	}*/
}
