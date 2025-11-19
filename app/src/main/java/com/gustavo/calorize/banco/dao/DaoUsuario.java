package com.gustavo.calorize.banco.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.gustavo.calorize.modelo.Usuario;

import java.util.List;

@Dao
public interface DaoUsuario {

    @Insert
    long inserir(Usuario usuario);

    @Update // atualização de um objeto existente
    int atualizar(Usuario usuario);

    @Query("SELECT * FROM usuario WHERE id = :idUsuario")
    Usuario obterUsuarioPorId(long idUsuario);


    @Query("SELECT * FROM usuario ORDER BY nome ASC")
    List<Usuario> obterTodosUsuarios();

    @Delete
    int deletar(Usuario usuario);

    @Query("DELETE FROM usuario WHERE id = :idUsuario")
    int deletarUsuarioPorId(long idUsuario);

}