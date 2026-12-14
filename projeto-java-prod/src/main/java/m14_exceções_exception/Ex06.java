package m14_exceções_exception;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Ex06 {

	public static void main(String[] args) throws IOException {

		BufferedReader br = null;
		br = new BufferedReader(new FileReader("arquivo.txt"));
		br.close();

	}

}
