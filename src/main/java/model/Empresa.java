package model;

import java.util.ArrayList;

public class Empresa {

    private String nombre;
    private String nit;
    private String direccion;
    private ArrayList<Cliente> listaClientes;
    private ArrayList<Producto> listaProductos;
    private ArrayList<Factura> listaFacturas;

    public Empresa(String nombre, String nit, String direccion, ArrayList<Cliente> listaClientes, ArrayList<Producto> listaProductos, ArrayList<Factura> listaFacturas) {
        if(nombre == null || nombre.isEmpty() || nit == null || nit.isEmpty()) {
            throw  new IllegalArgumentException("El nombre del empleado es obligatorio");
        }
        this.nombre = nombre;
        this.nit = nit;
        this.direccion = direccion;
        this.listaClientes = new ArrayList<>();
        this.listaProductos = new ArrayList<>();
        this.listaFacturas = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public ArrayList<Cliente> getListaClientes() {
        return listaClientes;
    }

    public void setListaClientes(ArrayList<Cliente> listaClientes) {
        this.listaClientes = listaClientes;
    }

    public ArrayList<Producto> getListaProductos() {
        return listaProductos;
    }

    public void setListaProductos(ArrayList<Producto> listaProductos) {
        this.listaProductos = listaProductos;
    }

    public ArrayList<Factura> getListaFacturas() {
        return listaFacturas;
    }

    public void setListaFacturas(ArrayList<Factura> listaFacturas) {
        this.listaFacturas = listaFacturas;
    }

    //registrar cliente
    public String registrarCliente(Cliente cliente) {
        Cliente existente = buscarCliente(cliente.getCedula());
        if (existente == null) {
            listaClientes.add(cliente);
            return "Cliente registrado:\n" + cliente.toString();
        } else {
            return "El cliente ya existe.";
        }
    }

    //buscar cliente
    public Cliente buscarCliente(int cedula) {
        for (Cliente m : listaClientes) {
            if (m.getCedula() == cedula) {
                return m;
            }
        }
        return null;
    }

    //actualizar cliente
    public String actualizarCliente(Cliente cliente, String nuevoNombre, String nuevaDireccion) {
        Cliente a = buscarCliente(cliente.getCedula());
        if (a != null) {
            a.setNombre(nuevoNombre);
            a.setDireccion(nuevaDireccion);
            return "Cliente actualizado:\n" + a.toString();
        }
        return "El cliente no existe";
    }

    //eliminar cliente
    public String eliminarCliente(int cedula) {
        Cliente a = buscarCliente(cedula);
        if (a != null) {
            listaClientes.remove(a);
            return "Cliente eliminado:\n" + a.toString();
        }
        return "El cliente no existe";
    }

    //mostrar cliente
    public String mostrarClientes() {
        if (listaClientes.isEmpty()) return "No hay clientes registrados";
        StringBuilder sb = new StringBuilder("=== LISTA DE CLIENTES ===\n");
        for (Cliente m : listaClientes) {
            sb.append(m.toString()).append("\n");
        }
        return sb.toString();
    }

    //registrar profesor
    public String registrarProfesor(Profesor profesor) {
        Profesor existente = buscarProfesor(profesor.getNombre());
        if (existente == null) {
            listaProfesores.add(profesor);
            return "Profesor registrado:\n" + profesor.toString();
        } else {
            return "El profesor ya existe.";
        }
    }

    //buscar profesor
    public Profesor buscarProfesor(String id) {
        for (Profesor m : listaProfesores) {
            if (m.getId().equalsIgnoreCase(id)) {
                return m;
            }
        }
        return null;
    }

    //actualizar profesor
    public String actualizarProfesor(String nuevoTitAcademico, int nuevoAniosExp) {
        Profesor a = buscarProfesor(nombre);
        if (a != null) {
            a.setTitAcademico(nuevoTitAcademico);
            a.setAniosExp(nuevoAniosExp);
            return "Profesor actualizado:\n" + a.toString();
        }
        return "El profesor no existe.";
    }

    //eliminar profesor
    public String eliminarProfesor(String nombre) {
        Profesor a = buscarProfesor(nombre);
        if (a != null) {
            listaProfesores.remove(a);
            return "Profesor eliminado:\n" + a.toString();
        }
        return "El profesor no existe.";
    }

    // mostrar profesores
    public String mostrarProfesores() {
        if (listaProfesores.isEmpty()) return "No hay profesores registrados.";
        StringBuilder sb = new StringBuilder("=== LISTA DE PROFESORES ===\n");
        for (Profesor p : listaProfesores) {
            sb.append(p.toString()).append("\n");
        }
        return sb.toString();
    }

    //registrar estudiante
    public String registrarEstudiante(Estudiante estudiante) {
        Estudiante existente = buscarEstudiante(estudiante.getNombre());
        if (existente == null) {
            listaEstudiantes.add(estudiante);
            return "Estudiante registrado:\n" + estudiante.toString();
        } else {
            return "El estudiante ya existe.";
        }
    }

    //buscar estudiante
    public Estudiante buscarEstudiante(String id) {
        for (Estudiante m : listaEstudiantes) {
            if (m.getId().equalsIgnoreCase(id)) {
                return m;
            }
        }
        return null;
    }

    //actualizar estudiante
    public String actualizarEstudiante(int nuevoSemestreActual) {
        Estudiante a = buscarEstudiante(nombre);
        if (a != null) {
            a.setSemestreActual(nuevoSemestreActual);
            return "Estudiante actualizado:\n" + a.toString();
        }
        return "El estudiante no existe.";
    }

    //eliminar estudiante
    public String eliminarEstudiante(String nombre) {
        Estudiante a = buscarEstudiante(nombre);
        if (a != null) {
            listaEstudiantes.remove(a);
            return "Estudiante eliminado:\n" + a.toString();
        }
        return "El estudiante no existe.";
    }

    // mostrar estudiantes
    public String mostrarEstudiantes() {
        if (listaEstudiantes.isEmpty()) return "No hay estudiantes registrados.";
        StringBuilder sb = new StringBuilder("=== LISTA DE ESTUDIANTES ===\n");
        for (Estudiante e : listaEstudiantes) {
            sb.append(e.toString()).append("\n");
        }
        return sb.toString();
    }


}
