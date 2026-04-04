public class Mouse {

    private String clickBotaoEsquedo;
    private String clickBotaoDireito;
    private String scrollCima;
    private String ScrollBaixo;
    private String scrollClick;


//  função de clicar com o botão direito
    public String getClickBotaoEsquedo() {
        return clickBotaoEsquedo = "clicando no botão esquerdo";
    }

    public void setClickBotaoEsquedo(String clickBotaoEsquedo) {
        this.clickBotaoEsquedo = clickBotaoEsquedo;
    }
//  função de clicar com o botão direito
    public String getClickBotaoDireito() {
        return clickBotaoDireito = "clicando no botão direito";
    }

    public void setClickBotaoDireito(String clickBotaoDireito) {
        this.clickBotaoDireito = clickBotaoDireito;
    }
    //função de rolar o scroll pra cima
    public String getScrollCima() {
        return scrollCima = "rolando scroll pra cima";
    }

    public void setScrollCima(String scrollCima) {
        this.scrollCima = scrollCima;
    }
    //função de rolar o scroll pra baixo
    public String getScrollBaixo() {
        return ScrollBaixo = "rolando scroll pra baixo";
    }

    public void setScrollBaixo(String scrollBaixo) {
        ScrollBaixo = scrollBaixo;
    }

    //função de clique no scroll
    public String getScrollClick() {
        return scrollClick = "clicando no scroll";
    }

    public void setScrollClick(String scrollClick) {
        this.scrollClick = scrollClick;
    }
}
