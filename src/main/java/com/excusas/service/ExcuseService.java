package com.excusas.service;

import com.excusas.dto.*;
import com.excusas.model.Fragment;
import com.excusas.model.Fragment.TipoFragment;
import com.excusas.model.Law;
import com.excusas.model.Meme;
import com.excusas.repository.FragmentRepository;
import com.excusas.repository.LawRepository;
import com.excusas.repository.MemeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Random;
import java.util.UUID;

/**
 * Servicio para generar excusas tech con combinación de fragmentos, memes y leyes.
 * Soporta reproducibilidad mediante seed.
 */
@Service
@RequiredArgsConstructor
public class ExcuseService {

    private final FragmentRepository fragmentRepository;
    private final MemeRepository memeRepository;
    private final LawRepository lawRepository;

    /**
     * Genera una excusa aleatoria con opción de meme y ley.
     *
     * @param seed opcional - si viene, usa ese seed para reproducibilidad
     * @param conMeme si incluir un meme aleatorio
     * @param conLey si incluir una ley aleatorio
     * @param rol opcional - si viene, filtra fragmentos y memes por rol
     * @return ExcuseResponse con la excusa generada
     */
    public ExcuseResponse generateRandom(Long seed, boolean conMeme, boolean conLey, String rol) {
        // Si no vino seed, usar timestamp actual
        long usedSeed = seed != null ? seed : System.currentTimeMillis();
        Random random = new Random(usedSeed);

        // Obtener fragmentos por rol (si viene rol)
        Fragment contexto = selectFragment(random, TipoFragment.CONTEXTO, rol);
        Fragment causa = selectFragment(random, TipoFragment.CAUSA, rol);
        Fragment consecuencia = selectFragment(random, TipoFragment.CONSECUENCIA, rol);
        Fragment recomendacion = selectFragment(random, TipoFragment.RECOMENDACION, rol);

        // Validar que tenemos todos los fragmentos necesarios
        if (contexto == null || causa == null || consecuencia == null || recomendacion == null) {
            throw new RuntimeException("No hay suficientes fragmentos disponibles para generar una excusa");
        }

        // Construir texto de la excusa
        String texto = String.format(
                "Contexto: %s. Causa: %s. Consecuencia: %s. Recomendación: %s",
                contexto.getTexto(),
                causa.getTexto(),
                consecuencia.getTexto(),
                recomendacion.getTexto()
        );

        // Construir respuesta base
        ExcuseResponse response = ExcuseResponse.builder()
                .id(UUID.randomUUID().toString())
                .texto(texto)
                .contexto(mapFragmentToDTO(contexto))
                .causa(mapFragmentToDTO(causa))
                .consecuencia(mapFragmentToDTO(consecuencia))
                .recomendacion(mapFragmentToDTO(recomendacion))
                .seed(usedSeed)
                .variante("SIMPLE")
                .build();

        // Agregar meme si se solicita
        if (conMeme) {
            Meme meme = selectMeme(random, rol);
            if (meme != null) {
                response.setMeme(mapMemeToDTO(meme));
                response.setVariante(response.getVariante() + "_MEME");
            }
        }

        // Agregar ley si se solicita
        if (conLey) {
            Law law = selectLaw(random);
            if (law != null) {
                response.setLey(mapLawToDTO(law));
                response.setJustificacion(generarJustificacion(law));
                String variante = response.getVariante();
                if (variante.contains("MEME")) {
                    response.setVariante("ULTRA");
                } else {
                    response.setVariante(variante + "_LAW");
                }
            }
        }

        return response;
    }

    /**
     * Genera la excusa del día usando fecha actual como seed.
     * Esto asegura que todos obtengan la misma excusa en el mismo día.
     */
    public ExcuseResponse generateDaily(boolean conMeme, boolean conLey, String rol) {
        // Usar fecha como seed para reproducibilidad diaria
        long seed = LocalDate.now().toEpochDay();
        return generateRandom(seed, conMeme, conLey, rol);
    }

