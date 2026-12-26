package com.example.playgalaxynew.gameservice.dto;

public class Library {
    int lib_id;
    int game_id;
    int user_id;
    String game_name;
    boolean status;

    public Library(int lib_id, int game_id, int user_id, String game_name, boolean status) {
        this.lib_id = lib_id;
        this.game_id = game_id;
        this.user_id = user_id;
        this.game_name = game_name;
        this.status = status;
    }

    public int getLib_id() {
        return lib_id;
    }

    public void setLib_id(int lib_id) {
        this.lib_id = lib_id;
    }

    public int getGame_id() {
        return game_id;
    }

    public void setGame_id(int game_id) {
        this.game_id = game_id;
    }

    public int getUser_id() {
        return user_id;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    public String getGame_name() {
        return game_name;
    }

    public void setGame_name(String game_name) {
        this.game_name = game_name;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

}
