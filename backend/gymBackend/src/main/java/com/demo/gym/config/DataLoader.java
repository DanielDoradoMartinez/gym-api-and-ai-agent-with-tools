package com.demo.gym.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.demo.gym.modelo.*;
import com.demo.gym.repositorio.*;

import java.time.LocalDate;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner initDatabase(
            MonitorRepository monitorRepository,
            SocioRepository socioRepository,
            ActividadRepository actividadRepository,
            InscripcionRepository inscripcionRepository,
            UsuarioRepository usuarioRepository,
            PasswordEncoder passwordEncoder,
            CategoriaRepository categoriaRepository
    ) {
        return args -> {
            if (categoriaRepository.count() == 0) {

                Categoria c1 = new Categoria();
                c1.setNombre("A");
                c1.setCuotaMensual(25.0);
                c1.setActiva(true);

                Categoria c2 = new Categoria();
                c2.setNombre("B");
                c2.setCuotaMensual(35.0);
                c2.setActiva(true);

                Categoria c3 = new Categoria();
                c3.setNombre("C");
                c3.setCuotaMensual(45.0);
                c3.setActiva(true);

                Categoria c4 = new Categoria();
                c4.setNombre("D");
                c4.setCuotaMensual(55.0);
                c4.setActiva(true);

                Categoria c5 = new Categoria();
                c5.setNombre("E");
                c5.setCuotaMensual(65.0);
                c5.setActiva(true);

                categoriaRepository.save(c1);
                categoriaRepository.save(c2);
                categoriaRepository.save(c3);
                categoriaRepository.save(c4);
                categoriaRepository.save(c5);
            }
            if (monitorRepository.count() == 0) {

                Monitor m1 = new Monitor();
                m1.setNombre("Laura Gómez");
                m1.setDni("11111111A");
                m1.setTelefono("600111111");
                m1.setCorreo("laura@gym.com");
                m1.setFechaEntrada(LocalDate.of(2022, 3, 10));
                m1.setNick("laurafit");
                m1.setActivo(true);

                Monitor m2 = new Monitor();
                m2.setNombre("Carlos Pérez");
                m2.setDni("22222222B");
                m2.setTelefono("600222222");
                m2.setCorreo("carlos@gym.com");
                m2.setFechaEntrada(LocalDate.of(2021, 9, 15));
                m2.setNick("carlospower");
                m2.setActivo(true);

                Monitor m3 = new Monitor();
                m3.setNombre("Ana Ruiz");
                m3.setDni("33333333C");
                m3.setTelefono("600333333");
                m3.setCorreo("ana@gym.com");
                m3.setFechaEntrada(LocalDate.of(2023, 1, 20));
                m3.setNick("anarunner");
                m3.setActivo(true);

                Monitor m4 = new Monitor();
                m4.setNombre("Javier Moreno");
                m4.setDni("44444444D");
                m4.setTelefono("600444444");
                m4.setCorreo("javier@gym.com");
                m4.setFechaEntrada(LocalDate.of(2020, 6, 5));
                m4.setNick("javiwellness");
                m4.setActivo(true);

                Monitor m5 = new Monitor();
                m5.setNombre("Marta Sánchez");
                m5.setDni("55555555E");
                m5.setTelefono("600555555");
                m5.setCorreo("marta@gym.com");
                m5.setFechaEntrada(LocalDate.of(2024, 2, 1));
                m5.setNick("martaflow");
                m5.setActivo(true);

                monitorRepository.save(m1);
                monitorRepository.save(m2);
                monitorRepository.save(m3);
                monitorRepository.save(m4);
                monitorRepository.save(m5);
            }

            if (socioRepository.count() == 0) {

                Socio s1 = new Socio();
                s1.setNombre("Lucía");
                s1.setApellidos("Martín López");
                s1.setDni("66666666F");
                s1.setFechaNacimiento(LocalDate.of(1998, 5, 12));
                s1.setTelefono("611111111");
                s1.setCorreo("lucia@gmail.com");
                s1.setFechaEntrada(LocalDate.of(2024, 1, 10));
               
                s1.setActivo(true);

                Socio s2 = new Socio();
                s2.setNombre("Pedro");
                s2.setApellidos("Sánchez Ruiz");
                s2.setDni("77777777G");
                s2.setFechaNacimiento(LocalDate.of(1992, 8, 21));
                s2.setTelefono("622222222");
                s2.setCorreo("pedro@gmail.com");
                s2.setFechaEntrada(LocalDate.of(2023, 11, 5));
               
                s2.setActivo(true);

                Socio s3 = new Socio();
                s3.setNombre("Marta");
                s3.setApellidos("López Díaz");
                s3.setDni("88888888H");
                s3.setFechaNacimiento(LocalDate.of(2000, 2, 3));
                s3.setTelefono("633333333");
                s3.setCorreo("marta@gmail.com");
                s3.setFechaEntrada(LocalDate.of(2024, 2, 15));
               
                s3.setActivo(true);

                Socio s4 = new Socio();
                s4.setNombre("Alberto");
                s4.setApellidos("Romero Gil");
                s4.setDni("99999999J");
                s4.setFechaNacimiento(LocalDate.of(1987, 7, 18));
                s4.setTelefono("644444444");
                s4.setCorreo("alberto@gmail.com");
                s4.setFechaEntrada(LocalDate.of(2022, 10, 20));
               
                s4.setActivo(true);

                Socio s5 = new Socio();
                s5.setNombre("Elena");
                s5.setApellidos("Navarro Pérez");
                s5.setDni("12121212K");
                s5.setFechaNacimiento(LocalDate.of(1995, 11, 9));
                s5.setTelefono("655555555");
                s5.setCorreo("elena@gmail.com");
                s5.setFechaEntrada(LocalDate.of(2024, 3, 1));
               
                s5.setActivo(true);

                Socio s6 = new Socio();
                s6.setNombre("David");
                s6.setApellidos("Torres León");
                s6.setDni("13131313L");
                s6.setFechaNacimiento(LocalDate.of(1990, 4, 6));
                s6.setTelefono("666666666");
                s6.setCorreo("david@gmail.com");
                s6.setFechaEntrada(LocalDate.of(2023, 5, 17));
                
                s6.setActivo(true);

                Socio s7 = new Socio();
                s7.setNombre("Patricia");
                s7.setApellidos("Morales Cano");
                s7.setDni("14141414M");
                s7.setFechaNacimiento(LocalDate.of(1984, 12, 30));
                s7.setTelefono("677777777");
                s7.setCorreo("patricia@gmail.com");
                s7.setFechaEntrada(LocalDate.of(2021, 9, 9));
               
                s7.setActivo(true);

                Socio s8 = new Socio();
                s8.setNombre("Sergio");
                s8.setApellidos("Blanco Vera");
                s8.setDni("15151515N");
                s8.setFechaNacimiento(LocalDate.of(2001, 1, 25));
                s8.setTelefono("688888888");
                s8.setCorreo("sergio@gmail.com");
                s8.setFechaEntrada(LocalDate.of(2024, 1, 25));
               
                s8.setActivo(true);

                Socio s9 = new Socio();
                s9.setNombre("Irene");
                s9.setApellidos("Castro Molina");
                s9.setDni("16161616P");
                s9.setFechaNacimiento(LocalDate.of(1997, 6, 2));
                s9.setTelefono("699999999");
                s9.setCorreo("irene@gmail.com");
                s9.setFechaEntrada(LocalDate.of(2022, 6, 14));
                
                s9.setActivo(true);

                Socio s10 = new Socio();
                s10.setNombre("Raúl");
                s10.setApellidos("Herrera Soto");
                s10.setDni("17171717Q");
                s10.setFechaNacimiento(LocalDate.of(1989, 3, 14));
                s10.setTelefono("600000001");
                s10.setCorreo("raul@gmail.com");
                s10.setFechaEntrada(LocalDate.of(2023, 8, 30));               
                s10.setActivo(true);
                Categoria catA = categoriaRepository.findByNombre("A").orElse(null);
                Categoria catB = categoriaRepository.findByNombre("B").orElse(null);
                Categoria catC = categoriaRepository.findByNombre("C").orElse(null);
                Categoria catD = categoriaRepository.findByNombre("D").orElse(null);
                Categoria catE = categoriaRepository.findByNombre("E").orElse(null);
                s1.setCategoria(catA);
                s2.setCategoria(catB);
                s3.setCategoria(catC);
                s4.setCategoria(catA);
                s5.setCategoria(catB);
                s6.setCategoria(catC);
                s7.setCategoria(catA);
                s8.setCategoria(catD);
                s9.setCategoria(catB);
                s10.setCategoria(catE);
                socioRepository.save(s1);
                socioRepository.save(s2);
                socioRepository.save(s3);
                socioRepository.save(s4);
                socioRepository.save(s5);
                socioRepository.save(s6);
                socioRepository.save(s7);
                socioRepository.save(s8);
                socioRepository.save(s9);
                socioRepository.save(s10);
            }

            if (actividadRepository.count() == 0) {

                Monitor m1 = monitorRepository.findAll().get(0);
                Monitor m2 = monitorRepository.findAll().get(1);
                Monitor m3 = monitorRepository.findAll().get(2);
                Monitor m4 = monitorRepository.findAll().get(3);
                Monitor m5 = monitorRepository.findAll().get(4);

                Actividad a1 = new Actividad();
                a1.setNombre("Yoga");
                a1.setDescripcion("Clase de yoga para todos los niveles");
                a1.setPrecioBaseMes(30.0);
                a1.setMonitor(m1);
                a1.setPlazasMaximas(2);
                a1.setActiva(true);

                Actividad a2 = new Actividad();
                a2.setNombre("Crossfit");
                a2.setDescripcion("Entrenamiento funcional de alta intensidad");
                a2.setPrecioBaseMes(45.0);
                a2.setMonitor(m2);
                a2.setPlazasMaximas(3);
                a2.setActiva(true);

                Actividad a3 = new Actividad();
                a3.setNombre("Spinning");
                a3.setDescripcion("Bicicleta indoor con sesiones guiadas");
                a3.setPrecioBaseMes(35.0);
                a3.setMonitor(m3);
                a3.setPlazasMaximas(2);
                a3.setActiva(true);

                Actividad a4 = new Actividad();
                a4.setNombre("Pilates");
                a4.setDescripcion("Trabajo de fuerza, postura y flexibilidad");
                a4.setPrecioBaseMes(32.0);
                a4.setMonitor(m5);
                a4.setPlazasMaximas(4);
                a4.setActiva(true);

                Actividad a5 = new Actividad();
                a5.setNombre("HIIT");
                a5.setDescripcion("Entrenamiento interválico de alta intensidad");
                a5.setPrecioBaseMes(40.0);
                a5.setMonitor(m2);
                a5.setPlazasMaximas(2);
                a5.setActiva(true);

                Actividad a6 = new Actividad();
                a6.setNombre("Zumba");
                a6.setDescripcion("Sesiones de baile y cardio");
                a6.setPrecioBaseMes(28.0);
                a6.setMonitor(m4);
                a6.setPlazasMaximas(5);
                a6.setActiva(true);

                actividadRepository.save(a1);
                actividadRepository.save(a2);
                actividadRepository.save(a3);
                actividadRepository.save(a4);
                actividadRepository.save(a5);
                actividadRepository.save(a6);
            }

            if (inscripcionRepository.count() == 0) {

                Socio s1 = socioRepository.findAll().get(0);
                Socio s2 = socioRepository.findAll().get(1);
                Socio s3 = socioRepository.findAll().get(2);
                Socio s4 = socioRepository.findAll().get(3);
                Socio s5 = socioRepository.findAll().get(4);
                Socio s6 = socioRepository.findAll().get(5);
                Socio s7 = socioRepository.findAll().get(6);
                Socio s8 = socioRepository.findAll().get(7);

                Actividad yoga = actividadRepository.findAll().stream()
                        .filter(a -> a.getNombre().equals("Yoga"))
                        .findFirst().orElse(null);

                Actividad crossfit = actividadRepository.findAll().stream()
                        .filter(a -> a.getNombre().equals("Crossfit"))
                        .findFirst().orElse(null);

                Actividad spinning = actividadRepository.findAll().stream()
                        .filter(a -> a.getNombre().equals("Spinning"))
                        .findFirst().orElse(null);

                Actividad pilates = actividadRepository.findAll().stream()
                        .filter(a -> a.getNombre().equals("Pilates"))
                        .findFirst().orElse(null);

                Actividad hiit = actividadRepository.findAll().stream()
                        .filter(a -> a.getNombre().equals("HIIT"))
                        .findFirst().orElse(null);

                Actividad zumba = actividadRepository.findAll().stream()
                        .filter(a -> a.getNombre().equals("Zumba"))
                        .findFirst().orElse(null);

               
                Inscripcion i1 = new Inscripcion();
                i1.setSocio(s1);
                i1.setActividad(yoga);
                i1.setFechaInscripcion(LocalDate.of(2026, 3, 1));
                i1.setEstado(EstadoInscripcion.ACTIVA);

                Inscripcion i2 = new Inscripcion();
                i2.setSocio(s2);
                i2.setActividad(yoga);
                i2.setFechaInscripcion(LocalDate.of(2026, 3, 2));
                i2.setEstado(EstadoInscripcion.ACTIVA);

                Inscripcion i3 = new Inscripcion();
                i3.setSocio(s3);
                i3.setActividad(yoga);
                i3.setFechaInscripcion(LocalDate.of(2026, 3, 3));
                i3.setEstado(EstadoInscripcion.ESPERA);

              
                Inscripcion i4 = new Inscripcion();
                i4.setSocio(s4);
                i4.setActividad(crossfit);
                i4.setFechaInscripcion(LocalDate.of(2026, 3, 1));
                i4.setEstado(EstadoInscripcion.ACTIVA);

                Inscripcion i5 = new Inscripcion();
                i5.setSocio(s5);
                i5.setActividad(crossfit);
                i5.setFechaInscripcion(LocalDate.of(2026, 3, 2));
                i5.setEstado(EstadoInscripcion.ACTIVA);

            
                Inscripcion i6 = new Inscripcion();
                i6.setSocio(s6);
                i6.setActividad(spinning);
                i6.setFechaInscripcion(LocalDate.of(2026, 3, 1));
                i6.setEstado(EstadoInscripcion.ACTIVA);

                Inscripcion i7 = new Inscripcion();
                i7.setSocio(s7);
                i7.setActividad(spinning);
                i7.setFechaInscripcion(LocalDate.of(2026, 3, 2));
                i7.setEstado(EstadoInscripcion.CANCELADA);

             
                Inscripcion i8 = new Inscripcion();
                i8.setSocio(s8);
                i8.setActividad(pilates);
                i8.setFechaInscripcion(LocalDate.of(2026, 3, 4));
                i8.setEstado(EstadoInscripcion.ACTIVA);

          
                Inscripcion i9 = new Inscripcion();
                i9.setSocio(s1);
                i9.setActividad(hiit);
                i9.setFechaInscripcion(LocalDate.of(2026, 3, 5));
                i9.setEstado(EstadoInscripcion.ACTIVA);

                // Zumba
                Inscripcion i10 = new Inscripcion();
                i10.setSocio(s2);
                i10.setActividad(zumba);
                i10.setFechaInscripcion(LocalDate.of(2026, 3, 6));
                i10.setEstado(EstadoInscripcion.ACTIVA);

                inscripcionRepository.save(i1);
                inscripcionRepository.save(i2);
                inscripcionRepository.save(i3);
                inscripcionRepository.save(i4);
                inscripcionRepository.save(i5);
                inscripcionRepository.save(i6);
                inscripcionRepository.save(i7);
                inscripcionRepository.save(i8);
                inscripcionRepository.save(i9);
                inscripcionRepository.save(i10);
            }

            if (usuarioRepository.count() == 0) {

                Monitor monitorLaura = monitorRepository.findAll().get(0);
                Monitor monitorCarlos = monitorRepository.findAll().get(1);

                Usuario admin = new Usuario();
                admin.setUsername("admin");
                admin.setPassword(passwordEncoder.encode("admin123"));
                admin.setRol(Rol.ADMIN);
                admin.setActivo(true);

                Usuario administrativo = new Usuario();
                administrativo.setUsername("administrativo");
                administrativo.setPassword(passwordEncoder.encode("admin123"));
                administrativo.setRol(Rol.ADMINISTRATIVO);
                administrativo.setActivo(true);

                Usuario monitor1 = new Usuario();
                monitor1.setUsername("monitor1");
                monitor1.setPassword(passwordEncoder.encode("monitor123"));
                monitor1.setRol(Rol.MONITOR);
                monitor1.setActivo(true);
                monitor1.setMonitor(monitorLaura);

                Usuario monitor2 = new Usuario();
                monitor2.setUsername("monitor2");
                monitor2.setPassword(passwordEncoder.encode("monitor123"));
                monitor2.setRol(Rol.MONITOR);
                monitor2.setActivo(true);
                monitor2.setMonitor(monitorCarlos);

                usuarioRepository.save(admin);
                usuarioRepository.save(administrativo);
                usuarioRepository.save(monitor1);
                usuarioRepository.save(monitor2);
            }
        };
    }
}