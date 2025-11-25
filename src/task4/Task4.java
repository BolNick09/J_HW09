package task4;

import java.util.Arrays;
import java.util.Calendar;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Task4
{
    private List<Projector> projectors;

    public Task4()
    {
        this.projectors = Arrays.asList(
                new Projector("Epson EB-X41", 2023, 499.99, "Epson"),
                new Projector("BenQ MH535", 2022, 399.99, "BenQ"),
                new Projector("ViewSonic PA503S", 2023, 349.99, "ViewSonic"),
                new Projector("Optoma HD146X", 2021, 599.99, "Optoma"),
                new Projector("Epson Home Cinema 880", 2023, 799.99, "Epson"),
                new Projector("BenQ TK700STi", 2022, 1299.99, "BenQ"),
                new Projector("LG CineBeam", 2023, 1499.99, "LG"),
                new Projector("ViewSonic PX701-4K", 2021, 899.99, "ViewSonic")
        );
    }


    public List<Projector> showAllProjectors()
    {
        return projectors.stream()
                .collect(Collectors.toList());
    }

    public List<Projector> showProjectorsByManufacturer(String manufacturer)
    {
        return projectors.stream()
                .filter(projector -> projector.getManufacturer().equalsIgnoreCase(manufacturer))
                .collect(Collectors.toList());
    }

    public List<Projector> showCurrentYearProjectors()
    {
        int currentYear = Calendar.getInstance().get(Calendar.YEAR);
        return projectors.stream()
                .filter(projector -> projector.getYear() == currentYear)
                .collect(Collectors.toList());
    }

    public List<Projector> showProjectorsMoreExpensiveThan(double price)
    {
        return projectors.stream()
                .filter(projector -> projector.getPrice() > price)
                .collect(Collectors.toList());
    }

    public List<Projector> showProjectorsSortedByPriceAsc()
    {
        return projectors.stream()
                .sorted(Comparator.comparingDouble(Projector::getPrice))
                .collect(Collectors.toList());
    }

    public List<Projector> showProjectorsSortedByPriceDesc()
    {
        return projectors.stream()
                .sorted(Comparator.comparingDouble(Projector::getPrice).reversed())
                .collect(Collectors.toList());
    }

    public List<Projector> showProjectorsSortedByYearAsc()
    {
        return projectors.stream()
                .sorted(Comparator.comparingInt(Projector::getYear))
                .collect(Collectors.toList());
    }

    public List<Projector> showProjectorsSortedByYearDesc()
    {
        return projectors.stream()
                .sorted(Comparator.comparingInt(Projector::getYear).reversed())
                .collect(Collectors.toList());
    }
}
