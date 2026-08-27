import java.util.ArrayList;

public class Gerente {
    private String name;
    private int registrerId;
    private Cliente cliente;
    public Gerente(String name) {
        this.name = name;
        this.cliente = cliente;
        this.registrerId = registrerId;
        registrerId++;
    }
    public ArrayList<Cliente> clientes = new ArrayList<>();
    public void adicionarCliente(Cliente cliente){
        clientes.add(cliente);
    }
    public ArrayList<Cliente> getClientes(){
        return clientes;
    }
    public String getName() {
        return name;
    }
    public int getregistrerId() {
        return registrerId;
    }
    public Cliente cliente(){
        return cliente;
    }
    public void imprimir(){
        for(Cliente cliente : clientes){
            System.out.println("nome: " + cliente.getName());
            System.out.println("Cpf: " + cliente.getCpf());
            System.out.println("email: " + cliente.getEmail());
            System.out.println("data: " + cliente.getBirthYear());
            System.out.println("----------------");
        }
        return;
    }

}
