import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

//This one requires:
//--add-opens=java.base/jdk.internal.loader=ALL-UNNAMED

public class Main {
    public static void main(String[] args) throws Exception {
        // Force access to a non-public constructor and method in jdk.internal.loader
        Class<?> urlClz = Class.forName("jdk.internal.loader.URLClassPath"); // internal type
        // Its constructors are not public; try to get the first declared constructor
        Constructor<?> ctor = urlClz.getDeclaredConstructors()[0];

        // This will fail with InaccessibleObjectException without --add-opens
        System.out.println("Trying to make constructor accessible...");
        ctor.setAccessible(true); // triggers access check against jdk.internal.loader

        Object ucpInstance;
        try {
            // We won't actually instantiate (params vary by JDK), just provoke access
            ucpInstance = null;
        } catch (Exception e) {
            ucpInstance = null;
        }

        // Also try to access a declared (non-public) method to doubly ensure the check
        Method[] methods = urlClz.getDeclaredMethods();
        if (methods.length > 0) {
            Method m = methods[0];
            System.out.println("Trying to make method accessible: " + m.getName());
            m.setAccessible(true); // will also require --add-opens
        }

        System.out.println("Access succeeded (you passed --add-opens).");
    }
}