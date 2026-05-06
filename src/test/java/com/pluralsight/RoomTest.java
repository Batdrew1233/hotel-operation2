package com.pluralsight;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RoomTest {
    @Test
    public void checkIn_CheckInMakesDirtyAndOccupied_DirtyAndOccupiedRoom(){
        //Arrange
        Room drewRoom = new Room(2, 124);

        //Act
        drewRoom.checkIn();

        //Assert
        assertTrue(drewRoom.isDirty());
        assertTrue(drewRoom.isOccupied());
    }

    @Test
    public void checkOut_CheckOutRoom_MakesRoomNotOccupied(){
        //Arrange
        Room billyRoom = new Room(2,124);

        //Act
        billyRoom.checkOut();

        //Assert
        assertFalse(billyRoom.isOccupied());
    }

    @Test
    public void cleanRoom_CleansRoomAfterCheckout_MakeRoomNotDirty(){
        //Arrange
        Room bobRoom = new Room(2,124);

        //Act
        bobRoom.cleanRoom();

        //Assert
        assertTrue(bobRoom.isAvailable());
    }



}