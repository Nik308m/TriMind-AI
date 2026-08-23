/*package com.Nik308m.TriMind.AI.service;


@Service
public class VectorStoreService {

    @Autowired
    private EmbeddingService embeddingService;

    @Autowired
    private VectorRepository vectorRepository;

    public void store(String text, String assistantType) {

        float[] embedding = embeddingService.embed(text);

        vectorRepository.save(new VectorEntity(text, embedding, assistantType));
    }

    public List<String> searchSimilar(String query, String assistantType) {

        float[] embedding = embeddingService.embed(query);

        return vectorRepository.findTopKSimilar(embedding, assistantType, 5);
    }
}*/