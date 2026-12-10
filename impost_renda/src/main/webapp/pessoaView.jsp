<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title> Resultado imposto de renda</title>
		<link rel="stylesheet" type="text/css" href="CssResult.css" />
		
	</head>
	
	<body>
		<%
			String nome = (String) request.getAttribute("nome");
			String CPF = (String) request.getAttribute("CPF");
			String operacao = (String) request.getAttribute("operacao");
			String erro = (String) request.getAttribute("erro");
			Double Deducao = (Double) request.getAttribute("Deducao");
			Integer idade = (Integer) request.getAttribute("idade");
			Double Renda = (Double) request.getAttribute("Renda");
			Integer dependente = (Integer) request.getAttribute("dependente");
			Double ImpostoAnterior = (Double) request.getAttribute("ImpostoAnterior");
			if (nome == null) nome = "";
			if (CPF == null) CPF = "";
			if (operacao == null) operacao = "";
			if (Deducao == null) Deducao = 0.0;
			if (idade == null) idade = 0;
			if (Renda == null) Renda = 0.0;
			if (dependente == null) dependente = 0;
			if (ImpostoAnterior == null) ImpostoAnterior = 0.0;
		%>
		
    <div class="container">
        <h1>Veja o cálculo completo do seu imposto de renda</h1>
        <p>Abaixo estão os dados fornecidos e usados para o cálculo.</p>
        <div class="cards">
        
            <div class="card">
                <h2>Nome</h2>
				<p><%= nome %></p>
            </div>
            
            <div class="card">
                <h2>CPF</h2>
				<p><%= CPF %></p>
            </div>
            
            <div class="card">
                <h2>Idade</h2>
				<p><%= idade %></p>
            </div>
            
			<div class="card">
                <h2>Renda</h2>
				<p><%= Renda %></p>
            </div>
            
            <div class="card">
                <h2>Dependente</h2>
				<p><%= dependente %></p>
            </div>
            
            <div class="card">
                <h2>Dedução</h2>
				<p><%= Deducao %></p>
            </div>
            
            <div class="card">
                <h2>Imposto anterior</h2>
				<p><%= ImpostoAnterior %></p>
            </div>
            
			<div class="card">
                <h2>Operação</h2>
                <% 
                	String OPmostrar;
	               	switch (operacao){
	                
	                	case "verfIsencao":
	                		OPmostrar = "Verificar Isenção";
	                		break;
	                		
	                	case "calcImposto":
	                		OPmostrar = "Calcular imposto de renda";
	                		break;
	                		
	                	case "calcRestituicao":
	                		OPmostrar = "Calcular restituição";
	                		break;
	                		
	                	default:
							OPmostrar ="Nenhuma operação selecionada";
							break;
					}
				%>

                	
				<p><%= OPmostrar %></p>
            </div>
        </div>
        <h1>Resultado</h1>
        
        <%
		       	switch (operacao){
		        
		    	case "verfIsencao":
					String isento = (String) request.getAttribute("isento");
					out.print("<h3>"+ isento +".</h3>");
					break;
		    		
		    	case "calcImposto":
					double imposto = (double) request.getAttribute("imposto");
					out.print("<h3>Seu imposto a ser pago é: "+imposto+".</h3>"); 		    		
		    		break;
		    		
		    	case "calcRestituicao":
					double restituicao = (double) request.getAttribute("restituicao");
					out.print("<h3>O valor da sua restituição é: "+restituicao+".</h3>");
		    		break;

		    	case "erro":
					out.print("<h3>"+erro+".</h3>");
					break;

		    	default:
					String resultN = (String) request.getAttribute("resultN");
					out.print("<h3> "+resultN+".</h3>"); 					
					break;
			}

		%>
    </div>
	</body>
</html>

