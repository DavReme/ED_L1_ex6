package controller;

public class Controller {
    public int sum(int value1, int value2) {
                                                /*
                                                    CONDIÇÃO DE PARADA:
                                                        caso o segundo valor chegue a 0, o método retornará o primeiro valor.

                                                    RELAÇÃO DE CHAMADA DOS PASSOS:
                                                        o primeiro valor será incrementado em 1 enquanto o segundo será decrementado em 1,
                                                            até que o segundo valor chegue a 0.
                                                */
        return value2 == 0 ? value1 : sum(++value1, --value2);
    }
}
