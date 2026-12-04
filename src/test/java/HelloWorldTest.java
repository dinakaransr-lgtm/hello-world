import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class HelloWorldTest {

	public static void main(String[] args) throws Exception {
		String expectedLine = "Hello World Kairiz Labs" + System.lineSeparator();
		if (!expectedLine.equals(captureOutput(1))) {
			throw new AssertionError("One invocation must emit exactly one expected line");
		}
		if (!(expectedLine + expectedLine).equals(captureOutput(2))) {
			throw new AssertionError("Two invocations must emit exactly two expected lines");
		}
	}

	private static String captureOutput(int invocations) throws Exception {
		PrintStream originalOutput = System.out;
		ByteArrayOutputStream buffer = new ByteArrayOutputStream();
		PrintStream capturedOutput = new PrintStream(buffer, true, "UTF-8");
		try {
			System.setOut(capturedOutput);
			for (int i = 0; i < invocations; i++) {
				HelloWorld.main();
			}
		} finally {
			System.setOut(originalOutput);
			capturedOutput.close();
		}
		return buffer.toString("UTF-8");
	}
}
