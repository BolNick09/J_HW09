package task1;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

public class Task1
{
    private List<Integer> numbers;

    public Task1(int count)
    {
        this.numbers = generateRandomNumbers(count);
    }

    private List<Integer> generateRandomNumbers(int count)
    {
        Random random = new Random();
        return random.ints(count, -1000, 1000)
                .boxed()
                .collect(Collectors.toList());
    }


    public long countPositive()
    {
        return numbers.stream()
                .filter(n -> n > 0)
                .count();
    }

    public long countNegative()
    {
        return numbers.stream()
                .filter(n -> n < 0)
                .count();
    }

    public long countTwoDigit()
    {
        return numbers.stream()
                .filter(n -> (n >= 10 && n <= 99) || (n <= -10 && n >= -99))
                .count();
    }

    public long countMirrorNumbers()
    {
        return numbers.stream()
                .filter(this::isMirrorNumber)
                .count();
    }

    private boolean isMirrorNumber(int number)
    {
        String str = String.valueOf(Math.abs(number));
        return str.equals(new StringBuilder(str).reverse().toString());
    }

    public List<Integer> getNumbers()
    {
        return new ArrayList<>(numbers);
    }
}