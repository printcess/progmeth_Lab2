package logic.unit;

import java.util.ArrayList;

public class BaseUnit {
    private int row;
    private int column;
    private boolean isWhite;
    private String name;
    protected int hp;
    protected int power;
    protected boolean isFlying;

    public int getRow() {
        return row;
    }

    public void setRow(int row) {
        if(row < 0){
            this.row = 0;
        } else if(row > 4){
            this.row = 4;
        } else {
            this.row = row;
        }
    }

    public int getColumn() {
        return column;
    }

    public void setColumn(int column) {
        if(column < 0){
            this.column = 0;
        } else if(column > 4){
            this.column = 4;
        } else {
            this.column = column;
        }
    }

    public boolean isWhite() {
        return isWhite;
    }

    public void setWhite(boolean white) {
        isWhite = white;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public int getPower() {
        return power;
    }

    public void setPower(int power) {
        this.power = power;
    }

    public boolean isFlying() {
        return isFlying;
    }

    public void setFlying(boolean flying) {
        isFlying = flying;
    }

    //Method
    public BaseUnit(int startColumn, int startRow, boolean isWhite, String name){
        this.setColumn(startColumn);
        this.setRow(startRow);
        this.isWhite = isWhite;
        this.name = name;

        this.hp = 2;
        this.power = 1;
        this.isFlying = false;

    }

    public boolean move(int direction){
        if(direction < 0 || direction > 3){
            return false;
        }

        int nextRow = row;
        int nextCol = column;
        if(direction == 0){
            nextRow += 1;
        } else if(direction == 1){
            nextCol += 1;
        } else if(direction == 2){
            nextRow -= 1;
        } else {
            nextCol -= 1;
        }

        if(nextCol < 0 || nextCol > 4 || nextRow < 0 || nextRow > 4){
            return false;
        }

        this.row = nextRow;
        this.column = nextCol;
        return true;
    }

    public void attack(ArrayList<BaseUnit> targetPieces){
        for(BaseUnit target : targetPieces){
            if(!target.isFlying && target.row == this.row && target.column == this.column){
                System.out.println(this.getName() + " attacks " + target.getName());
                target.setHp(target.getHp() - this.power); //hpตัวที่จะโจมตี ลบด้วยพาวเวอร์ของเรา
            }
        }
    }
}
