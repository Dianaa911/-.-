// Реализация интерфейса
public class RoomServiceImpl<T extends Room> implements RoomService<T> {
    
    @Override
    public void clean(T room) {
        // Реализация очистки комнаты
        System.out.println("Комната №" + room.getRoomNumber() + " очищена");
    }
    
    @Override
    public void reserve(T room) {
        // Проверка, не забронирована ли комната
        if (room.isBooked()) {
            throw new RoomAlreadyBookedException(
                "Комната №" + room.getRoomNumber() + " уже забронирована!"
            );
        }
        // Бронируем комнату
        room.setBooked(true);
        System.out.println("Комната №" + room.getRoomNumber() + " успешно забронирована");
    }
    
    @Override
    public void free(T room) {
        // Освобождаем комнату
        room.setBooked(false);
        System.out.println("Комната №" + room.getRoomNumber() + " освобождена");
    }
}