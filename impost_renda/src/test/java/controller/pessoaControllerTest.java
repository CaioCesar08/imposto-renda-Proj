package controller;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.junit.Test;

public class pessoaControllerTest {

    @Test
    public void doPostShouldForwardToPessoaView() throws ServletException, IOException {
        pessoaController controller = new pessoaController();
        HttpServletRequest request = mock(HttpServletRequest.class);
        HttpServletResponse response = mock(HttpServletResponse.class);
        RequestDispatcher dispatcher = mock(RequestDispatcher.class);

        when(request.getParameter("operacao")).thenReturn("calcImposto");
        when(request.getParameter("Deducao")).thenReturn("2.275");
        when(request.getParameter("RendaBruta")).thenReturn("5000");
        when(request.getParameter("Dependentes")).thenReturn("1");
        when(request.getParameter("Idade")).thenReturn("30");
        when(request.getParameter("IRanterior")).thenReturn("100");
        when(request.getParameter("CPF")).thenReturn("123");
        when(request.getParameter("nome")).thenReturn("Ana");
        when(request.getRequestDispatcher("/pessoaView.jsp")).thenReturn(dispatcher);

        controller.doPost(request, response);

        verify(request).setAttribute("imposto", 478.3743750000001);
        verify(request).setAttribute("nome", "Ana");
        verify(dispatcher).forward(request, response);
    }

    @Test
    public void doPostShouldSetDefaultMessageWhenOperationIsUnknown() throws ServletException, IOException {
        pessoaController controller = new pessoaController();
        HttpServletRequest request = mock(HttpServletRequest.class);
        HttpServletResponse response = mock(HttpServletResponse.class);
        RequestDispatcher dispatcher = mock(RequestDispatcher.class);

        when(request.getParameter("operacao")).thenReturn("desconhecida");
        when(request.getParameter("Deducao")).thenReturn("2.275");
        when(request.getParameter("RendaBruta")).thenReturn("5000");
        when(request.getParameter("Dependentes")).thenReturn("1");
        when(request.getParameter("Idade")).thenReturn("30");
        when(request.getParameter("IRanterior")).thenReturn("100");
        when(request.getParameter("CPF")).thenReturn("123");
        when(request.getParameter("nome")).thenReturn("Ana");
        when(request.getRequestDispatcher("/pessoaView.jsp")).thenReturn(dispatcher);

        controller.doPost(request, response);

        verify(request).setAttribute("resultN", "Nenhuma operação selecionada");
        verify(dispatcher).forward(request, response);
    }

    @Test
    public void doPostShouldShowValidationErrorForNegativeIncome() throws ServletException, IOException {
        pessoaController controller = new pessoaController();
        HttpServletRequest request = mock(HttpServletRequest.class);
        HttpServletResponse response = mock(HttpServletResponse.class);
        RequestDispatcher dispatcher = mock(RequestDispatcher.class);

        when(request.getParameter("operacao")).thenReturn("calcImposto");
        when(request.getParameter("Deducao")).thenReturn("2.275");
        when(request.getParameter("RendaBruta")).thenReturn("-1");
        when(request.getParameter("Dependentes")).thenReturn("1");
        when(request.getParameter("Idade")).thenReturn("30");
        when(request.getParameter("IRanterior")).thenReturn("100");
        when(request.getParameter("CPF")).thenReturn("123");
        when(request.getParameter("nome")).thenReturn("Ana");
        when(request.getRequestDispatcher("/pessoaView.jsp")).thenReturn(dispatcher);

        controller.doPost(request, response);

        verify(request).setAttribute("erro", "Informe valores válidos em todos os campos.");
        verify(request).setAttribute("operacao", "erro");
        verify(dispatcher).forward(request, response);
    }
}
