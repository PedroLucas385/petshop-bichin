package service;

import model.Cliente;
import model.Pet;
import model.ServicoPrestado;
import repository.ServicoPrestadoRepository;

import java.time.LocalDate;
import java.util.ArrayList;

public class ServicoPrestadoService {
    private ServicoPrestadoRepository repository;

    public ServicoPrestadoService() {
    }

    public ServicoPrestadoService(ServicoPrestadoRepository repository) {
        this.repository = repository;
    }

    // Adicionar com regra de validação
    public boolean adicionar(ServicoPrestado sp) {
        if (sp.getData().isBefore(LocalDate.now())) {
            System.out.println("Erro: Não é permitido registrar serviços no passado!");
            return false;
        }
        if (sp.getvalorCobrado() < 0) {
            System.out.println("Erro: Não é permitido valores negativos!");
            return false;
        }
        this.repository.adicionar(sp);
        return true;
    }

    public boolean alterar(int id, ServicoPrestado sp){
        if (sp.getData().isBefore(LocalDate.now()) || sp.getvalorCobrado() < 0) {
            return false;
        }
        return this.repository.alterar(id, sp);
    }

    public ArrayList<ServicoPrestado> listar() {
        return  this.repository.listar();
    }

    public ServicoPrestado buscarPorID(int id){
        return this.repository.buscarPorId(id);
    }

    public boolean remover(int id){
        return this.repository.remover(id);
    }

    public ArrayList<ServicoPrestado> buscarPorPeriodo(LocalDate inicio, LocalDate fim) {
        return this.repository.buscarPorPeriodo(inicio, fim);
    }

    public ArrayList<Pet> buscarBichosPorNomeDono(String nome) {
        return this.repository.buscarBichosPorNomeDono(nome);
    }

    public ArrayList<ServicoPrestado> buscarPorCliente(Cliente cliente) {
        return this.repository.buscarPorCliente(cliente);
    }

    public double maiorValorPorCliente(Cliente cliente) {
        return this.repository.maiorValorPorCliente(cliente);
    }

}
