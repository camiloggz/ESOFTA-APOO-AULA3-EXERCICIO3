public class Main {

    public static void main(String[] args) {

        // COMPOSIÇÃO
        Carro carro = new Carro();
        carro.mostrarMotor();

        // AGREGAÇÃO
        Professor prof = new Professor("Carlos");
        Escola escola = new Escola("UniCesumar", prof);
        escola.mostrarProfessor();

        // DEPENDÊNCIA
        Cliente cliente = new Cliente();
        Servico servico = new Servico();
        cliente.solicitarServico(servico);

        // HERANÇA + POLIMORFISMO (TRATOR)
        Trator trator = new Trator();
        trator.marca = "John Deere";
        trator.ano = 2022;
        trator.potencia = 150;
        trator.tipoCombustivel = "Diesel";

        System.out.println("\nDados do Trator:");
        System.out.println("Marca: " + trator.marca);
        System.out.println("Ano: " + trator.ano);
        System.out.println("Potência: " + trator.potencia);
        System.out.println("Combustível: " + trator.tipoCombustivel);

        trator.buzinar();
    }
}


// ---------------- COMPOSIÇÃO ----------------

class Motor {
    String tipo;

    Motor(String tipo) {
        this.tipo = tipo;
    }
}

class Carro {
    Motor motor;

    Carro() {
        motor = new Motor("V8");
    }

    void mostrarMotor() {
        System.out.println("Motor do carro: " + motor.tipo);
    }
}


// ---------------- AGREGAÇÃO ----------------

class Professor {
    String nome;

    Professor(String nome) {
        this.nome = nome;
    }
}

class Escola {
    String nome;
    Professor professor;

    Escola(String nome, Professor professor) {
        this.nome = nome;
        this.professor = professor;
    }

    void mostrarProfessor() {
        System.out.println("Professor da escola: " + professor.nome);
    }
}


// ---------------- DEPENDÊNCIA ----------------

class Servico {
    void executar() {
        System.out.println("Serviço executado");
    }
}

class Cliente {
    void solicitarServico(Servico servico) {
        servico.executar();
    }
}


// ---------------- HERANÇA ----------------

class Veiculo {
    String marca;
    int ano;

    void buzinar() {
        System.out.println("Buzina do veículo");
    }
}

class Trator extends Veiculo {

    int potencia;
    String tipoCombustivel;

    @Override
    void buzinar() {
        System.out.println("Buzina do trator: FON FON!");
    }
}