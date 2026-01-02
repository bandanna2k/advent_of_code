package dnt.maths.problems600.problem655.year2026;

import dnt.maths.problems600.problem655.byQuarters.ModuliCalculator;

import java.math.BigInteger;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static dnt.common.BigIntegerUtils.createFirstBigInteger;

/**
 * Class to get modulus for outer values of large numbers.
 * E.g. Split a large number into 4 quarters and name them
 *      A + B + C + D
 * With this class we can determine the moduli for each
 * quarter and then add the moduli up to get the moduli
 * for the large number.
 */
public class ModuliCache implements ModuliCalculator
{
    private static final int TEN_TO_THE_POWER_8 = 100_000_000;

    private final int[] moduli = new int[TEN_TO_THE_POWER_8];

    public ModuliCache(int charsFrom, int intDivisor)
    {
        System.out.printf("%s\tStart creating moduli class for chars %d to %d.%n", Instant.now(), charsFrom, charsFrom + 7);

        BigInteger bigA = createFirstBigInteger(charsFrom);
        BigInteger bigModA = bigA.remainder(BigInteger.valueOf(intDivisor));

        int intModAIncrement = bigModA.intValue() % intDivisor;

        int intModA = 0;
        for (int a = 0; a < TEN_TO_THE_POWER_8; a++)
        {
            moduli[a] = intModA;

            intModA = (intModA + intModAIncrement);
            intModA = intModA % intDivisor;
        }
        System.out.printf("%s\tFinished creating moduli class.%n", Instant.now());
    }

    public int get(int i)
    {
        return moduli[i];
    }

    public int getFirst()
    {
        return (int) Math.pow(10, 7);
    }

    public int getLast()
    {
        return ((int) Math.pow(10, 8)) - 1;
    }

    @Override
    public int getDigitCount()
    {
        return 8;
    }

    @Override
    public String toString()
    {
        return "ModuliCache{" +
                "moduli=" + Arrays.toString(moduli) +
                '}';
    }
}
