package latest;

import java.util.*;
/**qq https://prachub.com/interview-questions/validate-course-catalog-dependencies
 *Approach: check missing ref when creating adj ist ; dfs: while dfs keep track of parent when cycle found use parent map to reconstruct cyclic path
 * TC and SC : O(V+E)
 *
 * */
public class CourseCatalogValidator {

    // Structured return object to handle success and failure diagnostics cleanly
    public static class ValidationResult {
        public boolean isValid;
        public List<String> possibleOrdering;
        public Set<String> missingReferences;
        public List<String> detectedCycle;

        public ValidationResult(boolean isValid, List<String> ordering, Set<String> missing, List<String> cycle) {
            this.isValid = isValid;
            this.possibleOrdering = ordering;
            this.missingReferences = missing;
            this.detectedCycle = cycle;
        }

        @Override
        public String toString() {
            if (isValid) {
                return "VALID CATALOG. Course Order: " + possibleOrdering;
            } else if (missingReferences != null && !missingReferences.isEmpty()) {
                return "INVALID CATALOG. Missing Course References: " + missingReferences;
            } else {
                return "INVALID CATALOG. Circular Dependency Detected: " + detectedCycle;
            }
        }
    }

    public ValidationResult validateCatalog(Set<String> courseIds, List<String[]> prerequisites) {
        Set<String> missingReferences = new HashSet<>();
        Map<String, List<String>> adjList = new HashMap<>();

        for (String course : courseIds) {
            adjList.put(course, new ArrayList<>());
        }

        // Step 1: Validate references and build the REVERSED graph (v -> u)
        for (String[] pair : prerequisites) {
            String u = pair[0]; // Prerequisite
            String v = pair[1]; // Target Course

            boolean missingFound = false;
            if (!courseIds.contains(u)) {
                missingReferences.add(u);
                missingFound = true;
            }
            if (!courseIds.contains(v)) {
                missingReferences.add(v);
                missingFound = true;
            }

            // OPTIMIZATION: Build the edge from v -> u instead of u -> v
            if (!missingFound) {
                adjList.get(v).add(u);
            }
        }

        if (!missingReferences.isEmpty()) {
            return new ValidationResult(false, null, missingReferences, null);
        }

        // Step 2 & 3: Multi-state DFS
        Map<String, Integer> stateMap = new HashMap<>(); // 0 = Unvisited, 1 = Visiting, 2 = Visited
        Map<String, String> parentMap = new HashMap<>(); //key child;val = parent
        List<String> validOrder = new ArrayList<>(); // Appends directly in native chronological order
        List<String> detectedCycle = new ArrayList<>();

        for (String course : courseIds) {
            stateMap.put(course, 0);
        }

        for (String course : courseIds) {
            if (stateMap.get(course) == 0) {
                if (hasCycleDFS(course, adjList, stateMap, parentMap, validOrder, detectedCycle)) {
                    // Reverse the cycle back-trace to align with original user input vectors
                    Collections.reverse(detectedCycle);
                    return new ValidationResult(false, null, Collections.emptySet(), detectedCycle);
                }
            }
        }

        return new ValidationResult(true, validOrder, Collections.emptySet(), null);
    }

    private boolean hasCycleDFS(String curr, Map<String, List<String>> adjList,
                                Map<String, Integer> stateMap, Map<String, String> parentMap,
                                List<String> validOrder, List<String> detectedCycle) {

        stateMap.put(curr, 1); // Mark as Visiting

        for (String neighbor : adjList.get(curr)) {
            int neighborState = stateMap.get(neighbor);

            if (neighborState == 1) {
                reconstructCycle(curr, neighbor, parentMap, detectedCycle);
                return true;
            } else if (neighborState == 0) {
                parentMap.put(neighbor, curr);
                if (hasCycleDFS(neighbor, adjList, stateMap, parentMap, validOrder, detectedCycle)) {
                    return true;
                }
            }
        }

        stateMap.put(curr, 2); // Mark as Visited
        validOrder.add(curr);  // Automatically drops into the correct chronological slot
        return false;
    }

    private void reconstructCycle(String start, String end, Map<String, String> parentMap, List<String> cycle) {
        String curr = start;
        cycle.add(end);
        while (!curr.equals(end)) {
            cycle.add(curr);
            curr = parentMap.get(curr);
        }
        cycle.add(end);
    }

    // --- Main Testing Framework ---
    public static void main(String[] args) {
        CourseCatalogValidator validator = new CourseCatalogValidator();

        System.out.println("--- Executing Course Catalog Validation Tests ---\n");

        // Test 1: Perfectly Valid Catalog
        // CS101 -> CS102 -> CS201
        Set<String> courses1 = new HashSet<>(Arrays.asList("CS101", "CS102", "CS201"));
        List<String[]> prereqs1 = Arrays.asList(
                new String[]{"CS101", "CS102"},
                new String[]{"CS102", "CS201"}
        );
        ValidationResult res1 = validator.validateCatalog(courses1, prereqs1);
        System.out.println("Test 1: " + res1);


        // Test 2: Invalid Catalog due to Missing/Dangling References
        // MATH201 requires MATH101 (MATH101 is completely omitted from catalog roster)
        Set<String> courses2 = new HashSet<>(Arrays.asList("MATH201", "MATH202"));
        List<String[]> prereqs2 = Arrays.asList(
                new String[]{"MATH101", "MATH201"},
                new String[]{"MATH201", "MATH202"}
        );
        ValidationResult res2 = validator.validateCatalog(courses2, prereqs2);
        System.out.println("Test 2: " + res2);


        // Test 3: Invalid Catalog due to Circular Dependencies (Cycle)
        // A -> B -> C -> A
        Set<String> courses3 = new HashSet<>(Arrays.asList("A", "B", "C", "D"));
        List<String[]> prereqs3 = Arrays.asList(
                new String[]{"A", "B"},
                new String[]{"B", "C"},
                new String[]{"C", "A"},
                new String[]{"D", "A"}
        );
        ValidationResult res3 = validator.validateCatalog(courses3, prereqs3);
        System.out.println("Test 3: " + res3);
    }
}