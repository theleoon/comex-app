package br.com.alura.comex.infra.db;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DatabaseUtils {

    public static Long recuperaIdGerado(PreparedStatement comando) {
        try {
            ResultSet rs = comando.getGeneratedKeys();
            //System.out.println();
            if (rs.next()) {
                return rs.getLong(rs.findColumn("id"));
            }

            return null;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao recuperar o ID gerado.", e);
        }
    }
}