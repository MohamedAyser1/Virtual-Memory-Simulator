package algorithms;

import java.util.List;
import java.util.Map;

public class LRU implements PageReplacement {
    @Override
    public String getName() {
        return "LRU Algorithm";
    }

    @Override
    public int selectVictim(List<Integer> frames,
                            List<Integer> referenceString,
                            int currentIndex, Map<Integer, Integer> loadedAt,
                            Map<Integer, Integer> lastUsed) {
        int victim = 0;
        int lastUsedVictimTime = Integer.MAX_VALUE;

        for (var frame : frames){
            if(lastUsedVictimTime >= lastUsed.get(frame)){
                lastUsedVictimTime = lastUsed.get(frame);
                victim = frame;
            }
        }
        return victim;
    }
}
