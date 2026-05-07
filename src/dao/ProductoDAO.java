/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import modelo.Producto;
import util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class ProductoDAO {

    // INSERTAR
    public void insertar(Producto p) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction t = s.beginTransaction();
        s.save(p);
        t.commit();
        s.close();
    }

    // LISTAR
    public List<Producto> listar() {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<Producto> lista = s.createQuery("from Producto", Producto.class).list();
        s.close();
        return lista;
    }

    // ACTUALIZAR
    public void actualizar(Producto p) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction t = s.beginTransaction();
        s.update(p);
        t.commit();
        s.close();
    }

    // ELIMINAR
    public void eliminar(int id) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction t = s.beginTransaction();

        Producto p = s.get(Producto.class, id);
        if (p != null) {
            s.delete(p);
        }

        t.commit();
        s.close();
    }

    // BUSCAR
    public Producto buscar(int id) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Producto p = s.get(Producto.class, id);
        s.close();
        return p;
    }
}