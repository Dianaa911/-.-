public class Room {
    private int roomNumber;
    private int maxPeople;
    private int pricePerNight;
    private boolean isBooked;

    // Конструктор по умолчанию
    public Room() {
    }

    // Конструктор с параметрами
    public Room(int roomNumber, int maxPeople, int pricePerNight) {
        this.roomNumber = roomNumber;
        this.maxPeople = maxPeople;
        this.pricePerNight = pricePerNight;
        this.isBooked = false;
    }

    // Конструктор со всеми параметрами
    public Room(int roomNumber, int maxPeople, int pricePerNight, boolean isBooked) {
        this.roomNumber = roomNumber;
        this.maxPeople = maxPeople;
        this.pricePerNight = pricePerNight;
        this.isBooked = isBooked;
    }

    // Геттеры и сеттеры
    public int getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(int roomNumber) {
        this.roomNumber = roomNumber;
    }

    public int getMaxPeople() {
        return maxPeople;
    }

    public void setMaxPeople(int maxPeople) {
        this.maxPeople = maxPeople;
    }

    public int getPricePerNight() {
        return pricePerNight;
    }

    public void setPricePerNight(int pricePerNight) {
        this.pricePerNight = pricePerNight;
    }

    public boolean isBooked() {
        return isBooked;
    }

    public void setBooked(boolean booked) {
        isBooked = booked;
    }

    // Метод для бронирования комнаты
    public boolean bookRoom() {
        if (!isBooked) {
            isBooked = true;
            return true;
        }
        return false;
    }

    // Метод для отмены бронирования
    public boolean cancelBooking() {
        if (isBooked) {
            isBooked = false;
            return true;
        }
        return false;
    }

    // Метод для получения информации о комнате
    public String getRoomInfo() {
        String status = isBooked ? "забронирована" : "свободна";
        return String.format("Комната №%d: макс. %d чел., цена %d руб./ночь, статус: %s", 
                           roomNumber, maxPeople, pricePerNight, status);
    }

    // Переопределение метода toString()
    @Override
    public String toString() {
        return getRoomInfo();
    }

    // Пример использования
    public static void main(String[] args) {
        // Создание объектов комнат
        Room room1 = new Room(101, 2, 2500);
        Room room2 = new Room(102, 4, 4000, true);
        Room room3 = new Room(201, 3, 3500);

        // Вывод информации о комнатах
        System.out.println(room1);
        System.out.println(room2);
        System.out.println(room3);

        // Бронирование комнаты
        System.out.println("\nБронируем комнату 101:");
        if (room1.bookRoom()) {
            System.out.println("Комната успешно забронирована!");
        } else {
            System.out.println("Комната уже забронирована!");
        }
        System.out.println(room1);

        // Отмена бронирования
        System.out.println("\nОтменяем бронирование комнаты 102:");
        if (room2.cancelBooking()) {
            System.out.println("Бронирование отменено!");
        } else {
            System.out.println("Комната не была забронирована!");
        }
        System.out.println(room2);

        // Использование геттеров и сеттеров
        System.out.println("\nИзменяем цену комнаты 201:");
        room3.setPricePerNight(3000);
        System.out.println("Новая цена: " + room3.getPricePerNight() + " руб./ночь");
        System.out.println(room3);
    }
}