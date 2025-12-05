import random 

with open('numeros_tamanho100.txt', 'a') as file:

    for _ in range(100):
        number = random.randint(100000, 9999999)
        file.write(f'{str(number)},')

