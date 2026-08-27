public class Cliente {
    private String name;
    private String cpf;
    private String email;
    private String birthYear;
    private Conta conta;
    public Cliente(String name, String cpf, String email, String birthYear, Conta conta){
        this.name = name;
        this.cpf = cpf;
        this.email = email;
        this.birthYear = birthYear;
        this.conta = conta;
    }
    public String getName() {
        return name;
    }
    public String getCpf() {
        return cpf;
    }
    public String getEmail() {
        return email;
    }
    
    public String getBirthYear() {
        return birthYear;
    }
    public Conta getConta(){
        return conta;
    }
    public void setEmail(String email) {
        this.email = email;
    }
}

