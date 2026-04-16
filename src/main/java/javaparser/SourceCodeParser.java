//package javaparser;
//
//import com.github.javaparser.StaticJavaParser;
//import com.github.javaparser.ast.CompilationUnit;
//import com.github.javaparser.ast.expr.NormalAnnotationExpr;
//import com.github.javaparser.ast.visitor.VoidVisitorAdapter;
//import com.oracle.aj.canary.lib.designlib.infrarequirement.ComputeRequired;
//import com.oracle.aj.canary.lib.designlib.infrarequirement.model.Images;
//import com.oracle.aj.canary.lib.testscheduler.exceptions.PreconditionFailedException;
//import com.oracle.aj.canary.lib.testscheduler.model.ComputeRequiredData;
//import com.sun.source.tree.ClassTree;
//import com.sun.source.tree.Tree;
//import com.sun.source.util.JavacTask;
//import org.testng.util.Strings;
//
//import javax.tools.JavaCompiler;
//import javax.tools.JavaFileObject;
//import javax.tools.StandardJavaFileManager;
//import javax.tools.ToolProvider;
//import java.io.File;
//import java.io.FileNotFoundException;
//import java.io.IOException;
//import java.nio.charset.StandardCharsets;
//import java.nio.file.FileVisitOption;
//import java.nio.file.Files;
//import java.nio.file.Path;
//import java.nio.file.Paths;
//import java.util.Arrays;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//import java.util.Optional;
//import java.util.stream.Collectors;
//
//public class SourceCodeParser {
//    private static class AnnotationPropertiesVisitor extends VoidVisitorAdapter<Map<String, List<String>>> {
//        @Override
//        public void visit(NormalAnnotationExpr annotationExpr, Map<String, List<String>> collector) {
//            super.visit(annotationExpr.getPairs(), collector);
//            var parameters = annotationExpr.getPairs();
//            var params = parameters.stream()
//                .map(parameter -> parameter.toString())
//                .collect(Collectors.toList());
//            collector.putIfAbsent(annotationExpr.getNameAsString(), params);
//        }
//    }
//
//    public ComputeRequiredData parseComputeRequiredAnnotation(String directoryPath, String fullyQualifiedClassName) throws IOException, ClassNotFoundException {
//        String targetClassName = fullyQualifiedClassName.substring(fullyQualifiedClassName.lastIndexOf(".") + 1);
//        Optional<Path> targetFile = Files.walk(Paths.get(directoryPath), Integer.MAX_VALUE, FileVisitOption.FOLLOW_LINKS)
//            .filter(Files::isRegularFile)
//            .filter(file -> file.toString().endsWith(targetClassName + ".java"))
//            .findFirst();
//        if (targetFile.isEmpty()) {
//            throw new ClassNotFoundException("Class not found" + directoryPath + " " + fullyQualifiedClassName);
//        }
//        return parseFile(targetFile.get().toFile(), targetClassName);
//    }
//
//    private ComputeRequiredData parseFile(File file, String targetClassName) {
//        try {
//            CompilationUnit compilationUnit = StaticJavaParser.parse(file);
//            Map<String, List<String>> annotationsMap = new HashMap();
//            compilationUnit.accept(new AnnotationPropertiesVisitor(), annotationsMap);
//
//            if (annotationsMap.isEmpty() || !annotationsMap.containsKey("ComputeRequired")) {
//                throw new PreconditionFailedException("Target test" + targetClassName + "is not annotated properly");
//            }
//            return extractComputeRequiredData(annotationsMap);
//        } catch (FileNotFoundException e) {
//            e.printStackTrace();
//        }
//        return null;
//    }
//
//    private ComputeRequiredData extractComputeRequiredData(Map<String, List<String>> annotationsMap) {
//        Map<String, String> parameterMap = new HashMap<>();
//        annotationsMap.get("ComputeRequired").stream()
//            .map(param -> param.split("="))
//            .forEach(arr -> parameterMap.put(arr[0].trim(), arr[1].trim()));
//
//        String image = parameterMap.get("image");
//        if (Strings.isNullOrEmpty(image)) {
//            throw new PreconditionFailedException("Annotation doesn't have correct Image value");
//        }
//        image = image.substring(image.lastIndexOf(".") + 1).trim();
//
//        String ownerGuid = parameterMap.get("ownerGuid");
//        if (Strings.isNullOrEmpty(image)) {
//            throw new PreconditionFailedException("Annotation doesn't have ownerGuid");
//        }
//        ownerGuid = ownerGuid.replace("\"", "");
//
//        boolean isFreshInstanceRequired = true;
//        String isFreshInstanceString = parameterMap.get("isFreshInstanceRequired");
//        if (!Strings.isNullOrEmpty(isFreshInstanceString)) {
//            isFreshInstanceRequired = Boolean.getBoolean(isFreshInstanceString.trim());
//        }
//
//        return new ComputeRequiredData(Images.valueOf(image), ownerGuid, isFreshInstanceRequired);
//    }
//
//    public void parserJ(File file, String targetClassName) {
//        boolean expectedAnnotationPresent = false;
//        Map<String, String> argumentsMap;
//        final JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
//        StandardJavaFileManager fileManager = compiler.getStandardFileManager(null, null, StandardCharsets.UTF_8);
//
//        Iterable<? extends JavaFileObject> compilationUnits = fileManager.getJavaFileObjectsFromFiles(Arrays.asList(file));
//        JavacTask javacTask =
//            (JavacTask) compiler.getTask(null, fileManager, null, null, null, compilationUnits);
//        try {
//            var compilationUnitTrees = javacTask.parse();
//            var compilationUnitTree = compilationUnitTrees.iterator().next();
//            for (Tree tree : compilationUnitTree.getTypeDecls()) {
//                if (tree.getKind() == Tree.Kind.CLASS) {
//                    ClassTree classTree = (ClassTree) tree;
//                    for (var annotation : classTree.getModifiers().getAnnotations()) {
//                        if (annotation.getAnnotationType().toString().equals(ComputeRequired.class.getSimpleName())) {
//                            var arguments = annotation.getArguments();
//                            argumentsMap = arguments.stream()
//                                .map(arg -> arg.toString())
//                                .map(arg -> arg.split("="))
//                                .collect(Collectors.toMap(arr -> arr[0], arr -> arr[1]));
//                            System.out.println(argumentsMap);
//                        }
//                    }
//                }
//            }
//        } catch (IOException e) {
//            throw new
//        }
//    }
//}
