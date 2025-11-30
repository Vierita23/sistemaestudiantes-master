package services;

import jakarta.jws.WebService;
import modelos.Estudiantes;
import modelos.Notas;

import java.util.List;

@WebService
public interface EstudianteService {
    List<Estudiantes> listar();
    Estudiantes estudiante(Estudiantes estudiante);
    Notas calcularNotas(Long idEstudiante, double n1, double n2, double n3, double examen);
    Estudiantes buscarPorId(Long idEstudiante);
    Notas obtenerNotas(Long idEstudiante);
}
