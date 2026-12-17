package io.github.autumncodewalk;

import static java.util.Arrays.asList;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public abstract class ProblemBase {

    protected boolean debug;
    protected boolean trace = false;

    protected ProblemBase(final boolean debug) {
        this.debug = debug;
    }

    protected void runSample(final String test, final long expected) {
        final long answer = this.solve(asList((test + "\n").split("\\r?\\n")));
        assert answer == expected
                : String.format("FAIL. Expected: '%s', got '%s'", expected, String.valueOf(answer));
    }

    @SuppressWarnings("PMD.SystemPrintln")
    protected void run() throws IOException, URISyntaxException {
        final String name = this.getClass().getSimpleName();
        final String inputFileName = "input_%s.txt".formatted(name.substring(name.length() - 2));
        final Path path = Path.of(this.getClass().getResource(inputFileName).toURI());
        final long ans = this.solve(Files.readAllLines(path));
        System.out.println("Output: %d".formatted(ans));
    }

    protected abstract long solve(List<String> input);

    @SuppressWarnings("PMD.SystemPrintln")
	protected void log(final Object obj) {
		if (!debug) {
			return;
		}
		System.out.println(obj);
	}
	
	protected void setTrace(final boolean trace) {
	    this.trace = true;
	}

	@SuppressWarnings("PMD.SystemPrintln")
	public void trace(final Object obj) {
        if (!trace) {
            return;
        }
        System.out.println(obj);
    }
}
