import javax.tools.*;
import com.sun.source.util.JavacTask;
import java.nio.file.*;
public class ParseJava {
 public static void main(String[] args) throws Exception {
  var compiler=ToolProvider.getSystemJavaCompiler();var diagnostics=new DiagnosticCollector<JavaFileObject>();
  try(var manager=compiler.getStandardFileManager(diagnostics,null,null);var files=Files.walk(Path.of(args[0]))) {
   var paths=files.filter(p->p.toString().endsWith(".java")).toList();
   var task=(JavacTask)compiler.getTask(null,manager,diagnostics,java.util.List.of("--release","21","-proc:none"),null,manager.getJavaFileObjectsFromPaths(paths));task.parse();
   for(var d:diagnostics.getDiagnostics())System.out.println(d);
   if(diagnostics.getDiagnostics().stream().anyMatch(d->d.getKind()==Diagnostic.Kind.ERROR))System.exit(1);
   System.out.println("Parsed "+paths.size()+" Java source files (syntax only)");
  }
 }
}
