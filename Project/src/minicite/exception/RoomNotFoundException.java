package minicite.exception;

public class RoomNotFoundException extends RuntimeException {

    public RoomNotFoundException(int roomNumber) {
        super("Room " + roomNumber + " does not exist.");
    }
}