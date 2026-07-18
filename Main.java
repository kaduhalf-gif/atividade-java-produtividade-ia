import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Motorista> motoristas = getMotoristasDaEmpresa();

        List<Motorista> habilitados = motoristas.stream()
                .filter(Motorista::isCnhAtiva)
                .sorted(Comparator.comparingInt(Motorista::getAnosEmpresa))
                .toList();

        habilitados.forEach(m -> System.out.println(m.getAnosEmpresa()));
    }

    private static List<Motorista> getMotoristasDaEmpresa() {
        return List.of(
                new Motorista(true, 5),
                new Motorista(false, 2),
                new Motorista(true, 1)
        );
    }
}