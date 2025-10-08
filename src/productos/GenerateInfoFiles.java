package productos;

import java.io.BufferedWriter;

import java.io.FileWriter;

public class GenerateInfoFiles {

	public static void main(String[] args) {

		createProductsFile();
		createSalesmenInfoFile();
		createSalesFile();
	}
	
	public static void createProductsFile() {
	
		try {
			
			FileWriter fw = new FileWriter("products.txt");
			BufferedWriter bw = new BufferedWriter(fw);
			
			bw.write("p1;Arroz;3000");
			bw.newLine();
			bw.write("p2;leche;200");
			bw.newLine();
			bw.write("p3;huevo;12000");
			
			bw.close();
			
			System.out.println("archivo productos.txt creado correctamente");
			
		} catch (Exception e) {
			System.out.println("error al crear el archivo: " + e.getMessage());
		}
	}

	 public static void createSalesmenInfoFile() {
		 
		 try {
				
				FileWriter fw = new FileWriter("salesmen_info.txt");
				BufferedWriter bw = new BufferedWriter(fw);
				
				bw.write("CC;1001026882;Juan;Perez");
				bw.newLine();
				bw.write("CC;20879622;mariana;Iglesias");
				bw.newLine();
				bw.write("CC;10089762154;Sofia;Rojas");
				
				bw.close();
				
				System.out.println("archivo salesmen_info.txt creado correctamente");
				
			} catch (Exception e) {
				System.out.println("error al crear el archivo: " + e.getMessage());
			
			}
		 
	 }
	 
	 public static void createSalesFile() {
		 
		 try {
				
				FileWriter fw = new FileWriter("sales_1001026882.txt");
				BufferedWriter bw = new BufferedWriter(fw);
				
				bw.write("CC;1001026882");
				bw.newLine();
				
				bw.write("P1;3");
				bw.newLine();
				bw.write("P2;4");
				bw.newLine();
				bw.write("P3;5");
				
				bw.close();
				
				System.out.println("archivo sales_1001026882.txt creado correctamente");
				
			} catch (Exception e) {
				System.out.println("error al crear el archivo: " + e.getMessage());
			
			}
	 }
}
