// Тестовый класс
public class RoomTest {
    public static void main(String[] args) {
        // Создание экземпляров разных типов комнат
        EconomyRoom economyRoom = new EconomyRoom(101, 2, 1500);
        StandardRoom standardRoom = new StandardRoom(201, 3, 2500);
        LuxRoom luxRoom = new LuxRoom(301, 2, 4000);
        UltraLuxRoom ultraLuxRoom = new UltraLuxRoom(401, 4, 8000);
        
        // Создание сервисов для разных типов комнат
        RoomService<EconomyRoom> economyService = new RoomServiceImpl<>();
        RoomService<StandardRoom> standardService = new RoomServiceImpl<>();
        RoomService<LuxRoom> luxService = new RoomServiceImpl<>();
        RoomService<UltraLuxRoom> ultraLuxService = new RoomServiceImpl<>();
        
        // Универсальный сервис для любого типа комнат
        RoomService<Room> universalService = new RoomServiceImpl<>();
        
        System.out.println("=== Тестирование EconomyRoom ===");
        testRoomService(economyRoom, economyService);
        
        System.out.println("\n=== Тестирование StandardRoom ===");
        testRoomService(standardRoom, standardService);
        
        System.out.println("\n=== Тестирование LuxRoom ===");
        testRoomService(luxRoom, luxService);
        
        System.out.println("\n=== Тестирование UltraLuxRoom ===");
        testRoomService(ultraLuxRoom, ultraLuxService);
        
        System.out.println("\n=== Тестирование универсального сервиса ===");
        testUniversalService(economyRoom, standardRoom, universalService);
        
        System.out.println("\n=== Тестирование исключения ===");
        testException(standardRoom, standardService);
    }
    
    private static <T extends Room> void testRoomService(T room, RoomService<T> service) {
        System.out.println("Исходное состояние: " + room);
        
        service.clean(room);
        service.reserve(room);
        System.out.println("После бронирования: " + room);
        
        service.free(room);
        System.out.println("После освобождения: " + room);
    }
    
    private static void testUniversalService(EconomyRoom economy, StandardRoom standard, 
                                           RoomService<Room> service) {
        System.out.println("Эконом комната: " + economy);
        service.reserve(economy);
        
        System.out.println("Стандарт комната: " + standard);
        service.reserve(standard);
    }
    
    private static void testException(StandardRoom room, RoomService<StandardRoom> service) {
        // Первое бронирование - должно пройти успешно
        service.reserve(room);
        System.out.println("Первое бронирование успешно");
        
        // Второе бронирование - должно выбросить исключение
        try {
            service.reserve(room);
        } catch (RoomAlreadyBookedException e) {
            System.out.println("Поймано исключение: " + e.getMessage());
        }
        
        // Освобождаем комнату
        service.free(room);
        System.out.println("Комната освобождена для следующих тестов");
    }
}