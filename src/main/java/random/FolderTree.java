package random;

import java.io.File;
import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Collection;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

import static java.nio.file.FileVisitResult.CONTINUE;
import static java.nio.file.Files.walkFileTree;

public class FolderTree{
    public static void main(String[] args) throws IOException {
        FolderTree tree = new FolderTree();
        tree.doTree();
    }

  public void doTree() throws IOException {
		var requestPath = "/etc/.java/deployment";
		var depth = 2;
		var path = Paths.get(requestPath).normalize();
		char slashDelimiter = File.separator.toCharArray()[0];
		var slashCountInSearchPath = requestPath.chars().filter(c -> c == slashDelimiter).count();
		var expectedSlashCount = depth + slashCountInSearchPath;

		Set<String> collectedPaths = new TreeSet<>();
		var walker = new PrintFiles(collectedPaths);
		walkFileTree(path, walker);

		String rootPathStr = path.toString();
		var result = collectedPaths.stream()
		    .filter(pathStr -> !pathStr.equals(rootPathStr))
		    .filter(p -> p.chars().filter(c -> c == slashDelimiter).count() <= expectedSlashCount)
		    .collect(Collectors.toList());

      result.stream().forEach(System.out::println);

	}

	 class PrintFiles extends SimpleFileVisitor<Path> {

    private final Collection<String> accu;

    private int failures = 0;

    public PrintFiles(Collection<String> pathAccumulator) {
        this.accu = pathAccumulator;
    }

    // Print information about
    // each type of file.
    @Override
    public FileVisitResult visitFile(Path file, BasicFileAttributes attr) {
        if (attr.isSymbolicLink()) {
        } else if (attr.isRegularFile()) {
        } else {
        }
        //System.out.println("(" + attr.size() + "bytes)");
        accu.add(String.format("%s", file));
        return CONTINUE;
    }

    // Print each directory visited.
    @Override
    public FileVisitResult postVisitDirectory(Path dir, IOException exc) {
        accu.add(String.format("%s", dir));
        return CONTINUE;
    }

    // If there is some error accessing
    // the file, let the user know.
    // If you don't override this method
    // and an error occurs, an IOException
    // is thrown.
    @Override
    public FileVisitResult visitFileFailed(Path file, IOException exc) {
        accu.add(String.format("__FAILURE_VISITOR__/%s", file));
        failures ++;
        return CONTINUE;
    }
	 }
}