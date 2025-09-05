Algoritmo pares
	Definir a, b, c Como Entero
	Escribir 'ingrese los valores de A B Y C respectivamente'
	Leer a, b, c 
	Si a+b=10 O b+c=10 O a+c=10 Entonces
		Escribir 10
	SiNo
		Si a+b=b+c+10 O a+b=a+c+10 Entonces
			Escribir 5
		SiNo
			Escribir 0
		FinSi
	FinSi
FinAlgoritmo
