package task3;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Task3
{
    private List<Device> devices;

    public Task3()
    {
        this.devices = Arrays.asList(
                new Device("iPhone 14", 2022, 999.99, "Black", DeviceType.SMARTPHONE),
                new Device("Samsung Galaxy", 2023, 899.99, "White", DeviceType.SMARTPHONE),
                new Device("iPad Air", 2022, 599.99, "Blue", DeviceType.TABLET),
                new Device("MacBook Pro", 2023, 1999.99, "Silver", DeviceType.LAPTOP),
                new Device("Dell XPS", 2021, 1299.99, "Black", DeviceType.LAPTOP),
                new Device("Apple Watch", 2023, 399.99, "Red", DeviceType.SMARTWATCH),
                new Device("Samsung TV", 2022, 799.99, "Black", DeviceType.TV),
                new Device("Google Pixel", 2023, 699.99, "White", DeviceType.SMARTPHONE)
        );
    }

    public List<Device> showAllDevices()
    {
        return devices.stream()
                .collect(Collectors.toList());
    }

    public List<Device> showDevicesByColor(String color)
    {
        return devices.stream()
                .filter(device -> device.getColor().equalsIgnoreCase(color))
                .collect(Collectors.toList());
    }

    public List<Device> showDevicesByYear(int year)
    {
        return devices.stream()
                .filter(device -> device.getYear() == year)
                .collect(Collectors.toList());
    }

    public List<Device> showDevicesMoreExpensiveThan(double price)
    {
        return devices.stream()
                .filter(device -> device.getPrice() > price)
                .collect(Collectors.toList());
    }

    public List<Device> showDevicesByType(DeviceType type)
    {
        return devices.stream()
                .filter(device -> device.getType() == type)
                .collect(Collectors.toList());
    }

    public List<Device> showDevicesByYearRange(int startYear, int endYear)
    {
        return devices.stream()
                .filter(device -> device.getYear() >= startYear && device.getYear() <= endYear)
                .collect(Collectors.toList());
    }
}