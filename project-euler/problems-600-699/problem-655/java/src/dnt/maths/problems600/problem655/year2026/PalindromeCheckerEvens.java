package dnt.maths.problems600.problem655.year2026;

import dnt.maths.problems600.problem655.ReverseDigits;
import dnt.maths.problems600.problem655.byQuarters.ModuliCalculator;
import dnt.maths.problems600.problem655.year2025.ModuliCalculatorCombined;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.function.Consumer;

import static dnt.maths.problems600.problem655.Constants.BD10000019;
import static dnt.maths.problems600.problem655.Constants.INT_BD10000019;

public class PalindromeCheckerEvens
{
    public static final int MAX = (int) Math.pow(10, 8);

    private static final int DIVISOR1 = BD10000019.intValue();
    private static final int DIVISOR2 = BD10000019.intValue() * 2;

    private final ModuliCalculator moduliOuter;
    private final ModuliCalculator moduliInner;
    private final Consumer<BigDecimal> palindromeConsumer;
    private final ReverseDigits reverser;
    private long palindromeCount = 0;

    public static PalindromeCheckerEvens create()
    {
        ReverseDigits reverser = ReverseDigits.getReverseDigits(8);
        ModuliCalculator moduliA = new ModuliCache(24, INT_BD10000019);
        ModuliCalculator moduliB = new ModuliCache(16, INT_BD10000019);
        ModuliCalculator moduliC = new ModuliCache(8, INT_BD10000019);
        ModuliCalculator moduliD = new ModuliCache(0, INT_BD10000019);
        return new PalindromeCheckerEvens(
                reverser,
                ModuliCalculatorCombined.create(moduliA, moduliD),
                ModuliCalculatorCombined.create(moduliB, moduliC),
                System.out::println
        );
    }

    private PalindromeCheckerEvens(
            ReverseDigits reverser,
            ModuliCalculator moduliOuter,
            ModuliCalculator moduliInner,
            Consumer<BigDecimal> palindromeConsumer)
    {
        this.palindromeConsumer = palindromeConsumer;
        this.moduliOuter = moduliOuter;
        this.moduliInner = moduliInner;
        this.reverser = reverser;
    }

    public void go()
    {
        for (int outer = 0; outer < MAX; outer++)
        {
            int modOuter = moduliOuter.get(outer);
            for (int inner = 0; inner < MAX; inner++)
            {
                int modInner = moduliInner.get(inner);

                int modulusSum = modOuter + modInner;
                if (modulusSum == 0 ||
                        modulusSum == DIVISOR1 ||
                        modulusSum == DIVISOR2)
                {
                    int innerReversed = reverser.reverseDigits[inner];
                    int outerReversed = reverser.reverseDigits[outer];

                    BigDecimal bigPalindrome = new BigDecimal(
                            String.format("%08d%08d%08d%08d", outer, inner, innerReversed, outerReversed)
                    );
                    palindromeConsumer.accept(bigPalindrome);
                    palindromeCount++;
                }
            }
        }
    }

    public long getPalindromeCount()
    {
        return palindromeCount
                - 1;
    }

    static void main()
    {
        java.math.BigInteger bi = new BigInteger("1381114114111831");
        BigInteger result = bi.mod(BigInteger.valueOf(10_000_019));
        System.out.println(result);
    }
}
