package com.hiltonroscoe.gufo.html;

import com.hiltonroscoe.gufo.harness.eventb.CamilleToRodin;
import com.hiltonroscoe.gufo.harness.eventb.EventBText;
import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Camille text under {@code eventb/} is the Event-B source.
 * The generated Rodin save is checked and discarded. It is not committed.
 */
class EventBDevelopmentTest {

    private static final List<String> SAVE_EXTENSIONS = List.of(
            ".buc", ".bum", ".bpr", ".bps", ".bpo", ".bcm", ".bcc");

    @Test
    void camilleAgreesWithTheCoverageRegistry() throws Exception {
        Path root = Path.of(System.getProperty("project.root", "."))
                .toAbsolutePath().normalize();
        Path eventb = root.resolve("eventb");
        try (Stream<Path> paths = Files.walk(eventb)) {
            paths.filter(Files::isRegularFile).forEach(path -> {
                String name = path.getFileName().toString().toLowerCase();
                for (String extension : SAVE_EXTENSIONS) {
                    assertTrue(!name.endsWith(extension),
                            () -> path + " is a Rodin save; Camille text is the source");
                }
            });
        }
        Path generated = Files.createTempDirectory("html-rodin");
        try (Stream<Path> dirs = Files.list(eventb)) {
            for (Path dir : dirs.filter(Files::isDirectory).sorted().toList()) {
                CamilleToRodin.translate(dir, generated);
            }
        }
        String registry = Files.readString(eventb.resolve("behavior-coverage.ttl"));
        Set<String> rows = EventBText.check(generated, registry, "html:EventB-");
        assertTrue(rows.contains("html:EventB-parse"), () -> rows.toString());
        assertTrue(rows.contains("html:EventB-tree"), () -> rows.toString());
        assertTrue(rows.contains("html:EventB-follow"), () -> rows.toString());
        assertTrue(rows.contains("html:EventB-media"), () -> rows.toString());
        assertTrue(rows.contains("html:EventB-submit"), () -> rows.toString());
        assertTrue(rows.contains("html:EventB-token"), () -> rows.toString());
        assertTrue(rows.contains("html:EventB-child"), () -> rows.toString());
        assertTrue(rows.contains("html:EventB-entry"), () -> rows.toString());
        assertTrue(registry.contains("HtmlTokenM.bum"));
        assertTrue(registry.contains("HtmlChildM.bum"));
        assertTrue(registry.contains("HtmlEntryM.bum"));
        assertTrue(registry.contains("HtmlFocusM.bum"));
        assertTrue(registry.contains("HtmlRenderM.bum"));
        assertTrue(registry.contains("HtmlHistoryM.bum"));
        assertTrue(registry.contains("HtmlLoadM.bum"));
        assertTrue(registry.contains("HtmlCacheM.bum"));
        assertTrue(registry.contains("https://hiltonroscoe.com/ns/gufo/css#"));
        assertTrue(registry.contains("not-imported Web IDL"));
        assertTrue(!registry.contains("tokenizer states recorded"));
        assertTrue(!registry.contains("content-model order recorded"));
        assertTrue(!registry.contains("entry list order recorded"));
        assertTrue(registry.contains("https://hiltonroscoe.com/ns/gufo/url#"));
        assertTrue(registry.contains("https://hiltonroscoe.com/ns/gufo/http#"));
        List<String> reasoned = new ArrayList<>();
        try (Stream<Path> turtle = Files.list(root.resolve("ontology"))) {
            for (Path path : turtle.filter(file -> file.getFileName().toString().endsWith(".ttl")).toList()) {
                String text = Files.readString(path);
                if (text.contains("eventb-coverage")) {
                    reasoned.add(path.getFileName().toString());
                }
            }
        }
        assertTrue(reasoned.isEmpty(),
                () -> "reasoned turtle names the eventb-coverage vocabulary: " + reasoned);
    }
}
