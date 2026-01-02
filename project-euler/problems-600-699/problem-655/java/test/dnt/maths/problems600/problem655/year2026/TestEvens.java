package dnt.maths.problems600.problem655.year2026;

import org.junit.BeforeClass;
import org.junit.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class TestEvens
{
    @BeforeClass
    public static void needsXmx12g()
    {
        /* Needs -Xmx12g */
        long maxMemoryBytes = Runtime.getRuntime().maxMemory();
        long maxMemMb = ((maxMemoryBytes / 1000) / 1000);
        long maxMemGb = ((maxMemMb / 1000));
        assertThat(maxMemGb).isGreaterThanOrEqualTo(12);
    }

    @Test
    public void testEvens()
    {
        PalindromeCheckerEvens checker = PalindromeCheckerEvens.create();
        checker.go();
        System.out.println(checker.getPalindromeCount());
    }
}
