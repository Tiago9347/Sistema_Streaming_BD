package entities;

public final class PlanoPremium extends ContaStreaming {
    private String qualidadeVideo= "4K Ultra HD";
    private int limiteTelas= 4;
    private double precoBase= 50.00;
    private boolean permiteDownload= true;


    public PlanoPremium(String nomeUsuario, String email) {
        super(nomeUsuario, email);
    }

    @Override
    public String toString() {
        return "Plano Premium:\n" +
                "Qualidade Video: " + qualidadeVideo + "\n" +
                "Limite Telas: " + limiteTelas + "\n" +
                "Permite Download: " + permiteDownload +"\n" +
                "Nome Usuario: " + nomeUsuario + "\n" +
                "Email: " + email + "\n" +
                String.format("Preço Base: %.2f%n", precoBase);
    }
}