    /**
     * Genera excusa con rol específico.
     */
    public ExcuseResponse generateByRole(String rol, Long seed, boolean conMeme, boolean conLey) {
        return generateRandom(seed, conMeme, conLey, rol);
    }

    /**
     * Genera excusa ULTRA: meme + ley.
     */
    public ExcuseResponse generateUltra(Long seed, String rol) {
        return generateRandom(seed, true, true, rol);
    }

    /**
     * Retorna un meme aleatorio.
     */
    public MemeDTO getRandomMeme(String rol) {
        List<Meme> memes = rol != null && !rol.isEmpty()
                ? memeRepository.findAll() // Aquí podrías filtrar por rol si tuvieras el ID
                : memeRepository.findAll();

        if (memes.isEmpty()) {
            return null;
        }

        Random random = new Random(System.currentTimeMillis());
        Meme meme = memes.get(random.nextInt(memes.size()));
        return mapMemeToDTO(meme);
    }

    /**
     * Retorna una ley aleatorio.
     */
    public LawDTO getRandomLaw() {
        List<Law> laws = lawRepository.findAll();
        if (laws.isEmpty()) {
            return null;
        }

        Random random = new Random(System.currentTimeMillis());
        Law law = laws.get(random.nextInt(laws.size()));
        return mapLawToDTO(law);
    }

    // ==================== PRIVATE HELPERS ====================

    /**
     * Selecciona un fragmento del tipo especificado usando Random.
     * Si hay rol, intenta filtrar por rol; sino, usa todos los disponibles.
     */
    private Fragment selectFragment(Random random, TipoFragment tipo, String rol) {
        List<Fragment> candidates;

        if (rol != null && !rol.isEmpty()) {
            // Intentar obtener fragmentos del rol (aquí necesitarías el roleId)
            // Por ahora, usamos todos disponibles de ese tipo
            candidates = fragmentRepository.findByTipo(tipo);
        } else {
            candidates = fragmentRepository.findByTipo(tipo);
        }

        if (candidates.isEmpty()) {
            return null;
        }

        return candidates.get(random.nextInt(candidates.size()));
    }

    /**
     * Selecciona un meme aleatorio usando Random.
     */
    private Meme selectMeme(Random random, String rol) {
        List<Meme> candidates = memeRepository.findAll();
        if (candidates.isEmpty()) {
            return null;
        }
        return candidates.get(random.nextInt(candidates.size()));
    }

    /**
     * Selecciona una ley aleatorio usando Random.
     */
    private Law selectLaw(Random random) {
        List<Law> candidates = lawRepository.findAll();
        if (candidates.isEmpty()) {
            return null;
        }
        return candidates.get(random.nextInt(candidates.size()));
    }

    /**
     * Genera una justificación basada en la ley.
     */
    private String generarJustificacion(Law law) {
        return String.format("Según %s: %s", law.getNombre(), law.getTexto());
    }

    // ==================== MAPPERS ====================

    private FragmentDTO mapFragmentToDTO(Fragment fragment) {
        return FragmentDTO.builder()
                .id(fragment.getId())
                .tipo(fragment.getTipo().name())
                .texto(fragment.getTexto())
                .roleId(fragment.getRoleId())
                .build();
    }

    private MemeDTO mapMemeToDTO(Meme meme) {
        return MemeDTO.builder()
                .id(meme.getId())
                .texto(meme.getTexto())
                .url(meme.getUrl())
                .roleId(meme.getRoleId())
                .tags(meme.getTags())
                .build();
    }

    private LawDTO mapLawToDTO(Law law) {
        return LawDTO.builder()
                .id(law.getId())
                .nombre(law.getNombre())
                .texto(law.getTexto())
                .fuente(law.getFuente())
                .tags(law.getTags())
                .build();
    }
}
