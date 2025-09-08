#language: pt
#encoding: UTF-8

Funcionalidade: Criar conta na loja virtual
	Como um visitante da loja virtual
	Eu quero criar uma conta de cliente
	Para que eu possa realizar compras na loja
	
Esquema do Cenario: Criar conta de cliente com sucesso
	Dado que estou na página inicial da loja virtual
	Dado que acesso o link de criação de conta
	Dado que informo o meu email e solicito a criação da conta
	E preencho meu primeiro nome <primeironome>
	E preencho meu sobrenome <sobrenome>
	E preencho minha senha <senha>
	E informo minha data de nascimento
	Quando solicito a realização do cadastro
	Então o sistema informa que a conta foi criada com sucesso
	
	Exemplos:
	| primeironome | sobrenome  | senha 	  |
	| "Maria"	   | "Souza"    | "Teste@123" |
	| "João"	   | "Oliveira" | "Teste@321" |
	| "Carlos"     | "Silva"    | "Teste@456" | 	