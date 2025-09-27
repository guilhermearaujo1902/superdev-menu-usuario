package controller;

import DAO.UsuarioDAO;
import model.Usuario;

public class UsuarioController {

    public boolean cadastrar (Usuario usuario) {
        try {
            UsuarioDAO dao = new UsuarioDAO();
            if (dao.cadastrar(usuario) == true) {
                return true;
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

}
