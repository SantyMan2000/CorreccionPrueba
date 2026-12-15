package ec.edu.uce.pa.grupo.u2;

import io.quarkus.runtime.annotations.QuarkusMain;

@QuarkusMain

public class Main implements io.quarkus.runtime.QuarkusApplication {

    public static void main(String... args) {
        io.quarkus.runtime.Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {
        System.out.println("prueba");
        return 0;
    }

}
