package algorithms;

import java.util.List;
import java.util.Map;

public interface PageReplacement {
        String getName();

        int selectVictim(
                List<Integer> frames,
                List<Integer> referenceString,
                int currentIndex,
                Map<Integer, Integer> loadedAt,
                Map<Integer, Integer> lastUsed
        );
}
