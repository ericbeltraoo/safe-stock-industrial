import java.util.Scanner;

public class SmartInventory {
	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("---- Monitor de Perdas e Eficiência Industrial ----");
		
		// VARIAVEIS
		
		int categoriaProduto, escolha = 1, contadorItensDescartados = 0, validadeProduto = 0, qtdItensRegistrados = 0, contadorRiscoPerda = 0;
		double temperaturaArmazenamento, custoAquisicao, tempLimite = 0, somaDescarte = 0, somaItensRegistrados = 0, maior = 0;
		String nomeProduto;
		boolean repetir = true, produtoRiscoPerda = false, itemDescartado = false;
		
		
		// LAÇO DE REPETIÇÃO ENQUANTO
		while (repetir == true) {
			
			// RESETA AS VARIAVEIS APOS RODAR O LAÇO
			produtoRiscoPerda = false;
			itemDescartado = false;
			
			// MENU DE ESCOLHA, ENQUANTO NAO FOR 0, VAI APARECER EM CADA RODADA
			System.out.println("0 - Sair\n"
					+ "1 - Registrar produto;\n"
					+ "2 - Gerar Relatório de Perdas.\n");
			escolha = input.nextInt();
			input.nextLine(); // ARMAZENA O ENTER
			
			// CONDICIONAL REFERENTE AO MENU INICIAL DE 0 A 2
			if (escolha == 1) {
				System.out.println("Digite o nome do Produto:");
				nomeProduto = input.nextLine();
				System.out.printf("Digite o custo de aquisição do produto %s: %n", nomeProduto);
				custoAquisicao = input.nextDouble();
				
				if (custoAquisicao > 0) {
					// MENU CATEGORIA DOS PRODUTOS
					System.out.println("Digite a categoria do produto seguindo a tabela abaixo: ");
					System.out.println("1 - Congelados;\n"
							+ "2 - Refrigerados;\n"
							+ "3 - Secos (Temperatura Ambiente).\n");
					categoriaProduto = input.nextInt();
					
					System.out.println("Digite a temperatura capturada ° celsius no ato do recebimento: ");
					temperaturaArmazenamento = input.nextDouble();
					
					if (temperaturaArmazenamento > -273.15) {
						// COLOCAR A PARTE DOS REQUISITOS NAO-FUNCIONAIS
						System.out.printf("Digite os dias restantes para o vencimento do produto %s: %n", nomeProduto);
						validadeProduto = input.nextInt();
						input.nextLine(); // ARMAZENA O ENTER
						
						// CALCULO ITENS REGISTRADOS
							
						somaItensRegistrados = somaItensRegistrados + custoAquisicao;
						qtdItensRegistrados++;
						
						// CALCULO MAIOR VALOR
						
						if (qtdItensRegistrados == 1) {
							maior = custoAquisicao;
						} else if (custoAquisicao > maior) {
							maior = custoAquisicao;
						}
						
						// CONDICIONAL PARA A CATEGORIA DE PRODUTOS - CARNES , CONGELADOS , RESFRIADOS , ETC
						switch (categoriaProduto) {
						case 1:
							tempLimite = -12.0;
							if (temperaturaArmazenamento > tempLimite) {
								contadorItensDescartados++; // SOMA AO CONTADOR A UNIDADE = 1
								somaDescarte = somaDescarte + custoAquisicao; // SOMA O VALOR DE DESCARTE
								System.out.println("item descartado pela temperatura");
								itemDescartado = true; // DEIXA O ITEM COMO DESCARTADO
							}
							break;
						case 2:
							tempLimite = 5.0;
							if (temperaturaArmazenamento > tempLimite) {
								contadorItensDescartados++; // SOMA AO CONTADOR A UNIDADE = 1
								somaDescarte = somaDescarte + custoAquisicao; // SOMA O VALOR DE DESCARTE
								System.out.println("item descartado pela temperatura");
								itemDescartado = true; // DEIXA O ITEM COMO DESCARTADO
							}
							break;
						case 3:
							System.out.println("Nao tem temperatura limite");
							// ITEM AINDA NAO FOI DESCARTADO PELA TEMP
						}
						
						// CONDICIONAL PARA VERIFICAR A VALIDADE DO PRODUTO
						
						if (itemDescartado == false) { // VERIFICAR SE O ITEM AINDA NAO FOI DESCARTADO
							if (validadeProduto <= 0) {
								contadorItensDescartados++; // SOMA AO CONTADOR A UNIDADE = 1
								somaDescarte = somaDescarte + custoAquisicao; // SOMA O VALOR DE DESCARTE
								System.out.println("item descartado pela validade vencida");
								itemDescartado = true; // DEIXA O ITEM COMO DESCARTADO
							} else if (validadeProduto < 3) {
								produtoRiscoPerda = true;
								contadorRiscoPerda++;
								System.out.println("Produto com risco de perda");
							}
						}
					} else {
						System.out.println("Falha na leitura da temperatura.");
					}
				} else {
					System.out.println("Valor de aquisição inválido, registre novamente o produto.");
				}
				// DASHBOARD PARA MOSTRAR OS PRODUTOS VENCIDOS, ETC
			} else if (escolha == 2) {
				
				if (qtdItensRegistrados >= 1) {
					System.out.println("---- DASHBOARD ----");
					System.out.printf("Valor geral do lote R$ %.2f. %n", somaItensRegistrados);
					System.out.printf("O valor total do prejuizo acumulado ficou em R$ %.2f. %n", somaDescarte);
					
					// CALCULO PARA PORCENTAGEM
					double calculoPorcentagem = (double) contadorRiscoPerda / qtdItensRegistrados;
					calculoPorcentagem = calculoPorcentagem * 100;
					System.out.printf("Percentual de itens com risco de perda é de %.2f%%. %n",calculoPorcentagem);
					
					System.out.printf("O item e maior valor unitário registrado foi de R$ %.2f. %n", maior);
				} else {
					System.out.println("Nenhum produto foi registrado.");
				}
				
			} else if (escolha == 0) {
				System.out.println("Desligando Módulo.");
				repetir = false;
				
			} else {
				System.out.println("Insira uma numeração válida.");
			}
		}
		
		input.close();
	}

}
