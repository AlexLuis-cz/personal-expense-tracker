Controle de despesas pessoais pelo terminal. Desenvolvi este projeto em Java para praticar orientação a objetos enquanto construía um fluxo completo de cadastro, login e acompanhamento de gastos.

Ao criar uma conta, você informa um limite mensal. Cada despesa tem descrição, categoria, valor e data de registro. O menu permite cadastrar, listar, editar e remover despesas, além de consultar o total gasto, o limite restante e o estado do orçamento. A listagem também destaca a despesa de maior valor.

As contas e despesas ficam em memória durante a execução. Você pode sair da conta e entrar novamente enquanto o programa estiver aberto. Ao fechar o programa, os dados da sessão são descartados.

## O que usei
- Java 17 e Maven para estruturar e compilar o projeto. O programa usa a biblioteca padrão do Java.
- Scanner para ler as opções do menu e os dados digitados no terminal.
- ArrayList para guardar contas e despesas nos repositórios em memória.
- Interfaces e exceções para definir operações como registrar e remover despesas e comunicar erros de validação ao menu.
- Pattern e Matcher para verificar o formato do e-mail no cadastro.
- LocalDateTime e DateTimeFormatter para registrar e formatar a data e a hora das despesas.
- ResourceBundle e arquivos .properties para selecionar o texto das boas-vindas e do menu de despesas em português ou inglês.

## Como o código está organizado
O MenuController conduz a interação pelo terminal e chama os serviços responsáveis pelo cadastro, login e operações de despesas. Os repositórios guardam os dados em memória. Os modelos representam o usuário, a despesa e o estado do orçamento, enquanto as classes de view reúnem mensagens e menus.

## Como executar
No IntelliJ IDEA, abra a pasta como projeto Maven, selecione um JDK 17 ou superior e execute o método main de org.app.TrackerExpenseMain.

No terminal, com o JDK e o Maven instalados, rode estes comandos na raiz do projeto:

mvn compile
java -cp target/classes org.app.TrackerExpenseMain
