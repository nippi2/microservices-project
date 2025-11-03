package com.microservices.service1.service;

import com.microservices.service1.annotation.LogMethodParam;
import com.microservices.service1.dto.CharacterClassDTO;
import com.microservices.service1.entity.CharacterClass;
import com.microservices.service1.repository.CharacterClassRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class CharacterClassService {

    private static final Logger logger = LoggerFactory.getLogger(CharacterClassService.class);
    private final CharacterClassRepository repository;

    public CharacterClassService(CharacterClassRepository repository) {
        this.repository = repository;
    }

    @LogMethodParam
    @Transactional
    public CharacterClass save(CharacterClass characterClass) {
        String traceId = MDC.get("traceId");
        logger.info("[TraceID: {}] Saving character class: {}", traceId, characterClass);
        return repository.save(characterClass);
    }

    @LogMethodParam
    public Optional<CharacterClass> findById(Long id) {
        String traceId = MDC.get("traceId");
        logger.info("[TraceID: {}] Finding character class by ID: {}", traceId, id);
        return repository.findById(id);
    }

    @LogMethodParam
    public List<CharacterClass> findAll() {
        String traceId = MDC.get("traceId");
        logger.info("[TraceID: {}] Fetching all character classes", traceId);
        return repository.findAll();
    }

    /**
     * Efficient algorithm to build nested structure without ORM relationships.
     * Time Complexity: O(n) where n is the number of nodes
     * Space Complexity: O(n) for the HashMap
     */
    @LogMethodParam
    public List<CharacterClassDTO> buildNestedStructure() {
        String traceId = UUID.randomUUID().toString();
        MDC.put("traceId", traceId);

        try {
            logger.info("[TraceID: {}] Building nested structure from flat data", traceId);

            // Step 1: Fetch all data from DB - O(n)
            List<CharacterClass> allClasses = repository.findAll();
            logger.info("[TraceID: {}] Fetched {} character classes from database", traceId, allClasses.size());

            // Step 2: Create a HashMap for O(1) lookup - O(n)
            Map<Long, CharacterClassDTO> idToNodeMap = new HashMap<>();
            for (CharacterClass entity : allClasses) {
                CharacterClassDTO dto = new CharacterClassDTO(entity.getName());
                idToNodeMap.put(entity.getId(), dto);
            }

            // Step 3: Build parent-child relationships - O(n)
            List<CharacterClassDTO> rootNodes = new ArrayList<>();
            for (CharacterClass entity : allClasses) {
                Long parentId = entity.getParentId();
                CharacterClassDTO currentNode = idToNodeMap.get(entity.getId());

                if (parentId == 0) {
                    // Root node (parentId = 0)
                    rootNodes.add(currentNode);
                } else {
                    // Child node - add to parent's subClasses
                    CharacterClassDTO parentNode = idToNodeMap.get(parentId);
                    if (parentNode != null) {
                        if (parentNode.getSubClasses() == null) {
                            parentNode.setSubClasses(new ArrayList<>());
                        }
                        parentNode.getSubClasses().add(currentNode);
                    }
                }
            }

            logger.info("[TraceID: {}] Successfully built nested structure with {} root nodes", 
                       traceId, rootNodes.size());

            return rootNodes;
        } finally {
            MDC.remove("traceId");
        }
    }

    @Transactional
    public void initializeData() {
        String traceId = UUID.randomUUID().toString();
        MDC.put("traceId", traceId);

        try {
            logger.info("[TraceID: {}] Initializing character class data", traceId);

            List<CharacterClass> classes = Arrays.asList(
                new CharacterClass(1L, "Warrior", "red", 0L),
                new CharacterClass(2L, "Wizard", "green", 0L),
                new CharacterClass(3L, "Priest", "white", 0L),
                new CharacterClass(4L, "Rogue", "yellow", 0L),
                new CharacterClass(5L, "Fighter", "blue", 1L),
                new CharacterClass(6L, "Paladin", "lighblue", 1L),
                new CharacterClass(7L, "Ranger", "lighgreen", 1L),
                new CharacterClass(8L, "Mage", "grey", 2L),
                new CharacterClass(9L, "Specialist wizard", "lightgrey", 2L),
                new CharacterClass(10L, "Cleric", "red", 3L),
                new CharacterClass(11L, "Druid", "green", 3L),
                new CharacterClass(12L, "Priest of specific mythos", "white", 3L),
                new CharacterClass(13L, "Thief", "yellow", 4L),
                new CharacterClass(14L, "Bard", "blue", 4L),
                new CharacterClass(15L, "Assassin", "lighblue", 13L)
            );

            repository.saveAll(classes);
            logger.info("[TraceID: {}] Initialized {} character classes", traceId, classes.size());
        } finally {
            MDC.remove("traceId");
        }
    }
}
