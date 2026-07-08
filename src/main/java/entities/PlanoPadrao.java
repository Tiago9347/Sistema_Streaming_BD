package entities;

public final class PlanoPadrao extends ContaStreaming{
    private String qualidadeVideo= "Full HD";
    private int limiteTelas= 2;
    private double precoBase= 30.00;
    private boolean permiteDownload= false;

    public PlanoPadrao(String nomeUsuario, String email) {
        super(nomeUsuario, email);
    }

    @Override
    public String toString() {
        return "Plano Padrão:\n" +
                "Qualidade Video: " + qualidadeVideo + "\n" +
                "Limite Telas: " + limiteTelas + "\n" +
                "Permite Download: " + permiteDownload +"\n" +
                "Nome do Usuario: " + nomeUsuario + "\n" +
                "Email: " + email + "\n" +
                String.format("Preço Base R$%.2f%n", precoBase);
    }
}
