package eniac.academy.dto.categoria;

import eniac.academy.models.categoria.Categoria;

public record CategoriaDTO(
        Integer id,
        String nome,
        String corHex,
        String iconeClass,
        Integer ordem
) {
    public CategoriaDTO(Categoria c) {
        this(c.id, c.nome, c.corHex, c.iconeClass, c.ordem);
    }

   public Categoria toEntity() {
        Categoria c = new Categoria();
       c.nome = this.nome;
        c.corHex = this.corHex;
        c.iconeClass = this.iconeClass;
        c.ordem = (this.ordem != null) ? this.ordem : 0;
        return c;
    }
}
