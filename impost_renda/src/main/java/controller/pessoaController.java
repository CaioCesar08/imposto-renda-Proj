package controller;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.pessoaModel;

@WebServlet("/pessoaController")
public class pessoaController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String operacao = request.getParameter("operacao");

		try {
			double Deducao = Double.parseDouble(request.getParameter("Deducao"));
			double Renda = Double.parseDouble(request.getParameter("RendaBruta"));
			int dependente = Integer.parseInt(request.getParameter("Dependentes"));
			int idade = Integer.parseInt(request.getParameter("Idade"));
			double IRanterior = Double.parseDouble(request.getParameter("IRanterior"));
			String CPF = request.getParameter("CPF");
			String nome = request.getParameter("nome");

			if (Deducao < 0 || Renda < 0 || dependente < 0 || idade < 0 || IRanterior < 0
					|| CPF == null || CPF.trim().isEmpty() || nome == null || nome.trim().isEmpty()) {
				request.setAttribute("erro", "Informe valores válidos em todos os campos.");
				request.setAttribute("operacao", "erro");
			} else {
				pessoaModel pessoa = new pessoaModel(Deducao, Renda, dependente, idade,
						IRanterior, CPF.trim(), nome.trim());

				switch (operacao) {
					case "verfIsencao":
						request.setAttribute("isento", pessoa.calcIsencao());
						break;

					case "calcImposto":
						request.setAttribute("imposto", pessoa.calcImpostoRenda());
						break;

					case "calcRestituicao":
						request.setAttribute("restituicao", pessoa.calcRestituicao());
						break;

					default:
						request.setAttribute("resultN", "Nenhuma operação selecionada");
						break;
				}

				request.setAttribute("nome", nome.trim());
				request.setAttribute("CPF", CPF.trim());
				request.setAttribute("idade", idade);
				request.setAttribute("Renda", Renda);
				request.setAttribute("dependente", dependente);
				request.setAttribute("Deducao", Deducao);
				request.setAttribute("ImpostoAnterior", IRanterior);
			}
			request.setAttribute("operacao", operacao);
		} catch (NumberFormatException | NullPointerException exception) {
			request.setAttribute("erro", "Preencha todos os campos numéricos corretamente.");
			request.setAttribute("operacao", "erro");
		}
		
		RequestDispatcher dispatcher = request.getRequestDispatcher("/pessoaView.jsp");
		dispatcher.forward(request, response);

		
	}	
}
