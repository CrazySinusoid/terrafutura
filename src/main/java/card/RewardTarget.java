package card;

import common.Resource;
import java.util.List;

public interface RewardTarget {
    boolean canPutResources(List<Resource> resources);
    void putResources(List<Resource> resources);
}
