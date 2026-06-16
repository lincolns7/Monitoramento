/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.monitoramento.pecas.repository;

import com.monitoramento.pecas.model.FerramentasBean;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 *
 * @author TI Paraná
 */
@Repository
public class FerramentasDAO {
    public void salvar(FerramentasBean ferramenta) {

    String sql =
        "insert into tb_ferramenta(nome, horas_uso, vida_maxima) VALUES (?, ?, ?)";

    try (
        Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(sql)
    ) {

        stmt.setString(1, ferramenta.getNome());
        stmt.setInt(2, ferramenta.getHorasUso());
        stmt.setInt(3, ferramenta.getVida_maxima());

        stmt.executeUpdate();

    } catch (Exception e) {
        e.printStackTrace();
    }
}
    public List<FerramentasBean> lerTodos() {

    List<FerramentasBean> lista = new ArrayList<>();

    String sql = "select * from tb_ferramenta";

    try (
        Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery()
    ) {

        while (rs.next()) {

            FerramentasBean f = new FerramentasBean();

            f.setId(rs.getInt("id"));
            f.setNome(rs.getString("nome"));
            f.setHorasUso(rs.getInt("horas_uso"));
            f.setVida_maxima(rs.getInt("vida_util_maxima"));

            lista.add(f);
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return lista;
}
    public void excluir(int id) {

    String sql = "delete from tb_ferramenta where id = ?";

    try (
        Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(sql)
    ) {
        stmt.setInt(1, id);

        stmt.executeUpdate();
    } catch (Exception e) {
        e.printStackTrace();
    }
}
    public void atualizar(FerramentasBean ferramenta) {

    String sql = "update tb_ferramenta set nome=?, horas_uso=?, vida_util_maxima=? where id=?";

    try (
        Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(sql)
    ) {

        stmt.setString(1, ferramenta.getNome());
        stmt.setInt(2, ferramenta.getHorasUso());
        stmt.setInt(3, ferramenta.getVida_maxima());
        stmt.setInt(4, ferramenta.getId());

        stmt.executeUpdate();
    } catch (Exception e) {
        e.printStackTrace();
    }
}
}
