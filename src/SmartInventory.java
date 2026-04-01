import java.util.Scanner;

public class SmartInventory {
	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		
		// VARIAVEIS
		
		int categoriaProduto, escolha = 1, contadorItensDescartados = 0, validadeProduto = 0, qtdItensRegistrados = 0, contadorRiscoPerda = 0, contadorItensDescartadosValidades = 0;
		double temperaturaArmazenamento, custoAquisicao, tempLimite = 0, somaDescarte = 0, somaItensRegistrados = 0, maior = 0;
		String nomeProduto;
		boolean repetir = true, produtoRiscoPerda = false, itemDescartado = false;
		
		
		// LAÇO DE REPETIÇÃO ENQUANTO
		while (repetir == true) {
			
			// RESETA AS VARIAVEIS APOS RODAR O LAÇO
			produtoRiscoPerda = false;
			itemDescartado = false;
			
			// MENU DE ESCOLHA, ENQUANTO NAO FOR 0, VAI APARECER EM CADA RODADA
			System.out.println("---- Monitor de Perdas e Eficiência Industrial ----");
			
			System.out.println("0 - Sair\n"
					+ "1 - Registrar produto;\n"
					+ "2 - Gerar Relatório de Perdas.\n");
			
			// SISTEMA PARA VERIFICAR SE O USUARIO ESTA ECREVENDO UM NÚMERO OU LETRA
			if (input.hasNextInt()) {
				escolha = input.nextInt();
				input.nextLine(); // ARMAZENA O ENTER
			} else {
				input.nextLine();// ARMAZENA O ENTER
				System.out.println("O sistema não pode ler caracteres, favor digitar uma numeração válida.");
				continue;
			}
			
			
			
			// CONDICIONAL REFERENTE AO MENU INICIAL DE 0 A 2
			if (escolha == 1) {
				System.out.println("Digite o nome do Produto:");
				nomeProduto = input.nextLine();
				
				System.out.printf("Digite o custo de aquisição do produto %s: %n", nomeProduto);
				// SISTEMA PARA VERIFICAR SE O USUARIO ESTA ECREVENDO UM NÚMERO OU LETRA
				if(input.hasNextDouble()) {
					custoAquisicao = input.nextDouble();
					input.nextLine(); // LIMPAR BUFFER ENTER
				} else {
					input.nextLine(); // LIMPAR BUFFER ENTER
					System.out.println("O sistema não pode ler caracteres, favor digitar um valor válido.");
					continue;
				}
				
				if (custoAquisicao > 0) {
					// MENU CATEGORIA DOS PRODUTOS
					System.out.println("Digite a categoria do produto seguindo a tabela abaixo: ");
					System.out.println("1 - Congelados;\n"
							+ "2 - Refrigerados;\n"
							+ "3 - Secos (Temperatura Ambiente).\n");
					// SISTEMA PARA VERIFICAR SE O USUARIO ESTA ECREVENDO UM NÚMERO OU LETRA
					if (input.hasNextInt()) {
						categoriaProduto = input.nextInt();
						input.nextLine(); // LIMPA O BUFFER DO ENTER 
						
						// VERIFICA SE O NÚMERO INSERIDO PELO USUARIO FICA DE ACORDO COM A TABELA ACIMA, SE NAO, VOLTA PRO INICIO DO WHILE
						if (categoriaProduto < 1 || categoriaProduto > 3) {
							System.out.println("Numeração inválida, siga as opções da tabela.");
							continue;
						}
					} else {
						input.nextLine();
						System.out.println("O sistema não pode ler caracteres, favor digitar uma numeração válida.");
						continue;
					}
					
					System.out.println("Digite a temperatura capturada ° celsius no ato do recebimento: ");
					// SISTEMA PARA VERIFICAR SE É UM VALOR DO TIPO DOUBLE, SE NAO FOR, VOLTA PARA A PRIMEIRA LINHA DO WHILE
					if (input.hasNextDouble()) {
						temperaturaArmazenamento = input.nextDouble();
						input.nextLine();
					} else {
						input.nextLine();
						System.out.println("O sistema não pode ler caracteres, favor digitar um valor válido.");
						continue;
					}
					
					if (temperaturaArmazenamento > -273.15) {
						System.out.printf("Digite os dias restantes para o vencimento do produto %s: %n", nomeProduto);
						
						if(input.hasNextInt()) {
							validadeProduto = input.nextInt();
							input.nextLine(); // ARMAZENA O ENTER
						} else {
							input.nextLine(); // ARMAZENA O ENTER
							System.out.println("O sistema não pode ler caracteres, favor digitar um valor válido.");
							continue;
						}
						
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
								contadorItensDescartadosValidades++; // SOMA AO CONTADOR A UNIDADE = 1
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
					
					System.out.printf("A quantidade de itens que foram descartados pela Validade foi de %d produtos %n", contadorItensDescartadosValidades);
					System.out.printf("A quantidade de itens que foram descartados pela temperatura fora do padrão foi de %d produtos. %n", contadorItensDescartados);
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