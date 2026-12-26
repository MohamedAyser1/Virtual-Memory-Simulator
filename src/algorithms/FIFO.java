package algorithms;

import java.util.List;
import java.util.Map;

public class FIFO implements PageReplacement {
    @Override
    public String getName() {
        return "FIFO Algorithm";
    }

    @Override
    public int selectVictim(List<Integer> frames,
                            List<Integer> referenceString,
                            int currentIndex, Map<Integer, Integer> loadedAt,
                            Map<Integer, Integer> lastUsed) {
        int victimTime = Integer.MAX_VALUE;
        int victim = 0;
        for (var frame : frames){
            if(victimTime >= loadedAt.get(frame)){
                victimTime = loadedAt.get(frame);
                victim = frame;
            }
        }
        return victim;

    }
}
