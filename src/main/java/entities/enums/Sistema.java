package entities.enums;

public enum Sistema {
    PLANO_INVALIDO("Plano inválido!!!");

    private String retorno;

    Sistema(String retorno) {
        this.retorno = retorno;
    }

    @Override
    public String toString() {
        return retorno;
    }
}
