sabores = {
    "Mussarela": 7.0,
    "Calabresa": 8.0,
    "Frango": 5.0
}

tamanhos = {
    "P": 25.0,
    "M": 35.0,
    "G": 45.0
}

bairros = {
    "Centro": 5.0,
    "Cascavel velho": 8.0,
    "Brasmadeira": 10.0
    "Floresta": 5.0,
}

pedido = []

while True:
    print("\n=== SISTEMA DE PEDIDOS ===")
    print("1 - Cadastrar novo sabor")
    print("2 - Cadastrar novo tamanho")
    print("3 - Cadastrar novo bairro")
    print("4 - Adicionar item ao pedido")
    print("5 - Finalizar e ver resumo")
    print("0 - Sair")

    opcao = input("Escolha uma opção: ")

    # 1. CADASTRAR SABOR
    if opcao == "1":
        nome_sabor = input("Nome do sabor: ").strip().title()
        adicional = float(input("Valor adicional (digite 0 se não tiver): R$ "))
        sabores[nome_sabor] = adicional
        print(f"Sabor '{nome_sabor}' cadastrado com sucesso!")

    # 2. CADASTRAR TAMANHO
    elif opcao == "2":
        nome_tam = input("Sigla do tamanho (ex: GG): ").strip().upper()
        preco = float(input("Preço base desse tamanho: R$ "))
        tamanhos[nome_tam] = preco
        print(f"Tamanho '{nome_tam}' cadastrado com sucesso!") 
    }

