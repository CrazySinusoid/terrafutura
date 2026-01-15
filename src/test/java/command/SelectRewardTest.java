package command;

import card.RewardTarget;
import common.Resource;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

final class SelectRewardTest {

    @Test
    void rewardIsAppliedToTarget() {

        class FakeTarget implements RewardTarget {
            boolean applied = false;

            @Override
            public boolean canPutResources(List<Resource> resources) {
                return true;
            }

            @Override
            public void putResources(List<Resource> resources) {
                applied = true;
            }
        }

        FakeTarget target = new FakeTarget();

        SelectReward reward = new SelectReward();
        reward.setReward(
                1,
                target,
                new Resource[]{Resource.Green}
        );

        boolean result = reward.selectReward(Resource.Green);

        assertTrue(result);
        assertTrue(target.applied);
    }
}
