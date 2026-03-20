package br.aluno.LuizFernando.pilhaInt;

import br.aluno.LuizFernando.No.No;

public class PilhaInt {
	No topo;
	
	public PilhaInt() {
		topo = null;
	}
	
	public boolean isEmpty() {
		return (topo == null) ? true : false; // Operação ternária
	}
	
	public void push(int valor) {
		No elemento = new No();
		elemento.dado = valor;
		if(isEmpty()) {
			topo = elemento;
		}else {
			elemento.proximo = topo;
			topo = elemento;
		}
		
	}
	
	public int pop() throws Exception {
		if(isEmpty()) {
			throw new Exception("Pilha vazia!");
		}
		
		int valor = topo.dado;
		topo = topo.proximo;
		return valor;
	}
	
	public int top() throws Exception{
		if(isEmpty()) {
			throw new Exception("Pilha vazia!");
		}
		
		return topo.dado;
	}
	
	public int size() {
		int contador = 0;
		if(!isEmpty()) {
			No auxiliar = topo;
			contador = 1;
			while(auxiliar.proximo != null) {
				auxiliar = auxiliar.proximo;
				contador++;
			}
		}
		return contador;
	}
	
	public int max() {
		int maior = 0;
		if(!isEmpty()) {
			maior = topo.dado;
			No auxiliar = topo;
			while(auxiliar.proximo != null) {
				if(auxiliar.proximo.dado > maior) {
					maior = auxiliar.proximo.dado;
				}
				auxiliar = auxiliar.proximo;
			}
		}
		return maior;
	}

}
