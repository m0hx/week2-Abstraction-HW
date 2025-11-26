package com.ga.abstraction;

import java.util.ArrayList;
import java.util.List;

public class School {
    private String campusName;
    private ClassRoom classRoom;
    private final List<ClassRoom> classRoomList;

    public School() {
        this.campusName = "";
        this.classRoom = null;
        this.classRoomList = new ArrayList<>();
    }

    public String getCampusName() {
        return campusName;
    }

    public void setCampusName(String campusName) {
        this.campusName = campusName;
    }

    public ClassRoom getClassRoom() {
        return classRoom;
    }

    public void setClassRoom(ClassRoom classRoom) {
        this.classRoom = classRoom;
    }

    public List<ClassRoom> getClassRoomList() {
        return classRoomList;
    }

    public void addClassRoom(ClassRoom classRoom) {
        classRoomList.add(classRoom);
    }
}
