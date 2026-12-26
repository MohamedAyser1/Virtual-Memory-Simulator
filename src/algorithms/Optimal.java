package algorithms;

import java.util.List;
import java.util.Map;

public class Optimal implements PageReplacement {
    @Override
    public String getName() {
        return "Optimal Algorithm";
    }

    @Override
    public int selectVictim(List<Integer> frames,
                            List<Integer> referenceString,
                            int currentIndex,
                            Map<Integer, Integer> loadedAt,
                            Map<Integer, Integer> lastUsed) {

        int victim = -1;
        int farthestUse = -1;

        for (var frame : frames) {
            int nextUse = Integer.MAX_VALUE;
            for (int j = currentIndex + 1; j < referenceString.size(); j++) {
                if (referenceString.get(j).equals(frame)) {
                    nextUse = j;
                    break;
                }
            }

            if (nextUse >= farthestUse) {
                farthestUse = nextUse;
                victim = frame;
            }
        }

        return victim;
    }
}
