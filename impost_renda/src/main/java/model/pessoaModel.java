package model;

public class pessoaModel {
	private int dependente, idade;
	private double Deducao,renda,IRanterior,imposto=0;
	private String CPF,nome,isento="";

	public pessoaModel(double deducao, double renda, int dependente, int idade,double IRanterior, String CPF, String nome) {
		super();
		this.IRanterior = IRanterior;
		this.dependente = dependente;
		this.Deducao = deducao;
		this.renda = renda;
		this.idade = idade;
		this.CPF = CPF;
		this.nome = nome;
	}
	
	public double getImposto() {
		return imposto;
	}

	public void setImposto(double imposto) {
		this.imposto = imposto;
	}
	
	public double getDeducao() {
		return Deducao;
	}

	public void setDeducao(double deducao) {
		Deducao = deducao;
	}

	public double getRenda() {
		return renda;
	}

	public void setRenda(double renda) {
		this.renda = renda;
	}

	public double getDependente() {
		return dependente;
	}

	public void setDependente(int dependente) {
		this.dependente = dependente;
	}

	public double getIdade() {
		return idade;
	}

	public void setIdade(int idade) {
		this.idade = idade;
	}

	public String getCPF() {
		return CPF;
	}

	public void setCPF(String cPF) {
		CPF = cPF;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}
	
	public double calcImpostoRenda() {
		if(Deducao > 2.275) 
		Deducao = 2.275;
		
		double rendaTributavel = renda - (Deducao*dependente);

		if(rendaTributavel <= 2.259) {
			imposto = 0;
		} else if( rendaTributavel > 2.826 && rendaTributavel <= 2.826){
					  imposto = ( rendaTributavel * 0.075) - 169.44;
					  return imposto;
				} else if(rendaTributavel > 2.826 && rendaTributavel <= 3.751){
					  	imposto = (rendaTributavel* 0.15) - 381.44;
					  	return imposto;
						}else if( rendaTributavel > 3.751 && rendaTributavel <= 4.664){
								imposto = (rendaTributavel * 0.225) - 662.77;
								return imposto;
								} else if(rendaTributavel > 4.664) {
										imposto = (rendaTributavel * 0.275) - 896;
										return imposto;
										}
				
		return imposto;
	}
	
	public double calcRestituicao() {
		double restituicao = calcImpostoRenda() - IRanterior ; 
		
		if(restituicao<0) {
			restituicao = restituicao * -1;
			return restituicao; 
		}else {
			return restituicao = 0;
		}
	}
	
	public String calcIsencao() {
		boolean isencao = renda - (Deducao * dependente) <= 2.259;
		if ( isencao == true) {
			 isento = "Voce está isento de pagar o imposto de renda";
			 return isento;
			 
		} else {
			isento = "Voce não está isento de pagar o imposto de renda";
			return isento;
			 
		}

	}

}
