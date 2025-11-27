import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

//This one requires:
//        --add-opens java.base/jdk.internal.loader=ALL-UNNAMED
//        --add-opens java.base/sun.nio.ch=ALL-UNNAMED
//        --add-opens java.base/sun.security.util=ALL-UNNAMED
//        --add-opens java.base/java.lang=ALL-UNNAMED

public class NewMain {
    public static void main(String[] args) throws Exception {

        System.out.println("=== JVM Arguments ===");
        java.lang.management.ManagementFactory.getRuntimeMXBean()
                .getInputArguments()
                .forEach(System.out::println);
        System.out.println("====================\n");

        System.out.println("=== Accessing multiple internal JDK packages ===\n");

        // 1. Access jdk.internal.loader in java.base module
        accessInternalLoader();

        // 2. Access sun.nio.ch in java.base module
        accessSunNioCh();

        // 3. Access sun.security.util in java.base module
        accessSunSecurityUtil();

        // 4. Access java.lang package internals in java.base module
        accessJavaLangInternals();

        System.out.println("\n=== All accesses succeeded! ===");
        System.out.println("Required flags:");
        System.out.println("  --add-opens java.base/jdk.internal.loader=ALL-UNNAMED");
        System.out.println("  --add-opens java.base/sun.nio.ch=ALL-UNNAMED");
        System.out.println("  --add-opens java.base/sun.security.util=ALL-UNNAMED");
        System.out.println("  --add-opens java.base/java.lang=ALL-UNNAMED");
    }

    private static void accessInternalLoader() throws Exception {
        System.out.println("1. Accessing jdk.internal.loader.URLClassPath...");
        Class<?> urlClz = Class.forName("jdk.internal.loader.URLClassPath");
        Constructor<?> ctor = urlClz.getDeclaredConstructors()[0];
        ctor.setAccessible(true);
        System.out.println("   ✓ Made constructor accessible: " + ctor);

        Method[] methods = urlClz.getDeclaredMethods();
        if (methods.length > 0) {
            methods[0].setAccessible(true);
            System.out.println("   ✓ Made method accessible: " + methods[0].getName());
        }
    }

    private static void accessSunNioCh() throws Exception {
        System.out.println("\n2. Accessing sun.nio.ch.DirectBuffer...");
        Class<?> directBufferClz = Class.forName("sun.nio.ch.DirectBuffer");
        Method[] methods = directBufferClz.getDeclaredMethods();
        if (methods.length > 0) {
            methods[0].setAccessible(true);
            System.out.println("   ✓ Made method accessible: " + methods[0].getName());
        }
    }

    private static void accessSunSecurityUtil() throws Exception {
        System.out.println("\n3. Accessing sun.security.util.Debug...");
        Class<?> debugClz = Class.forName("sun.security.util.Debug");
        Field[] fields = debugClz.getDeclaredFields();
        if (fields.length > 0) {
            fields[0].setAccessible(true);
            System.out.println("   ✓ Made field accessible: " + fields[0].getName());
        }

        Method[] methods = debugClz.getDeclaredMethods();
        if (methods.length > 0) {
            methods[0].setAccessible(true);
            System.out.println("   ✓ Made method accessible: " + methods[0].getName());
        }
    }

    private static void accessJavaLangInternals() throws Exception {
        System.out.println("\n4. Accessing java.lang.ClassLoader internals...");
        Class<?> clClz = ClassLoader.class;
        Field[] fields = clClz.getDeclaredFields();
        for (Field f : fields) {
            if (!f.getName().equals("name")) { // Skip already accessible fields
                f.setAccessible(true);
                System.out.println("   ✓ Made private field accessible: " + f.getName());
                break;
            }
        }
    }
}